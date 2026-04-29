package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AID_REF_DO extends BerTlv {
    public static final int _TAG = 79;
    public static final int _TAG_DEFAULT_APPLICATION = 192;
    private byte[] mAid;

    public AID_REF_DO(byte[] bArr, int i11, int i12, int i13) {
        super(bArr, i11, i12, i13);
        this.mAid = null;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public int hashCode() {
        return 0;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void interpret() throws ParserException {
        this.mAid = null;
        byte[] rawData = getRawData();
        int valueIndex = getValueIndex();
        if (getTag() == 192) {
            if (getValueLength() != 0) {
                throw new ParserException("Invalid value length for AID-REF-DO!");
            }
            return;
        }
        if (getTag() != 79) {
            throw new ParserException("Invalid Tag for AID-REF-DO!");
        }
        if ((getValueLength() < 5 || getValueLength() > 16) && getValueLength() != 0) {
            throw new ParserException("Invalid value length for AID-REF-DO!");
        }
        if (getValueLength() + valueIndex > rawData.length) {
            throw new ParserException("Not enough data for AID-REF-DO!");
        }
        byte[] bArr = new byte[getValueLength()];
        this.mAid = bArr;
        System.arraycopy(rawData, valueIndex, bArr, 0, getValueLength());
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public boolean equals(Object obj) {
        if (!(obj instanceof AID_REF_DO)) {
            return false;
        }
        boolean zEquals = super.equals(obj);
        if (!zEquals) {
            return zEquals;
        }
        AID_REF_DO aid_ref_do = (AID_REF_DO) obj;
        byte[] bArr = this.mAid;
        return (bArr == null && aid_ref_do.mAid == null) ? zEquals : Arrays.equals(bArr, aid_ref_do.mAid) & zEquals;
    }

    public byte[] getAid() {
        return this.mAid;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        sb2.append("AID_REF_DO: ");
        try {
            build(byteArrayOutputStream);
            sb2.append(BerTlv.toHex(byteArrayOutputStream.toByteArray()));
        } catch (Exception e11) {
            sb2.append(e11.getLocalizedMessage());
        }
        return sb2.toString();
    }

    public AID_REF_DO(int i11, byte[] bArr) {
        super(bArr, i11, 0, bArr == null ? 0 : bArr.length);
        this.mAid = bArr;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void build(ByteArrayOutputStream byteArrayOutputStream) throws IOException, DO_Exception {
        if (getTag() == 192) {
            if (this.mAid == null) {
                byteArrayOutputStream.write(getTag());
                byteArrayOutputStream.write(0);
                return;
            }
            throw new DO_Exception("No value allowed for default selected application!");
        }
        if (getTag() == 79) {
            if (getValueLength() != 0 && (getValueLength() < 5 || getValueLength() > 16)) {
                throw new DO_Exception("Invalid length of AID!");
            }
            byteArrayOutputStream.write(getTag());
            byte[] bArr = this.mAid;
            if (bArr != null && bArr.length > 0) {
                byteArrayOutputStream.write(bArr.length);
                try {
                    byteArrayOutputStream.write(this.mAid);
                    return;
                } catch (IOException unused) {
                    throw new DO_Exception("AID could not be written!");
                }
            }
            byteArrayOutputStream.write(0);
            return;
        }
        throw new DO_Exception("AID-REF-DO must either be C0 or 4F!");
    }

    public AID_REF_DO(int i11) {
        super(null, i11, 0, 0);
        this.mAid = null;
        this.mAid = i11 != 192 ? new byte[0] : null;
    }
}
