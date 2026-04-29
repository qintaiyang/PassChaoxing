package com.landicorp.robert.comm.link;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PackageTool implements IToolPack, IToolUnPack, IToolPackContext {
    private static final String LOG_FILENAME = "I-PackageTool.txt";
    protected List<CommPackage> mPackList = new ArrayList();
    protected int mPackSize = 256;
    protected short mPackNum = 0;

    public PackageTool() {
    }

    @Override // com.landicorp.robert.comm.link.IToolUnPack
    public int AddPack(CommPackage commPackage) {
        int iGetLastError = commPackage.GetLastError();
        if (iGetLastError != 0 && -10 != iGetLastError) {
            return iGetLastError;
        }
        short frameNumber = (short) (commPackage.getFrameNumber() - this.mPackNum);
        if (commPackage.getFrameType() == 80) {
            this.mPackList.clear();
            frameNumber = 1;
        } else if (commPackage.getFrameType() == 65 || commPackage.getFrameType() == 78) {
            if (CalcLRCForSingleFrame(commPackage) != commPackage.getFrameLRC()) {
                return -4;
            }
            this.mPackList.add(commPackage);
            return 0;
        }
        if (frameNumber == 0) {
            return -11;
        }
        if (this.mPackList.size() > 0 && ((short) (commPackage.getFrameNumber() - this.mPackNum)) != 1) {
            this.mPackList.clear();
        }
        if (commPackage.getETX() == 3 && iGetLastError == 0) {
            if (CalcLRCForPacks(this.mPackList, commPackage) != commPackage.getFrameLRC()) {
                return -4;
            }
            this.mPackNum = commPackage.getFrameNumber();
            this.mPackList.add(commPackage);
            return 0;
        }
        if (commPackage.getETX() == 23 && iGetLastError == -10) {
            this.mPackNum = commPackage.getFrameNumber();
            this.mPackList.add(commPackage);
            return -10;
        }
        throw new IllegalStateException("PackageTool:AddPack ETX state [" + ((int) commPackage.getETX()) + "] or CommPackage state [" + iGetLastError + "] is wrong.");
    }

    public byte CalcLRCForPacks(List<CommPackage> list) {
        if (list.size() <= 0) {
            return (byte) 0;
        }
        short frameNumber = list.get(0).getFrameNumber();
        byte frameType = (byte) (((byte) (frameNumber & 255)) ^ ((byte) (list.get(0).getFrameType() ^ ((byte) ((frameNumber >> 8) & 255)))));
        int frameLength = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            frameLength += list.get(i11).getFrameLength();
            frameType = (byte) (frameType ^ CommPackage.CalcLRC(list.get(i11).getFrameData(), 0, list.get(i11).getFrameData().length));
        }
        return (byte) (((byte) (((byte) ((frameLength >> 8) & 255)) ^ frameType)) ^ ((byte) (frameLength & 255)));
    }

    @Override // com.landicorp.robert.comm.link.IToolPack
    public CommPackage GetPackByIndex(int i11) {
        if (i11 < this.mPackList.size()) {
            return this.mPackList.get(i11);
        }
        return null;
    }

    @Override // com.landicorp.robert.comm.link.IToolPackContext
    public int GetPackCount() {
        return this.mPackList.size();
    }

    @Override // com.landicorp.robert.comm.link.IToolPackContext
    public short GetPackNum() {
        return this.mPackNum;
    }

    @Override // com.landicorp.robert.comm.link.IToolPackContext
    public int GetPackSize() {
        return this.mPackSize;
    }

    @Override // com.landicorp.robert.comm.link.IToolUnPack
    public boolean IsUnPack() {
        if (this.mPackList.size() <= 0) {
            return false;
        }
        List<CommPackage> list = this.mPackList;
        return list.get(list.size() - 1).getETX() == 3;
    }

    @Override // com.landicorp.robert.comm.link.IToolPack
    public int PackData(byte b11, byte[] bArr) {
        this.mPackList.clear();
        if (bArr == null) {
            this.mPackList.add(new CommPackage(null, b11, this.mPackNum, true));
        } else {
            int length = bArr.length;
            int i11 = this.mPackSize;
            int i12 = ((length + i11) - 1) / i11;
            int i13 = i12 - 1;
            int length2 = bArr.length % i11;
            if (length2 != 0) {
                i11 = length2;
            }
            for (int i14 = 0; i14 < i13; i14++) {
                int i15 = this.mPackSize;
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i14 * i15, bArr2, 0, i15);
                this.mPackList.add(new CommPackage(bArr2, b11, this.mPackNum, false));
                this.mPackNum = (short) (this.mPackNum + 1);
            }
            if (i12 > 0) {
                byte[] bArr3 = new byte[i11];
                System.arraycopy(bArr, i13 * this.mPackSize, bArr3, 0, i11);
                this.mPackList.add(new CommPackage(bArr3, b11, this.mPackNum, true));
                this.mPackNum = (short) (this.mPackNum + 1);
                byte bCalcLRCForPacks = CalcLRCForPacks(this.mPackList);
                List<CommPackage> list = this.mPackList;
                list.get(list.size() - 1).setFrameLRC(bCalcLRCForPacks);
            }
        }
        return this.mPackList.size();
    }

    @Override // com.landicorp.robert.comm.link.IToolPackContext
    public void ResetContext() {
        this.mPackList.clear();
        this.mPackNum = (short) 0;
    }

    @Override // com.landicorp.robert.comm.link.IToolPackContext
    public void SetPackNum(short s11) {
        this.mPackNum = s11;
    }

    @Override // com.landicorp.robert.comm.link.IToolPackContext
    public void SetPackSize(int i11) {
        this.mPackSize = i11;
    }

    @Override // com.landicorp.robert.comm.link.IToolUnPack
    public byte[] UnPackData() {
        if (this.mPackList.size() <= 0) {
            return null;
        }
        if (this.mPackList.get(r0.size() - 1).getETX() != 3) {
            return null;
        }
        byte frameType = this.mPackList.get(r0.size() - 1).getFrameType();
        if (65 == frameType || 78 == frameType) {
            byte[] frameData = this.mPackList.get(r0.size() - 1).getFrameData();
            if (frameData != null) {
                frameData = (byte[]) frameData.clone();
            }
            this.mPackList.remove(r1.size() - 1);
            return frameData;
        }
        byte[] bArr = new byte[(short) (((short) (this.mPackList.get(0).getFrameLength() * (this.mPackList.size() - 1))) + this.mPackList.get(r2.size() - 1).getFrameLength())];
        short length = 0;
        for (int i11 = 0; i11 < this.mPackList.size(); i11++) {
            System.arraycopy(this.mPackList.get(i11).getFrameData(), 0, bArr, length, this.mPackList.get(i11).getFrameData().length);
            length = (short) (length + this.mPackList.get(i11).getFrameData().length);
        }
        this.mPackList.clear();
        return bArr;
    }

    public byte CalcLRCForSingleFrame(CommPackage commPackage) {
        byte frameType = commPackage.getFrameType();
        short frameNumber = commPackage.getFrameNumber();
        int frameLength = commPackage.getFrameLength();
        return (byte) (CommPackage.CalcLRC(commPackage.getFrameData(), 0, frameLength) ^ ((byte) (((byte) (((byte) (((byte) (frameType ^ ((byte) ((frameNumber >> 8) & 255)))) ^ ((byte) (frameNumber & 255)))) ^ ((byte) ((frameLength >> 8) & 255)))) ^ ((byte) (frameLength & 255)))));
    }

    public PackageTool(int i11) {
        SetPackSize(i11);
    }

    public byte CalcLRCForPacks(List<CommPackage> list, CommPackage commPackage) {
        int frameLength = commPackage.getFrameLength();
        short frameNumber = commPackage.getFrameNumber();
        byte bCalcLRC = CommPackage.CalcLRC(commPackage.getFrameData(), 0, commPackage.getFrameData().length);
        if (list.size() > 0) {
            short frameNumber2 = list.get(0).getFrameNumber();
            for (int i11 = 0; i11 < list.size(); i11++) {
                frameLength += list.get(i11).getFrameLength();
                bCalcLRC = (byte) (bCalcLRC ^ CommPackage.CalcLRC(list.get(i11).getFrameData(), 0, list.get(i11).getFrameData().length));
            }
            frameNumber = frameNumber2;
        }
        return (byte) (((byte) (((byte) (((byte) (((byte) (commPackage.getFrameType() ^ bCalcLRC)) ^ ((byte) ((frameNumber >> 8) & 255)))) ^ ((byte) (frameNumber & 255)))) ^ ((byte) ((frameLength >> 8) & 255)))) ^ ((byte) (frameLength & 255)));
    }

    @Override // com.landicorp.robert.comm.link.IToolUnPack
    public int AddPack(byte[] bArr) {
        return AddPack(new CommPackage(bArr));
    }
}
