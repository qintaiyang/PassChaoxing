package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class REF_AR_DO extends BerTlv {
    public static final int _TAG = 226;
    private AR_DO mArDo;
    private REF_DO mRefDo;

    public REF_AR_DO(byte[] bArr, int i11, int i12) {
        super(bArr, _TAG, i11, i12);
        this.mRefDo = null;
        this.mArDo = null;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void interpret() throws ParserException {
        this.mRefDo = null;
        this.mArDo = null;
        byte[] rawData = getRawData();
        int valueIndex = getValueIndex();
        if (getValueLength() + valueIndex > rawData.length) {
            throw new ParserException("Not enough data for AR_DO!");
        }
        do {
            BerTlv berTlvDecode = BerTlv.decode(rawData, valueIndex);
            if (berTlvDecode.getTag() == 225) {
                REF_DO ref_do = new REF_DO(rawData, berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                this.mRefDo = ref_do;
                ref_do.interpret();
            } else if (berTlvDecode.getTag() == 227) {
                AR_DO ar_do = new AR_DO(rawData, berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                this.mArDo = ar_do;
                ar_do.interpret();
            }
            valueIndex = berTlvDecode.getValueLength() + berTlvDecode.getValueIndex();
        } while (getValueIndex() + getValueLength() > valueIndex);
        if (this.mRefDo == null) {
            throw new ParserException("Missing Ref-DO in REF-AR-DO!");
        }
        if (this.mArDo == null) {
            throw new ParserException("Missing AR-DO in REF-AR-DO!");
        }
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void build(ByteArrayOutputStream byteArrayOutputStream) throws IOException, DO_Exception {
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        if (this.mRefDo == null || this.mArDo == null) {
            throw new DO_Exception("REF-AR-DO: Required DO missing!");
        }
        byteArrayOutputStream.write(getTag());
        this.mRefDo.build(byteArrayOutputStream2);
        this.mArDo.build(byteArrayOutputStream2);
        byte[] byteArray = byteArrayOutputStream2.toByteArray();
        BerTlv.encodeLength(byteArray.length, byteArrayOutputStream);
        try {
            byteArrayOutputStream.write(byteArray);
        } catch (IOException e11) {
            throw new DO_Exception("REF-AR-DO Memory IO problem! " + e11.getMessage());
        }
    }

    public AR_DO getArDo() {
        return this.mArDo;
    }

    public REF_DO getRefDo() {
        return this.mRefDo;
    }

    public REF_AR_DO() {
        super(null, _TAG, 0, 0);
        this.mRefDo = null;
        this.mArDo = null;
    }

    public REF_AR_DO(REF_DO ref_do, AR_DO ar_do) {
        super(null, _TAG, 0, 0);
        this.mRefDo = ref_do;
        this.mArDo = ar_do;
    }
}
