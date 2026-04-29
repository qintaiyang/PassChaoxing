package com.landicorp.tms_for_noack;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class L_CommFrame {
    private List<Byte> frameExtension = null;
    private byte frameSTX = 0;
    private byte frameETX = 0;
    private int frameNumber = 0;
    private short frameLength = 0;
    private byte frameType = 0;
    private byte frameLRC = 0;
    private List<Byte> frameData = null;

    public byte getETX() {
        return this.frameETX;
    }

    public List<Byte> getFrameData() {
        return this.frameData;
    }

    public List<Byte> getFrameExtension() {
        return this.frameExtension;
    }

    public byte getFrameLRC() {
        return this.frameLRC;
    }

    public short getFrameLength() {
        return this.frameLength;
    }

    public int getFrameNumber() {
        return this.frameNumber;
    }

    public byte getFrameType() {
        return this.frameType;
    }

    public byte getSTX() {
        return this.frameSTX;
    }

    public void setETX(byte b11) {
        this.frameETX = b11;
    }

    public void setFrameData(List<Byte> list) {
        this.frameData = list;
    }

    public void setFrameExtension(List<Byte> list) {
        this.frameExtension = list;
    }

    public void setFrameLRC(byte b11) {
        this.frameLRC = b11;
    }

    public void setFrameLength(short s11) {
        this.frameLength = s11;
    }

    public void setFrameNumber(int i11) {
        this.frameNumber = i11;
    }

    public void setFrameType(byte b11) {
        this.frameType = b11;
    }

    public void setSTX(byte b11) {
        this.frameSTX = b11;
    }

    public byte[] toByteArray() {
        List<Byte> list = this.frameExtension;
        int i11 = 0;
        int size = list != null ? list.size() : 0;
        List<Byte> list2 = this.frameData;
        if (list2 != null) {
            size += list2.size();
        }
        byte[] bArr = new byte[size + 8];
        bArr[0] = this.frameSTX;
        bArr[1] = this.frameType;
        int i12 = this.frameNumber;
        bArr[2] = (byte) ((i12 >> 8) & 255);
        bArr[3] = (byte) (i12 & 255);
        short s11 = this.frameLength;
        bArr[4] = (byte) ((s11 >> 8) & 255);
        bArr[5] = (byte) (s11 & 255);
        int i13 = 6;
        if (this.frameData != null) {
            int i14 = 0;
            while (i14 < this.frameData.size()) {
                bArr[i13] = this.frameData.get(i14).byteValue();
                i14++;
                i13++;
            }
        }
        int i15 = i13 + 1;
        bArr[i13] = this.frameLRC;
        bArr[i15] = this.frameETX;
        if (this.frameExtension != null) {
            while (i11 < this.frameExtension.size()) {
                bArr[i15] = this.frameExtension.get(i11).byteValue();
                i11++;
                i15++;
            }
        }
        return bArr;
    }

    public List<Byte> toByteList() {
        List<Byte> list = this.frameExtension;
        int size = list != null ? list.size() : 0;
        List<Byte> list2 = this.frameData;
        if (list2 != null) {
            size += list2.size();
        }
        ArrayList arrayList = new ArrayList(size + 8);
        arrayList.add(Byte.valueOf(this.frameSTX));
        arrayList.add(Byte.valueOf(this.frameType));
        arrayList.add(Byte.valueOf((byte) ((this.frameNumber >> 8) & 255)));
        arrayList.add(Byte.valueOf((byte) (this.frameNumber & 255)));
        arrayList.add(Byte.valueOf((byte) ((this.frameLength >> 8) & 255)));
        arrayList.add(Byte.valueOf((byte) (this.frameLength & 255)));
        List<Byte> list3 = this.frameData;
        if (list3 != null) {
            arrayList.addAll(list3);
        }
        arrayList.add(Byte.valueOf(this.frameLRC));
        arrayList.add(Byte.valueOf(this.frameETX));
        List<Byte> list4 = this.frameExtension;
        if (list4 != null) {
            arrayList.addAll(list4);
        }
        return arrayList;
    }
}
