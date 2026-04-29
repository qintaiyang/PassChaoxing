package com.landicorp.android.band.openmobileapi.service.security;

import com.landicorp.android.band.openmobileapi.internal.Util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ApduFilter {
    public static final int LENGTH = 8;
    protected byte[] mApdu;
    protected byte[] mMask;

    public ApduFilter() {
    }

    public void setApdu(byte[] bArr) {
        if (bArr.length != 4) {
            throw new IllegalArgumentException("apdu length must be 4 bytes");
        }
        this.mApdu = bArr;
    }

    public void setMask(byte[] bArr) {
        if (bArr.length != 4) {
            throw new IllegalArgumentException("mask length must be 4 bytes");
        }
        this.mMask = bArr;
    }

    public ApduFilter(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 4) {
            throw new IllegalArgumentException("apdu length must be 4 bytes");
        }
        if (bArr2.length != 4) {
            throw new IllegalArgumentException("mask length must be 4 bytes");
        }
        this.mApdu = bArr;
        this.mMask = bArr2;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ApduFilter m170483clone() {
        ApduFilter apduFilter = new ApduFilter();
        apduFilter.setApdu((byte[]) this.mApdu.clone());
        apduFilter.setMask((byte[]) this.mMask.clone());
        return apduFilter;
    }

    public byte[] getApdu() {
        return this.mApdu;
    }

    public int getLength() {
        return 8;
    }

    public byte[] getMask() {
        return this.mMask;
    }

    public byte[] toBytes() {
        return Util.mergeBytes(this.mApdu, this.mMask);
    }

    public String toString() {
        return "APDU Filter [apdu=" + Util.bytesToString(this.mApdu) + ", mask=" + Util.bytesToString(this.mMask) + "]";
    }

    public ApduFilter(byte[] bArr) {
        if (bArr.length == 8) {
            this.mApdu = Util.getMid(bArr, 0, 4);
            this.mMask = Util.getMid(bArr, 4, 4);
            return;
        }
        throw new IllegalArgumentException("filter length must be 8 bytes");
    }
}
