package com.google.zxing.datamatrix.decoder;

import com.google.zxing.datamatrix.decoder.C26960d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.decoder.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26958b {

    /* renamed from: a */
    public final int f101523a;

    /* renamed from: b */
    public final byte[] f101524b;

    /* renamed from: a */
    public byte[] m108441a() {
        return this.f101524b;
    }

    /* renamed from: c */
    public int m108442c() {
        return this.f101523a;
    }

    public C26958b(int i11, byte[] bArr) {
        this.f101523a = i11;
        this.f101524b = bArr;
    }

    /* renamed from: b */
    public static C26958b[] m108440b(byte[] bArr, C26960d c26960d) {
        boolean z11;
        int i11;
        int i12;
        C26960d.c cVarM108450d = c26960d.m108450d();
        C26960d.b[] bVarArrM108457a = cVarM108450d.m108457a();
        int iM108455a = 0;
        for (C26960d.b bVar : bVarArrM108457a) {
            iM108455a += bVar.m108455a();
        }
        C26958b[] c26958bArr = new C26958b[iM108455a];
        int i13 = 0;
        for (C26960d.b bVar2 : bVarArrM108457a) {
            int i14 = 0;
            while (i14 < bVar2.m108455a()) {
                int iM108456b = bVar2.m108456b();
                c26958bArr[i13] = new C26958b(iM108456b, new byte[cVarM108450d.m108458b() + iM108456b]);
                i14++;
                i13++;
            }
        }
        int length = c26958bArr[0].f101524b.length - cVarM108450d.m108458b();
        int i15 = length - 1;
        int i16 = 0;
        for (int i17 = 0; i17 < i15; i17++) {
            int i18 = 0;
            while (i18 < i13) {
                c26958bArr[i18].f101524b[i17] = bArr[i16];
                i18++;
                i16++;
            }
        }
        if (c26960d.m108454i() == 24) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            i11 = 8;
        } else {
            i11 = i13;
        }
        int i19 = 0;
        while (i19 < i11) {
            c26958bArr[i19].f101524b[i15] = bArr[i16];
            i19++;
            i16++;
        }
        int length2 = c26958bArr[0].f101524b.length;
        while (length < length2) {
            int i21 = 0;
            while (i21 < i13) {
                if (z11) {
                    i12 = (i21 + 8) % i13;
                } else {
                    i12 = i21;
                }
                c26958bArr[i12].f101524b[(z11 && i12 > 7) ? length - 1 : length] = bArr[i16];
                i21++;
                i16++;
            }
            length++;
        }
        if (i16 == bArr.length) {
            return c26958bArr;
        }
        throw new IllegalArgumentException();
    }
}
