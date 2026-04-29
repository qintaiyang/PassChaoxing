package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Response_AR_DO extends BerTlv {
    public static final int _TAG = 65360;
    private AR_DO mArDo;

    public AR_DO getArDo() {
        return this.mArDo;
    }

    public Response_AR_DO(byte[] bArr, int i11, int i12) {
        super(bArr, 65360, i11, i12);
        this.mArDo = null;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void interpret() throws ParserException {
        byte[] rawData = getRawData();
        int valueIndex = getValueIndex();
        if (getValueLength() != 0) {
            if (getValueLength() + valueIndex <= rawData.length) {
                int valueLength = getValueLength() + valueIndex;
                do {
                    BerTlv berTlvDecode = BerTlv.decode(rawData, valueIndex);
                    if (berTlvDecode.getTag() == 227) {
                        AR_DO ar_do = new AR_DO(rawData, berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                        this.mArDo = ar_do;
                        ar_do.interpret();
                    }
                    valueIndex = berTlvDecode.getValueLength() + berTlvDecode.getValueIndex();
                } while (valueIndex < valueLength);
                return;
            }
            throw new ParserException("Not enough data for Response_AR_DO!");
        }
    }
}
