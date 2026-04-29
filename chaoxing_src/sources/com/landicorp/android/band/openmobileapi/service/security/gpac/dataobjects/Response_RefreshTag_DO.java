package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Response_RefreshTag_DO extends BerTlv {
    public static final int _TAG = 57120;
    private long mRefreshTag;
    private byte[] mRefreshTagArray;

    public long getRefreshTag() {
        return this.mRefreshTag;
    }

    public byte[] getRefreshTagArray() {
        return this.mRefreshTagArray;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void interpret() throws ParserException {
        this.mRefreshTag = 0L;
        if (super.getValueLength() != 8) {
            throw new ParserException("Invalid length of RefreshTag DO!");
        }
        byte[] rawData = super.getRawData();
        int valueIndex = super.getValueIndex();
        if (super.getValueLength() + valueIndex > rawData.length) {
            throw new ParserException("Not enough data for RefreshTag DO!");
        }
        byte[] bArr = new byte[super.getValueLength()];
        this.mRefreshTagArray = bArr;
        System.arraycopy(rawData, valueIndex, bArr, 0, bArr.length);
        long j11 = rawData[valueIndex] << 56;
        this.mRefreshTag = j11;
        long j12 = j11 + (rawData[valueIndex + 1] << 48);
        this.mRefreshTag = j12;
        long j13 = j12 + (rawData[valueIndex + 2] << 40);
        this.mRefreshTag = j13;
        long j14 = j13 + (rawData[valueIndex + 3] << 32);
        this.mRefreshTag = j14;
        long j15 = j14 + (rawData[valueIndex + 4] << 24);
        this.mRefreshTag = j15;
        long j16 = j15 + (rawData[valueIndex + 5] << 16);
        this.mRefreshTag = j16;
        long j17 = j16 + (rawData[valueIndex + 6] << 8);
        this.mRefreshTag = j17;
        this.mRefreshTag = j17 + rawData[valueIndex + 7];
    }

    public Response_RefreshTag_DO(byte[] bArr, int i11, int i12) {
        super(bArr, 57120, i11, i12);
        this.mRefreshTagArray = null;
    }
}
