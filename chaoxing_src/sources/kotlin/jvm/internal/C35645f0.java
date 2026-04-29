package kotlin.jvm.internal;

import com.alibaba.android.arouter.utils.C3734b;
import java.util.Arrays;
import kotlin.InterfaceC35332b1;
import kotlin.KotlinNullPointerException;
import kotlin.UninitializedPropertyAccessException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35645f0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: kotlin.jvm.internal.f0$a */
    public static class a {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: d */
    public static boolean m144264d(Double d11, Double d12) {
        return d11 == null ? d12 == null : d12 != null && d11.doubleValue() == d12.doubleValue();
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: f */
    public static boolean m144266f(Float f11, Float f12) {
        return f11 == null ? f12 == null : f12 != null && f11.floatValue() == f12.floatValue();
    }

    /* renamed from: A */
    public static <T extends Throwable> T m144242A(T t11) {
        return (T) m144243B(t11, C35645f0.class.getName());
    }

    /* renamed from: C */
    public static String m144244C(String str, Object obj) {
        return str + obj;
    }

    /* renamed from: D */
    public static void m144245D() {
        throw ((AssertionError) m144242A(new AssertionError()));
    }

    /* renamed from: E */
    public static void m144246E(String str) {
        throw ((AssertionError) m144242A(new AssertionError(str)));
    }

    /* renamed from: F */
    public static void m144247F() {
        throw ((IllegalArgumentException) m144242A(new IllegalArgumentException()));
    }

    /* renamed from: G */
    public static void m144248G(String str) {
        throw ((IllegalArgumentException) m144242A(new IllegalArgumentException(str)));
    }

    /* renamed from: H */
    public static void m144249H() {
        throw ((IllegalStateException) m144242A(new IllegalStateException()));
    }

    /* renamed from: I */
    public static void m144250I(String str) {
        throw ((IllegalStateException) m144242A(new IllegalStateException(str)));
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: J */
    public static void m144251J() {
        throw ((NullPointerException) m144242A(new NullPointerException()));
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: K */
    public static void m144252K(String str) {
        throw ((NullPointerException) m144242A(new NullPointerException(str)));
    }

    /* renamed from: L */
    public static void m144253L() {
        throw ((KotlinNullPointerException) m144242A(new KotlinNullPointerException()));
    }

    /* renamed from: M */
    public static void m144254M(String str) {
        throw ((KotlinNullPointerException) m144242A(new KotlinNullPointerException(str)));
    }

    /* renamed from: N */
    public static void m144255N(String str) {
        throw ((IllegalArgumentException) m144242A(new IllegalArgumentException(m144282v(str))));
    }

    /* renamed from: O */
    public static void m144256O(String str) {
        throw ((NullPointerException) m144242A(new NullPointerException(m144282v(str))));
    }

    /* renamed from: P */
    public static void m144257P() {
        m144258Q("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* renamed from: Q */
    public static void m144258Q(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* renamed from: R */
    public static void m144259R(String str) {
        throw ((UninitializedPropertyAccessException) m144242A(new UninitializedPropertyAccessException(str)));
    }

    /* renamed from: S */
    public static void m144260S(String str) {
        m144259R("lateinit property " + str + " has not been initialized");
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: a */
    public static boolean m144261a(double d11, Double d12) {
        return d12 != null && d11 == d12.doubleValue();
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: b */
    public static boolean m144262b(float f11, Float f12) {
        return f12 != null && f11 == f12.floatValue();
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: c */
    public static boolean m144263c(Double d11, double d12) {
        return d11 != null && d11.doubleValue() == d12;
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: e */
    public static boolean m144265e(Float f11, float f12) {
        return f11 != null && f11.floatValue() == f12;
    }

    /* renamed from: g */
    public static boolean m144267g(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: h */
    public static void m144268h(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m144242A(new IllegalStateException(str + " must not be null")));
    }

    /* renamed from: i */
    public static void m144269i(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) m144242A(new IllegalStateException(str)));
        }
    }

    /* renamed from: j */
    public static void m144270j(Object obj, String str, String str2) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m144242A(new IllegalStateException("Field specified as non-null is null: " + str + C3734b.f7400h + str2)));
    }

    /* renamed from: k */
    public static void m144271k(String str) throws ClassNotFoundException {
        String strReplace = str.replace('/', '.');
        try {
            Class.forName(strReplace);
        } catch (ClassNotFoundException e11) {
            throw ((ClassNotFoundException) m144242A(new ClassNotFoundException("Class " + strReplace + " is not found. Please update the Kotlin runtime to the latest version", e11)));
        }
    }

    /* renamed from: l */
    public static void m144272l(String str, String str2) throws ClassNotFoundException {
        String strReplace = str.replace('/', '.');
        try {
            Class.forName(strReplace);
        } catch (ClassNotFoundException e11) {
            throw ((ClassNotFoundException) m144242A(new ClassNotFoundException("Class " + strReplace + " is not found: this code requires the Kotlin runtime of version at least " + str2, e11)));
        }
    }

    /* renamed from: m */
    public static void m144273m(Object obj) {
        if (obj == null) {
            m144251J();
        }
    }

    /* renamed from: n */
    public static void m144274n(Object obj, String str) {
        if (obj == null) {
            m144252K(str);
        }
    }

    /* renamed from: o */
    public static void m144275o(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m144242A(new NullPointerException(str + " must not be null")));
    }

    /* renamed from: p */
    public static void m144276p(Object obj, String str) {
        if (obj == null) {
            m144256O(str);
        }
    }

    /* renamed from: q */
    public static void m144277q(Object obj, String str) {
        if (obj == null) {
            m144255N(str);
        }
    }

    /* renamed from: r */
    public static void m144278r(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) m144242A(new IllegalStateException(str)));
        }
    }

    /* renamed from: s */
    public static void m144279s(Object obj, String str, String str2) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m144242A(new IllegalStateException("Method specified as non-null returned null: " + str + C3734b.f7400h + str2)));
    }

    /* renamed from: t */
    public static int m144280t(int i11, int i12) {
        if (i11 < i12) {
            return -1;
        }
        return i11 == i12 ? 0 : 1;
    }

    /* renamed from: u */
    public static int m144281u(long j11, long j12) {
        if (j11 < j12) {
            return -1;
        }
        return j11 == j12 ? 0 : 1;
    }

    /* renamed from: B */
    public static <T extends Throwable> T m144243B(T t11, String str) {
        StackTraceElement[] stackTrace = t11.getStackTrace();
        int length = stackTrace.length;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            if (str.equals(stackTrace[i12].getClassName())) {
                i11 = i12;
            }
        }
        t11.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i11 + 1, length));
        return t11;
    }

    /* renamed from: v */
    public static String m144282v(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = C35645f0.class.getName();
        int i11 = 0;
        while (!stackTrace[i11].getClassName().equals(name)) {
            i11++;
        }
        while (stackTrace[i11].getClassName().equals(name)) {
            i11++;
        }
        StackTraceElement stackTraceElement = stackTrace[i11];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + C3734b.f7400h + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    /* renamed from: w */
    public static void m144283w() {
        m144257P();
    }

    /* renamed from: x */
    public static void m144284x(String str) {
        m144258Q(str);
    }

    /* renamed from: y */
    public static void m144285y(int i11, String str) {
        m144257P();
    }

    /* renamed from: z */
    public static void m144286z(int i11, String str, String str2) {
        m144258Q(str2);
    }
}
