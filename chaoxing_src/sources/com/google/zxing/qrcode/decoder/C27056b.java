package com.google.zxing.qrcode.decoder;

import com.google.zxing.qrcode.decoder.C27061g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.decoder.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27056b {

    /* renamed from: a */
    public final int f101875a;

    /* renamed from: b */
    public final byte[] f101876b;

    /* renamed from: b */
    public static C27056b[] m108867b(byte[] bArr, C27061g c27061g, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length != c27061g.m108899h()) {
            throw new IllegalArgumentException();
        }
        C27061g.b bVarM108898f = c27061g.m108898f(errorCorrectionLevel);
        C27061g.a[] aVarArrM108903a = bVarM108898f.m108903a();
        int iM108901a = 0;
        for (C27061g.a aVar : aVarArrM108903a) {
            iM108901a += aVar.m108901a();
        }
        C27056b[] c27056bArr = new C27056b[iM108901a];
        int i11 = 0;
        for (C27061g.a aVar2 : aVarArrM108903a) {
            int i12 = 0;
            while (i12 < aVar2.m108901a()) {
                int iM108902b = aVar2.m108902b();
                c27056bArr[i11] = new C27056b(iM108902b, new byte[bVarM108898f.m108904b() + iM108902b]);
                i12++;
                i11++;
            }
        }
        int length = c27056bArr[0].f101876b.length;
        int i13 = iM108901a - 1;
        while (i13 >= 0 && c27056bArr[i13].f101876b.length != length) {
            i13--;
        }
        int i14 = i13 + 1;
        int iM108904b = length - bVarM108898f.m108904b();
        int i15 = 0;
        for (int i16 = 0; i16 < iM108904b; i16++) {
            int i17 = 0;
            while (i17 < i11) {
                c27056bArr[i17].f101876b[i16] = bArr[i15];
                i17++;
                i15++;
            }
        }
        int i18 = i14;
        while (i18 < i11) {
            c27056bArr[i18].f101876b[iM108904b] = bArr[i15];
            i18++;
            i15++;
        }
        int length2 = c27056bArr[0].f101876b.length;
        while (iM108904b < length2) {
            int i19 = 0;
            while (i19 < i11) {
                c27056bArr[i19].f101876b[i19 < i14 ? iM108904b : iM108904b + 1] = bArr[i15];
                i19++;
                i15++;
            }
            iM108904b++;
        }
        return c27056bArr;
    }

    /* renamed from: a */
    public byte[] m108868a() {
        return this.f101876b;
    }

    /* renamed from: c */
    public int m108869c() {
        return this.f101875a;
    }

    public C27056b(int i11, byte[] bArr) {
        this.f101875a = i11;
        this.f101876b = bArr;
    }
}
