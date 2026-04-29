package kotlin.jvm.internal;

import java.util.List;
import kotlin.InterfaceC35332b1;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35663o0 {

    /* renamed from: a */
    public static final String f133686a = "kotlin.jvm.functions.";

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: g */
    public InterfaceC36578r mo144370g(InterfaceC36578r interfaceC36578r) {
        C35685z0 c35685z0 = (C35685z0) interfaceC36578r;
        return new C35685z0(interfaceC36578r.mo144524n(), interfaceC36578r.getArguments(), c35685z0.m144526t(), c35685z0.m144525p() | 2);
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: k */
    public InterfaceC36578r mo144374k(InterfaceC36578r interfaceC36578r) {
        C35685z0 c35685z0 = (C35685z0) interfaceC36578r;
        return new C35685z0(interfaceC36578r.mo144524n(), interfaceC36578r.getArguments(), c35685z0.m144526t(), c35685z0.m144525p() | 4);
    }

    /* renamed from: a */
    public InterfaceC35725d mo144364a(Class cls) {
        return new C35672t(cls);
    }

    /* renamed from: b */
    public InterfaceC35725d mo144365b(Class cls, String str) {
        return new C35672t(cls);
    }

    /* renamed from: d */
    public InterfaceC35725d mo144367d(Class cls) {
        return new C35672t(cls);
    }

    /* renamed from: e */
    public InterfaceC35725d mo144368e(Class cls, String str) {
        return new C35672t(cls);
    }

    /* renamed from: f */
    public InterfaceC35737h mo144369f(Class cls, String str) {
        return new C35657l0(cls, str);
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: l */
    public InterfaceC36578r mo144375l(InterfaceC36578r interfaceC36578r, InterfaceC36578r interfaceC36578r2) {
        return new C35685z0(interfaceC36578r.mo144524n(), interfaceC36578r.getArguments(), interfaceC36578r2, ((C35685z0) interfaceC36578r).m144525p());
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: r */
    public void mo144381r(InterfaceC36579s interfaceC36579s, List<InterfaceC36578r> list) {
        ((C35681x0) interfaceC36579s).m144497b(list);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: s */
    public InterfaceC36578r mo144382s(InterfaceC35736g interfaceC35736g, List<C36580t> list, boolean z11) {
        return new C35685z0(interfaceC35736g, list, z11);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: t */
    public InterfaceC36579s mo144383t(Object obj, String str, KVariance kVariance, boolean z11) {
        return new C35681x0(obj, str, kVariance, z11);
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: p */
    public String mo144379p(InterfaceC35637b0 interfaceC35637b0) {
        String string = interfaceC35637b0.getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith(f133686a)) {
            return string.substring(21);
        }
        return string;
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: q */
    public String mo144380q(Lambda lambda) {
        return mo144379p(lambda);
    }

    /* renamed from: c */
    public InterfaceC35738i mo144366c(FunctionReference functionReference) {
        return functionReference;
    }

    /* renamed from: h */
    public InterfaceC36571k mo144371h(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    /* renamed from: i */
    public InterfaceC36572l mo144372i(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    /* renamed from: j */
    public InterfaceC36573m mo144373j(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    /* renamed from: m */
    public InterfaceC36575o mo144376m(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    /* renamed from: n */
    public InterfaceC36576p mo144377n(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    /* renamed from: o */
    public InterfaceC36577q mo144378o(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }
}
