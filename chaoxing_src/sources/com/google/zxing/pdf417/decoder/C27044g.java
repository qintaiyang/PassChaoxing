package com.google.zxing.pdf417.decoder;

import com.google.zxing.C26985l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.pdf417.decoder.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27044g extends C27043f {

    /* renamed from: d */
    public final boolean f101861d;

    /* renamed from: l */
    public final void m108829l(C27041d[] c27041dArr, C27038a c27038a) {
        for (int i11 = 0; i11 < c27041dArr.length; i11++) {
            C27041d c27041d = c27041dArr[i11];
            if (c27041d != null) {
                int iM108795e = c27041d.m108795e() % 30;
                int iM108793c = c27041d.m108793c();
                if (iM108793c > c27038a.m108775c()) {
                    c27041dArr[i11] = null;
                } else {
                    if (!this.f101861d) {
                        iM108793c += 2;
                    }
                    int i12 = iM108793c % 3;
                    if (i12 != 0) {
                        if (i12 != 1) {
                            if (i12 == 2 && iM108795e + 1 != c27038a.m108773a()) {
                                c27041dArr[i11] = null;
                            }
                        } else if (iM108795e / 3 != c27038a.m108774b() || iM108795e % 3 != c27038a.m108776d()) {
                            c27041dArr[i11] = null;
                        }
                    } else if ((iM108795e * 3) + 1 != c27038a.m108777e()) {
                        c27041dArr[i11] = null;
                    }
                }
            }
        }
    }

    /* renamed from: k */
    public boolean m108828k() {
        return this.f101861d;
    }

    @Override // com.google.zxing.pdf417.decoder.C27043f
    public String toString() {
        return "IsLeft: " + this.f101861d + '\n' + super.toString();
    }

    public C27044g(C27040c c27040c, boolean z11) {
        super(c27040c);
        this.f101861d = z11;
    }

    /* renamed from: g */
    public void m108824g(C27038a c27038a) {
        C26985l c26985lM108790i;
        C26985l c26985lM108784c;
        boolean z11;
        C27041d[] c27041dArrM108821d = m108821d();
        m108830m();
        m108829l(c27041dArrM108821d, c27038a);
        C27040c c27040cM108818a = m108818a();
        if (this.f101861d) {
            c26985lM108790i = c27040cM108818a.m108789h();
        } else {
            c26985lM108790i = c27040cM108818a.m108790i();
        }
        if (this.f101861d) {
            c26985lM108784c = c27040cM108818a.m108783b();
        } else {
            c26985lM108784c = c27040cM108818a.m108784c();
        }
        int iM108822e = m108822e((int) c26985lM108784c.m108621d());
        int iM108793c = -1;
        int i11 = 0;
        int iMax = 1;
        for (int iM108822e2 = m108822e((int) c26985lM108790i.m108621d()); iM108822e2 < iM108822e; iM108822e2++) {
            C27041d c27041d = c27041dArrM108821d[iM108822e2];
            if (c27041d != null) {
                int iM108793c2 = c27041d.m108793c() - iM108793c;
                if (iM108793c2 == 0) {
                    i11++;
                } else {
                    if (iM108793c2 == 1) {
                        iMax = Math.max(iMax, i11);
                        iM108793c = c27041d.m108793c();
                    } else if (iM108793c2 >= 0 && c27041d.m108793c() < c27038a.m108775c() && iM108793c2 <= iM108822e2) {
                        if (iMax > 2) {
                            iM108793c2 *= iMax - 2;
                        }
                        if (iM108793c2 >= iM108822e2) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        for (int i12 = 1; i12 <= iM108793c2 && !z11; i12++) {
                            if (c27041dArrM108821d[iM108822e2 - i12] != null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        }
                        if (z11) {
                            c27041dArrM108821d[iM108822e2] = null;
                        } else {
                            iM108793c = c27041d.m108793c();
                        }
                    } else {
                        c27041dArrM108821d[iM108822e2] = null;
                    }
                    i11 = 1;
                }
            }
        }
    }

    /* renamed from: h */
    public final void m108825h(C27038a c27038a) {
        C26985l c26985lM108790i;
        C26985l c26985lM108784c;
        C27040c c27040cM108818a = m108818a();
        if (this.f101861d) {
            c26985lM108790i = c27040cM108818a.m108789h();
        } else {
            c26985lM108790i = c27040cM108818a.m108790i();
        }
        if (this.f101861d) {
            c26985lM108784c = c27040cM108818a.m108783b();
        } else {
            c26985lM108784c = c27040cM108818a.m108784c();
        }
        int iM108822e = m108822e((int) c26985lM108784c.m108621d());
        C27041d[] c27041dArrM108821d = m108821d();
        int iM108793c = -1;
        int i11 = 0;
        int iMax = 1;
        for (int iM108822e2 = m108822e((int) c26985lM108790i.m108621d()); iM108822e2 < iM108822e; iM108822e2++) {
            C27041d c27041d = c27041dArrM108821d[iM108822e2];
            if (c27041d != null) {
                c27041d.m108800j();
                int iM108793c2 = c27041d.m108793c() - iM108793c;
                if (iM108793c2 == 0) {
                    i11++;
                } else {
                    if (iM108793c2 == 1) {
                        iMax = Math.max(iMax, i11);
                        iM108793c = c27041d.m108793c();
                    } else if (c27041d.m108793c() >= c27038a.m108775c()) {
                        c27041dArrM108821d[iM108822e2] = null;
                    } else {
                        iM108793c = c27041d.m108793c();
                    }
                    i11 = 1;
                }
            }
        }
    }

    /* renamed from: i */
    public C27038a m108826i() {
        C27041d[] c27041dArrM108821d = m108821d();
        C27039b c27039b = new C27039b();
        C27039b c27039b2 = new C27039b();
        C27039b c27039b3 = new C27039b();
        C27039b c27039b4 = new C27039b();
        for (C27041d c27041d : c27041dArrM108821d) {
            if (c27041d != null) {
                c27041d.m108800j();
                int iM108795e = c27041d.m108795e() % 30;
                int iM108793c = c27041d.m108793c();
                if (!this.f101861d) {
                    iM108793c += 2;
                }
                int i11 = iM108793c % 3;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            c27039b.m108780c(iM108795e + 1);
                        }
                    } else {
                        c27039b4.m108780c(iM108795e / 3);
                        c27039b3.m108780c(iM108795e % 3);
                    }
                } else {
                    c27039b2.m108780c((iM108795e * 3) + 1);
                }
            }
        }
        if (c27039b.m108779b().length != 0 && c27039b2.m108779b().length != 0 && c27039b3.m108779b().length != 0 && c27039b4.m108779b().length != 0 && c27039b.m108779b()[0] >= 1 && c27039b2.m108779b()[0] + c27039b3.m108779b()[0] >= 3 && c27039b2.m108779b()[0] + c27039b3.m108779b()[0] <= 90) {
            C27038a c27038a = new C27038a(c27039b.m108779b()[0], c27039b2.m108779b()[0], c27039b3.m108779b()[0], c27039b4.m108779b()[0]);
            m108829l(c27041dArrM108821d, c27038a);
            return c27038a;
        }
        return null;
    }

    /* renamed from: j */
    public int[] m108827j() {
        int iM108793c;
        C27038a c27038aM108826i = m108826i();
        if (c27038aM108826i == null) {
            return null;
        }
        m108825h(c27038aM108826i);
        int iM108775c = c27038aM108826i.m108775c();
        int[] iArr = new int[iM108775c];
        for (C27041d c27041d : m108821d()) {
            if (c27041d != null && (iM108793c = c27041d.m108793c()) < iM108775c) {
                iArr[iM108793c] = iArr[iM108793c] + 1;
            }
        }
        return iArr;
    }

    /* renamed from: m */
    public final void m108830m() {
        for (C27041d c27041d : m108821d()) {
            if (c27041d != null) {
                c27041d.m108800j();
            }
        }
    }
}
