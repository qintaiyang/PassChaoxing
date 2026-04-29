package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

import io.noties.markwon.ext.latex.C34207e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class REF_DO extends BerTlv {
    public static final int _TAG = 225;
    private AID_REF_DO mAidDo;
    private Hash_REF_DO mHashDo;

    public REF_DO(byte[] bArr, int i11, int i12) {
        super(bArr, 225, i11, i12);
        this.mAidDo = null;
        this.mHashDo = null;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void interpret() throws ParserException {
        this.mAidDo = null;
        this.mHashDo = null;
        byte[] rawData = getRawData();
        int valueIndex = getValueIndex();
        if (getValueLength() + valueIndex > rawData.length) {
            throw new ParserException("Not enough data for AR_DO!");
        }
        do {
            BerTlv berTlvDecode = BerTlv.decode(rawData, valueIndex);
            if (berTlvDecode.getTag() == 79 || berTlvDecode.getTag() == 192) {
                AID_REF_DO aid_ref_do = new AID_REF_DO(rawData, berTlvDecode.getTag(), berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                this.mAidDo = aid_ref_do;
                aid_ref_do.interpret();
            } else if (berTlvDecode.getTag() == 193) {
                Hash_REF_DO hash_REF_DO = new Hash_REF_DO(rawData, berTlvDecode.getValueIndex(), berTlvDecode.getValueLength());
                this.mHashDo = hash_REF_DO;
                hash_REF_DO.interpret();
            }
            valueIndex = berTlvDecode.getValueLength() + berTlvDecode.getValueIndex();
        } while (getValueIndex() + getValueLength() > valueIndex);
        if (this.mAidDo == null) {
            throw new ParserException("Missing AID-REF-DO in REF-DO!");
        }
        if (this.mHashDo == null) {
            throw new ParserException("Missing Hash-REF-DO in REF-DO!");
        }
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void build(ByteArrayOutputStream byteArrayOutputStream) throws IOException, DO_Exception {
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        AID_REF_DO aid_ref_do = this.mAidDo;
        if (aid_ref_do == null || this.mHashDo == null) {
            throw new DO_Exception("REF-DO: Required DO missing!");
        }
        aid_ref_do.build(byteArrayOutputStream2);
        this.mHashDo.build(byteArrayOutputStream2);
        byte[] byteArray = byteArrayOutputStream2.toByteArray();
        new BerTlv(byteArray, getTag(), 0, byteArray.length).build(byteArrayOutputStream);
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public boolean equals(Object obj) {
        AID_REF_DO aid_ref_do;
        Hash_REF_DO hash_REF_DO;
        if (obj instanceof REF_DO) {
            boolean zEquals = super.equals(obj);
            REF_DO ref_do = (REF_DO) obj;
            AID_REF_DO aid_ref_do2 = this.mAidDo;
            if (aid_ref_do2 != null || ref_do.mAidDo != null) {
                zEquals = (aid_ref_do2 == null || (aid_ref_do = ref_do.mAidDo) == null) ? false : zEquals & aid_ref_do2.equals(aid_ref_do);
            }
            Hash_REF_DO hash_REF_DO2 = this.mHashDo;
            if (hash_REF_DO2 == null && ref_do.mHashDo == null) {
                return zEquals;
            }
            if (hash_REF_DO2 != null && (hash_REF_DO = ref_do.mHashDo) != null) {
                return hash_REF_DO2.equals(hash_REF_DO) & zEquals;
            }
        }
        return false;
    }

    public AID_REF_DO getAidDo() {
        return this.mAidDo;
    }

    public Hash_REF_DO getHashDo() {
        return this.mHashDo;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public int hashCode() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            build(byteArrayOutputStream);
            return Arrays.hashCode(byteArrayOutputStream.toByteArray());
        } catch (DO_Exception unused) {
            return 1;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("REF_DO: ");
        AID_REF_DO aid_ref_do = this.mAidDo;
        if (aid_ref_do != null) {
            sb2.append(aid_ref_do.toString());
            sb2.append(C34207e.f129636e);
        }
        Hash_REF_DO hash_REF_DO = this.mHashDo;
        if (hash_REF_DO != null) {
            sb2.append(hash_REF_DO.toString());
        }
        return sb2.toString();
    }

    public REF_DO(AID_REF_DO aid_ref_do, Hash_REF_DO hash_REF_DO) {
        super(null, 225, 0, 0);
        this.mAidDo = aid_ref_do;
        this.mHashDo = hash_REF_DO;
    }
}
