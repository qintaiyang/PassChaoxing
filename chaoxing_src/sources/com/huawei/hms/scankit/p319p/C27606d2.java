package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.d2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27606d2 {

    /* renamed from: a */
    private final C27751s f104011a;

    /* renamed from: b */
    private final C27672j8 f104012b;

    /* renamed from: b */
    private C27776u6[] m111211b(C27776u6[] c27776u6Arr) {
        C27776u6 c27776u6 = c27776u6Arr[0];
        C27776u6 c27776u62 = c27776u6Arr[1];
        C27776u6 c27776u63 = c27776u6Arr[3];
        C27776u6 c27776u64 = c27776u6Arr[2];
        int iM111205a = m111205a(c27776u6, c27776u62);
        int iM111205a2 = m111205a(c27776u62, c27776u63);
        int iM111205a3 = m111205a(c27776u63, c27776u64);
        int iM111205a4 = m111205a(c27776u64, c27776u6);
        C27776u6[] c27776u6Arr2 = {c27776u64, c27776u6, c27776u62, c27776u63};
        if (iM111205a > iM111205a2) {
            c27776u6Arr2[0] = c27776u6;
            c27776u6Arr2[1] = c27776u62;
            c27776u6Arr2[2] = c27776u63;
            c27776u6Arr2[3] = c27776u64;
            iM111205a = iM111205a2;
        }
        if (iM111205a > iM111205a3) {
            c27776u6Arr2[0] = c27776u62;
            c27776u6Arr2[1] = c27776u63;
            c27776u6Arr2[2] = c27776u64;
            c27776u6Arr2[3] = c27776u6;
        } else {
            iM111205a3 = iM111205a;
        }
        if (iM111205a3 > iM111205a4) {
            c27776u6Arr2[0] = c27776u63;
            c27776u6Arr2[1] = c27776u64;
            c27776u6Arr2[2] = c27776u6;
            c27776u6Arr2[3] = c27776u62;
        }
        return c27776u6Arr2;
    }

    /* renamed from: c */
    private C27776u6[] m111212c(C27776u6[] c27776u6Arr) {
        C27776u6 c27776u6 = c27776u6Arr[0];
        C27776u6 c27776u62 = c27776u6Arr[1];
        C27776u6 c27776u63 = c27776u6Arr[2];
        C27776u6 c27776u64 = c27776u6Arr[3];
        int iM111205a = (m111205a(c27776u6, c27776u64) + 1) * 4;
        if (m111205a(m111208a(c27776u62, c27776u63, iM111205a), c27776u6) < m111205a(m111208a(c27776u63, c27776u62, iM111205a), c27776u64)) {
            c27776u6Arr[0] = c27776u6;
            c27776u6Arr[1] = c27776u62;
            c27776u6Arr[2] = c27776u63;
            c27776u6Arr[3] = c27776u64;
            return c27776u6Arr;
        }
        c27776u6Arr[0] = c27776u62;
        c27776u6Arr[1] = c27776u63;
        c27776u6Arr[2] = c27776u64;
        c27776u6Arr[3] = c27776u6;
        return c27776u6Arr;
    }

    /* renamed from: d */
    private C27776u6[] m111213d(C27776u6[] c27776u6Arr) {
        C27776u6 c27776u6 = c27776u6Arr[0];
        C27776u6 c27776u62 = c27776u6Arr[1];
        C27776u6 c27776u63 = c27776u6Arr[2];
        C27776u6 c27776u64 = c27776u6Arr[3];
        int iM111205a = m111205a(c27776u6, c27776u64) + 1;
        C27776u6 c27776u6M111208a = m111208a(c27776u6, c27776u62, (m111205a(c27776u63, c27776u64) + 1) * 4);
        C27776u6 c27776u6M111208a2 = m111208a(c27776u63, c27776u62, iM111205a * 4);
        int iM111205a2 = m111205a(c27776u6M111208a, c27776u64);
        int i11 = iM111205a2 + 1;
        int iM111205a3 = m111205a(c27776u6M111208a2, c27776u64);
        int i12 = iM111205a3 + 1;
        if ((i11 & 1) == 1) {
            i11 = iM111205a2 + 2;
        }
        if ((i12 & 1) == 1) {
            i12 = iM111205a3 + 2;
        }
        float fM112153b = (((c27776u6.m112153b() + c27776u62.m112153b()) + c27776u63.m112153b()) + c27776u64.m112153b()) / 4.0f;
        float fM112154c = (((c27776u6.m112154c() + c27776u62.m112154c()) + c27776u63.m112154c()) + c27776u64.m112154c()) / 4.0f;
        C27776u6 c27776u6M111207a = m111207a(c27776u6, fM112153b, fM112154c);
        C27776u6 c27776u6M111207a2 = m111207a(c27776u62, fM112153b, fM112154c);
        C27776u6 c27776u6M111207a3 = m111207a(c27776u63, fM112153b, fM112154c);
        C27776u6 c27776u6M111207a4 = m111207a(c27776u64, fM112153b, fM112154c);
        int i13 = i12 * 4;
        int i14 = i11 * 4;
        return new C27776u6[]{m111208a(m111208a(c27776u6M111207a, c27776u6M111207a2, i13), c27776u6M111207a4, i14), m111208a(m111208a(c27776u6M111207a2, c27776u6M111207a, i13), c27776u6M111207a3, i14), m111208a(m111208a(c27776u6M111207a3, c27776u6M111207a4, i13), c27776u6M111207a2, i14), m111208a(m111208a(c27776u6M111207a4, c27776u6M111207a3, i13), c27776u6M111207a, i14)};
    }

    /* renamed from: a */
    public C27666j2 m111214a() throws C27573a {
        int iMax;
        C27776u6[] c27776u6ArrM111212c = m111212c(m111211b(this.f104012b.m111584a()));
        C27776u6 c27776u6M111209a = m111209a(c27776u6ArrM111212c);
        c27776u6ArrM111212c[3] = c27776u6M111209a;
        if (c27776u6M111209a == null) {
            throw C27573a.m110993a();
        }
        C27776u6[] c27776u6ArrM111213d = m111213d(c27776u6ArrM111212c);
        C27776u6 c27776u6 = c27776u6ArrM111213d[0];
        C27776u6 c27776u62 = c27776u6ArrM111213d[1];
        C27776u6 c27776u63 = c27776u6ArrM111213d[2];
        C27776u6 c27776u64 = c27776u6ArrM111213d[3];
        int iM111205a = m111205a(c27776u6, c27776u64);
        int i11 = iM111205a + 1;
        int iM111205a2 = m111205a(c27776u63, c27776u64);
        int i12 = iM111205a2 + 1;
        if ((i11 & 1) == 1) {
            i11 = iM111205a + 2;
        }
        if ((i12 & 1) == 1) {
            i12 = iM111205a2 + 2;
        }
        if (i11 * 4 >= i12 * 7 || i12 * 4 >= i11 * 7) {
            iMax = i11;
        } else {
            iMax = Math.max(i11, i12);
            i12 = iMax;
        }
        return new C27666j2(m111206a(this.f104011a, c27776u6, c27776u62, c27776u63, c27776u64, iMax, i12), new C27776u6[]{c27776u6, c27776u62, c27776u63, c27776u64});
    }

    public C27606d2(C27751s c27751s) throws C27573a {
        this.f104011a = c27751s;
        this.f104012b = new C27672j8(c27751s);
    }

    /* renamed from: a */
    private static C27776u6 m111208a(C27776u6 c27776u6, C27776u6 c27776u62, int i11) {
        float f11 = i11 + 1;
        return new C27776u6(c27776u6.m112153b() + ((c27776u62.m112153b() - c27776u6.m112153b()) / f11), c27776u6.m112154c() + ((c27776u62.m112154c() - c27776u6.m112154c()) / f11));
    }

    /* renamed from: a */
    private static C27776u6 m111207a(C27776u6 c27776u6, float f11, float f12) {
        float fM112153b = c27776u6.m112153b();
        float fM112154c = c27776u6.m112154c();
        return new C27776u6(fM112153b < f11 ? fM112153b - 1.0f : fM112153b + 1.0f, fM112154c < f12 ? fM112154c - 1.0f : fM112154c + 1.0f);
    }

    /* renamed from: a */
    private C27776u6 m111209a(C27776u6[] c27776u6Arr) {
        C27776u6 c27776u6 = c27776u6Arr[0];
        C27776u6 c27776u62 = c27776u6Arr[1];
        C27776u6 c27776u63 = c27776u6Arr[2];
        C27776u6 c27776u64 = c27776u6Arr[3];
        int iM111205a = m111205a(c27776u6, c27776u64);
        C27776u6 c27776u6M111208a = m111208a(c27776u6, c27776u62, (m111205a(c27776u62, c27776u64) + 1) * 4);
        C27776u6 c27776u6M111208a2 = m111208a(c27776u63, c27776u62, (iM111205a + 1) * 4);
        int iM111205a2 = m111205a(c27776u6M111208a, c27776u64);
        int iM111205a3 = m111205a(c27776u6M111208a2, c27776u64);
        float f11 = iM111205a2 + 1;
        C27776u6 c27776u65 = new C27776u6(c27776u64.m112153b() + ((c27776u63.m112153b() - c27776u62.m112153b()) / f11), c27776u64.m112154c() + ((c27776u63.m112154c() - c27776u62.m112154c()) / f11));
        float f12 = iM111205a3 + 1;
        C27776u6 c27776u66 = new C27776u6(c27776u64.m112153b() + ((c27776u6.m112153b() - c27776u62.m112153b()) / f12), c27776u64.m112154c() + ((c27776u6.m112154c() - c27776u62.m112154c()) / f12));
        if (!m111210a(c27776u65)) {
            if (!m111210a(c27776u66)) {
                return null;
            }
        } else if (!m111210a(c27776u66) || m111205a(c27776u6M111208a, c27776u65) + m111205a(c27776u6M111208a2, c27776u65) > m111205a(c27776u6M111208a, c27776u66) + m111205a(c27776u6M111208a2, c27776u66)) {
            return c27776u65;
        }
        return c27776u66;
    }

    /* renamed from: a */
    private boolean m111210a(C27776u6 c27776u6) {
        return c27776u6.m112153b() >= 0.0f && c27776u6.m112153b() < ((float) this.f104011a.m111984e()) && c27776u6.m112154c() > 0.0f && c27776u6.m112154c() < ((float) this.f104011a.m111981c());
    }

    /* renamed from: a */
    private static C27751s m111206a(C27751s c27751s, C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63, C27776u6 c27776u64, int i11, int i12) throws C27573a {
        float f11 = i11 - 0.5f;
        float f12 = i12 - 0.5f;
        return AbstractC27755s3.m112004a().mo112005a(c27751s, i11, i12, 0.5f, 0.5f, f11, 0.5f, f11, f12, 0.5f, f12, c27776u6.m112153b(), c27776u6.m112154c(), c27776u64.m112153b(), c27776u64.m112154c(), c27776u63.m112153b(), c27776u63.m112154c(), c27776u62.m112153b(), c27776u62.m112154c());
    }

    /* renamed from: a */
    private int m111205a(C27776u6 c27776u6, C27776u6 c27776u62) {
        int i11;
        boolean z11;
        C27606d2 c27606d2 = this;
        int iM112153b = (int) c27776u6.m112153b();
        int iM112154c = (int) c27776u6.m112154c();
        int iM112153b2 = (int) c27776u62.m112153b();
        int iM112154c2 = (int) c27776u62.m112154c();
        boolean z12 = Math.abs(iM112154c2 - iM112154c) > Math.abs(iM112153b2 - iM112153b);
        if (!z12) {
            iM112154c = iM112153b;
            iM112153b = iM112154c;
            iM112154c2 = iM112153b2;
            iM112153b2 = iM112154c2;
        }
        int iAbs = Math.abs(iM112154c2 - iM112154c);
        int iAbs2 = Math.abs(iM112153b2 - iM112153b);
        int i12 = (-iAbs) / 2;
        int i13 = iM112153b < iM112153b2 ? 1 : -1;
        int i14 = iM112154c < iM112154c2 ? 1 : -1;
        boolean zM111980b = c27606d2.f104011a.m111980b(z12 ? iM112153b : iM112154c, z12 ? iM112154c : iM112153b);
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (iM112154c != iM112154c2) {
            boolean zM111980b2 = c27606d2.f104011a.m111980b(z12 ? iM112153b : iM112154c, z12 ? iM112154c : iM112153b);
            i15++;
            if (zM111980b2 != zM111980b) {
                i11 = iM112154c2;
                z11 = z12;
                if (i15 > Math.ceil(i16 / 1.5d)) {
                    i17++;
                    i16 -= (i16 - i15) / i17;
                    zM111980b = zM111980b2;
                    i15 = 0;
                }
            } else {
                i11 = iM112154c2;
                z11 = z12;
            }
            i12 += iAbs2;
            if (i12 > 0) {
                if (iM112153b == iM112153b2) {
                    return i17;
                }
                iM112153b += i13;
                i12 -= iAbs;
            }
            iM112154c += i14;
            c27606d2 = this;
            z12 = z11;
            iM112154c2 = i11;
        }
        return i17;
    }
}
