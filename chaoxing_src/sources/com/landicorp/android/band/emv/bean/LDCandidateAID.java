package com.landicorp.android.band.emv.bean;

import com.landicorp.android.band.interfaces.LDTransferProtocol;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDCandidateAID implements LDTransferProtocol {
    private byte[] mAID;
    private byte mAPID;
    private byte mAPIDFlag;
    private byte[] mApn;
    private byte mIssueCodeIndex;
    private byte mIssueCodeIndexFlag;
    private byte[] mLabel;
    private byte[] mLangPref;

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public byte[] toLandiBytes() {
        return null;
    }

    public static List<LDCandidateAID> generateCandidateAIDsFromLandiBytes(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.get();
            while (byteBufferWrap.hasRemaining()) {
                byte[] bArr2 = new byte[64];
                byteBufferWrap.get(bArr2);
                LDCandidateAID lDCandidateAID = new LDCandidateAID();
                lDCandidateAID.generateFromLandiBytes(bArr2);
                arrayList.add(lDCandidateAID);
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    public byte[] getAID() {
        return this.mAID;
    }

    public byte getAPID() {
        return this.mAPID;
    }

    public byte getAPIDFlag() {
        return this.mAPIDFlag;
    }

    public byte[] getApn() {
        return this.mApn;
    }

    public byte getIssueCodeIndex() {
        return this.mIssueCodeIndex;
    }

    public byte getIssueCodeIndexFlag() {
        return this.mIssueCodeIndexFlag;
    }

    public byte[] getLabel() {
        return this.mLabel;
    }

    public byte[] getLangPref() {
        return this.mLangPref;
    }

    public void setAID(byte[] bArr) {
        this.mAID = bArr;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public void generateFromLandiBytes(byte[] bArr) throws Exception {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byte[] bArr2 = new byte[16];
        byteBufferWrap.get(bArr2);
        int i11 = byteBufferWrap.get();
        byte[] bArr3 = new byte[i11];
        this.mAID = bArr3;
        System.arraycopy(bArr2, 0, bArr3, 0, i11);
        byte[] bArr4 = new byte[16];
        byteBufferWrap.get(bArr4);
        int i12 = byteBufferWrap.get();
        byte[] bArr5 = new byte[i12];
        this.mLabel = bArr5;
        System.arraycopy(bArr4, 0, bArr5, 0, i12);
        byte[] bArr6 = new byte[16];
        byteBufferWrap.get(bArr6);
        int i13 = byteBufferWrap.get();
        byte[] bArr7 = new byte[i13];
        this.mApn = bArr7;
        System.arraycopy(bArr6, 0, bArr7, 0, i13);
        this.mAPID = byteBufferWrap.get();
        this.mAPIDFlag = byteBufferWrap.get();
        byteBufferWrap.get(new byte[8]);
        int i14 = byteBufferWrap.get();
        byte[] bArr8 = new byte[i14];
        this.mLangPref = bArr8;
        System.arraycopy(bArr6, 0, bArr8, 0, i14);
        this.mIssueCodeIndex = byteBufferWrap.get();
        this.mIssueCodeIndexFlag = byteBufferWrap.get();
    }
}
