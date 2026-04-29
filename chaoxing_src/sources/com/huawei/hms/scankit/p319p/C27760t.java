package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27760t {

    /* renamed from: a */
    private final C27751s f104715a;

    /* renamed from: b */
    private C27582a8 f104716b;

    /* renamed from: c */
    private C27697m3 f104717c;

    /* renamed from: d */
    private boolean f104718d;

    /* renamed from: a */
    private int m112056a(int i11, int i12, int i13) {
        return this.f104718d ? this.f104715a.m111980b(i12, i11) : this.f104715a.m111980b(i11, i12) ? (i13 << 1) | 1 : i13 << 1;
    }

    /* renamed from: a */
    public void m112058a(boolean z11) {
        this.f104716b = null;
        this.f104717c = null;
        this.f104718d = z11;
    }

    /* renamed from: b */
    public byte[] m112059b() throws C27573a {
        C27697m3 c27697m3M112060c = m112060c();
        C27582a8 c27582a8M112061d = m112061d();
        EnumC27625f1 enumC27625f1 = EnumC27625f1.values()[c27697m3M112060c.m111678b()];
        int iM111981c = this.f104715a.m111981c();
        enumC27625f1.m111323a(this.f104715a, iM111981c);
        C27751s c27751sM111060a = c27582a8M112061d.m111060a();
        byte[] bArr = new byte[c27582a8M112061d.m111062l()];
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
                    if (!c27751sM111060a.m111980b(i19, i17)) {
                        i15++;
                        i14 <<= 1;
                        if (this.f104715a.m111980b(i19, i17)) {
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
        if (i13 == c27582a8M112061d.m111062l()) {
            return bArr;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: c */
    public C27697m3 m112060c() throws C27573a {
        C27697m3 c27697m3 = this.f104717c;
        if (c27697m3 != null) {
            return c27697m3;
        }
        int iM112056a = 0;
        int iM112056a2 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            iM112056a2 = m112056a(i11, 8, iM112056a2);
        }
        int iM112056a3 = m112056a(8, 7, m112056a(8, 8, m112056a(7, 8, iM112056a2)));
        for (int i12 = 5; i12 >= 0; i12--) {
            iM112056a3 = m112056a(8, i12, iM112056a3);
        }
        int iM111981c = this.f104715a.m111981c();
        int i13 = iM111981c - 7;
        for (int i14 = iM111981c - 1; i14 >= i13; i14--) {
            iM112056a = m112056a(8, i14, iM112056a);
        }
        for (int i15 = iM111981c - 8; i15 < iM111981c; i15++) {
            iM112056a = m112056a(i15, 8, iM112056a);
        }
        C27697m3 c27697m3M111674a = C27697m3.m111674a(iM112056a3, iM112056a);
        this.f104717c = c27697m3M111674a;
        if (c27697m3M111674a != null) {
            return c27697m3M111674a;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: d */
    public C27582a8 m112061d() throws C27573a {
        C27582a8 c27582a8 = this.f104716b;
        if (c27582a8 != null) {
            return c27582a8;
        }
        int iM111981c = this.f104715a.m111981c();
        int i11 = (iM111981c - 17) / 4;
        if (i11 <= 6) {
            return C27582a8.m111049b(i11);
        }
        int i12 = iM111981c - 11;
        int iM112056a = 0;
        int iM112056a2 = 0;
        for (int i13 = 5; i13 >= 0; i13--) {
            for (int i14 = iM111981c - 9; i14 >= i12; i14--) {
                iM112056a2 = m112056a(i14, i13, iM112056a2);
            }
        }
        C27582a8 c27582a8M111047a = C27582a8.m111047a(iM112056a2);
        if (c27582a8M111047a != null && c27582a8M111047a.m111061k() == iM111981c) {
            this.f104716b = c27582a8M111047a;
            return c27582a8M111047a;
        }
        for (int i15 = 5; i15 >= 0; i15--) {
            for (int i16 = iM111981c - 9; i16 >= i12; i16--) {
                iM112056a = m112056a(i15, i16, iM112056a);
            }
        }
        C27582a8 c27582a8M111047a2 = C27582a8.m111047a(iM112056a);
        if (c27582a8M111047a2 == null || c27582a8M111047a2.m111061k() != iM111981c) {
            throw C27573a.m110993a();
        }
        this.f104716b = c27582a8M111047a2;
        return c27582a8M111047a2;
    }

    /* renamed from: e */
    public void m112062e() {
        if (this.f104717c == null) {
            return;
        }
        EnumC27625f1.values()[this.f104717c.m111678b()].m111323a(this.f104715a, this.f104715a.m111981c());
    }

    public C27760t(C27751s c27751s) throws C27573a {
        int iM111981c = c27751s.m111981c();
        if (iM111981c >= 21 && (iM111981c & 3) == 1) {
            this.f104715a = c27751s;
            return;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    public void m112057a() throws C27573a {
        if (this.f104715a != null) {
            int i11 = 0;
            while (i11 < this.f104715a.m111984e()) {
                int i12 = i11 + 1;
                for (int i13 = i12; i13 < this.f104715a.m111981c(); i13++) {
                    if (this.f104715a.m111980b(i11, i13) != this.f104715a.m111980b(i13, i11)) {
                        this.f104715a.m111976a(i13, i11);
                        this.f104715a.m111976a(i11, i13);
                    }
                }
                i11 = i12;
            }
            return;
        }
        throw C27573a.m110993a();
    }
}
