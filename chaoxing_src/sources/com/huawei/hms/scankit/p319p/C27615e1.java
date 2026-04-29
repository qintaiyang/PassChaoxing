package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.p319p.C27822z7;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27615e1 {

    /* renamed from: a */
    private final int f104096a;

    /* renamed from: b */
    private final byte[] f104097b;

    /* renamed from: a */
    public static C27615e1[] m111278a(byte[] bArr, C27822z7 c27822z7) {
        C27822z7.c cVarM112465d = c27822z7.m112465d();
        C27822z7.b[] bVarArrM112472a = cVarM112465d.m112472a();
        int iM112470a = 0;
        for (C27822z7.b bVar : bVarArrM112472a) {
            iM112470a += bVar.m112470a();
        }
        C27615e1[] c27615e1Arr = new C27615e1[iM112470a];
        int i11 = 0;
        for (C27822z7.b bVar2 : bVarArrM112472a) {
            int i12 = 0;
            while (i12 < bVar2.m112470a()) {
                int iM112471b = bVar2.m112471b();
                c27615e1Arr[i11] = new C27615e1(iM112471b, new byte[cVarM112465d.m112473b() + iM112471b]);
                i12++;
                i11++;
            }
        }
        int length = c27615e1Arr[0].f104097b.length - cVarM112465d.m112473b();
        int i13 = length - 1;
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            int i16 = 0;
            while (i16 < i11) {
                c27615e1Arr[i16].f104097b[i15] = bArr[i14];
                i16++;
                i14++;
            }
        }
        boolean z11 = c27822z7.m112469h() == 24;
        int i17 = z11 ? 8 : i11;
        int i18 = 0;
        while (i18 < i17) {
            c27615e1Arr[i18].f104097b[i13] = bArr[i14];
            i18++;
            i14++;
        }
        int length2 = c27615e1Arr[0].f104097b.length;
        while (length < length2) {
            int i19 = 0;
            while (i19 < i11) {
                int i21 = z11 ? (i19 + 8) % i11 : i19;
                c27615e1Arr[i21].f104097b[(!z11 || i21 <= 7) ? length : length - 1] = bArr[i14];
                i19++;
                i14++;
            }
            length++;
        }
        if (i14 == bArr.length) {
            return c27615e1Arr;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    public int m111280b() {
        return this.f104096a;
    }

    private C27615e1(int i11, byte[] bArr) {
        this.f104096a = i11;
        this.f104097b = bArr;
    }

    /* renamed from: a */
    public byte[] m111279a() {
        return this.f104097b;
    }
}
