package com.google.zxing.pdf417.decoder;

import java.util.Formatter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.pdf417.decoder.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27043f {

    /* renamed from: c */
    public static final int f101858c = 5;

    /* renamed from: a */
    public final C27040c f101859a;

    /* renamed from: b */
    public final C27041d[] f101860b;

    /* renamed from: a */
    public final C27040c m108818a() {
        return this.f101859a;
    }

    /* renamed from: b */
    public final C27041d m108819b(int i11) {
        return this.f101860b[m108822e(i11)];
    }

    /* renamed from: d */
    public final C27041d[] m108821d() {
        return this.f101860b;
    }

    /* renamed from: e */
    public final int m108822e(int i11) {
        return i11 - this.f101859a.m108788g();
    }

    /* renamed from: f */
    public final void m108823f(int i11, C27041d c27041d) {
        this.f101860b[m108822e(i11)] = c27041d;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i11 = 0;
            for (C27041d c27041d : this.f101860b) {
                if (c27041d == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i11));
                    i11++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i11), Integer.valueOf(c27041d.m108793c()), Integer.valueOf(c27041d.m108795e()));
                    i11++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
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

    public C27043f(C27040c c27040c) {
        this.f101859a = new C27040c(c27040c);
        this.f101860b = new C27041d[(c27040c.m108786e() - c27040c.m108788g()) + 1];
    }

    /* renamed from: c */
    public final C27041d m108820c(int i11) {
        C27041d c27041d;
        C27041d c27041d2;
        C27041d c27041dM108819b = m108819b(i11);
        if (c27041dM108819b != null) {
            return c27041dM108819b;
        }
        for (int i12 = 1; i12 < 5; i12++) {
            int iM108822e = m108822e(i11) - i12;
            if (iM108822e >= 0 && (c27041d2 = this.f101860b[iM108822e]) != null) {
                return c27041d2;
            }
            int iM108822e2 = m108822e(i11) + i12;
            C27041d[] c27041dArr = this.f101860b;
            if (iM108822e2 < c27041dArr.length && (c27041d = c27041dArr[iM108822e2]) != null) {
                return c27041d;
            }
        }
        return null;
    }
}
