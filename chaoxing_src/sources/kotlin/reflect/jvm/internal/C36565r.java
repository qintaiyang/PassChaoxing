package kotlin.reflect.jvm.internal;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C35663o0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.InterfaceC35637b0;
import kotlin.jvm.internal.InterfaceC35670s;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.MutablePropertyReference2;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference2;
import kotlin.reflect.C36580t;
import kotlin.reflect.InterfaceC35724c;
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
import kotlin.reflect.full.C35733e;
import kotlin.reflect.jvm.ReflectLambdaKt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36565r extends C35663o0 {
    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: a */
    public InterfaceC35725d mo144364a(Class cls) {
        return new KClassImpl(cls);
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: b */
    public InterfaceC35725d mo144365b(Class cls, String str) {
        return new KClassImpl(cls);
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: c */
    public InterfaceC35738i mo144366c(FunctionReference functionReference) {
        return new KFunctionImpl(m149201v(functionReference), functionReference.getName(), functionReference.getSignature(), functionReference.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: h */
    public InterfaceC36571k mo144371h(MutablePropertyReference0 mutablePropertyReference0) {
        return new KMutableProperty0Impl(m149201v(mutablePropertyReference0), mutablePropertyReference0.getName(), mutablePropertyReference0.getSignature(), mutablePropertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: i */
    public InterfaceC36572l mo144372i(MutablePropertyReference1 mutablePropertyReference1) {
        return new KMutableProperty1Impl(m149201v(mutablePropertyReference1), mutablePropertyReference1.getName(), mutablePropertyReference1.getSignature(), mutablePropertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: j */
    public InterfaceC36573m mo144373j(MutablePropertyReference2 mutablePropertyReference2) {
        return new KMutableProperty2Impl(m149201v(mutablePropertyReference2), mutablePropertyReference2.getName(), mutablePropertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: m */
    public InterfaceC36575o mo144376m(PropertyReference0 propertyReference0) {
        return new KProperty0Impl(m149201v(propertyReference0), propertyReference0.getName(), propertyReference0.getSignature(), propertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: n */
    public InterfaceC36576p mo144377n(PropertyReference1 propertyReference1) {
        return new KProperty1Impl(m149201v(propertyReference1), propertyReference1.getName(), propertyReference1.getSignature(), propertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: o */
    public InterfaceC36577q mo144378o(PropertyReference2 propertyReference2) {
        return new KProperty2Impl(m149201v(propertyReference2), propertyReference2.getName(), propertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: s */
    public InterfaceC36578r mo144382s(InterfaceC35736g interfaceC35736g, List<C36580t> list, boolean z11) {
        return interfaceC35736g instanceof InterfaceC35670s ? CachesKt.m144921b(((InterfaceC35670s) interfaceC35736g).mo144319c(), list, z11) : C35733e.m144888b(interfaceC35736g, list, z11, Collections.EMPTY_LIST);
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: t */
    public InterfaceC36579s mo144383t(Object obj, String str, KVariance kVariance, boolean z11) {
        List<InterfaceC36579s> typeParameters;
        if (obj instanceof InterfaceC35725d) {
            typeParameters = ((InterfaceC35725d) obj).getTypeParameters();
        } else {
            if (!(obj instanceof InterfaceC35724c)) {
                throw new IllegalArgumentException("Type parameter container must be a class or a callable: " + obj);
            }
            typeParameters = ((InterfaceC35724c) obj).getTypeParameters();
        }
        for (InterfaceC36579s interfaceC36579s : typeParameters) {
            if (interfaceC36579s.getName().equals(str)) {
                return interfaceC36579s;
            }
        }
        throw new IllegalArgumentException("Type parameter " + str + " is not found in container: " + obj);
    }

    /* renamed from: u */
    public static void m149200u() {
        CachesKt.m144920a();
        C36563p.m149189a();
    }

    /* renamed from: v */
    public static KDeclarationContainerImpl m149201v(CallableReference callableReference) {
        InterfaceC35737h owner = callableReference.getOwner();
        if (owner instanceof KDeclarationContainerImpl) {
            return (KDeclarationContainerImpl) owner;
        }
        return C35790i.f133946d;
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: d */
    public InterfaceC35725d mo144367d(Class cls) {
        return CachesKt.m144923d(cls);
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: e */
    public InterfaceC35725d mo144368e(Class cls, String str) {
        return CachesKt.m144923d(cls);
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: f */
    public InterfaceC35737h mo144369f(Class cls, String str) {
        return CachesKt.m144924e(cls);
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: g */
    public InterfaceC36578r mo144370g(InterfaceC36578r interfaceC36578r) {
        return C36567t.m149209a(interfaceC36578r);
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: k */
    public InterfaceC36578r mo144374k(InterfaceC36578r interfaceC36578r) {
        return C36567t.m149210b(interfaceC36578r);
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: l */
    public InterfaceC36578r mo144375l(InterfaceC36578r interfaceC36578r, InterfaceC36578r interfaceC36578r2) {
        return C36567t.m149211c(interfaceC36578r, interfaceC36578r2);
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: p */
    public String mo144379p(InterfaceC35637b0 interfaceC35637b0) {
        KFunctionImpl kFunctionImplM149216c;
        InterfaceC35738i interfaceC35738iM144902a = ReflectLambdaKt.m144902a(interfaceC35637b0);
        if (interfaceC35738iM144902a != null && (kFunctionImplM149216c = C36569v.m149216c(interfaceC35738iM144902a)) != null) {
            return ReflectionObjectRenderer.f133901a.m145064e(kFunctionImplM149216c.mo144938J());
        }
        return super.mo144379p(interfaceC35637b0);
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: q */
    public String mo144380q(Lambda lambda) {
        return mo144379p(lambda);
    }

    @Override // kotlin.jvm.internal.C35663o0
    /* renamed from: r */
    public void mo144381r(InterfaceC36579s interfaceC36579s, List<InterfaceC36578r> list) {
    }
}
