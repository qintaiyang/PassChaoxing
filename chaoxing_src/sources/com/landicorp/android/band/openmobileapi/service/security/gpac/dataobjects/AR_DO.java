package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AR_DO extends BerTlv {
    public static final int _TAG = 227;
    private APDU_AR_DO mApduAr;
    private NFC_AR_DO mNfcAr;

    public AR_DO(byte[] bArr, int i11, int i12) {
        super(bArr, _TAG, i11, i12);
        this.mApduAr = null;
        this.mNfcAr = null;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void interpret() throws ParserException {
        this.mApduAr = null;
        this.mNfcAr = null;
        byte[] rawData = getRawData();
        int valueIndex = getValueIndex();
        if (getValueLength() + valueIndex > rawData.length) {
            throw new ParserException("Not enough data for AR_DO!");
        }
        do {
            BerTlv berTlvDecode = BerTlv.decode(rawData, valueIndex);
            if (berTlvDecode.getTag() == 208) {
                APDU_AR_DO apdu_ar_do = new APDU_AR_DO(rawData, berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                this.mApduAr = apdu_ar_do;
                apdu_ar_do.interpret();
            } else if (berTlvDecode.getTag() == 209) {
                NFC_AR_DO nfc_ar_do = new NFC_AR_DO(rawData, berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                this.mNfcAr = nfc_ar_do;
                nfc_ar_do.interpret();
            }
            valueIndex = berTlvDecode.getValueLength() + berTlvDecode.getValueIndex();
        } while (getValueIndex() + getValueLength() > valueIndex);
        if (this.mApduAr == null && this.mNfcAr == null) {
            throw new ParserException("No valid DO in AR-DO!");
        }
    }

    public APDU_AR_DO getApduArDo() {
        return this.mApduAr;
    }

    public NFC_AR_DO getNfcArDo() {
        return this.mNfcAr;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void build(ByteArrayOutputStream byteArrayOutputStream) throws IOException, DO_Exception {
        byteArrayOutputStream.write(getTag());
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        APDU_AR_DO apdu_ar_do = this.mApduAr;
        if (apdu_ar_do != null) {
            apdu_ar_do.build(byteArrayOutputStream2);
        }
        NFC_AR_DO nfc_ar_do = this.mNfcAr;
        if (nfc_ar_do != null) {
            nfc_ar_do.build(byteArrayOutputStream2);
        }
        BerTlv.encodeLength(byteArrayOutputStream2.size(), byteArrayOutputStream);
        try {
            byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
        } catch (IOException e11) {
            throw new DO_Exception("AR-DO Memory IO problem! " + e11.getMessage());
        }
    }

    public AR_DO(APDU_AR_DO apdu_ar_do, NFC_AR_DO nfc_ar_do) {
        super(null, _TAG, 0, 0);
        this.mApduAr = apdu_ar_do;
        this.mNfcAr = nfc_ar_do;
    }
}
