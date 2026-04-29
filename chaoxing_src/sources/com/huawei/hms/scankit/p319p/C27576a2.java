package com.huawei.hms.scankit.p319p;

import java.util.Formatter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class C27576a2 {

    /* renamed from: a */
    private final C27574a0 f103866a;

    /* renamed from: b */
    private final C27797x0[] f103867b;

    /* renamed from: a */
    public final void m111010a(int i11, C27797x0 c27797x0) {
        this.f103867b[m111013c(i11)] = c27797x0;
    }

    /* renamed from: b */
    public final C27797x0 m111011b(int i11) {
        C27797x0 c27797x0;
        C27797x0 c27797x02;
        C27797x0 c27797x0M111009a = m111009a(i11);
        if (c27797x0M111009a != null) {
            return c27797x0M111009a;
        }
        for (int i12 = 1; i12 < 5; i12++) {
            int iM111013c = m111013c(i11) - i12;
            if (iM111013c >= 0 && (c27797x02 = this.f103867b[iM111013c]) != null) {
                return c27797x02;
            }
            int iM111013c2 = m111013c(i11) + i12;
            C27797x0[] c27797x0Arr = this.f103867b;
            if (iM111013c2 < c27797x0Arr.length && (c27797x0 = c27797x0Arr[iM111013c2]) != null) {
                return c27797x0;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final C27797x0 m111009a(int i11) {
        return this.f103867b[m111013c(i11)];
    }

    /* renamed from: c */
    public final int m111013c(int i11) {
        return i11 - this.f103866a.m111002f();
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i11 = 0;
            for (C27797x0 c27797x0 : this.f103867b) {
                if (c27797x0 == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i11));
                    i11++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i11), Integer.valueOf(c27797x0.m112339c()), Integer.valueOf(c27797x0.m112341e()));
                    i11++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
        } catch (Throwable th2) {
            try {
                formatter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public C27576a2(C27574a0 c27574a0) {
        this.f103866a = new C27574a0(c27574a0);
        this.f103867b = new C27797x0[(c27574a0.m111000d() - c27574a0.m111002f()) + 1];
    }

    /* renamed from: a */
    public final C27574a0 m111008a() {
        return this.f103866a;
    }

    /* renamed from: b */
    public final C27797x0[] m111012b() {
        return this.f103867b;
    }
}
