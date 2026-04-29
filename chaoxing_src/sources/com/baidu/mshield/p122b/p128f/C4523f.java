package com.baidu.mshield.p122b.p128f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.f.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4523f {
    /* renamed from: a */
    public static byte[] m12064a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m12066c(bArr, bArr2);
    }

    /* renamed from: a */
    public static byte[] m12063a(byte[] bArr) {
        byte[] bArr2 = new byte[256];
        for (int i9 = 0; i9 < 256; i9++) {
            bArr2[i9] = (byte) i9;
        }
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int length = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            int i12 = bArr[length] & 255;
            byte b2 = bArr2[i11];
            i10 = (i12 + (b2 & 255) + i10) & 255;
            bArr2[i11] = bArr2[i10];
            bArr2[i10] = b2;
            length = (length + 1) % bArr.length;
        }
        return bArr2;
    }

    /* renamed from: b */
    public static byte[] m12065b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m12066c(bArr, bArr2);
    }

    /* renamed from: c */
    public static byte[] m12066c(byte[] bArr, byte[] bArr2) {
        byte[] bArrM12063a = m12063a(bArr2);
        byte[] bArr3 = new byte[bArr.length];
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            i9 = (i9 + 1) & 255;
            byte b2 = bArrM12063a[i9];
            i10 = ((b2 & 255) + i10) & 255;
            bArrM12063a[i9] = bArrM12063a[i10];
            bArrM12063a[i10] = b2;
            int i12 = ((bArrM12063a[i9] & 255) + (b2 & 255)) & 255;
            byte b10 = (byte) (bArrM12063a[i12] ^ bArr[i11]);
            bArr3[i11] = b10;
            bArr3[i11] = (byte) (b10 ^ 42);
        }
        return bArr3;
    }
}
