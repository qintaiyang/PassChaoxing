package com.huawei.hms.scankit.p319p;

import java.util.Formatter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27816z1 {

    /* renamed from: a */
    private final C27673k f104963a;

    /* renamed from: b */
    private final C27576a2[] f104964b;

    /* renamed from: c */
    private C27574a0 f104965c;

    /* renamed from: d */
    private final int f104966d;

    /* renamed from: a */
    private void m112440a(C27576a2 c27576a2) throws C27573a {
        if (c27576a2 != null) {
            try {
                ((C27586b2) c27576a2).m111078a(this.f104963a);
            } catch (ClassCastException unused) {
                throw C27573a.m110993a();
            }
        }
    }

    /* renamed from: c */
    private void m112443c() {
        C27576a2[] c27576a2Arr = this.f104964b;
        C27576a2 c27576a2 = c27576a2Arr[0];
        if (c27576a2 == null || c27576a2Arr[this.f104966d + 1] == null) {
            return;
        }
        C27797x0[] c27797x0ArrM111012b = c27576a2.m111012b();
        C27797x0[] c27797x0ArrM111012b2 = this.f104964b[this.f104966d + 1].m111012b();
        for (int i11 = 0; i11 < c27797x0ArrM111012b.length; i11++) {
            C27797x0 c27797x0 = c27797x0ArrM111012b[i11];
            if (c27797x0 != null && c27797x0ArrM111012b2[i11] != null && c27797x0.m112339c() == c27797x0ArrM111012b2[i11].m112339c()) {
                for (int i12 = 1; i12 <= this.f104966d; i12++) {
                    C27797x0 c27797x02 = this.f104964b[i12].m111012b()[i11];
                    if (c27797x02 != null) {
                        c27797x02.m112338b(c27797x0ArrM111012b[i11].m112339c());
                        if (!c27797x02.m112343g()) {
                            this.f104964b[i12].m111012b()[i11] = null;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: d */
    private int m112444d() {
        C27576a2 c27576a2 = this.f104964b[0];
        if (c27576a2 == null) {
            return 0;
        }
        C27797x0[] c27797x0ArrM111012b = c27576a2.m111012b();
        int i11 = 0;
        for (int i12 = 0; i12 < c27797x0ArrM111012b.length; i12++) {
            C27797x0 c27797x0 = c27797x0ArrM111012b[i12];
            if (c27797x0 != null) {
                int iM112339c = c27797x0.m112339c();
                int iM112438a = 0;
                for (int i13 = 1; i13 < this.f104966d + 1 && iM112438a < 2; i13++) {
                    C27797x0 c27797x02 = this.f104964b[i13].m111012b()[i12];
                    if (c27797x02 != null) {
                        iM112438a = m112438a(iM112339c, iM112438a, c27797x02);
                        if (!c27797x02.m112343g()) {
                            i11++;
                        }
                    }
                }
            }
        }
        return i11;
    }

    /* renamed from: e */
    private int m112445e() {
        C27576a2 c27576a2 = this.f104964b[this.f104966d + 1];
        if (c27576a2 == null) {
            return 0;
        }
        C27797x0[] c27797x0ArrM111012b = c27576a2.m111012b();
        int i11 = 0;
        for (int i12 = 0; i12 < c27797x0ArrM111012b.length; i12++) {
            C27797x0 c27797x0 = c27797x0ArrM111012b[i12];
            if (c27797x0 != null) {
                int iM112339c = c27797x0.m112339c();
                int iM112438a = 0;
                for (int i13 = this.f104966d + 1; i13 > 0 && iM112438a < 2; i13--) {
                    C27797x0 c27797x02 = this.f104964b[i13].m111012b()[i12];
                    if (c27797x02 != null) {
                        iM112438a = m112438a(iM112339c, iM112438a, c27797x02);
                        if (!c27797x02.m112343g()) {
                            i11++;
                        }
                    }
                }
            }
        }
        return i11;
    }

    /* renamed from: f */
    public int m112449f() {
        return this.f104966d;
    }

    /* renamed from: g */
    public int m112450g() {
        return this.f104963a.m111586b();
    }

    /* renamed from: h */
    public int m112451h() {
        return this.f104963a.m111587c();
    }

    /* renamed from: i */
    public C27574a0 m112452i() {
        return this.f104965c;
    }

    /* renamed from: j */
    public C27576a2[] m112453j() throws C27573a {
        m112440a(this.f104964b[0]);
        m112440a(this.f104964b[this.f104966d + 1]);
        int i11 = 928;
        while (true) {
            int iM112437a = m112437a();
            if (iM112437a <= 0 || iM112437a >= i11) {
                break;
            }
            i11 = iM112437a;
        }
        return this.f104964b;
    }

    public String toString() {
        C27576a2[] c27576a2Arr = this.f104964b;
        C27576a2 c27576a2 = c27576a2Arr[0];
        if (c27576a2 == null) {
            c27576a2 = c27576a2Arr[this.f104966d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i11 = 0; i11 < c27576a2.m111012b().length; i11++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i11));
                for (int i12 = 0; i12 < this.f104966d + 2; i12++) {
                    C27576a2 c27576a22 = this.f104964b[i12];
                    if (c27576a22 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        C27797x0 c27797x0 = c27576a22.m111012b()[i11];
                        if (c27797x0 == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(c27797x0.m112339c()), Integer.valueOf(c27797x0.m112341e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th2) {
                try {
                    formatter.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }

    public C27816z1(C27673k c27673k, C27574a0 c27574a0) {
        this.f104963a = c27673k;
        int iM111585a = c27673k.m111585a();
        this.f104966d = iM111585a;
        this.f104965c = c27574a0;
        this.f104964b = new C27576a2[iM111585a + 2];
    }

    /* renamed from: b */
    private int m112442b() {
        m112443c();
        return m112444d() + m112445e();
    }

    /* renamed from: a */
    private int m112437a() {
        int iM112442b = m112442b();
        if (iM112442b == 0) {
            return 0;
        }
        for (int i11 = 1; i11 < this.f104966d + 1; i11++) {
            C27797x0[] c27797x0ArrM111012b = this.f104964b[i11].m111012b();
            for (int i12 = 0; i12 < c27797x0ArrM111012b.length; i12++) {
                C27797x0 c27797x0 = c27797x0ArrM111012b[i12];
                if (c27797x0 != null && !c27797x0.m112343g()) {
                    m112439a(i11, i12, c27797x0ArrM111012b);
                }
            }
        }
        return iM112442b;
    }

    /* renamed from: a */
    private static int m112438a(int i11, int i12, C27797x0 c27797x0) {
        if (c27797x0 == null || c27797x0.m112343g()) {
            return i12;
        }
        if (!c27797x0.m112336a(i11)) {
            return i12 + 1;
        }
        c27797x0.m112338b(i11);
        return 0;
    }

    /* renamed from: a */
    private void m112439a(int i11, int i12, C27797x0[] c27797x0Arr) {
        C27797x0 c27797x0 = c27797x0Arr[i12];
        C27797x0[] c27797x0ArrM111012b = this.f104964b[i11 - 1].m111012b();
        C27576a2 c27576a2 = this.f104964b[i11 + 1];
        C27797x0[] c27797x0ArrM111012b2 = c27576a2 != null ? c27576a2.m111012b() : c27797x0ArrM111012b;
        C27797x0[] c27797x0Arr2 = new C27797x0[14];
        c27797x0Arr2[2] = c27797x0ArrM111012b[i12];
        c27797x0Arr2[3] = c27797x0ArrM111012b2[i12];
        if (i12 > 0) {
            int i13 = i12 - 1;
            c27797x0Arr2[0] = c27797x0Arr[i13];
            c27797x0Arr2[4] = c27797x0ArrM111012b[i13];
            c27797x0Arr2[5] = c27797x0ArrM111012b2[i13];
        }
        if (i12 > 1) {
            int i14 = i12 - 2;
            c27797x0Arr2[8] = c27797x0Arr[i14];
            c27797x0Arr2[10] = c27797x0ArrM111012b[i14];
            c27797x0Arr2[11] = c27797x0ArrM111012b2[i14];
        }
        if (i12 < c27797x0Arr.length - 1) {
            int i15 = i12 + 1;
            c27797x0Arr2[1] = c27797x0Arr[i15];
            c27797x0Arr2[6] = c27797x0ArrM111012b[i15];
            c27797x0Arr2[7] = c27797x0ArrM111012b2[i15];
        }
        if (i12 < c27797x0Arr.length - 2) {
            int i16 = i12 + 2;
            c27797x0Arr2[9] = c27797x0Arr[i16];
            c27797x0Arr2[12] = c27797x0ArrM111012b[i16];
            c27797x0Arr2[13] = c27797x0ArrM111012b2[i16];
        }
        for (int i17 = 0; i17 < 14 && !m112441a(c27797x0, c27797x0Arr2[i17]); i17++) {
        }
    }

    /* renamed from: a */
    private static boolean m112441a(C27797x0 c27797x0, C27797x0 c27797x02) {
        if (c27797x02 == null || !c27797x02.m112343g() || c27797x02.m112335a() != c27797x0.m112335a()) {
            return false;
        }
        c27797x0.m112338b(c27797x02.m112339c());
        return true;
    }

    /* renamed from: a */
    public void m112448a(C27574a0 c27574a0) {
        this.f104965c = c27574a0;
    }

    /* renamed from: a */
    public void m112447a(int i11, C27576a2 c27576a2) {
        this.f104964b[i11] = c27576a2;
    }

    /* renamed from: a */
    public C27576a2 m112446a(int i11) {
        return this.f104964b[i11];
    }
}
