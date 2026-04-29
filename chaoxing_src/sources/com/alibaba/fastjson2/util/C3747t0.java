package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3747t0 {

    /* renamed from: a */
    public static final byte[] f7220a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, JSONReader.f5906I, JSONReader.f5907J, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, JSONReader.f5906I, JSONReader.f5907J, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    /* renamed from: b */
    public static long m7956b(byte[] bArr, int i9) {
        byte b2 = bArr[i9];
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        if ((b2 | b10 | b11 | bArr[i9 + 3]) > 255) {
            return -1L;
        }
        byte[] bArr2 = f7220a;
        return bArr2[r4] | (bArr2[b2] << JSONReader.f5907J) | (bArr2[b10] << 8) | (bArr2[b11] << 4);
    }

    /* renamed from: c */
    public static long m7957c(char[] cArr, int i9) {
        char c10 = cArr[i9];
        char c11 = cArr[i9 + 1];
        char c12 = cArr[i9 + 2];
        if ((c10 | c11 | c12 | cArr[i9 + 3]) > 255) {
            return -1L;
        }
        byte[] bArr = f7220a;
        return bArr[r4] | (bArr[c10] << JSONReader.f5907J) | (bArr[c11] << 8) | (bArr[c12] << 4);
    }

    /* renamed from: a */
    public static long m7955a(String str, int i9) {
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str.charAt(i9 + 1);
        char cCharAt3 = str.charAt(i9 + 2);
        if ((cCharAt | cCharAt2 | cCharAt3 | str.charAt(i9 + 3)) > 255) {
            return -1L;
        }
        byte[] bArr = f7220a;
        return bArr[r4] | (bArr[cCharAt] << JSONReader.f5907J) | (bArr[cCharAt2] << 8) | (bArr[cCharAt3] << 4);
    }
}
