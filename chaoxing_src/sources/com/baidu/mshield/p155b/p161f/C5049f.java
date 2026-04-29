package com.baidu.mshield.p155b.p161f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.f.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5049f {
    /* renamed from: a */
    public static byte[] m15345a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m15347c(bArr, bArr2);
    }

    /* renamed from: a */
    public static byte[] m15344a(byte[] bArr) {
        byte[] bArr2 = new byte[256];
        for (int i11 = 0; i11 < 256; i11++) {
            bArr2[i11] = (byte) i11;
        }
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int length = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            int i14 = bArr[length] & 255;
            byte b11 = bArr2[i13];
            i12 = (i14 + (b11 & 255) + i12) & 255;
            bArr2[i13] = bArr2[i12];
            bArr2[i12] = b11;
            length = (length + 1) % bArr.length;
        }
        return bArr2;
    }

    /* renamed from: b */
    public static byte[] m15346b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m15347c(bArr, bArr2);
    }

    /* renamed from: c */
    public static byte[] m15347c(byte[] bArr, byte[] bArr2) {
        byte[] bArrM15344a = m15344a(bArr2);
        byte[] bArr3 = new byte[bArr.length];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < bArr.length; i13++) {
            i11 = (i11 + 1) & 255;
            byte b11 = bArrM15344a[i11];
            i12 = ((b11 & 255) + i12) & 255;
            bArrM15344a[i11] = bArrM15344a[i12];
            bArrM15344a[i12] = b11;
            int i14 = ((bArrM15344a[i11] & 255) + (b11 & 255)) & 255;
            byte b12 = (byte) (bArrM15344a[i14] ^ bArr[i13]);
            bArr3[i13] = b12;
            bArr3[i13] = (byte) (b12 ^ 42);
        }
        return bArr3;
    }
}
