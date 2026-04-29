package junit.framework;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: junit.framework.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35211a {
    /* renamed from: C */
    public static void m140046C(Object obj, Object obj2) {
        m140047D(null, obj, obj2);
    }

    /* renamed from: F */
    public static void m140049F(boolean z11) {
        m140048E(null, z11);
    }

    /* renamed from: G */
    public static void m140050G() {
        m140051H(null);
    }

    /* renamed from: a */
    public static void m140056a(byte b11, byte b12) {
        m140063h(null, b11, b12);
    }

    /* renamed from: b */
    public static void m140057b(char c11, char c12) {
        m140064i(null, c11, c12);
    }

    /* renamed from: c */
    public static void m140058c(double d11, double d12, double d13) {
        m140065j(null, d11, d12, d13);
    }

    /* renamed from: d */
    public static void m140059d(float f11, float f12, float f13) {
        m140066k(null, f11, f12, f13);
    }

    /* renamed from: e */
    public static void m140060e(int i11, int i12) {
        m140067l(null, i11, i12);
    }

    /* renamed from: f */
    public static void m140061f(long j11, long j12) {
        m140068m(null, j11, j12);
    }

    /* renamed from: g */
    public static void m140062g(Object obj, Object obj2) {
        m140069n(null, obj, obj2);
    }

    /* renamed from: o */
    public static void m140070o(String str, String str2) {
        m140071p(null, str, str2);
    }

    /* renamed from: s */
    public static void m140074s(short s11, short s12) {
        m140072q(null, s11, s12);
    }

    /* renamed from: t */
    public static void m140075t(boolean z11, boolean z12) {
        m140073r(null, z11, z12);
    }

    /* renamed from: v */
    public static void m140077v(boolean z11) {
        m140076u(null, z11);
    }

    /* renamed from: w */
    public static void m140078w(Object obj) {
        m140079x(null, obj);
    }

    /* renamed from: y */
    public static void m140080y(Object obj, Object obj2) {
        m140081z(null, obj, obj2);
    }

    /* renamed from: A */
    public static void m140044A(Object obj) {
        if (obj != null) {
            m140045B("Expected: <null> but was: " + obj.toString(), obj);
        }
    }

    /* renamed from: B */
    public static void m140045B(String str, Object obj) {
        m140048E(str, obj == null);
    }

    /* renamed from: D */
    public static void m140047D(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            return;
        }
        m140053J(str, obj, obj2);
    }

    /* renamed from: E */
    public static void m140048E(String str, boolean z11) {
        if (z11) {
            return;
        }
        m140051H(str);
    }

    /* renamed from: H */
    public static void m140051H(String str) {
        if (str != null) {
            throw new AssertionFailedError(str);
        }
        throw new AssertionFailedError();
    }

    /* renamed from: J */
    public static void m140053J(String str, Object obj, Object obj2) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        m140051H(str2 + "expected same:<" + obj + "> was not:<" + obj2 + ">");
    }

    /* renamed from: K */
    public static void m140054K(String str) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        m140051H(str2 + "expected not same");
    }

    /* renamed from: L */
    public static String m140055L(String str, Object obj, Object obj2) {
        String str2;
        if (str == null || str.length() <= 0) {
            str2 = "";
        } else {
            str2 = str + " ";
        }
        return str2 + "expected:<" + obj + "> but was:<" + obj2 + ">";
    }

    /* renamed from: n */
    public static void m140069n(String str, Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return;
        }
        if (obj == null || !obj.equals(obj2)) {
            m140052I(str, obj, obj2);
        }
    }

    /* renamed from: p */
    public static void m140071p(String str, String str2, String str3) {
        if (str2 == null && str3 == null) {
            return;
        }
        if (str2 == null || !str2.equals(str3)) {
            if (str == null) {
                str = "";
            }
            throw new ComparisonFailure(str, str2, str3);
        }
    }

    /* renamed from: u */
    public static void m140076u(String str, boolean z11) {
        m140048E(str, !z11);
    }

    /* renamed from: x */
    public static void m140079x(String str, Object obj) {
        m140048E(str, obj != null);
    }

    /* renamed from: z */
    public static void m140081z(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            m140054K(str);
        }
    }

    /* renamed from: I */
    public static void m140052I(String str, Object obj, Object obj2) {
        m140051H(m140055L(str, obj, obj2));
    }

    /* renamed from: h */
    public static void m140063h(String str, byte b11, byte b12) {
        m140069n(str, Byte.valueOf(b11), Byte.valueOf(b12));
    }

    /* renamed from: i */
    public static void m140064i(String str, char c11, char c12) {
        m140069n(str, Character.valueOf(c11), Character.valueOf(c12));
    }

    /* renamed from: j */
    public static void m140065j(String str, double d11, double d12, double d13) {
        if (Double.compare(d11, d12) != 0 && Math.abs(d11 - d12) > d13) {
            m140052I(str, Double.valueOf(d11), Double.valueOf(d12));
        }
    }

    /* renamed from: k */
    public static void m140066k(String str, float f11, float f12, float f13) {
        if (Float.compare(f11, f12) != 0 && Math.abs(f11 - f12) > f13) {
            m140052I(str, Float.valueOf(f11), Float.valueOf(f12));
        }
    }

    /* renamed from: l */
    public static void m140067l(String str, int i11, int i12) {
        m140069n(str, Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* renamed from: m */
    public static void m140068m(String str, long j11, long j12) {
        m140069n(str, Long.valueOf(j11), Long.valueOf(j12));
    }

    /* renamed from: q */
    public static void m140072q(String str, short s11, short s12) {
        m140069n(str, Short.valueOf(s11), Short.valueOf(s12));
    }

    /* renamed from: r */
    public static void m140073r(String str, boolean z11, boolean z12) {
        m140069n(str, Boolean.valueOf(z11), Boolean.valueOf(z12));
    }
}
