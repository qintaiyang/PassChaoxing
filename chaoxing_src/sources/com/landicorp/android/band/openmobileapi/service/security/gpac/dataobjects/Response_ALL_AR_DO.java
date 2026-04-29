package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Response_ALL_AR_DO extends BerTlv {
    public static final int _TAG = 65344;
    private ArrayList<REF_AR_DO> mRefArDos;

    public ArrayList<REF_AR_DO> getRefArDos() {
        return this.mRefArDos;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void interpret() throws ParserException {
        this.mRefArDos.clear();
        byte[] rawData = getRawData();
        int valueIndex = getValueIndex();
        if (getValueLength() == 0) {
            return;
        }
        if (getValueLength() + valueIndex > rawData.length) {
            throw new ParserException("Not enough data for Response_AR_DO!");
        }
        int valueLength = getValueLength() + valueIndex;
        do {
            BerTlv berTlvDecode = BerTlv.decode(rawData, valueIndex);
            if (berTlvDecode.getTag() == 226) {
                REF_AR_DO ref_ar_do = new REF_AR_DO(rawData, berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                ref_ar_do.interpret();
                this.mRefArDos.add(ref_ar_do);
            }
            valueIndex = berTlvDecode.getValueLength() + berTlvDecode.getValueIndex();
        } while (valueIndex < valueLength);
    }

    public Response_ALL_AR_DO(byte[] bArr, int i11, int i12) {
        super(bArr, _TAG, i11, i12);
        this.mRefArDos = new ArrayList<>();
    }
}
