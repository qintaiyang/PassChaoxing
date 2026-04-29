package kotlin;

import j50.InterfaceC35063f;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36661c;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "UnsignedKt")
/* renamed from: kotlin.j2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35633j2 {
    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: c */
    public static final int m144212c(float f11) {
        return m144210a(f11);
    }

    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: d */
    public static final long m144213d(float f11) {
        return m144211b(f11);
    }

    @InterfaceC36762y0
    /* renamed from: f */
    public static final int m144215f(int i11, int i12) {
        return C36649t1.m149667j((int) ((i11 & 4294967295L) / (i12 & 4294967295L)));
    }

    @InterfaceC36762y0
    /* renamed from: g */
    public static final int m144216g(int i11, int i12) {
        return C36649t1.m149667j((int) ((i11 & 4294967295L) % (i12 & 4294967295L)));
    }

    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: j */
    public static final long m144219j(int i11) {
        return i11 & 4294967295L;
    }

    @InterfaceC35063f
    /* renamed from: k */
    public static final String m144220k(int i11) {
        return String.valueOf(i11 & 4294967295L);
    }

    @InterfaceC35063f
    /* renamed from: l */
    public static final String m144221l(int i11, int i12) {
        return m144229t(i11 & 4294967295L, i12);
    }

    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: m */
    public static final long m144222m(int i11) {
        return C36760x1.m150955j(i11 & 4294967295L);
    }

    @InterfaceC36762y0
    /* renamed from: e */
    public static final int m144214e(int i11, int i12) {
        return C35645f0.m144280t(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE);
    }

    @InterfaceC36762y0
    /* renamed from: n */
    public static final int m144223n(long j11, long j12) {
        return C35645f0.m144281u(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE);
    }

    @InterfaceC36762y0
    /* renamed from: o */
    public static final long m144224o(long j11, long j12) {
        if (j12 < 0) {
            return Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) < 0 ? C36760x1.m150955j(0L) : C36760x1.m150955j(1L);
        }
        if (j11 >= 0) {
            return C36760x1.m150955j(j11 / j12);
        }
        long j13 = ((j11 >>> 1) / j12) << 1;
        return C36760x1.m150955j(j13 + (Long.compare(C36760x1.m150955j(j11 - (j13 * j12)) ^ Long.MIN_VALUE, C36760x1.m150955j(j12) ^ Long.MIN_VALUE) < 0 ? 0 : 1));
    }

    @InterfaceC36762y0
    /* renamed from: p */
    public static final long m144225p(long j11, long j12) {
        if (j12 < 0) {
            return Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) < 0 ? j11 : C36760x1.m150955j(j11 - j12);
        }
        if (j11 >= 0) {
            return C36760x1.m150955j(j11 % j12);
        }
        long j13 = j11 - ((((j11 >>> 1) / j12) << 1) * j12);
        if (Long.compare(C36760x1.m150955j(j13) ^ Long.MIN_VALUE, C36760x1.m150955j(j12) ^ Long.MIN_VALUE) < 0) {
            j12 = 0;
        }
        return C36760x1.m150955j(j13 - j12);
    }

    @InterfaceC36762y0
    /* renamed from: q */
    public static final double m144226q(long j11) {
        return ((j11 >>> 11) * 2048) + (j11 & 2047);
    }

    @InterfaceC35063f
    /* renamed from: s */
    public static final String m144228s(long j11) {
        return m144229t(j11, 10);
    }

    @NotNull
    /* renamed from: t */
    public static final String m144229t(long j11, int i11) {
        if (j11 >= 0) {
            String string = Long.toString(j11, C36661c.m149711a(i11));
            C35645f0.m144275o(string, "toString(...)");
            return string;
        }
        long j12 = i11;
        long j13 = ((j11 >>> 1) / j12) << 1;
        long j14 = j11 - (j13 * j12);
        if (j14 >= j12) {
            j14 -= j12;
            j13++;
        }
        StringBuilder sb2 = new StringBuilder();
        String string2 = Long.toString(j13, C36661c.m149711a(i11));
        C35645f0.m144275o(string2, "toString(...)");
        sb2.append(string2);
        String string3 = Long.toString(j14, C36661c.m149711a(i11));
        C35645f0.m144275o(string3, "toString(...)");
        sb2.append(string3);
        return sb2.toString();
    }

    @InterfaceC36762y0
    /* renamed from: a */
    public static final int m144210a(double d11) {
        if (Double.isNaN(d11) || d11 <= m144217h(0)) {
            return 0;
        }
        if (d11 >= m144217h(-1)) {
            return -1;
        }
        if (d11 <= 2.147483647E9d) {
            return C36649t1.m149667j((int) d11);
        }
        return C36649t1.m149667j(C36649t1.m149667j((int) (d11 - Integer.MAX_VALUE)) + C36649t1.m149667j(Integer.MAX_VALUE));
    }

    @InterfaceC36762y0
    /* renamed from: b */
    public static final long m144211b(double d11) {
        if (Double.isNaN(d11) || d11 <= m144226q(0L)) {
            return 0L;
        }
        if (d11 >= m144226q(-1L)) {
            return -1L;
        }
        if (d11 < 9.223372036854776E18d) {
            return C36760x1.m150955j((long) d11);
        }
        return C36760x1.m150955j(C36760x1.m150955j((long) (d11 - 9.223372036854776E18d)) - Long.MIN_VALUE);
    }

    @InterfaceC36762y0
    /* renamed from: h */
    public static final double m144217h(int i11) {
        return (Integer.MAX_VALUE & i11) + (((i11 >>> 31) << 30) * 2);
    }

    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: i */
    public static final float m144218i(int i11) {
        return (float) m144217h(i11);
    }

    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: r */
    public static final float m144227r(long j11) {
        return (float) m144226q(j11);
    }
}
