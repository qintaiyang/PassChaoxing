package com.landicorp.android.band.emv.bean;

import com.landicorp.android.band.interfaces.LDTransferProtocol;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDIssueData implements LDTransferProtocol {
    private byte mProcessCode = 0;
    private byte m6985ProcessMethod = 0;
    private byte[] mIssueData = null;

    public byte get6985ProcessMethod() {
        return this.m6985ProcessMethod;
    }

    public byte[] getIssueData() {
        return this.mIssueData;
    }

    public byte getProcessCode() {
        return this.mProcessCode;
    }

    public void set6985ProcessMethod(byte b11) {
        this.m6985ProcessMethod = b11;
    }

    public void setIssueData(byte[] bArr) {
        this.mIssueData = bArr;
    }

    public void setProcessCode(byte b11) {
        this.mProcessCode = b11;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public byte[] toLandiBytes() {
        byte[] bArr = this.mIssueData;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((bArr != null ? bArr.length : 0) + 2);
        byteBufferAllocate.put(this.mProcessCode);
        byteBufferAllocate.put(this.m6985ProcessMethod);
        byte[] bArr2 = this.mIssueData;
        if (bArr2 != null) {
            byteBufferAllocate.put(bArr2);
        }
        return byteBufferAllocate.array();
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public void generateFromLandiBytes(byte[] bArr) throws Exception {
    }
}
