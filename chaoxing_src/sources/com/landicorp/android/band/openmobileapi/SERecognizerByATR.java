package com.landicorp.android.band.openmobileapi;

import com.landicorp.android.band.openmobileapi.internal.ErrorStrings;
import com.umeng.analytics.pro.C30836f;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SERecognizerByATR extends SERecognizer {
    public static final int ATR_MAX_LENGTH = 32;
    public static final int ATR_MIN_LENGTH = 2;
    private byte[] mAtr;
    private byte[] mMask;

    private byte[] maskAtr(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArr3[i11] = (byte) (bArr[i11] & bArr2[i11]);
        }
        return bArr3;
    }

    @Override // com.landicorp.android.band.openmobileapi.SERecognizer
    public boolean isMatching(Session session) throws IllegalArgumentException {
        if (session == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull(C30836f.f118337aC));
        }
        byte[] atr = session.getATR();
        int length = atr.length;
        byte[] bArr = this.mAtr;
        if (length != bArr.length) {
            return false;
        }
        return Arrays.equals(maskAtr(bArr, this.mMask), maskAtr(atr, this.mMask));
    }

    public SERecognizerByATR(byte[] bArr, byte[] bArr2) throws IllegalArgumentException {
        if (bArr != null) {
            if (bArr2 != null) {
                if (bArr.length >= 2 && bArr.length <= 32) {
                    if (bArr.length == bArr2.length) {
                        byte[] bArr3 = new byte[bArr.length];
                        this.mAtr = bArr3;
                        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
                        byte[] bArr4 = new byte[bArr2.length];
                        this.mMask = bArr4;
                        System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
                        return;
                    }
                    throw new IllegalArgumentException("atr length and mask length must be equal.");
                }
                throw new IllegalArgumentException(ErrorStrings.paramInvalidArrayLength("atr"));
            }
            throw new IllegalArgumentException(ErrorStrings.paramNull("mask"));
        }
        throw new IllegalArgumentException(ErrorStrings.paramNull("atr"));
    }
}
