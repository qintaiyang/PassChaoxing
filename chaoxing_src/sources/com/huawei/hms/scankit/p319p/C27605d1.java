package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.p319p.C27592b8;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27605d1 {

    /* renamed from: a */
    private final int f104009a;

    /* renamed from: b */
    private final byte[] f104010b;

    /* renamed from: a */
    public static C27605d1[] m111201a(byte[] bArr, C27592b8 c27592b8, EnumC27587b3 enumC27587b3) {
        if (bArr.length != c27592b8.m111125e()) {
            throw new IllegalArgumentException();
        }
        C27592b8.b bVarM111121a = c27592b8.m111121a(enumC27587b3);
        C27592b8.a[] aVarArrM111129a = bVarM111121a.m111129a();
        int iM111127a = 0;
        for (C27592b8.a aVar : aVarArrM111129a) {
            iM111127a += aVar.m111127a();
        }
        C27605d1[] c27605d1Arr = new C27605d1[iM111127a];
        int i11 = 0;
        for (C27592b8.a aVar2 : aVarArrM111129a) {
            int i12 = 0;
            while (i12 < aVar2.m111127a()) {
                int iM111128b = aVar2.m111128b();
                c27605d1Arr[i11] = new C27605d1(iM111128b, new byte[bVarM111121a.m111130b() + iM111128b]);
                i12++;
                i11++;
            }
        }
        int length = c27605d1Arr[0].f104010b.length;
        int i13 = iM111127a - 1;
        while (i13 >= 0 && c27605d1Arr[i13].f104010b.length != length) {
            i13--;
        }
        return m111202a(c27605d1Arr, bArr, length, bVarM111121a, i11, i13 + 1);
    }

    /* renamed from: b */
    public int m111204b() {
        return this.f104009a;
    }

    private C27605d1(int i11, byte[] bArr) {
        this.f104009a = i11;
        this.f104010b = bArr;
    }

    /* renamed from: a */
    private static C27605d1[] m111202a(C27605d1[] c27605d1Arr, byte[] bArr, int i11, C27592b8.b bVar, int i12, int i13) {
        int iM111130b = i11 - bVar.m111130b();
        int i14 = 0;
        for (int i15 = 0; i15 < iM111130b; i15++) {
            int i16 = 0;
            while (i16 < i12) {
                c27605d1Arr[i16].f104010b[i15] = bArr[i14];
                i16++;
                i14++;
            }
        }
        int i17 = i13;
        while (i17 < i12) {
            c27605d1Arr[i17].f104010b[iM111130b] = bArr[i14];
            i17++;
            i14++;
        }
        int length = c27605d1Arr[0].f104010b.length;
        while (iM111130b < length) {
            int i18 = 0;
            while (i18 < i12) {
                int i19 = i18 < i13 ? iM111130b : iM111130b + 1;
                if (i18 >= 0 && i18 < c27605d1Arr.length && C27795w7.m112303a(c27605d1Arr[i18].f104010b, i19) && C27795w7.m112303a(bArr, i14)) {
                    c27605d1Arr[i18].f104010b[i19] = bArr[i14];
                    i18++;
                    i14++;
                } else {
                    throw new ArrayIndexOutOfBoundsException();
                }
            }
            iM111130b++;
        }
        return c27605d1Arr;
    }

    /* renamed from: a */
    public byte[] m111203a() {
        return this.f104010b;
    }
}
