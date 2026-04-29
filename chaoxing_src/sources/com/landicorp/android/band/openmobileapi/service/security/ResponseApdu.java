package com.landicorp.android.band.openmobileapi.service.security;

import java.security.AccessControlException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ResponseApdu {
    protected byte[] mData;
    protected int mSw1;
    protected int mSw2;

    public void checkLengthAndStatus(int i11, int i12, String str) throws AccessControlException {
        if (getSW1SW2() == i12 && this.mData.length == i11) {
            return;
        }
        throw new AccessControlException("ResponseApdu is wrong at " + str);
    }

    public void checkStatus(int[] iArr, String str) throws AccessControlException {
        for (int i11 : iArr) {
            if (getSW1SW2() == i11) {
                return;
            }
        }
        throw new AccessControlException("ResponseApdu is wrong at " + str);
    }

    public byte[] getData() {
        return this.mData;
    }

    public int getSW1() {
        return this.mSw1;
    }

    public int getSW1SW2() {
        return (this.mSw1 << 8) | this.mSw2;
    }

    public int getSW2() {
        return this.mSw2;
    }

    public ResponseApdu(byte[] bArr) {
        this.mSw1 = 0;
        this.mSw2 = 0;
        this.mData = new byte[0];
        if (bArr.length < 2) {
            return;
        }
        if (bArr.length > 2) {
            byte[] bArr2 = new byte[bArr.length - 2];
            this.mData = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length - 2);
        }
        this.mSw1 = bArr[bArr.length - 2] & 255;
        this.mSw2 = bArr[bArr.length - 1] & 255;
    }

    public void checkLengthAndStatus(int i11, int[] iArr, String str) throws AccessControlException {
        if (this.mData.length == i11) {
            for (int i12 : iArr) {
                if (getSW1SW2() == i12) {
                    return;
                }
            }
            throw new AccessControlException("ResponseApdu is wrong at " + str);
        }
        throw new AccessControlException("ResponseApdu is wrong at " + str);
    }

    public boolean isStatus(int i11) {
        if (getSW1SW2() == i11) {
            return true;
        }
        return false;
    }

    public void checkStatus(int i11, String str) throws AccessControlException {
        if (getSW1SW2() == i11) {
            return;
        }
        throw new AccessControlException("ResponseApdu is wrong at " + str);
    }
}
