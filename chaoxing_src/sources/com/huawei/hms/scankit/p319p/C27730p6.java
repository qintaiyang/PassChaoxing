package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.p6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27730p6 {

    /* renamed from: a */
    private final C27717o3 f104583a;

    /* renamed from: a */
    public void m111856a(int[] iArr, int i11) throws C27573a {
        C27727p3 c27727p3 = new C27727p3(this.f104583a, iArr);
        int[] iArr2 = new int[i11];
        boolean z11 = true;
        for (int i12 = 0; i12 < i11; i12++) {
            C27717o3 c27717o3 = this.f104583a;
            int iM111839a = c27727p3.m111839a(c27717o3.m111778a(c27717o3.m111777a() + i12));
            iArr2[(i11 - 1) - i12] = iM111839a;
            if (iM111839a != 0) {
                z11 = false;
            }
        }
        if (z11) {
            return;
        }
        C27727p3[] c27727p3ArrM111855a = m111855a(this.f104583a.m111781b(i11, 1), new C27727p3(this.f104583a, iArr2), i11);
        C27727p3 c27727p32 = c27727p3ArrM111855a[0];
        C27727p3 c27727p33 = c27727p3ArrM111855a[1];
        int[] iArrM111853a = m111853a(c27727p32);
        int[] iArrM111854a = m111854a(c27727p33, iArrM111853a);
        for (int i13 = 0; i13 < iArrM111853a.length; i13++) {
            int length = (iArr.length - 1) - this.f104583a.m111783c(iArrM111853a[i13]);
            if (length < 0) {
                throw C27573a.m110994a("Bad error location");
            }
            iArr[length] = C27717o3.m111776a(iArr[length], iArrM111854a[i13]);
        }
    }

    public C27730p6(C27717o3 c27717o3) {
        this.f104583a = c27717o3;
    }

    /* renamed from: a */
    private C27727p3[] m111855a(C27727p3 c27727p3, C27727p3 c27727p32, int i11) throws C27573a {
        if (c27727p3.m111843b() >= c27727p32.m111843b()) {
            c27727p32 = c27727p3;
            c27727p3 = c27727p32;
        }
        C27727p3 c27727p3M111785d = this.f104583a.m111785d();
        C27727p3 c27727p3M111780b = this.f104583a.m111780b();
        while (true) {
            C27727p3 c27727p33 = c27727p3M111780b;
            C27727p3 c27727p34 = c27727p3M111785d;
            c27727p3M111785d = c27727p33;
            if (c27727p3.m111843b() >= i11 / 2) {
                if (!c27727p3.m111848c()) {
                    C27727p3 c27727p3M111785d2 = this.f104583a.m111785d();
                    int iM111779b = this.f104583a.m111779b(c27727p3.m111844b(c27727p3.m111843b()));
                    while (c27727p32.m111843b() >= c27727p3.m111843b() && !c27727p32.m111848c()) {
                        int iM111843b = c27727p32.m111843b() - c27727p3.m111843b();
                        int iM111784c = this.f104583a.m111784c(c27727p32.m111844b(c27727p32.m111843b()), iM111779b);
                        c27727p3M111785d2 = c27727p3M111785d2.m111841a(this.f104583a.m111781b(iM111843b, iM111784c));
                        c27727p32 = c27727p32.m111841a(c27727p3.m111840a(iM111843b, iM111784c));
                    }
                    c27727p3M111780b = c27727p3M111785d2.m111847c(c27727p3M111785d).m111841a(c27727p34);
                    if (c27727p32.m111843b() >= c27727p3.m111843b()) {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
                    }
                    C27727p3 c27727p35 = c27727p32;
                    c27727p32 = c27727p3;
                    c27727p3 = c27727p35;
                } else {
                    throw C27573a.m110994a("r_{i-1} was zero");
                }
            } else {
                int iM111844b = c27727p3M111785d.m111844b(0);
                if (iM111844b != 0) {
                    int iM111779b2 = this.f104583a.m111779b(iM111844b);
                    return new C27727p3[]{c27727p3M111785d.m111846c(iM111779b2), c27727p3.m111846c(iM111779b2)};
                }
                throw C27573a.m110994a("sigmaTilde(0) was zero");
            }
        }
    }

    /* renamed from: a */
    private int[] m111853a(C27727p3 c27727p3) throws C27573a {
        int iM111843b = c27727p3.m111843b();
        if (iM111843b == 1) {
            return new int[]{c27727p3.m111844b(1)};
        }
        int[] iArr = new int[iM111843b];
        int i11 = 0;
        for (int i12 = 1; i12 < this.f104583a.m111782c() && i11 < iM111843b; i12++) {
            if (c27727p3.m111839a(i12) == 0) {
                iArr[i11] = this.f104583a.m111779b(i12);
                i11++;
            }
        }
        if (i11 == iM111843b) {
            return iArr;
        }
        throw C27573a.m110994a("Error locator degree does not match number of roots");
    }

    /* renamed from: a */
    private int[] m111854a(C27727p3 c27727p3, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            int iM111779b = this.f104583a.m111779b(iArr[i11]);
            int iM111784c = 1;
            for (int i12 = 0; i12 < length; i12++) {
                if (i11 != i12) {
                    int iM111784c2 = this.f104583a.m111784c(iArr[i12], iM111779b);
                    iM111784c = this.f104583a.m111784c(iM111784c, (iM111784c2 & 1) == 0 ? iM111784c2 | 1 : iM111784c2 & (-2));
                }
            }
            iArr2[i11] = this.f104583a.m111784c(c27727p3.m111839a(iM111779b), this.f104583a.m111779b(iM111784c));
            if (this.f104583a.m111777a() != 0) {
                iArr2[i11] = this.f104583a.m111784c(iArr2[i11], iM111779b);
            }
        }
        return iArr2;
    }
}
