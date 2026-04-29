package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Response_ARAC_AID_DO extends BerTlv {
    public static final int _TAG = 65392;
    private ArrayList<AID_REF_DO> mAidDos;

    public ArrayList<AID_REF_DO> getAidRefDos() {
        return this.mAidDos;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void interpret() throws ParserException {
        this.mAidDos.clear();
        byte[] rawData = getRawData();
        int valueIndex = getValueIndex();
        if (getValueLength() == 0) {
            return;
        }
        if (getValueLength() + valueIndex > rawData.length) {
            throw new ParserException("Not enough data for Response_ARAC_AID_DO!");
        }
        int valueLength = getValueLength() + valueIndex;
        do {
            BerTlv berTlvDecode = BerTlv.decode(rawData, valueIndex);
            if (berTlvDecode.getTag() == 79 || berTlvDecode.getTag() == 192) {
                AID_REF_DO aid_ref_do = new AID_REF_DO(rawData, berTlvDecode.getTag(), berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                aid_ref_do.interpret();
                this.mAidDos.add(aid_ref_do);
            }
            valueIndex = berTlvDecode.getValueLength() + berTlvDecode.getValueIndex();
        } while (valueIndex < valueLength);
    }

    public Response_ARAC_AID_DO(byte[] bArr, int i11, int i12) {
        super(bArr, _TAG, i11, i12);
        this.mAidDos = new ArrayList<>();
    }
}
