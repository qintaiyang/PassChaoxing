package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Response_DO_Factory {
    public static BerTlv createDO(byte[] bArr) throws ParserException {
        BerTlv response_RefreshTag_DO;
        BerTlv berTlvDecode = BerTlv.decode(bArr, 0);
        switch (berTlvDecode.getTag()) {
            case 57120:
                response_RefreshTag_DO = new Response_RefreshTag_DO(bArr, berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                break;
            case Response_ALL_AR_DO._TAG /* 65344 */:
                response_RefreshTag_DO = new Response_ALL_AR_DO(bArr, berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                break;
            case 65360:
                response_RefreshTag_DO = new Response_AR_DO(bArr, berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                break;
            case Response_ARAC_AID_DO._TAG /* 65392 */:
                response_RefreshTag_DO = new Response_ARAC_AID_DO(bArr, berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                break;
            default:
                berTlvDecode.interpret();
                return berTlvDecode;
        }
        berTlvDecode = response_RefreshTag_DO;
        berTlvDecode.interpret();
        return berTlvDecode;
    }
}
