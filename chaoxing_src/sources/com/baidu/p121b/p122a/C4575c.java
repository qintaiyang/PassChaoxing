package com.baidu.p121b.p122a;

import java.util.Arrays;

/* renamed from: com.baidu.b.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4575c {
    /* renamed from: a */
    public static void m12374a(byte[] bArr, byte[] bArr2, int i11) {
        if (i11 < 0) {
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
        if (bArr.length >= bArr2.length + i11) {
            System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
            return;
        }
        throw new IllegalArgumentException("start should be less than:" + (bArr.length - bArr2.length));
    }

    /* renamed from: a */
    public static byte[] m12375a(byte[] bArr, int i11) {
        if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("original array should not be null or empty");
        }
        if (i11 >= 0) {
            return Arrays.copyOf(bArr, i11);
        }
        throw new IllegalArgumentException("length should be more than zero!");
    }
}
