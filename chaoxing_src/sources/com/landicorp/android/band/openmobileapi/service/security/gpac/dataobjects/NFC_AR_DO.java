package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

import java.io.ByteArrayOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class NFC_AR_DO extends BerTlv {
    public static final int _TAG = 209;
    private boolean mNfcAllowed;

    public NFC_AR_DO(byte[] bArr, int i11, int i12) {
        super(bArr, 209, i11, i12);
        this.mNfcAllowed = false;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void interpret() throws ParserException {
        this.mNfcAllowed = false;
        byte[] rawData = getRawData();
        int valueIndex = getValueIndex();
        if (getValueLength() + valueIndex > rawData.length) {
            throw new ParserException("Not enough data for NFC_AR_DO!");
        }
        if (getValueLength() != 1) {
            throw new ParserException("Invalid length of NFC-AR-DO!");
        }
        this.mNfcAllowed = rawData[valueIndex] == 1;
    }

    public boolean isNfcAllowed() {
        return this.mNfcAllowed;
    }

    public NFC_AR_DO(boolean z11) {
        super(null, 209, 0, 0);
        this.mNfcAllowed = z11;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void build(ByteArrayOutputStream byteArrayOutputStream) throws DO_Exception {
        byteArrayOutputStream.write(getTag());
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(this.mNfcAllowed ? 1 : 0);
    }
}
