package com.google.zxing.pdf417.decoder;

import java.util.Formatter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.pdf417.decoder.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27042e {

    /* renamed from: e */
    public static final int f101853e = 2;

    /* renamed from: a */
    public final C27038a f101854a;

    /* renamed from: b */
    public final C27043f[] f101855b;

    /* renamed from: c */
    public C27040c f101856c;

    /* renamed from: d */
    public final int f101857d;

    /* renamed from: b */
    public static boolean m108801b(C27041d c27041d, C27041d c27041d2) {
        if (c27041d2 == null || !c27041d2.m108797g() || c27041d2.m108791a() != c27041d.m108791a()) {
            return false;
        }
        c27041d.m108799i(c27041d2.m108793c());
        return true;
    }

    /* renamed from: c */
    public static int m108802c(int i11, int i12, C27041d c27041d) {
        if (c27041d == null || c27041d.m108797g()) {
            return i12;
        }
        if (!c27041d.m108798h(i11)) {
            return i12 + 1;
        }
        c27041d.m108799i(i11);
        return 0;
    }

    /* renamed from: a */
    public final void m108803a(C27043f c27043f) {
        if (c27043f != null) {
            ((C27044g) c27043f).m108824g(this.f101854a);
        }
    }

    /* renamed from: e */
    public final void m108805e(int i11, int i12, C27041d[] c27041dArr) {
        C27041d c27041d = c27041dArr[i12];
        C27041d[] c27041dArrM108821d = this.f101855b[i11 - 1].m108821d();
        C27043f c27043f = this.f101855b[i11 + 1];
        C27041d[] c27041dArrM108821d2 = c27043f != null ? c27043f.m108821d() : c27041dArrM108821d;
        C27041d[] c27041dArr2 = new C27041d[14];
        c27041dArr2[2] = c27041dArrM108821d[i12];
        c27041dArr2[3] = c27041dArrM108821d2[i12];
        if (i12 > 0) {
            int i13 = i12 - 1;
            c27041dArr2[0] = c27041dArr[i13];
            c27041dArr2[4] = c27041dArrM108821d[i13];
            c27041dArr2[5] = c27041dArrM108821d2[i13];
        }
        if (i12 > 1) {
            int i14 = i12 - 2;
            c27041dArr2[8] = c27041dArr[i14];
            c27041dArr2[10] = c27041dArrM108821d[i14];
            c27041dArr2[11] = c27041dArrM108821d2[i14];
        }
        if (i12 < c27041dArr.length - 1) {
            int i15 = i12 + 1;
            c27041dArr2[1] = c27041dArr[i15];
            c27041dArr2[6] = c27041dArrM108821d[i15];
            c27041dArr2[7] = c27041dArrM108821d2[i15];
        }
        if (i12 < c27041dArr.length - 2) {
            int i16 = i12 + 2;
            c27041dArr2[9] = c27041dArr[i16];
            c27041dArr2[12] = c27041dArrM108821d[i16];
            c27041dArr2[13] = c27041dArrM108821d2[i16];
        }
        for (int i17 = 0; i17 < 14 && !m108801b(c27041d, c27041dArr2[i17]); i17++) {
        }
    }

    /* renamed from: g */
    public final void m108807g() {
        C27043f[] c27043fArr = this.f101855b;
        C27043f c27043f = c27043fArr[0];
        if (c27043f == null || c27043fArr[this.f101857d + 1] == null) {
            return;
        }
        C27041d[] c27041dArrM108821d = c27043f.m108821d();
        C27041d[] c27041dArrM108821d2 = this.f101855b[this.f101857d + 1].m108821d();
        for (int i11 = 0; i11 < c27041dArrM108821d.length; i11++) {
            C27041d c27041d = c27041dArrM108821d[i11];
            if (c27041d != null && c27041dArrM108821d2[i11] != null && c27041d.m108793c() == c27041dArrM108821d2[i11].m108793c()) {
                for (int i12 = 1; i12 <= this.f101857d; i12++) {
                    C27041d c27041d2 = this.f101855b[i12].m108821d()[i11];
                    if (c27041d2 != null) {
                        c27041d2.m108799i(c27041dArrM108821d[i11].m108793c());
                        if (!c27041d2.m108797g()) {
                            this.f101855b[i12].m108821d()[i11] = null;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: h */
    public final int m108808h() {
        C27043f c27043f = this.f101855b[0];
        if (c27043f == null) {
            return 0;
        }
        C27041d[] c27041dArrM108821d = c27043f.m108821d();
        int i11 = 0;
        for (int i12 = 0; i12 < c27041dArrM108821d.length; i12++) {
            C27041d c27041d = c27041dArrM108821d[i12];
            if (c27041d != null) {
                int iM108793c = c27041d.m108793c();
                int iM108802c = 0;
                for (int i13 = 1; i13 < this.f101857d + 1 && iM108802c < 2; i13++) {
                    C27041d c27041d2 = this.f101855b[i13].m108821d()[i12];
                    if (c27041d2 != null) {
                        iM108802c = m108802c(iM108793c, iM108802c, c27041d2);
                        if (!c27041d2.m108797g()) {
                            i11++;
                        }
                    }
                }
            }
        }
        return i11;
    }

    /* renamed from: i */
    public final int m108809i() {
        C27043f[] c27043fArr = this.f101855b;
        int i11 = this.f101857d;
        if (c27043fArr[i11 + 1] == null) {
            return 0;
        }
        C27041d[] c27041dArrM108821d = c27043fArr[i11 + 1].m108821d();
        int i12 = 0;
        for (int i13 = 0; i13 < c27041dArrM108821d.length; i13++) {
            C27041d c27041d = c27041dArrM108821d[i13];
            if (c27041d != null) {
                int iM108793c = c27041d.m108793c();
                int iM108802c = 0;
                for (int i14 = this.f101857d + 1; i14 > 0 && iM108802c < 2; i14--) {
                    C27041d c27041d2 = this.f101855b[i14].m108821d()[i13];
                    if (c27041d2 != null) {
                        iM108802c = m108802c(iM108793c, iM108802c, c27041d2);
                        if (!c27041d2.m108797g()) {
                            i12++;
                        }
                    }
                }
            }
        }
        return i12;
    }

    /* renamed from: j */
    public int m108810j() {
        return this.f101857d;
    }

    /* renamed from: k */
    public int m108811k() {
        return this.f101854a.m108774b();
    }

    /* renamed from: l */
    public int m108812l() {
        return this.f101854a.m108775c();
    }

    /* renamed from: m */
    public C27040c m108813m() {
        return this.f101856c;
    }

    /* renamed from: n */
    public C27043f m108814n(int i11) {
        return this.f101855b[i11];
    }

    /* renamed from: o */
    public C27043f[] m108815o() {
        m108803a(this.f101855b[0]);
        m108803a(this.f101855b[this.f101857d + 1]);
        int i11 = 928;
        while (true) {
            int iM108804d = m108804d();
            if (iM108804d <= 0 || iM108804d >= i11) {
                break;
            }
            i11 = iM108804d;
        }
        return this.f101855b;
    }

    /* renamed from: p */
    public void m108816p(C27040c c27040c) {
        this.f101856c = c27040c;
    }

    /* renamed from: q */
    public void m108817q(int i11, C27043f c27043f) {
        this.f101855b[i11] = c27043f;
    }

    public String toString() {
        C27043f[] c27043fArr = this.f101855b;
        C27043f c27043f = c27043fArr[0];
        if (c27043f == null) {
            c27043f = c27043fArr[this.f101857d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i11 = 0; i11 < c27043f.m108821d().length; i11++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i11));
                for (int i12 = 0; i12 < this.f101857d + 2; i12++) {
                    C27043f c27043f2 = this.f101855b[i12];
                    if (c27043f2 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        C27041d c27041d = c27043f2.m108821d()[i11];
                        if (c27041d == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(c27041d.m108793c()), Integer.valueOf(c27041d.m108795e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        formatter.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }

    public C27042e(C27038a c27038a, C27040c c27040c) {
        this.f101854a = c27038a;
        int iM108773a = c27038a.m108773a();
        this.f101857d = iM108773a;
        this.f101856c = c27040c;
        this.f101855b = new C27043f[iM108773a + 2];
    }

    /* renamed from: d */
    public final int m108804d() {
        int iM108806f = m108806f();
        if (iM108806f == 0) {
            return 0;
        }
        for (int i11 = 1; i11 < this.f101857d + 1; i11++) {
            C27041d[] c27041dArrM108821d = this.f101855b[i11].m108821d();
            for (int i12 = 0; i12 < c27041dArrM108821d.length; i12++) {
                C27041d c27041d = c27041dArrM108821d[i12];
                if (c27041d != null && !c27041d.m108797g()) {
                    m108805e(i11, i12, c27041dArrM108821d);
                }
            }
        }
        return iM108806f;
    }

    /* renamed from: f */
    public final int m108806f() {
        m108807g();
        return m108808h() + m108809i();
    }
}
