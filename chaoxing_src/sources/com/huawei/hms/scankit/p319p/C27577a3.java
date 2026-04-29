package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.a3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27577a3 {

    /* renamed from: a */
    private final C27792w4 f103868a = C27792w4.f104868f;

    /* renamed from: a */
    public int m111017a(int[] iArr, int i11, int[] iArr2) throws C27573a {
        C27801x4 c27801x4 = new C27801x4(this.f103868a, iArr);
        int[] iArr3 = new int[i11];
        boolean z11 = false;
        for (int i12 = i11; i12 > 0; i12--) {
            int iM112358a = c27801x4.m112358a(this.f103868a.m112265a(i12));
            iArr3[i11 - i12] = iM112358a;
            if (iM112358a != 0) {
                z11 = true;
            }
        }
        if (!z11) {
            return 0;
        }
        C27801x4 c27801x4M112267a = this.f103868a.m112267a();
        if (iArr2 != null) {
            for (int i13 : iArr2) {
                int iM112265a = this.f103868a.m112265a((iArr.length - 1) - i13);
                C27792w4 c27792w4 = this.f103868a;
                c27801x4M112267a = c27801x4M112267a.m112362b(new C27801x4(c27792w4, new int[]{c27792w4.m112274d(0, iM112265a), 1}));
            }
        }
        C27801x4[] c27801x4ArrM111016a = m111016a(this.f103868a.m112270b(i11, 1), new C27801x4(this.f103868a, iArr3), i11);
        C27801x4 c27801x42 = c27801x4ArrM111016a[0];
        C27801x4 c27801x43 = c27801x4ArrM111016a[1];
        int[] iArrM111014a = m111014a(c27801x42);
        int[] iArrM111015a = m111015a(c27801x43, c27801x42, iArrM111014a);
        for (int i14 = 0; i14 < iArrM111014a.length; i14++) {
            int length = (iArr.length - 1) - this.f103868a.m112271c(iArrM111014a[i14]);
            if (length < 0) {
                throw C27573a.m110993a();
            }
            iArr[length] = this.f103868a.m112274d(iArr[length], iArrM111015a[i14]);
        }
        return iArrM111014a.length;
    }

    /* renamed from: a */
    private C27801x4[] m111016a(C27801x4 c27801x4, C27801x4 c27801x42, int i11) throws C27573a {
        if (c27801x4.m112357a() >= c27801x42.m112357a()) {
            c27801x42 = c27801x4;
            c27801x4 = c27801x42;
        }
        C27801x4 c27801x4M112273c = this.f103868a.m112273c();
        C27801x4 c27801x4M112267a = this.f103868a.m112267a();
        while (true) {
            C27801x4 c27801x43 = c27801x4M112267a;
            C27801x4 c27801x44 = c27801x4M112273c;
            c27801x4M112273c = c27801x43;
            if (c27801x4.m112357a() >= i11 / 2) {
                if (!c27801x4.m112363b()) {
                    C27801x4 c27801x4M112273c2 = this.f103868a.m112273c();
                    int iM112269b = this.f103868a.m112269b(c27801x4.m112361b(c27801x4.m112357a()));
                    while (c27801x42.m112357a() >= c27801x4.m112357a() && !c27801x42.m112363b()) {
                        int iM112357a = c27801x42.m112357a() - c27801x4.m112357a();
                        int iM112272c = this.f103868a.m112272c(c27801x42.m112361b(c27801x42.m112357a()), iM112269b);
                        c27801x4M112273c2 = c27801x4M112273c2.m112360a(this.f103868a.m112270b(iM112357a, iM112272c));
                        c27801x42 = c27801x42.m112366c(c27801x4.m112359a(iM112357a, iM112272c));
                    }
                    c27801x4M112267a = c27801x4M112273c2.m112362b(c27801x4M112273c).m112366c(c27801x44).m112364c();
                    C27801x4 c27801x45 = c27801x42;
                    c27801x42 = c27801x4;
                    c27801x4 = c27801x45;
                } else {
                    throw C27573a.m110993a();
                }
            } else {
                int iM112361b = c27801x4M112273c.m112361b(0);
                if (iM112361b != 0) {
                    int iM112269b2 = this.f103868a.m112269b(iM112361b);
                    return new C27801x4[]{c27801x4M112273c.m112365c(iM112269b2), c27801x4.m112365c(iM112269b2)};
                }
                throw C27573a.m110993a();
            }
        }
    }

    /* renamed from: a */
    private int[] m111014a(C27801x4 c27801x4) throws C27573a {
        int iM112357a = c27801x4.m112357a();
        int[] iArr = new int[iM112357a];
        int i11 = 0;
        for (int i12 = 1; i12 < this.f103868a.m112268b() && i11 < iM112357a; i12++) {
            if (c27801x4.m112358a(i12) == 0) {
                iArr[i11] = this.f103868a.m112269b(i12);
                i11++;
            }
        }
        if (i11 == iM112357a) {
            return iArr;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private int[] m111015a(C27801x4 c27801x4, C27801x4 c27801x42, int[] iArr) {
        int iM112357a = c27801x42.m112357a();
        int[] iArr2 = new int[iM112357a];
        for (int i11 = 1; i11 <= iM112357a; i11++) {
            iArr2[iM112357a - i11] = this.f103868a.m112272c(i11, c27801x42.m112361b(i11));
        }
        C27801x4 c27801x43 = new C27801x4(this.f103868a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            int iM112269b = this.f103868a.m112269b(iArr[i12]);
            iArr3[i12] = this.f103868a.m112272c(this.f103868a.m112274d(0, c27801x4.m112358a(iM112269b)), this.f103868a.m112269b(c27801x43.m112358a(iM112269b)));
        }
        return iArr3;
    }
}
