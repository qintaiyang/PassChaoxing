package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import kotlin.InterfaceC35332b1;
import kotlin.collections.C35340a0;
import kotlin.reflect.C36580t;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC35736g;
import kotlin.reflect.InterfaceC35737h;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.InterfaceC36571k;
import kotlin.reflect.InterfaceC36572l;
import kotlin.reflect.InterfaceC36573m;
import kotlin.reflect.InterfaceC36575o;
import kotlin.reflect.InterfaceC36576p;
import kotlin.reflect.InterfaceC36577q;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.InterfaceC36579s;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.C36565r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35661n0 {

    /* renamed from: a */
    public static final C35663o0 f133678a;

    /* renamed from: b */
    public static final String f133679b = " (Kotlin reflection is not available)";

    /* renamed from: c */
    public static final InterfaceC35725d[] f133680c;

    static {
        C35663o0 c35663o0 = null;
        try {
            c35663o0 = (C35663o0) C36565r.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c35663o0 == null) {
            c35663o0 = new C35663o0();
        }
        f133678a = c35663o0;
        f133680c = new InterfaceC35725d[0];
    }

    /* renamed from: f */
    public static InterfaceC35725d[] m144341f(Class[] clsArr) {
        int length = clsArr.length;
        if (length == 0) {
            return f133680c;
        }
        InterfaceC35725d[] interfaceC35725dArr = new InterfaceC35725d[length];
        for (int i11 = 0; i11 < length; i11++) {
            interfaceC35725dArr[i11] = m144339d(clsArr[i11]);
        }
        return interfaceC35725dArr;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: A */
    public static InterfaceC36578r m144330A(Class cls) {
        return f133678a.mo144382s(m144339d(cls), Collections.EMPTY_LIST, false);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: B */
    public static InterfaceC36578r m144331B(Class cls, C36580t c36580t) {
        return f133678a.mo144382s(m144339d(cls), Collections.singletonList(c36580t), false);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: C */
    public static InterfaceC36578r m144332C(Class cls, C36580t c36580t, C36580t c36580t2) {
        return f133678a.mo144382s(m144339d(cls), Arrays.asList(c36580t, c36580t2), false);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: D */
    public static InterfaceC36578r m144333D(Class cls, C36580t... c36580tArr) {
        return f133678a.mo144382s(m144339d(cls), C35340a0.m141414Uy(c36580tArr), false);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: E */
    public static InterfaceC36578r m144334E(InterfaceC35736g interfaceC35736g) {
        return f133678a.mo144382s(interfaceC35736g, Collections.EMPTY_LIST, false);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: F */
    public static InterfaceC36579s m144335F(Object obj, String str, KVariance kVariance, boolean z11) {
        return f133678a.mo144383t(obj, str, kVariance, z11);
    }

    /* renamed from: a */
    public static InterfaceC35725d m144336a(Class cls) {
        return f133678a.mo144364a(cls);
    }

    /* renamed from: b */
    public static InterfaceC35725d m144337b(Class cls, String str) {
        return f133678a.mo144365b(cls, str);
    }

    /* renamed from: c */
    public static InterfaceC35738i m144338c(FunctionReference functionReference) {
        return f133678a.mo144366c(functionReference);
    }

    /* renamed from: d */
    public static InterfaceC35725d m144339d(Class cls) {
        return f133678a.mo144367d(cls);
    }

    /* renamed from: e */
    public static InterfaceC35725d m144340e(Class cls, String str) {
        return f133678a.mo144368e(cls, str);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: g */
    public static InterfaceC35737h m144342g(Class cls) {
        return f133678a.mo144369f(cls, "");
    }

    /* renamed from: h */
    public static InterfaceC35737h m144343h(Class cls, String str) {
        return f133678a.mo144369f(cls, str);
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: i */
    public static InterfaceC36578r m144344i(InterfaceC36578r interfaceC36578r) {
        return f133678a.mo144370g(interfaceC36578r);
    }

    /* renamed from: j */
    public static InterfaceC36571k m144345j(MutablePropertyReference0 mutablePropertyReference0) {
        return f133678a.mo144371h(mutablePropertyReference0);
    }

    /* renamed from: k */
    public static InterfaceC36572l m144346k(MutablePropertyReference1 mutablePropertyReference1) {
        return f133678a.mo144372i(mutablePropertyReference1);
    }

    /* renamed from: l */
    public static InterfaceC36573m m144347l(MutablePropertyReference2 mutablePropertyReference2) {
        return f133678a.mo144373j(mutablePropertyReference2);
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: m */
    public static InterfaceC36578r m144348m(InterfaceC36578r interfaceC36578r) {
        return f133678a.mo144374k(interfaceC36578r);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: n */
    public static InterfaceC36578r m144349n(Class cls) {
        return f133678a.mo144382s(m144339d(cls), Collections.EMPTY_LIST, true);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: o */
    public static InterfaceC36578r m144350o(Class cls, C36580t c36580t) {
        return f133678a.mo144382s(m144339d(cls), Collections.singletonList(c36580t), true);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: p */
    public static InterfaceC36578r m144351p(Class cls, C36580t c36580t, C36580t c36580t2) {
        return f133678a.mo144382s(m144339d(cls), Arrays.asList(c36580t, c36580t2), true);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: q */
    public static InterfaceC36578r m144352q(Class cls, C36580t... c36580tArr) {
        return f133678a.mo144382s(m144339d(cls), C35340a0.m141414Uy(c36580tArr), true);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: r */
    public static InterfaceC36578r m144353r(InterfaceC35736g interfaceC35736g) {
        return f133678a.mo144382s(interfaceC35736g, Collections.EMPTY_LIST, true);
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: s */
    public static InterfaceC36578r m144354s(InterfaceC36578r interfaceC36578r, InterfaceC36578r interfaceC36578r2) {
        return f133678a.mo144375l(interfaceC36578r, interfaceC36578r2);
    }

    /* renamed from: t */
    public static InterfaceC36575o m144355t(PropertyReference0 propertyReference0) {
        return f133678a.mo144376m(propertyReference0);
    }

    /* renamed from: u */
    public static InterfaceC36576p m144356u(PropertyReference1 propertyReference1) {
        return f133678a.mo144377n(propertyReference1);
    }

    /* renamed from: v */
    public static InterfaceC36577q m144357v(PropertyReference2 propertyReference2) {
        return f133678a.mo144378o(propertyReference2);
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: w */
    public static String m144358w(InterfaceC35637b0 interfaceC35637b0) {
        return f133678a.mo144379p(interfaceC35637b0);
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: x */
    public static String m144359x(Lambda lambda) {
        return f133678a.mo144380q(lambda);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: y */
    public static void m144360y(InterfaceC36579s interfaceC36579s, InterfaceC36578r interfaceC36578r) {
        f133678a.mo144381r(interfaceC36579s, Collections.singletonList(interfaceC36578r));
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: z */
    public static void m144361z(InterfaceC36579s interfaceC36579s, InterfaceC36578r... interfaceC36578rArr) {
        f133678a.mo144381r(interfaceC36579s, C35340a0.m141414Uy(interfaceC36578rArr));
    }
}
