package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.j8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27672j8 {

    /* renamed from: a */
    private final C27751s f104360a;

    /* renamed from: b */
    private final int f104361b;

    /* renamed from: c */
    private final int f104362c;

    /* renamed from: d */
    private final int f104363d;

    /* renamed from: e */
    private final int f104364e;

    /* renamed from: f */
    private final int f104365f;

    /* renamed from: g */
    private final int f104366g;

    public C27672j8(C27751s c27751s) throws C27573a {
        this(c27751s, 10, c27751s.m111984e() / 2, c27751s.m111981c() / 2);
    }

    /* renamed from: b */
    private C27776u6[] m111580b(int[] iArr) throws C27573a {
        int i11 = iArr[1] - iArr[0];
        C27776u6 c27776u6M111576a = null;
        C27776u6 c27776u6M111576a2 = null;
        for (int i12 = 1; c27776u6M111576a2 == null && i12 < i11; i12++) {
            c27776u6M111576a2 = m111576a(iArr[0], r6 - i12, r4 + i12, iArr[3]);
        }
        if (c27776u6M111576a2 == null) {
            throw C27573a.m110993a();
        }
        C27776u6 c27776u6M111576a3 = null;
        for (int i13 = 1; c27776u6M111576a3 == null && i13 < i11; i13++) {
            c27776u6M111576a3 = m111576a(iArr[0], r8 + i13, r5 + i13, iArr[2]);
        }
        if (c27776u6M111576a3 == null) {
            throw C27573a.m110993a();
        }
        C27776u6 c27776u6M111576a4 = null;
        for (int i14 = 1; c27776u6M111576a4 == null && i14 < i11; i14++) {
            c27776u6M111576a4 = m111576a(iArr[1], r10 + i14, r2 - i14, iArr[2]);
        }
        if (c27776u6M111576a4 == null) {
            throw C27573a.m110993a();
        }
        for (int i15 = 1; c27776u6M111576a == null && i15 < i11; i15++) {
            c27776u6M111576a = m111576a(iArr[1], r9 - i15, r3 - i15, iArr[3]);
        }
        if (c27776u6M111576a != null) {
            return m111579a(c27776u6M111576a, c27776u6M111576a2, c27776u6M111576a4, c27776u6M111576a3);
        }
        throw C27573a.m110993a();
    }

    /* renamed from: c */
    private void m111581c(int[] iArr) {
        int i11;
        boolean z11 = true;
        while (true) {
            if ((!z11 && iArr[9] == 1) || (i11 = iArr[0]) < 0) {
                return;
            }
            boolean zM111578a = m111578a(iArr[2], iArr[3], i11, false);
            if (zM111578a) {
                iArr[0] = iArr[0] - 1;
                iArr[5] = 1;
                iArr[9] = 1;
            } else if (iArr[9] != 1) {
                iArr[0] = iArr[0] - 1;
            }
            z11 = zM111578a;
        }
    }

    /* renamed from: d */
    private void m111582d(int[] iArr) {
        int i11;
        boolean zM111578a = true;
        while (true) {
            if ((!zM111578a && iArr[7] == 1) || (i11 = iArr[1]) >= this.f104362c) {
                return;
            }
            zM111578a = m111578a(iArr[2], iArr[3], i11, false);
            if (zM111578a) {
                iArr[1] = iArr[1] + 1;
                iArr[5] = 1;
                iArr[7] = 1;
            } else if (iArr[7] != 1) {
                iArr[1] = iArr[1] + 1;
            }
        }
    }

    /* renamed from: e */
    private void m111583e(int[] iArr) {
        int i11;
        boolean z11 = true;
        while (true) {
            if ((!z11 && iArr[10] == 1) || (i11 = iArr[2]) < 0) {
                return;
            }
            boolean zM111578a = m111578a(iArr[0], iArr[1], i11, true);
            if (zM111578a) {
                iArr[2] = iArr[2] - 1;
                iArr[5] = 1;
                iArr[10] = 1;
            } else if (iArr[10] != 1) {
                iArr[2] = iArr[2] - 1;
            }
            z11 = zM111578a;
        }
    }

    /* renamed from: a */
    public C27776u6[] m111584a() throws C27573a {
        int[] iArr = {this.f104363d, this.f104364e, this.f104366g, this.f104365f, 0, 1, 0, 0, 0, 0, 0};
        while (true) {
            if (iArr[5] != 1) {
                break;
            }
            iArr[5] = 0;
            m111582d(iArr);
            if (iArr[1] >= this.f104362c) {
                iArr[4] = 1;
                break;
            }
            m111577a(iArr);
            if (iArr[3] >= this.f104361b) {
                iArr[4] = 1;
                break;
            }
            m111581c(iArr);
            if (iArr[0] < 0) {
                iArr[4] = 1;
                break;
            }
            m111583e(iArr);
            if (iArr[2] < 0) {
                iArr[4] = 1;
                break;
            }
            if (iArr[5] == 1) {
                iArr[6] = 1;
            }
        }
        if (iArr[4] == 1 || iArr[6] != 1) {
            throw C27573a.m110993a();
        }
        return m111580b(iArr);
    }

    public C27672j8(C27751s c27751s, int i11, int i12, int i13) throws C27573a {
        this.f104360a = c27751s;
        int iM111981c = c27751s.m111981c();
        this.f104361b = iM111981c;
        int iM111984e = c27751s.m111984e();
        this.f104362c = iM111984e;
        int i14 = i11 / 2;
        int i15 = i12 - i14;
        this.f104363d = i15;
        int i16 = i12 + i14;
        this.f104364e = i16;
        int i17 = i13 - i14;
        this.f104366g = i17;
        int i18 = i13 + i14;
        this.f104365f = i18;
        if (i17 < 0 || i15 < 0 || i18 >= iM111981c || i16 >= iM111984e) {
            throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    private void m111577a(int[] iArr) {
        int i11;
        boolean z11 = true;
        while (true) {
            if ((!z11 && iArr[8] == 1) || (i11 = iArr[3]) >= this.f104361b) {
                return;
            }
            boolean zM111578a = m111578a(iArr[0], iArr[1], i11, true);
            if (zM111578a) {
                iArr[3] = iArr[3] + 1;
                iArr[5] = 1;
                iArr[8] = 1;
            } else if (iArr[8] != 1) {
                iArr[3] = iArr[3] + 1;
            }
            z11 = zM111578a;
        }
    }

    /* renamed from: a */
    private C27776u6 m111576a(float f11, float f12, float f13, float f14) {
        int iM112009a = C27756s4.m112009a(C27756s4.m112007a(f11, f12, f13, f14));
        float f15 = iM112009a;
        float f16 = (f13 - f11) / f15;
        float f17 = (f14 - f12) / f15;
        for (int i11 = 0; i11 < iM112009a; i11++) {
            float f18 = i11;
            int iM112009a2 = C27756s4.m112009a((f18 * f16) + f11);
            int iM112009a3 = C27756s4.m112009a((f18 * f17) + f12);
            if (this.f104360a.m111980b(iM112009a2, iM112009a3)) {
                return new C27776u6(iM112009a2, iM112009a3);
            }
        }
        return null;
    }

    /* renamed from: a */
    private C27776u6[] m111579a(C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63, C27776u6 c27776u64) {
        float fM112153b = c27776u6.m112153b();
        float fM112154c = c27776u6.m112154c();
        float fM112153b2 = c27776u62.m112153b();
        float fM112154c2 = c27776u62.m112154c();
        float fM112153b3 = c27776u63.m112153b();
        float fM112154c3 = c27776u63.m112154c();
        float fM112153b4 = c27776u64.m112153b();
        float fM112154c4 = c27776u64.m112154c();
        if (fM112153b < this.f104362c / 2.0f) {
            return new C27776u6[]{new C27776u6(fM112153b4 - 1.0f, fM112154c4 + 1.0f), new C27776u6(fM112153b2 + 1.0f, fM112154c2 + 1.0f), new C27776u6(fM112153b3 - 1.0f, fM112154c3 - 1.0f), new C27776u6(fM112153b + 1.0f, fM112154c - 1.0f)};
        }
        return new C27776u6[]{new C27776u6(fM112153b4 + 1.0f, fM112154c4 + 1.0f), new C27776u6(fM112153b2 + 1.0f, fM112154c2 - 1.0f), new C27776u6(fM112153b3 - 1.0f, fM112154c3 + 1.0f), new C27776u6(fM112153b - 1.0f, fM112154c - 1.0f)};
    }

    /* renamed from: a */
    private boolean m111578a(int i11, int i12, int i13, boolean z11) {
        if (z11) {
            while (i11 <= i12) {
                if (this.f104360a.m111980b(i11, i13)) {
                    return true;
                }
                i11++;
            }
            return false;
        }
        while (i11 <= i12) {
            if (this.f104360a.m111980b(i13, i11)) {
                return true;
            }
            i11++;
        }
        return false;
    }
}
