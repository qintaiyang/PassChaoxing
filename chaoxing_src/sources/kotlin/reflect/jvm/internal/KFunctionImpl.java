package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35637b0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.C36564q;
import kotlin.reflect.jvm.internal.InterfaceC36557j;
import kotlin.reflect.jvm.internal.JvmFunctionSignature;
import kotlin.reflect.jvm.internal.calls.AbstractC35779d;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller;
import kotlin.reflect.jvm.internal.calls.C35780e;
import kotlin.reflect.jvm.internal.calls.C35782g;
import kotlin.reflect.jvm.internal.calls.InterfaceC35778c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p60.C38942b;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KFunctionImpl extends KCallableImpl<Object> implements InterfaceC35637b0<Object>, InterfaceC35738i<Object>, InterfaceC36557j {

    /* renamed from: l */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f133838l = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(KFunctionImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};

    /* renamed from: f */
    @NotNull
    public final KDeclarationContainerImpl f133839f;

    /* renamed from: g */
    @NotNull
    public final String f133840g;

    /* renamed from: h */
    @Nullable
    public final Object f133841h;

    /* renamed from: i */
    @NotNull
    public final C36564q.a f133842i;

    /* renamed from: j */
    @NotNull
    public final InterfaceC35477f0 f133843j;

    /* renamed from: k */
    @NotNull
    public final InterfaceC35477f0 f133844k;

    public /* synthetic */ KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, InterfaceC35962w interfaceC35962w, Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(kDeclarationContainerImpl, str, str2, interfaceC35962w, (i11 & 16) != 0 ? CallableReference.NO_RECEIVER : obj);
    }

    @Override // q50.InterfaceC39199a
    @Nullable
    public Object invoke() {
        return InterfaceC36557j.a.m149147a(this);
    }

    /* renamed from: V */
    private final Object m145008V() {
        return C35782g.m145098a(this.f133841h, mo144938J());
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: G */
    public InterfaceC35778c<?> mo144935G() {
        return (InterfaceC35778c) this.f133843j.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: H */
    public KDeclarationContainerImpl mo144936H() {
        return this.f133839f;
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @Nullable
    /* renamed from: I */
    public InterfaceC35778c<?> mo144937I() {
        return (InterfaceC35778c) this.f133844k.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* renamed from: L */
    public boolean mo144940L() {
        return !C35645f0.m144267g(this.f133841h, CallableReference.NO_RECEIVER);
    }

    /* renamed from: R */
    public final AbstractC35779d<Constructor<?>> m145009R(Constructor<?> constructor, InterfaceC35962w interfaceC35962w, boolean z11) {
        return (z11 || !C38942b.m158901f(interfaceC35962w)) ? mo144940L() ? new AbstractC35779d.c(constructor, m145008V()) : new AbstractC35779d.e(constructor) : mo144940L() ? new AbstractC35779d.a(constructor, m145008V()) : new AbstractC35779d.b(constructor);
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public InterfaceC35962w mo145049M() {
        T tM149198b = this.f133842i.m149198b(this, f133838l[0]);
        C35645f0.m144275o(tM149198b, "<get-descriptor>(...)");
        return (InterfaceC35962w) tM149198b;
    }

    @Override // q50.InterfaceC39210l
    @Nullable
    public Object invoke(@Nullable Object obj) {
        return InterfaceC36557j.a.m149148b(this, obj);
    }

    @NotNull
    public String toString() {
        return ReflectionObjectRenderer.f133901a.m145063d(mo144938J());
    }

    public KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, final String str, String str2, InterfaceC35962w interfaceC35962w, Object obj) {
        this.f133839f = kDeclarationContainerImpl;
        this.f133840g = str2;
        this.f133841h = obj;
        this.f133842i = C36564q.m149193c(interfaceC35962w, new InterfaceC39199a<InterfaceC35962w>() { // from class: kotlin.reflect.jvm.internal.KFunctionImpl$descriptor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            public final InterfaceC35962w invoke() {
                return this.this$0.mo144936H().m144984F(str, this.this$0.f133840g);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f133843j = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<InterfaceC35778c<? extends Executable>>() { // from class: kotlin.reflect.jvm.internal.KFunctionImpl$caller$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final InterfaceC35778c<? extends Executable> invoke() throws NoSuchMethodException, SecurityException {
                Object objM144927b;
                InterfaceC35778c interfaceC35778cM145010S;
                JvmFunctionSignature jvmFunctionSignatureM149208g = C36566s.f136292a.m149208g(this.this$0.mo144938J());
                if (jvmFunctionSignatureM149208g instanceof JvmFunctionSignature.C35747b) {
                    if (this.this$0.m144939K()) {
                        Class<?> clsMo144319c = this.this$0.mo144936H().mo144319c();
                        List<KParameter> parameters = this.this$0.getParameters();
                        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(parameters, 10));
                        Iterator<T> it = parameters.iterator();
                        while (it.hasNext()) {
                            String name = ((KParameter) it.next()).getName();
                            C35645f0.m144273m(name);
                            arrayList.add(name);
                        }
                        return new AnnotationConstructorCaller(clsMo144319c, arrayList, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.KOTLIN, null, 16, null);
                    }
                    objM144927b = this.this$0.mo144936H().m144996t(((JvmFunctionSignature.C35747b) jvmFunctionSignatureM149208g).m144929b());
                } else if (jvmFunctionSignatureM149208g instanceof JvmFunctionSignature.C35748c) {
                    JvmFunctionSignature.C35748c c35748c = (JvmFunctionSignature.C35748c) jvmFunctionSignatureM149208g;
                    objM144927b = this.this$0.mo144936H().m144985G(c35748c.m144931c(), c35748c.m144930b());
                } else if (jvmFunctionSignatureM149208g instanceof JvmFunctionSignature.C35746a) {
                    objM144927b = ((JvmFunctionSignature.C35746a) jvmFunctionSignatureM149208g).m144928b();
                } else {
                    if (!(jvmFunctionSignatureM149208g instanceof JvmFunctionSignature.JavaConstructor)) {
                        if (!(jvmFunctionSignatureM149208g instanceof JvmFunctionSignature.FakeJavaAnnotationConstructor)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        List<Method> listM144926b = ((JvmFunctionSignature.FakeJavaAnnotationConstructor) jvmFunctionSignatureM149208g).m144926b();
                        Class<?> clsMo144319c2 = this.this$0.mo144936H().mo144319c();
                        List<Method> list = listM144926b;
                        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list, 10));
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((Method) it2.next()).getName());
                        }
                        return new AnnotationConstructorCaller(clsMo144319c2, arrayList2, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.JAVA, listM144926b);
                    }
                    objM144927b = ((JvmFunctionSignature.JavaConstructor) jvmFunctionSignatureM149208g).m144927b();
                }
                if (objM144927b instanceof Constructor) {
                    KFunctionImpl kFunctionImpl = this.this$0;
                    interfaceC35778cM145010S = kFunctionImpl.m145009R((Constructor) objM144927b, kFunctionImpl.mo144938J(), false);
                } else {
                    if (!(objM144927b instanceof Method)) {
                        throw new KotlinReflectionInternalError("Could not compute caller for function: " + this.this$0.mo144938J() + " (member = " + objM144927b + ')');
                    }
                    Method method = (Method) objM144927b;
                    interfaceC35778cM145010S = !Modifier.isStatic(method.getModifiers()) ? this.this$0.m145010S(method) : this.this$0.mo144938J().getAnnotations().mo145390b(C36569v.m149223j()) != null ? this.this$0.m145011T(method) : this.this$0.m145012U(method);
                }
                return C35782g.m145100c(interfaceC35778cM145010S, this.this$0.mo144938J(), false, 2, null);
            }
        });
        this.f133844k = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<InterfaceC35778c<? extends Executable>>() { // from class: kotlin.reflect.jvm.internal.KFunctionImpl$defaultCaller$2
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x012e  */
            @Override // q50.InterfaceC39199a
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final InterfaceC35778c<? extends Executable> invoke() {
                GenericDeclaration genericDeclarationM144997u;
                InterfaceC35778c interfaceC35778cM145011T;
                JvmFunctionSignature jvmFunctionSignatureM149208g = C36566s.f136292a.m149208g(this.this$0.mo144938J());
                if (jvmFunctionSignatureM149208g instanceof JvmFunctionSignature.C35748c) {
                    KDeclarationContainerImpl kDeclarationContainerImplMo144936H = this.this$0.mo144936H();
                    JvmFunctionSignature.C35748c c35748c = (JvmFunctionSignature.C35748c) jvmFunctionSignatureM149208g;
                    String strM144931c = c35748c.m144931c();
                    String strM144930b = c35748c.m144930b();
                    C35645f0.m144273m(this.this$0.mo144935G().mo145075b());
                    genericDeclarationM144997u = kDeclarationContainerImplMo144936H.m144998v(strM144931c, strM144930b, !Modifier.isStatic(r5.getModifiers()));
                } else if (jvmFunctionSignatureM149208g instanceof JvmFunctionSignature.C35747b) {
                    if (this.this$0.m144939K()) {
                        Class<?> clsMo144319c = this.this$0.mo144936H().mo144319c();
                        List<KParameter> parameters = this.this$0.getParameters();
                        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(parameters, 10));
                        Iterator<T> it = parameters.iterator();
                        while (it.hasNext()) {
                            String name = ((KParameter) it.next()).getName();
                            C35645f0.m144273m(name);
                            arrayList.add(name);
                        }
                        return new AnnotationConstructorCaller(clsMo144319c, arrayList, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.KOTLIN, null, 16, null);
                    }
                    genericDeclarationM144997u = this.this$0.mo144936H().m144997u(((JvmFunctionSignature.C35747b) jvmFunctionSignatureM149208g).m144929b());
                } else {
                    if (jvmFunctionSignatureM149208g instanceof JvmFunctionSignature.FakeJavaAnnotationConstructor) {
                        List<Method> listM144926b = ((JvmFunctionSignature.FakeJavaAnnotationConstructor) jvmFunctionSignatureM149208g).m144926b();
                        Class<?> clsMo144319c2 = this.this$0.mo144936H().mo144319c();
                        List<Method> list = listM144926b;
                        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list, 10));
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((Method) it2.next()).getName());
                        }
                        return new AnnotationConstructorCaller(clsMo144319c2, arrayList2, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.JAVA, listM144926b);
                    }
                    genericDeclarationM144997u = null;
                }
                if (genericDeclarationM144997u instanceof Constructor) {
                    KFunctionImpl kFunctionImpl = this.this$0;
                    interfaceC35778cM145011T = kFunctionImpl.m145009R((Constructor) genericDeclarationM144997u, kFunctionImpl.mo144938J(), true);
                } else if (!(genericDeclarationM144997u instanceof Method)) {
                    interfaceC35778cM145011T = null;
                } else if (this.this$0.mo144938J().getAnnotations().mo145390b(C36569v.m149223j()) != null) {
                    InterfaceC35911k interfaceC35911kMo468b = this.this$0.mo144938J().mo468b();
                    C35645f0.m144274n(interfaceC35911kMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC35778cM145011T = !((InterfaceC35854d) interfaceC35911kMo468b).mo475m0() ? this.this$0.m145011T((Method) genericDeclarationM144997u) : this.this$0.m145012U((Method) genericDeclarationM144997u);
                }
                if (interfaceC35778cM145011T != null) {
                    return C35782g.m145099b(interfaceC35778cM145011T, this.this$0.mo144938J(), true);
                }
                return null;
            }
        });
    }

    /* renamed from: S */
    public final AbstractC35779d.h m145010S(Method method) {
        if (mo144940L()) {
            return new AbstractC35779d.h.a(method, m145008V());
        }
        return new AbstractC35779d.h.d(method);
    }

    /* renamed from: T */
    public final AbstractC35779d.h m145011T(Method method) {
        if (mo144940L()) {
            return new AbstractC35779d.h.b(method);
        }
        return new AbstractC35779d.h.e(method);
    }

    /* renamed from: U */
    public final AbstractC35779d.h m145012U(Method method) {
        if (mo144940L()) {
            return new AbstractC35779d.h.c(method, m145008V());
        }
        return new AbstractC35779d.h.f(method);
    }

    public boolean equals(@Nullable Object obj) {
        KFunctionImpl kFunctionImplM149216c = C36569v.m149216c(obj);
        if (kFunctionImplM149216c == null || !C35645f0.m144267g(mo144936H(), kFunctionImplM149216c.mo144936H()) || !C35645f0.m144267g(getName(), kFunctionImplM149216c.getName()) || !C35645f0.m144267g(this.f133840g, kFunctionImplM149216c.f133840g) || !C35645f0.m144267g(this.f133841h, kFunctionImplM149216c.f133841h)) {
            return false;
        }
        return true;
    }

    @Override // kotlin.jvm.internal.InterfaceC35637b0
    public int getArity() {
        return C35780e.m145094a(mo144935G());
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @NotNull
    public String getName() {
        String strM147338b = mo144938J().getName().m147338b();
        C35645f0.m144275o(strM147338b, "descriptor.name.asString()");
        return strM147338b;
    }

    public int hashCode() {
        return (((mo144936H().hashCode() * 31) + getName().hashCode()) * 31) + this.f133840g.hashCode();
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2) {
        return InterfaceC36557j.a.m149149c(this, obj, obj2);
    }

    @Override // kotlin.reflect.InterfaceC35738i
    public boolean isExternal() {
        return mo144938J().isExternal();
    }

    @Override // kotlin.reflect.InterfaceC35738i
    public boolean isInfix() {
        return mo144938J().isInfix();
    }

    @Override // kotlin.reflect.InterfaceC35738i
    public boolean isInline() {
        return mo144938J().isInline();
    }

    @Override // kotlin.reflect.InterfaceC35738i
    public boolean isOperator() {
        return mo144938J().isOperator();
    }

    @Override // kotlin.reflect.InterfaceC35724c
    public boolean isSuspend() {
        return mo144938J().isSuspend();
    }

    @Override // q50.InterfaceC39215q
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3) {
        return InterfaceC36557j.a.m149150d(this, obj, obj2, obj3);
    }

    @Override // q50.InterfaceC39216r
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4) {
        return InterfaceC36557j.a.m149151e(this, obj, obj2, obj3, obj4);
    }

    @Override // q50.InterfaceC39217s
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5) {
        return InterfaceC36557j.a.m149152f(this, obj, obj2, obj3, obj4, obj5);
    }

    @Override // q50.InterfaceC39218t
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6) {
        return InterfaceC36557j.a.m149153g(this, obj, obj2, obj3, obj4, obj5, obj6);
    }

    @Override // q50.InterfaceC39219u
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7) {
        return InterfaceC36557j.a.m149154h(this, obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    @Override // q50.InterfaceC39220v
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8) {
        return InterfaceC36557j.a.m149155i(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KFunctionImpl(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        this(container, name, signature, null, obj);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signature, "signature");
    }

    @Override // q50.InterfaceC39221w
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9) {
        return InterfaceC36557j.a.m149156j(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KFunctionImpl(@NotNull KDeclarationContainerImpl container, @NotNull InterfaceC35962w descriptor) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(descriptor, "descriptor");
        String strM147338b = descriptor.getName().m147338b();
        C35645f0.m144275o(strM147338b, "descriptor.name.asString()");
        this(container, strM147338b, C36566s.f136292a.m149208g(descriptor).mo144925a(), descriptor, null, 16, null);
    }

    @Override // q50.InterfaceC39200b
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10) {
        return InterfaceC36557j.a.m149157k(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10);
    }

    @Override // q50.InterfaceC39201c
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11) {
        return InterfaceC36557j.a.m149158l(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11);
    }

    @Override // q50.InterfaceC39202d
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11, @Nullable Object obj12) {
        return InterfaceC36557j.a.m149159m(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12);
    }

    @Override // q50.InterfaceC39203e
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11, @Nullable Object obj12, @Nullable Object obj13) {
        return InterfaceC36557j.a.m149160n(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13);
    }

    @Override // q50.InterfaceC39204f
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11, @Nullable Object obj12, @Nullable Object obj13, @Nullable Object obj14) {
        return InterfaceC36557j.a.m149161o(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14);
    }

    @Override // q50.InterfaceC39205g
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11, @Nullable Object obj12, @Nullable Object obj13, @Nullable Object obj14, @Nullable Object obj15) {
        return InterfaceC36557j.a.m149162p(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15);
    }

    @Override // q50.InterfaceC39206h
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11, @Nullable Object obj12, @Nullable Object obj13, @Nullable Object obj14, @Nullable Object obj15, @Nullable Object obj16) {
        return InterfaceC36557j.a.m149163q(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16);
    }

    @Override // q50.InterfaceC39207i
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11, @Nullable Object obj12, @Nullable Object obj13, @Nullable Object obj14, @Nullable Object obj15, @Nullable Object obj16, @Nullable Object obj17) {
        return InterfaceC36557j.a.m149164r(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17);
    }

    @Override // q50.InterfaceC39208j
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11, @Nullable Object obj12, @Nullable Object obj13, @Nullable Object obj14, @Nullable Object obj15, @Nullable Object obj16, @Nullable Object obj17, @Nullable Object obj18) {
        return InterfaceC36557j.a.m149165s(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18);
    }

    @Override // q50.InterfaceC39209k
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11, @Nullable Object obj12, @Nullable Object obj13, @Nullable Object obj14, @Nullable Object obj15, @Nullable Object obj16, @Nullable Object obj17, @Nullable Object obj18, @Nullable Object obj19) {
        return InterfaceC36557j.a.m149166t(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19);
    }

    @Override // q50.InterfaceC39211m
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11, @Nullable Object obj12, @Nullable Object obj13, @Nullable Object obj14, @Nullable Object obj15, @Nullable Object obj16, @Nullable Object obj17, @Nullable Object obj18, @Nullable Object obj19, @Nullable Object obj20) {
        return InterfaceC36557j.a.m149167u(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20);
    }

    @Override // q50.InterfaceC39212n
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11, @Nullable Object obj12, @Nullable Object obj13, @Nullable Object obj14, @Nullable Object obj15, @Nullable Object obj16, @Nullable Object obj17, @Nullable Object obj18, @Nullable Object obj19, @Nullable Object obj20, @Nullable Object obj21) {
        return InterfaceC36557j.a.m149168v(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21);
    }

    @Override // q50.InterfaceC39213o
    @Nullable
    public Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7, @Nullable Object obj8, @Nullable Object obj9, @Nullable Object obj10, @Nullable Object obj11, @Nullable Object obj12, @Nullable Object obj13, @Nullable Object obj14, @Nullable Object obj15, @Nullable Object obj16, @Nullable Object obj17, @Nullable Object obj18, @Nullable Object obj19, @Nullable Object obj20, @Nullable Object obj21, @Nullable Object obj22) {
        return InterfaceC36557j.a.m149169w(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21, obj22);
    }
}
