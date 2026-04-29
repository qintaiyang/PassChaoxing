package kotlin.jvm.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.InterfaceC36764z;
import q50.InterfaceC39199a;
import q50.InterfaceC39200b;
import q50.InterfaceC39201c;
import q50.InterfaceC39202d;
import q50.InterfaceC39203e;
import q50.InterfaceC39204f;
import q50.InterfaceC39205g;
import q50.InterfaceC39206h;
import q50.InterfaceC39207i;
import q50.InterfaceC39208j;
import q50.InterfaceC39209k;
import q50.InterfaceC39210l;
import q50.InterfaceC39211m;
import q50.InterfaceC39212n;
import q50.InterfaceC39213o;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import q50.InterfaceC39216r;
import q50.InterfaceC39217s;
import q50.InterfaceC39218t;
import q50.InterfaceC39219u;
import q50.InterfaceC39220v;
import q50.InterfaceC39221w;
import r50.InterfaceC39452a;
import r50.InterfaceC39453b;
import r50.InterfaceC39454c;
import r50.InterfaceC39455d;
import r50.InterfaceC39456e;
import r50.InterfaceC39457f;
import r50.InterfaceC39458g;
import r50.InterfaceC39459h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35679w0 {
    /* renamed from: A */
    public static int m144456A(Object obj) {
        if (obj instanceof InterfaceC35637b0) {
            return ((InterfaceC35637b0) obj).getArity();
        }
        if (obj instanceof InterfaceC39199a) {
            return 0;
        }
        if (obj instanceof InterfaceC39210l) {
            return 1;
        }
        if (obj instanceof InterfaceC39214p) {
            return 2;
        }
        if (obj instanceof InterfaceC39215q) {
            return 3;
        }
        if (obj instanceof InterfaceC39216r) {
            return 4;
        }
        if (obj instanceof InterfaceC39217s) {
            return 5;
        }
        if (obj instanceof InterfaceC39218t) {
            return 6;
        }
        if (obj instanceof InterfaceC39219u) {
            return 7;
        }
        if (obj instanceof InterfaceC39220v) {
            return 8;
        }
        if (obj instanceof InterfaceC39221w) {
            return 9;
        }
        if (obj instanceof InterfaceC39200b) {
            return 10;
        }
        if (obj instanceof InterfaceC39201c) {
            return 11;
        }
        if (obj instanceof InterfaceC39202d) {
            return 12;
        }
        if (obj instanceof InterfaceC39203e) {
            return 13;
        }
        if (obj instanceof InterfaceC39204f) {
            return 14;
        }
        if (obj instanceof InterfaceC39205g) {
            return 15;
        }
        if (obj instanceof InterfaceC39206h) {
            return 16;
        }
        if (obj instanceof InterfaceC39207i) {
            return 17;
        }
        if (obj instanceof InterfaceC39208j) {
            return 18;
        }
        if (obj instanceof InterfaceC39209k) {
            return 19;
        }
        if (obj instanceof InterfaceC39211m) {
            return 20;
        }
        if (obj instanceof InterfaceC39212n) {
            return 21;
        }
        return obj instanceof InterfaceC39213o ? 22 : -1;
    }

    /* renamed from: B */
    public static boolean m144457B(Object obj, int i11) {
        return (obj instanceof InterfaceC36764z) && m144456A(obj) == i11;
    }

    /* renamed from: C */
    public static boolean m144458C(Object obj) {
        if (obj instanceof Collection) {
            return !(obj instanceof InterfaceC39452a) || (obj instanceof InterfaceC39453b);
        }
        return false;
    }

    /* renamed from: D */
    public static boolean m144459D(Object obj) {
        if (obj instanceof Iterable) {
            return !(obj instanceof InterfaceC39452a) || (obj instanceof InterfaceC39454c);
        }
        return false;
    }

    /* renamed from: E */
    public static boolean m144460E(Object obj) {
        if (obj instanceof Iterator) {
            return !(obj instanceof InterfaceC39452a) || (obj instanceof InterfaceC39455d);
        }
        return false;
    }

    /* renamed from: F */
    public static boolean m144461F(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof InterfaceC39452a) || (obj instanceof InterfaceC39456e);
        }
        return false;
    }

    /* renamed from: G */
    public static boolean m144462G(Object obj) {
        if (obj instanceof ListIterator) {
            return !(obj instanceof InterfaceC39452a) || (obj instanceof InterfaceC39457f);
        }
        return false;
    }

    /* renamed from: H */
    public static boolean m144463H(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof InterfaceC39452a) || (obj instanceof InterfaceC39458g);
        }
        return false;
    }

    /* renamed from: I */
    public static boolean m144464I(Object obj) {
        if (obj instanceof Map.Entry) {
            return !(obj instanceof InterfaceC39452a) || (obj instanceof InterfaceC39458g.a);
        }
        return false;
    }

    /* renamed from: J */
    public static boolean m144465J(Object obj) {
        if (obj instanceof Set) {
            return !(obj instanceof InterfaceC39452a) || (obj instanceof InterfaceC39459h);
        }
        return false;
    }

    /* renamed from: K */
    public static <T extends Throwable> T m144466K(T t11) {
        return (T) C35645f0.m144243B(t11, C35679w0.class.getName());
    }

    /* renamed from: M */
    public static void m144468M(Object obj, String str) {
        m144469N((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    /* renamed from: N */
    public static void m144469N(String str) {
        throw m144467L(new ClassCastException(str));
    }

    /* renamed from: a */
    public static Collection m144470a(Object obj) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39453b)) {
            m144468M(obj, "kotlin.collections.MutableCollection");
        }
        return m144488s(obj);
    }

    /* renamed from: b */
    public static Collection m144471b(Object obj, String str) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39453b)) {
            m144469N(str);
        }
        return m144488s(obj);
    }

    /* renamed from: c */
    public static Iterable m144472c(Object obj) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39454c)) {
            m144468M(obj, "kotlin.collections.MutableIterable");
        }
        return m144489t(obj);
    }

    /* renamed from: d */
    public static Iterable m144473d(Object obj, String str) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39454c)) {
            m144469N(str);
        }
        return m144489t(obj);
    }

    /* renamed from: e */
    public static Iterator m144474e(Object obj) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39455d)) {
            m144468M(obj, "kotlin.collections.MutableIterator");
        }
        return m144490u(obj);
    }

    /* renamed from: f */
    public static Iterator m144475f(Object obj, String str) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39455d)) {
            m144469N(str);
        }
        return m144490u(obj);
    }

    /* renamed from: g */
    public static List m144476g(Object obj) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39456e)) {
            m144468M(obj, "kotlin.collections.MutableList");
        }
        return m144491v(obj);
    }

    /* renamed from: h */
    public static List m144477h(Object obj, String str) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39456e)) {
            m144469N(str);
        }
        return m144491v(obj);
    }

    /* renamed from: i */
    public static ListIterator m144478i(Object obj) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39457f)) {
            m144468M(obj, "kotlin.collections.MutableListIterator");
        }
        return m144492w(obj);
    }

    /* renamed from: j */
    public static ListIterator m144479j(Object obj, String str) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39457f)) {
            m144469N(str);
        }
        return m144492w(obj);
    }

    /* renamed from: k */
    public static Map m144480k(Object obj) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39458g)) {
            m144468M(obj, "kotlin.collections.MutableMap");
        }
        return m144493x(obj);
    }

    /* renamed from: l */
    public static Map m144481l(Object obj, String str) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39458g)) {
            m144469N(str);
        }
        return m144493x(obj);
    }

    /* renamed from: m */
    public static Map.Entry m144482m(Object obj) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39458g.a)) {
            m144468M(obj, "kotlin.collections.MutableMap.MutableEntry");
        }
        return m144494y(obj);
    }

    /* renamed from: n */
    public static Map.Entry m144483n(Object obj, String str) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39458g.a)) {
            m144469N(str);
        }
        return m144494y(obj);
    }

    /* renamed from: o */
    public static Set m144484o(Object obj) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39459h)) {
            m144468M(obj, "kotlin.collections.MutableSet");
        }
        return m144495z(obj);
    }

    /* renamed from: p */
    public static Set m144485p(Object obj, String str) {
        if ((obj instanceof InterfaceC39452a) && !(obj instanceof InterfaceC39459h)) {
            m144469N(str);
        }
        return m144495z(obj);
    }

    /* renamed from: q */
    public static Object m144486q(Object obj, int i11) {
        if (obj != null && !m144457B(obj, i11)) {
            m144468M(obj, "kotlin.jvm.functions.Function" + i11);
        }
        return obj;
    }

    /* renamed from: r */
    public static Object m144487r(Object obj, int i11, String str) {
        if (obj != null && !m144457B(obj, i11)) {
            m144469N(str);
        }
        return obj;
    }

    /* renamed from: s */
    public static Collection m144488s(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e11) {
            throw m144467L(e11);
        }
    }

    /* renamed from: t */
    public static Iterable m144489t(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e11) {
            throw m144467L(e11);
        }
    }

    /* renamed from: u */
    public static Iterator m144490u(Object obj) {
        try {
            return (Iterator) obj;
        } catch (ClassCastException e11) {
            throw m144467L(e11);
        }
    }

    /* renamed from: v */
    public static List m144491v(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e11) {
            throw m144467L(e11);
        }
    }

    /* renamed from: w */
    public static ListIterator m144492w(Object obj) {
        try {
            return (ListIterator) obj;
        } catch (ClassCastException e11) {
            throw m144467L(e11);
        }
    }

    /* renamed from: x */
    public static Map m144493x(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e11) {
            throw m144467L(e11);
        }
    }

    /* renamed from: y */
    public static Map.Entry m144494y(Object obj) {
        try {
            return (Map.Entry) obj;
        } catch (ClassCastException e11) {
            throw m144467L(e11);
        }
    }

    /* renamed from: z */
    public static Set m144495z(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e11) {
            throw m144467L(e11);
        }
    }

    /* renamed from: L */
    public static ClassCastException m144467L(ClassCastException classCastException) {
        throw ((ClassCastException) m144466K(classCastException));
    }
}
