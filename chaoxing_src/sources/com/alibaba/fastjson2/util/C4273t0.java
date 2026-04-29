package com.alibaba.fastjson2.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4273t0 {

    /* renamed from: a */
    public static final byte[] f8947a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    /* renamed from: b */
    public static long m11238b(byte[] bArr, int i11) {
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        if ((b11 | b12 | b13 | bArr[i11 + 3]) > 255) {
            return -1L;
        }
        byte[] bArr2 = f8947a;
        return bArr2[r4] | (bArr2[b11] << 12) | (bArr2[b12] << 8) | (bArr2[b13] << 4);
    }

    /* renamed from: c */
    public static long m11239c(char[] cArr, int i11) {
        char c11 = cArr[i11];
        char c12 = cArr[i11 + 1];
        char c13 = cArr[i11 + 2];
        if ((c11 | c12 | c13 | cArr[i11 + 3]) > 255) {
            return -1L;
        }
        byte[] bArr = f8947a;
        return bArr[r4] | (bArr[c11] << 12) | (bArr[c12] << 8) | (bArr[c13] << 4);
    }

    /* renamed from: a */
    public static long m11237a(String str, int i11) {
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str.charAt(i11 + 1);
        char cCharAt3 = str.charAt(i11 + 2);
        if ((cCharAt | cCharAt2 | cCharAt3 | str.charAt(i11 + 3)) > 255) {
            return -1L;
        }
        byte[] bArr = f8947a;
        return bArr[r4] | (bArr[cCharAt] << 12) | (bArr[cCharAt2] << 8) | (bArr[cCharAt3] << 4);
    }
}
