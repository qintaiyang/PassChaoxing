package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.b2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27586b2 extends C27576a2 {

    /* renamed from: c */
    private final boolean f103906c;

    /* renamed from: a */
    public void m111078a(C27673k c27673k) throws C27573a {
        C27797x0[] c27797x0ArrM111012b = m111012b();
        m111077f();
        m111075a(c27797x0ArrM111012b, c27673k);
        C27574a0 c27574a0M111008a = m111008a();
        C27776u6 c27776u6M111003g = this.f103906c ? c27574a0M111008a.m111003g() : c27574a0M111008a.m111004h();
        C27776u6 c27776u6M110997a = this.f103906c ? c27574a0M111008a.m110997a() : c27574a0M111008a.m110998b();
        int iM111013c = m111013c((int) c27776u6M111003g.m112154c());
        int iM111013c2 = m111013c((int) c27776u6M110997a.m112154c());
        int iM112339c = -1;
        int i11 = 0;
        int iMax = 1;
        while (iM111013c < iM111013c2) {
            C27797x0 c27797x0 = c27797x0ArrM111012b[iM111013c];
            if (c27797x0 != null) {
                int iM112339c2 = c27797x0.m112339c() - iM112339c;
                if (iM112339c2 == 0) {
                    i11++;
                } else {
                    if (iM112339c2 == 1) {
                        iMax = Math.max(iMax, i11);
                        iM112339c = c27797x0.m112339c();
                    } else if (iM112339c2 < 0 || c27797x0.m112339c() >= c27673k.m111587c() || iM112339c2 > iM111013c) {
                        c27797x0ArrM111012b[iM111013c] = null;
                    } else {
                        if (iMax > 2) {
                            iM112339c2 *= iMax - 2;
                        }
                        boolean z11 = iM112339c2 >= iM111013c;
                        for (int i12 = 1; i12 <= iM112339c2 && !z11; i12++) {
                            z11 = c27797x0ArrM111012b[iM111013c - i12] != null;
                        }
                        if (z11) {
                            c27797x0ArrM111012b[iM111013c] = null;
                        } else {
                            iM112339c = c27797x0.m112339c();
                        }
                    }
                    i11 = 1;
                }
            }
            iM111013c++;
        }
    }

    /* renamed from: e */
    public boolean m111081e() {
        return this.f103906c;
    }

    @Override // com.huawei.hms.scankit.p319p.C27576a2
    public String toString() {
        return "IsLeft: " + this.f103906c + '\n' + super.toString();
    }

    public C27586b2(C27574a0 c27574a0, boolean z11) {
        super(c27574a0);
        this.f103906c = z11;
    }

    /* renamed from: b */
    private void m111076b(C27673k c27673k) {
        C27776u6 c27776u6M111004h;
        C27776u6 c27776u6M110998b;
        C27574a0 c27574a0M111008a = m111008a();
        if (this.f103906c) {
            c27776u6M111004h = c27574a0M111008a.m111003g();
        } else {
            c27776u6M111004h = c27574a0M111008a.m111004h();
        }
        if (this.f103906c) {
            c27776u6M110998b = c27574a0M111008a.m110997a();
        } else {
            c27776u6M110998b = c27574a0M111008a.m110998b();
        }
        int iM111013c = m111013c((int) c27776u6M110998b.m112154c());
        C27797x0[] c27797x0ArrM111012b = m111012b();
        int iM112339c = -1;
        int i11 = 0;
        int iMax = 1;
        for (int iM111013c2 = m111013c((int) c27776u6M111004h.m112154c()); iM111013c2 < iM111013c; iM111013c2++) {
            C27797x0 c27797x0 = c27797x0ArrM111012b[iM111013c2];
            if (c27797x0 != null) {
                c27797x0.m112344h();
                int iM112339c2 = c27797x0.m112339c() - iM112339c;
                if (iM112339c2 == 0) {
                    i11++;
                } else {
                    if (iM112339c2 == 1) {
                        iMax = Math.max(iMax, i11);
                        iM112339c = c27797x0.m112339c();
                    } else if (c27797x0.m112339c() >= c27673k.m111587c()) {
                        c27797x0ArrM111012b[iM111013c2] = null;
                    } else {
                        iM112339c = c27797x0.m112339c();
                    }
                    i11 = 1;
                }
            }
        }
    }

    /* renamed from: f */
    private void m111077f() {
        for (C27797x0 c27797x0 : m111012b()) {
            if (c27797x0 != null) {
                c27797x0.m112344h();
            }
        }
    }

    /* renamed from: c */
    public C27673k m111079c() throws C27573a {
        C27797x0[] c27797x0ArrM111012b = m111012b();
        C27693m c27693m = new C27693m();
        C27693m c27693m2 = new C27693m();
        C27693m c27693m3 = new C27693m();
        C27693m c27693m4 = new C27693m();
        for (C27797x0 c27797x0 : c27797x0ArrM111012b) {
            if (c27797x0 != null) {
                c27797x0.m112344h();
                int iM112341e = c27797x0.m112341e() % 30;
                int iM112339c = c27797x0.m112339c();
                if (!this.f103906c) {
                    iM112339c += 2;
                }
                int i11 = iM112339c % 3;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            c27693m.m111646a(iM112341e + 1);
                        } else {
                            throw C27573a.m110993a();
                        }
                    } else {
                        c27693m4.m111646a(iM112341e / 3);
                        c27693m3.m111646a(iM112341e % 3);
                    }
                } else {
                    c27693m2.m111646a((iM112341e * 3) + 1);
                }
            }
        }
        if (c27693m.m111647a().length != 0 && c27693m2.m111647a().length != 0 && c27693m3.m111647a().length != 0 && c27693m4.m111647a().length != 0 && c27693m.m111647a()[0] >= 1 && c27693m2.m111647a()[0] + c27693m3.m111647a()[0] >= 3 && c27693m2.m111647a()[0] + c27693m3.m111647a()[0] <= 90) {
            C27673k c27673k = new C27673k(c27693m.m111647a()[0], c27693m2.m111647a()[0], c27693m3.m111647a()[0], c27693m4.m111647a()[0]);
            m111075a(c27797x0ArrM111012b, c27673k);
            return c27673k;
        }
        return null;
    }

    /* renamed from: d */
    public int[] m111080d() throws C27573a {
        int iM112339c;
        C27673k c27673kM111079c = m111079c();
        if (c27673kM111079c == null) {
            return null;
        }
        m111076b(c27673kM111079c);
        int iM111587c = c27673kM111079c.m111587c();
        int[] iArr = new int[iM111587c];
        for (C27797x0 c27797x0 : m111012b()) {
            if (c27797x0 != null && (iM112339c = c27797x0.m112339c()) < iM111587c) {
                iArr[iM112339c] = iArr[iM112339c] + 1;
            }
        }
        return iArr;
    }

    /* renamed from: a */
    private void m111075a(C27797x0[] c27797x0Arr, C27673k c27673k) throws C27573a {
        for (int i11 = 0; i11 < c27797x0Arr.length; i11++) {
            C27797x0 c27797x0 = c27797x0Arr[i11];
            if (c27797x0 != null) {
                int iM112341e = c27797x0.m112341e() % 30;
                int iM112339c = c27797x0.m112339c();
                if (iM112339c > c27673k.m111587c()) {
                    c27797x0Arr[i11] = null;
                } else {
                    if (!this.f103906c) {
                        iM112339c += 2;
                    }
                    int i12 = iM112339c % 3;
                    if (i12 != 0) {
                        if (i12 != 1) {
                            if (i12 == 2) {
                                if (iM112341e + 1 != c27673k.m111585a()) {
                                    c27797x0Arr[i11] = null;
                                }
                            } else {
                                throw C27573a.m110993a();
                            }
                        } else if (iM112341e / 3 != c27673k.m111586b() || iM112341e % 3 != c27673k.m111588d()) {
                            c27797x0Arr[i11] = null;
                        }
                    } else if ((iM112341e * 3) + 1 != c27673k.m111589e()) {
                        c27797x0Arr[i11] = null;
                    }
                }
            }
        }
    }
}
