package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Hash_REF_DO extends BerTlv {
    public static final int _SHA1_LEN = 20;
    public static final int _TAG = 193;
    private byte[] mHash;

    public Hash_REF_DO(byte[] bArr, int i11, int i12) {
        super(bArr, 193, i11, i12);
        this.mHash = null;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public int hashCode() {
        return 0;
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void interpret() throws ParserException {
        this.mHash = null;
        byte[] rawData = getRawData();
        int valueIndex = getValueIndex();
        if (getValueLength() != 0 && getValueLength() != 20) {
            throw new ParserException("Invalid value length for Hash-REF-DO!");
        }
        if (getValueLength() == 20) {
            if (getValueLength() + valueIndex > rawData.length) {
                throw new ParserException("Not enough data for Hash-REF-DO!");
            }
            byte[] bArr = new byte[getValueLength()];
            this.mHash = bArr;
            System.arraycopy(rawData, valueIndex, bArr, 0, getValueLength());
        }
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void build(ByteArrayOutputStream byteArrayOutputStream) throws IOException, DO_Exception {
        byte[] bArr = this.mHash;
        if (bArr != null && bArr.length == 20 && bArr.length == 0) {
            throw new DO_Exception("Hash value must be 20 bytes in length!");
        }
        byteArrayOutputStream.write(getTag());
        byte[] bArr2 = this.mHash;
        if (bArr2 == null) {
            byteArrayOutputStream.write(0);
            return;
        }
        try {
            byteArrayOutputStream.write(bArr2.length);
            byteArrayOutputStream.write(this.mHash);
        } catch (IOException unused) {
            throw new DO_Exception("Hash could not be written!");
        }
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public boolean equals(Object obj) {
        byte[] bArr;
        if (!(obj instanceof Hash_REF_DO)) {
            return false;
        }
        boolean zEquals = super.equals(obj);
        if (!zEquals) {
            return zEquals;
        }
        Hash_REF_DO hash_REF_DO = (Hash_REF_DO) obj;
        byte[] bArr2 = this.mHash;
        if (bArr2 == null && hash_REF_DO.mHash == null) {
            return zEquals;
        }
        if (bArr2 == null && (bArr = hash_REF_DO.mHash) != null) {
            return zEquals & (bArr.length == 0);
        }
        if (bArr2 == null || hash_REF_DO.mHash != null) {
            return Arrays.equals(bArr2, hash_REF_DO.mHash) & zEquals;
        }
        return zEquals & (bArr2.length == 0);
    }

    public byte[] getHash() {
        return this.mHash;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        sb2.append("Hash_REF_DO: ");
        try {
            build(byteArrayOutputStream);
            sb2.append(BerTlv.toHex(byteArrayOutputStream.toByteArray()));
        } catch (Exception e11) {
            sb2.append(e11.getLocalizedMessage());
        }
        return sb2.toString();
    }

    public Hash_REF_DO(byte[] bArr) {
        super(bArr, 193, 0, bArr == null ? 0 : bArr.length);
        this.mHash = bArr;
    }

    public Hash_REF_DO() {
        super(null, 193, 0, 0);
        this.mHash = null;
    }
}
