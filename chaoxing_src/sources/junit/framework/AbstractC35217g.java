package junit.framework;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: junit.framework.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35217g extends C35211a implements InterfaceC35216f {

    /* renamed from: a */
    public String f133056a;

    public AbstractC35217g() {
        this.f133056a = null;
    }

    @Override // junit.framework.InterfaceC35216f
    public int countTestCases() {
        return 1;
    }

    /* renamed from: M */
    public C35220j m140131M() {
        return new C35220j();
    }

    /* renamed from: N */
    public String m140132N() {
        return this.f133056a;
    }

    /* renamed from: Q */
    public void mo140135Q() throws Throwable {
        Method method;
        m140128x("TestCase.fName cannot be null", this.f133056a);
        try {
            method = getClass().getMethod(this.f133056a, null);
        } catch (NoSuchMethodException unused) {
            m140100H("Method \"" + this.f133056a + "\" not found");
            method = null;
        }
        if (!Modifier.isPublic(method.getModifiers())) {
            m140100H("Method \"" + this.f133056a + "\" should be public");
        }
        try {
            method.invoke(this, null);
        } catch (IllegalAccessException e11) {
            e11.fillInStackTrace();
            throw e11;
        } catch (InvocationTargetException e12) {
            e12.fillInStackTrace();
            throw e12.getTargetException();
        }
    }

    /* renamed from: R */
    public void m140136R(String str) {
        this.f133056a = str;
    }

    public String toString() {
        return m140132N() + "(" + getClass().getName() + ")";
    }

    public AbstractC35217g(String str) {
        this.f133056a = str;
    }

    /* renamed from: A */
    public static void m140093A(Object obj) {
        C35211a.m140044A(obj);
    }

    /* renamed from: B */
    public static void m140094B(String str, Object obj) {
        C35211a.m140045B(str, obj);
    }

    /* renamed from: C */
    public static void m140095C(Object obj, Object obj2) {
        C35211a.m140046C(obj, obj2);
    }

    /* renamed from: D */
    public static void m140096D(String str, Object obj, Object obj2) {
        C35211a.m140047D(str, obj, obj2);
    }

    /* renamed from: E */
    public static void m140097E(String str, boolean z11) {
        C35211a.m140048E(str, z11);
    }

    /* renamed from: F */
    public static void m140098F(boolean z11) {
        C35211a.m140049F(z11);
    }

    /* renamed from: G */
    public static void m140099G() {
        C35211a.m140050G();
    }

    /* renamed from: H */
    public static void m140100H(String str) {
        C35211a.m140051H(str);
    }

    /* renamed from: I */
    public static void m140101I(String str, Object obj, Object obj2) {
        C35211a.m140052I(str, obj, obj2);
    }

    /* renamed from: J */
    public static void m140102J(String str, Object obj, Object obj2) {
        C35211a.m140053J(str, obj, obj2);
    }

    /* renamed from: K */
    public static void m140103K(String str) {
        C35211a.m140054K(str);
    }

    /* renamed from: L */
    public static String m140104L(String str, Object obj, Object obj2) {
        return C35211a.m140055L(str, obj, obj2);
    }

    /* renamed from: a */
    public static void m140105a(byte b11, byte b12) {
        C35211a.m140056a(b11, b12);
    }

    /* renamed from: b */
    public static void m140106b(char c11, char c12) {
        C35211a.m140057b(c11, c12);
    }

    /* renamed from: c */
    public static void m140107c(double d11, double d12, double d13) {
        C35211a.m140058c(d11, d12, d13);
    }

    /* renamed from: d */
    public static void m140108d(float f11, float f12, float f13) {
        C35211a.m140059d(f11, f12, f13);
    }

    /* renamed from: e */
    public static void m140109e(int i11, int i12) {
        C35211a.m140060e(i11, i12);
    }

    /* renamed from: f */
    public static void m140110f(long j11, long j12) {
        C35211a.m140061f(j11, j12);
    }

    /* renamed from: g */
    public static void m140111g(Object obj, Object obj2) {
        C35211a.m140062g(obj, obj2);
    }

    /* renamed from: h */
    public static void m140112h(String str, byte b11, byte b12) {
        C35211a.m140063h(str, b11, b12);
    }

    /* renamed from: i */
    public static void m140113i(String str, char c11, char c12) {
        C35211a.m140064i(str, c11, c12);
    }

    /* renamed from: j */
    public static void m140114j(String str, double d11, double d12, double d13) {
        C35211a.m140065j(str, d11, d12, d13);
    }

    /* renamed from: k */
    public static void m140115k(String str, float f11, float f12, float f13) {
        C35211a.m140066k(str, f11, f12, f13);
    }

    /* renamed from: l */
    public static void m140116l(String str, int i11, int i12) {
        C35211a.m140067l(str, i11, i12);
    }

    /* renamed from: m */
    public static void m140117m(String str, long j11, long j12) {
        C35211a.m140068m(str, j11, j12);
    }

    /* renamed from: n */
    public static void m140118n(String str, Object obj, Object obj2) {
        C35211a.m140069n(str, obj, obj2);
    }

    /* renamed from: o */
    public static void m140119o(String str, String str2) {
        C35211a.m140070o(str, str2);
    }

    /* renamed from: p */
    public static void m140120p(String str, String str2, String str3) {
        C35211a.m140071p(str, str2, str3);
    }

    /* renamed from: q */
    public static void m140121q(String str, short s11, short s12) {
        C35211a.m140072q(str, s11, s12);
    }

    /* renamed from: r */
    public static void m140122r(String str, boolean z11, boolean z12) {
        C35211a.m140073r(str, z11, z12);
    }

    /* renamed from: s */
    public static void m140123s(short s11, short s12) {
        C35211a.m140074s(s11, s12);
    }

    /* renamed from: t */
    public static void m140124t(boolean z11, boolean z12) {
        C35211a.m140075t(z11, z12);
    }

    /* renamed from: u */
    public static void m140125u(String str, boolean z11) {
        C35211a.m140076u(str, z11);
    }

    /* renamed from: v */
    public static void m140126v(boolean z11) {
        C35211a.m140077v(z11);
    }

    /* renamed from: w */
    public static void m140127w(Object obj) {
        C35211a.m140078w(obj);
    }

    /* renamed from: x */
    public static void m140128x(String str, Object obj) {
        C35211a.m140079x(str, obj);
    }

    /* renamed from: y */
    public static void m140129y(Object obj, Object obj2) {
        C35211a.m140080y(obj, obj2);
    }

    /* renamed from: z */
    public static void m140130z(String str, Object obj, Object obj2) {
        C35211a.m140081z(str, obj, obj2);
    }

    /* renamed from: O */
    public C35220j m140133O() {
        C35220j c35220jM140131M = m140131M();
        run(c35220jM140131M);
        return c35220jM140131M;
    }

    /* renamed from: P */
    public void m140134P() throws Throwable {
        m140137S();
        try {
            mo140135Q();
            try {
                m140138T();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                m140138T();
            } catch (Throwable unused) {
            }
        }
        if (th == null) {
        } else {
            throw th;
        }
    }

    @Override // junit.framework.InterfaceC35216f
    public void run(C35220j c35220j) {
        c35220j.run(this);
    }

    /* renamed from: S */
    public void m140137S() throws Exception {
    }

    /* renamed from: T */
    public void m140138T() throws Exception {
    }
}
