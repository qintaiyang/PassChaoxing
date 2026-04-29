package com.landicorp.android.band.openmobileapi.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ResponseApdu {
    private byte[] mData;
    private byte[] mSw;

    public byte[] getData() {
        return this.mData;
    }

    public byte[] getSw() {
        return this.mSw;
    }

    public int getSw1Value() {
        return this.mSw[0] & 255;
    }

    public int getSw2Value() {
        return this.mSw[1] & 255;
    }

    public int getSwValue() {
        byte[] bArr = this.mSw;
        return ((bArr[0] & 255) << 8) + (bArr[1] & 255);
    }

    public boolean isWarning() {
        byte b11 = this.mSw[0];
        return b11 == 98 || b11 == 99;
    }

    public ResponseApdu(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length >= 2 && bArr.length <= 65538) {
                if (bArr.length > 2) {
                    byte[] bArr2 = new byte[bArr.length - 2];
                    this.mData = bArr2;
                    System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
                }
                byte[] bArr3 = new byte[2];
                this.mSw = bArr3;
                System.arraycopy(bArr, bArr.length - 2, bArr3, 0, 2);
                return;
            }
            throw new IllegalArgumentException("Invalid response length (" + bArr.length + ").");
        }
        throw new IllegalArgumentException("Response must not be null.");
    }

    public boolean isSuccess() {
        if (getSwValue() == 36864) {
            return true;
        }
        return false;
    }
}
