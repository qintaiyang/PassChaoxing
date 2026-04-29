package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.p319p.C27582a8;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27595c1 {

    /* renamed from: a */
    private final int f103957a;

    /* renamed from: b */
    private final byte[] f103958b;

    /* renamed from: a */
    public static C27595c1[] m111147a(byte[] bArr, C27582a8 c27582a8, EnumC27597c3 enumC27597c3) {
        if (bArr.length != c27582a8.m111062l()) {
            throw new IllegalArgumentException();
        }
        C27582a8.b bVarM111059a = c27582a8.m111059a(enumC27597c3);
        C27582a8.a[] aVarArrM111066a = bVarM111059a.m111066a();
        int iM111064a = 0;
        for (C27582a8.a aVar : aVarArrM111066a) {
            iM111064a += aVar.m111064a();
        }
        C27595c1[] c27595c1Arr = new C27595c1[iM111064a];
        int i11 = 0;
        for (C27582a8.a aVar2 : aVarArrM111066a) {
            int i12 = 0;
            while (i12 < aVar2.m111064a()) {
                int iM111065b = aVar2.m111065b();
                c27595c1Arr[i11] = new C27595c1(iM111065b, new byte[bVarM111059a.m111067b() + iM111065b]);
                i12++;
                i11++;
            }
        }
        int length = c27595c1Arr[0].f103958b.length;
        int i13 = iM111064a - 1;
        while (i13 >= 0 && c27595c1Arr[i13].f103958b.length != length) {
            i13--;
        }
        int i14 = i13 + 1;
        int iM111067b = length - bVarM111059a.m111067b();
        int i15 = 0;
        for (int i16 = 0; i16 < iM111067b; i16++) {
            int i17 = 0;
            while (i17 < i11) {
                c27595c1Arr[i17].f103958b[i16] = bArr[i15];
                i17++;
                i15++;
            }
        }
        int i18 = i14;
        while (i18 < i11) {
            c27595c1Arr[i18].f103958b[iM111067b] = bArr[i15];
            i18++;
            i15++;
        }
        int length2 = c27595c1Arr[0].f103958b.length;
        while (iM111067b < length2) {
            int i19 = 0;
            while (i19 < i11) {
                c27595c1Arr[i19].f103958b[i19 < i14 ? iM111067b : iM111067b + 1] = bArr[i15];
                i19++;
                i15++;
            }
            iM111067b++;
        }
        return c27595c1Arr;
    }

    /* renamed from: b */
    public int m111149b() {
        return this.f103957a;
    }

    private C27595c1(int i11, byte[] bArr) {
        this.f103957a = i11;
        this.f103958b = bArr;
    }

    /* renamed from: a */
    public byte[] m111148a() {
        return this.f103958b;
    }
}
