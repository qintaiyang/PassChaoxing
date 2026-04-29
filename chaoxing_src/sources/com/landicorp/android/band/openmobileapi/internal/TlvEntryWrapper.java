package com.landicorp.android.band.openmobileapi.internal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TlvEntryWrapper {
    private byte[] mTag;
    private int mTotalLength;
    private byte[] mValue;

    public byte[] encode() throws IllegalArgumentException {
        byte[] bArr = new byte[this.mTotalLength];
        byte[] bArr2 = this.mTag;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArrEncodeLength = DerTlvCoder.encodeLength(this.mValue.length);
        byte[] bArr3 = this.mTag;
        System.arraycopy(bArrEncodeLength, bArr3.length, bArr, bArr3.length, bArrEncodeLength.length);
        byte[] bArr4 = this.mValue;
        System.arraycopy(bArr4, 0, bArr, this.mTag.length + bArrEncodeLength.length, bArr4.length);
        return bArr;
    }

    public byte[] getTag() {
        return this.mTag;
    }

    public int getTotalLength() {
        return this.mTotalLength;
    }

    public byte[] getValue() {
        return this.mValue;
    }

    public TlvEntryWrapper(byte[] bArr, int i11, TlvParser tlvParser) throws IllegalArgumentException {
        byte[] tagBytes = tlvParser.getTagBytes(bArr, i11);
        this.mTag = tagBytes;
        int length = i11 + tagBytes.length;
        byte[] lengthBytes = tlvParser.getLengthBytes(bArr, length);
        int length2 = length + lengthBytes.length;
        byte[] bArr2 = new byte[tlvParser.getLengthValue(lengthBytes)];
        this.mValue = bArr2;
        System.arraycopy(bArr, length2, bArr2, 0, bArr2.length);
        this.mTotalLength = this.mTag.length + lengthBytes.length + this.mValue.length;
    }
}
