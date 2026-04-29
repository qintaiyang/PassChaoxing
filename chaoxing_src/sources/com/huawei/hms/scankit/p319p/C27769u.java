package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27769u {

    /* renamed from: a */
    private final C27751s f104738a;

    /* renamed from: b */
    private C27592b8 f104739b;

    /* renamed from: c */
    private C27687l3 f104740c;

    /* renamed from: d */
    private boolean f104741d;

    /* renamed from: a */
    private int m112122a(int i11, int i12, int i13) {
        return this.f104741d ? this.f104738a.m111980b(i12, i11) : this.f104738a.m111980b(i11, i12) ? (i13 << 1) | 1 : i13 << 1;
    }

    /* renamed from: a */
    public void m112124a(boolean z11) {
        this.f104739b = null;
        this.f104740c = null;
        this.f104741d = z11;
    }

    /* renamed from: b */
    public byte[] m112125b() throws C27573a {
        C27687l3 c27687l3M112126c = m112126c();
        C27592b8 c27592b8M112127d = m112127d();
        EnumC27635g1 enumC27635g1 = EnumC27635g1.values()[c27687l3M112126c.m111623a()];
        int iM111981c = this.f104738a.m111981c();
        enumC27635g1.m111347a(this.f104738a, iM111981c);
        C27751s c27751sM111122a = c27592b8M112127d.m111122a();
        byte[] bArr = new byte[c27592b8M112127d.m111125e()];
        int i11 = iM111981c - 1;
        boolean z11 = true;
        int i12 = i11;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i12 > 0) {
            if (i12 == 6) {
                i12--;
            }
            for (int i16 = 0; i16 < iM111981c; i16++) {
                int i17 = z11 ? i11 - i16 : i16;
                for (int i18 = 0; i18 < 2; i18++) {
                    int i19 = i12 - i18;
                    if (!c27751sM111122a.m111980b(i19, i17)) {
                        i15++;
                        i14 <<= 1;
                        if (this.f104738a.m111980b(i19, i17)) {
                            i14 |= 1;
                        }
                        if (i15 == 8) {
                            bArr[i13] = (byte) i14;
                            i13++;
                            i14 = 0;
                            i15 = 0;
                        }
                    }
                }
            }
            z11 = !z11;
            i12 -= 2;
        }
        if (i13 == c27592b8M112127d.m111125e()) {
            return bArr;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: c */
    public C27687l3 m112126c() throws C27573a {
        C27687l3 c27687l3 = this.f104740c;
        if (c27687l3 != null) {
            return c27687l3;
        }
        int iM112122a = 0;
        int iM112122a2 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            iM112122a2 = m112122a(i11, 8, iM112122a2);
        }
        int iM112122a3 = m112122a(8, 7, m112122a(8, 8, m112122a(7, 8, iM112122a2)));
        for (int i12 = 5; i12 >= 0; i12--) {
            iM112122a3 = m112122a(8, i12, iM112122a3);
        }
        int iM111981c = this.f104738a.m111981c();
        int i13 = iM111981c - 7;
        for (int i14 = iM111981c - 1; i14 >= i13; i14--) {
            iM112122a = m112122a(8, i14, iM112122a);
        }
        for (int i15 = iM111981c - 8; i15 < iM111981c; i15++) {
            iM112122a = m112122a(i15, 8, iM112122a);
        }
        C27687l3 c27687l3M111620a = C27687l3.m111620a(iM112122a3, iM112122a);
        this.f104740c = c27687l3M111620a;
        if (c27687l3M111620a != null) {
            return c27687l3M111620a;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: d */
    public C27592b8 m112127d() throws C27573a {
        C27592b8 c27592b8 = this.f104739b;
        if (c27592b8 != null) {
            return c27592b8;
        }
        int iM111981c = this.f104738a.m111981c();
        int i11 = (iM111981c - 17) / 4;
        if (i11 <= 6) {
            return C27592b8.m111120c(i11);
        }
        int i12 = iM111981c - 11;
        int iM112122a = 0;
        int iM112122a2 = 0;
        for (int i13 = 5; i13 >= 0; i13--) {
            for (int i14 = iM111981c - 9; i14 >= i12; i14--) {
                iM112122a2 = m112122a(i14, i13, iM112122a2);
            }
        }
        C27592b8 c27592b8M111117a = C27592b8.m111117a(iM112122a2);
        if (c27592b8M111117a != null && c27592b8M111117a.m111124d() == iM111981c) {
            this.f104739b = c27592b8M111117a;
            return c27592b8M111117a;
        }
        for (int i15 = 5; i15 >= 0; i15--) {
            for (int i16 = iM111981c - 9; i16 >= i12; i16--) {
                iM112122a = m112122a(i15, i16, iM112122a);
            }
        }
        C27592b8 c27592b8M111117a2 = C27592b8.m111117a(iM112122a);
        if (c27592b8M111117a2 == null || c27592b8M111117a2.m111124d() != iM111981c) {
            throw C27573a.m110993a();
        }
        this.f104739b = c27592b8M111117a2;
        return c27592b8M111117a2;
    }

    /* renamed from: e */
    public void m112128e() {
        if (this.f104740c == null) {
            return;
        }
        EnumC27635g1.values()[this.f104740c.m111623a()].m111347a(this.f104738a, this.f104738a.m111981c());
    }

    public C27769u(C27751s c27751s) throws C27573a {
        int iM111981c = c27751s.m111981c();
        if (iM111981c >= 21 && (iM111981c & 3) == 1) {
            this.f104738a = c27751s;
            return;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    public void m112123a() {
        int i11 = 0;
        while (i11 < this.f104738a.m111984e()) {
            int i12 = i11 + 1;
            for (int i13 = i12; i13 < this.f104738a.m111981c(); i13++) {
                if (this.f104738a.m111980b(i11, i13) != this.f104738a.m111980b(i13, i11)) {
                    this.f104738a.m111976a(i13, i11);
                    this.f104738a.m111976a(i11, i13);
                }
            }
            i11 = i12;
        }
    }
}
