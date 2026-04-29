package com.baidu.p088b.p089a;

import java.util.Arrays;

/* renamed from: com.baidu.b.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4049c {
    /* renamed from: a */
    public static void m9093a(byte[] bArr, byte[] bArr2, int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("start should be more than zero!");
        }
        if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("dst array should not be null or empty");
        }
        if (bArr2 == null || bArr2.length == 0) {
            throw new IllegalArgumentException("src array should not be null or empty");
        }
        if (bArr.length < bArr2.length) {
            throw new IllegalArgumentException("dst array length should be longer than:" + bArr2.length);
        }
        if (bArr.length >= bArr2.length + i9) {
            System.arraycopy(bArr2, 0, bArr, i9, bArr2.length);
            return;
        }
        throw new IllegalArgumentException("start should be less than:" + (bArr.length - bArr2.length));
    }

    /* renamed from: a */
    public static byte[] m9094a(byte[] bArr, int i9) {
        if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("original array should not be null or empty");
        }
        if (i9 >= 0) {
            return Arrays.copyOf(bArr, i9);
        }
        throw new IllegalArgumentException("length should be more than zero!");
    }
}
