package p004a3;

import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC0058a {

    /* renamed from: a */
    public static final int f194a = 10;

    /* renamed from: b */
    public static final boolean f195b = false;

    /* renamed from: c */
    public static final boolean f196c = false;

    /* renamed from: d */
    public static final boolean f197d = true;

    /* renamed from: e */
    public static final boolean f198e = true;

    /* renamed from: k */
    public static InterfaceC0061d f204k;

    /* renamed from: f */
    public static final Set<String> f199f = Collections.synchronizedSet(new HashSet());

    /* renamed from: g */
    public static final Set<String> f200g = Collections.synchronizedSet(new HashSet());

    /* renamed from: h */
    public static final Set<String> f201h = Collections.synchronizedSet(new HashSet());

    /* renamed from: i */
    public static final Set<String> f202i = Collections.synchronizedSet(new HashSet());

    /* renamed from: j */
    public static boolean f203j = false;

    /* renamed from: l */
    public static boolean f205l = false;

    /* renamed from: m */
    public static boolean f206m = true;

    /* renamed from: n */
    public static boolean f207n = true;

    /* renamed from: C */
    public static String m182C(C0063f c0063f, Set<String> set, Set<String> set2, Set<String> set3, int i11, boolean z11, boolean z12, boolean z13) {
        return m188I(c0063f, false, false, set, set2, set3, i11, z11, z12, z13, f207n);
    }

    /* renamed from: D */
    public static String m183D(C0063f c0063f, Set<String> set, Set<String> set2, Set<String> set3, int i11, boolean z11, boolean z12, boolean z13, boolean z14) {
        return m188I(c0063f, false, false, set, set2, set3, i11, z11, z12, z13, z14);
    }

    /* renamed from: E */
    public static String m184E(C0063f c0063f, Set<String> set, Set<String> set2, Set<String> set3, boolean z11) {
        return m181B(c0063f, set, set2, set3, 0, z11, f205l);
    }

    /* renamed from: F */
    public static String m185F(C0063f c0063f, Set<String> set, Set<String> set2, Set<String> set3, boolean z11, boolean z12) {
        return m181B(c0063f, set, set2, set3, 0, z11, z12);
    }

    /* renamed from: G */
    public static String m186G(C0063f c0063f, Set<String> set, Set<String> set2, Set<String> set3, boolean z11, boolean z12, boolean z13) {
        return m183D(c0063f, set, set2, set3, 0, z11, z12, f206m, z13);
    }

    /* renamed from: J */
    public static boolean m189J(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: M */
    public static String m192M(String str, String str2) {
        boolean z11 = str != null;
        boolean z12 = str2 != null;
        if (!z11 && !z12) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" [");
        if (z11) {
            sb2.append(str);
        }
        if (z12) {
            if (!z11) {
                sb2.append(str2);
            } else if (!str.contains(str2)) {
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(str2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* renamed from: R */
    public static Throwable m197R(Throwable th2, Class<?> cls) {
        return m200U(th2, cls, null, 10);
    }

    /* renamed from: S */
    public static Throwable m198S(Throwable th2, Class<?> cls, int i11) {
        Throwable cause;
        if (th2 == null) {
            return null;
        }
        if (th2.getClass().equals(cls)) {
            return th2;
        }
        if (i11 > 0 && (cause = th2.getCause()) != null) {
            return m198S(cause, cls, i11 - 1);
        }
        return null;
    }

    /* renamed from: U */
    public static Throwable m200U(Throwable th2, Class<?> cls, String str, int i11) {
        Throwable cause;
        if (th2 == null) {
            return null;
        }
        if (!m189J(str) ? !(th2.getClass().equals(cls) && m214h(th2).toLowerCase().contains(str.toLowerCase())) : !th2.getClass().equals(cls)) {
            return th2;
        }
        if (i11 > 0 && (cause = th2.getCause()) != null) {
            return m200U(cause, cls, str, i11 - 1);
        }
        return null;
    }

    /* renamed from: a */
    public static int m206a(StringBuilder sb2, String str, int i11, StackTraceElement stackTraceElement, boolean z11, boolean z12, String str2) {
        if (i11 > 0) {
            if (f204k == null) {
                throw new IllegalArgumentException("Stack trace element serializer not initialized.");
            }
            sb2.append(str2);
            if (i11 == 1) {
                sb2.append(f204k.mo237c(stackTraceElement, z11, z12));
            } else {
                sb2.append(String.format("%s%s ... %d more", f204k.mo236b(stackTraceElement), str, Integer.valueOf(i11 - 1)));
                if (z12) {
                    sb2.append(f204k.mo239e(stackTraceElement));
                }
            }
        }
        return 0;
    }

    /* renamed from: e */
    public static boolean m211e(Throwable th2, Class<?> cls) {
        return m212f(th2, cls, null);
    }

    /* renamed from: z */
    public static String m232z(C0063f c0063f, String str, boolean z11, boolean z12, Set<String> set, Set<String> set2, Set<String> set3, int i11, boolean z13, boolean z14, boolean z15, boolean z16) {
        Set<String> set4;
        Set<String> set5;
        StackTraceElement[] stackTraceElementArrM223q;
        int i12;
        StackTraceElement stackTraceElement;
        StringBuilder sb2 = new StringBuilder();
        if (c0063f == null) {
            return "";
        }
        String strM242b = c0063f.m242b();
        if (i11 > 0) {
            stackTraceElementArrM223q = m222p(c0063f, i11);
            set4 = set;
            set5 = set3;
        } else {
            set4 = set;
            set5 = set3;
            stackTraceElementArrM223q = m223q(c0063f, set4, set5);
        }
        StackTraceElement[] stackTraceElementArr = stackTraceElementArrM223q;
        String strM243c = c0063f.m243c();
        if (m189J(strM243c)) {
            strM243c = c0063f.m243c();
        }
        if (z11) {
            sb2.append(System.lineSeparator());
            sb2.append(str);
            sb2.append("Caused by: ");
        } else if (z12) {
            sb2.append(System.lineSeparator());
            sb2.append(str);
            sb2.append("Suppressed: ");
        }
        sb2.append(strM242b);
        if (!m189J(strM243c)) {
            sb2.append(": ");
            sb2.append(strM243c);
        }
        int length = stackTraceElementArr.length;
        int i13 = 0;
        String str2 = null;
        int i14 = 0;
        StackTraceElement stackTraceElement2 = null;
        while (i13 < length) {
            StackTraceElement stackTraceElement3 = stackTraceElementArr[i13];
            String strM218l = m218l(stackTraceElement3.getClassName(), set2);
            if (strM218l == null) {
                i12 = i13;
                String str3 = str2;
                int i15 = i14;
                StackTraceElement stackTraceElement4 = stackTraceElement2;
                int iM206a = m206a(sb2, str3, i15, stackTraceElement4, z15, z14, str);
                sb2.append(System.lineSeparator());
                sb2.append(str);
                sb2.append("\tat ");
                if (f204k == null) {
                    throw new IllegalArgumentException("Stack trace element serializer not initialized.");
                }
                sb2.append(str);
                sb2.append(f204k.mo237c(stackTraceElement3, z15, z14));
                stackTraceElement = stackTraceElement4;
                str2 = null;
                i14 = iM206a;
            } else if (strM218l.equals(str2)) {
                i12 = i13;
                str2 = str2;
                stackTraceElement = stackTraceElement2;
                i14++;
            } else {
                i12 = i13;
                stackTraceElement = stackTraceElement3;
                m206a(sb2, str2, i14, stackTraceElement2, z15, z14, str);
                sb2.append(System.lineSeparator());
                sb2.append(str);
                sb2.append("\tat ");
                str2 = strM218l;
                i14 = 1;
            }
            i13 = i12 + 1;
            stackTraceElement2 = stackTraceElement;
        }
        Set<String> set6 = set2;
        m206a(sb2, str2, i14, stackTraceElement2, z15, z14, str);
        C0063f[] c0063fArrM245e = c0063f.m245e();
        if (c0063fArrM245e != null && c0063fArrM245e.length > 0 && z16) {
            int length2 = c0063fArrM245e.length;
            int i16 = 0;
            while (i16 < length2) {
                C0063f[] c0063fArr = c0063fArrM245e;
                sb2.append(m232z(c0063fArr[i16], str + "\t", false, true, set4, set6, set5, i11, z13, z14, z15, z16));
                i16++;
                set4 = set;
                set5 = set3;
                c0063fArrM245e = c0063fArr;
                length2 = length2;
                set6 = set2;
            }
        }
        C0063f c0063fM241a = c0063f.m241a();
        if (c0063fM241a != null && !m213g(strM242b, f202i) && !z13) {
            sb2.append(m232z(c0063fM241a, str, true, false, set, set2, set3, i11, z13, z14, z15, z16));
        }
        return sb2.toString();
    }

    /* renamed from: A */
    public static String m180A(C0063f c0063f, Set<String> set, Set<String> set2, Set<String> set3) {
        return m181B(c0063f, set, set2, set3, 0, f203j, f205l);
    }

    /* renamed from: B */
    public static String m181B(C0063f c0063f, Set<String> set, Set<String> set2, Set<String> set3, int i11, boolean z11, boolean z12) {
        return m182C(c0063f, set, set2, set3, i11, z11, z12, f206m);
    }

    /* renamed from: H */
    public static String m187H(C0063f c0063f, boolean z11) {
        return m181B(c0063f, f199f, f200g, f201h, 0, z11, f205l);
    }

    /* renamed from: I */
    public static String m188I(C0063f c0063f, boolean z11, boolean z12, Set<String> set, Set<String> set2, Set<String> set3, int i11, boolean z13, boolean z14, boolean z15, boolean z16) {
        return m232z(c0063f, "", z11, z12, set, set2, set3, i11, z13, z14, z15, z16);
    }

    /* renamed from: K */
    public static boolean m190K() {
        return f205l;
    }

    /* renamed from: L */
    public static String m191L(Class<?> cls) {
        String string;
        int iLastIndexOf;
        if (cls == null) {
            return null;
        }
        try {
            URL resource = cls.getClassLoader().getResource(cls.getName().replace('.', '/') + ".class");
            if (resource == null || (iLastIndexOf = (string = resource.toString()).lastIndexOf(33)) <= 0) {
                return null;
            }
            String strSubstring = string.substring(0, iLastIndexOf);
            int iLastIndexOf2 = strSubstring.lastIndexOf(47);
            if (iLastIndexOf2 > 0) {
                strSubstring = strSubstring.substring(iLastIndexOf2 + 1);
            }
            int iLastIndexOf3 = strSubstring.lastIndexOf(92);
            return iLastIndexOf3 > 0 ? strSubstring.substring(iLastIndexOf3 + 1) : strSubstring;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: N */
    public static String m193N(String str) {
        int iLastIndexOf;
        return (str != null && (iLastIndexOf = str.lastIndexOf(C3734b.f7400h)) >= 0) ? str.substring(0, iLastIndexOf) : "";
    }

    /* renamed from: O */
    public static void m194O(String str) {
        f200g.add(str);
    }

    /* renamed from: P */
    public static void m195P(String str, boolean z11) {
        f201h.add(str);
        if (z11) {
            f202i.add(str);
        }
    }

    /* renamed from: Q */
    public static void m196Q(String str) {
        f199f.add(str);
    }

    /* renamed from: T */
    public static Throwable m199T(Throwable th2, Class<?> cls, String str) {
        return m200U(th2, cls, str, 10);
    }

    /* renamed from: V */
    public static void m201V(boolean z11) {
        f203j = z11;
    }

    /* renamed from: W */
    public static void m202W(boolean z11) {
        f206m = z11;
    }

    /* renamed from: X */
    public static void m203X(boolean z11) {
        f205l = z11;
    }

    /* renamed from: Y */
    public static void m204Y(boolean z11) {
        f207n = z11;
    }

    /* renamed from: Z */
    public static void m205Z(InterfaceC0061d interfaceC0061d) {
        f204k = interfaceC0061d;
    }

    /* renamed from: b */
    public static void m208b() {
        f200g.clear();
    }

    /* renamed from: c */
    public static void m209c() {
        f201h.clear();
        f202i.clear();
    }

    /* renamed from: d */
    public static void m210d() {
        f199f.clear();
    }

    /* renamed from: f */
    public static boolean m212f(Throwable th2, Class<?> cls, String str) {
        return m200U(th2, cls, str, 10) != null;
    }

    /* renamed from: h */
    public static String m214h(Throwable th2) {
        StringBuilder sb2 = new StringBuilder();
        m215i(th2, sb2);
        return sb2.toString();
    }

    /* renamed from: i */
    public static void m215i(Throwable th2, StringBuilder sb2) {
        if (th2 != null) {
            String message = th2.getMessage();
            if (!m189J(message)) {
                if (sb2.length() != 0) {
                    sb2.append(System.lineSeparator());
                    sb2.append(" - Caused by: ");
                }
                sb2.append(message);
            }
            m215i(th2.getCause(), sb2);
        }
    }

    /* renamed from: j */
    public static Throwable m216j(Throwable th2) {
        return m217k(th2, 10);
    }

    /* renamed from: k */
    public static Throwable m217k(Throwable th2, int i11) {
        Throwable cause;
        if (th2 == null) {
            return null;
        }
        return (i11 > 0 && (cause = th2.getCause()) != null) ? m217k(cause, i11 - 1) : th2;
    }

    /* renamed from: m */
    public static boolean m219m() {
        return f203j;
    }

    /* renamed from: n */
    public static boolean m220n() {
        return f206m;
    }

    /* renamed from: o */
    public static boolean m221o() {
        return f207n;
    }

    /* renamed from: p */
    public static StackTraceElement[] m222p(C0063f c0063f, int i11) {
        ArrayList arrayList = new ArrayList();
        if (c0063f != null) {
            C0062e[] c0062eArrM244d = c0063f.m244d();
            for (int i12 = 0; i12 < c0062eArrM244d.length && i12 < i11; i12++) {
                arrayList.add(c0062eArrM244d[i12].m240a());
            }
        }
        return (StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]);
    }

    /* renamed from: q */
    public static StackTraceElement[] m223q(C0063f c0063f, Set<String> set, Set<String> set2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (c0063f != null) {
            for (C0062e c0062e : c0063f.m244d()) {
                String className = c0062e.m240a().getClassName();
                if (!m189J(className)) {
                    if (m213g(className, set)) {
                        arrayList.addAll(arrayList2);
                        arrayList.add(c0062e.m240a());
                    } else if (!m213g(className, set2)) {
                        arrayList2.add(c0062e.m240a());
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(arrayList2);
        }
        return (StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]);
    }

    /* renamed from: r */
    public static InterfaceC0061d m224r() {
        return f204k;
    }

    /* renamed from: s */
    public static String m225s(C0063f c0063f) {
        return m181B(c0063f, f199f, f200g, f201h, 0, f203j, f205l);
    }

    /* renamed from: t */
    public static String m226t(C0063f c0063f, int i11) {
        return m181B(c0063f, new HashSet(), new HashSet(), new HashSet(), i11, f203j, f205l);
    }

    /* renamed from: u */
    public static String m227u(C0063f c0063f, int i11, boolean z11) {
        return m181B(c0063f, new HashSet(), new HashSet(), new HashSet(), i11, z11, f205l);
    }

    /* renamed from: v */
    public static String m228v(C0063f c0063f, int i11, boolean z11, boolean z12) {
        return m181B(c0063f, new HashSet(), new HashSet(), new HashSet(), i11, z11, z12);
    }

    /* renamed from: w */
    public static String m229w(C0063f c0063f, int i11, boolean z11, boolean z12, boolean z13) {
        return m183D(c0063f, new HashSet(), new HashSet(), new HashSet(), i11, z11, z12, f206m, z13);
    }

    /* renamed from: a0 */
    public static String m207a0(InterfaceC0060c interfaceC0060c, Class<?> cls, String str) {
        try {
            Package r02 = cls.getPackage();
            if (r02 != null) {
                return r02.getImplementationVersion();
            }
            Package packageMo234a = interfaceC0060c.mo234a(cls.getClassLoader(), str);
            if (packageMo234a != null) {
                return packageMo234a.getImplementationVersion();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: g */
    public static boolean m213g(String str, Set<String> set) {
        if (m218l(str, set) != null) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public static String m218l(String str, Set<String> set) {
        for (String str2 : set) {
            if (str.startsWith(str2)) {
                return str2;
            }
        }
        return null;
    }

    /* renamed from: x */
    public static String m230x(C0063f c0063f, String str) {
        return m181B(c0063f, Collections.singleton(str), new HashSet(), new HashSet(), 0, f203j, f205l);
    }

    /* renamed from: y */
    public static String m231y(C0063f c0063f, String str, String str2) {
        return m181B(c0063f, Collections.singleton(str), Collections.singleton(str2), new HashSet(), 0, f203j, f205l);
    }
}
