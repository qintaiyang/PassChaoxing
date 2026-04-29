package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35647g0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.C36580t;
import kotlin.reflect.InterfaceC35736g;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.C35743d;
import kotlin.reflect.jvm.internal.C36564q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36433b0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKTypeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTypeImpl.kt\nkotlin/reflect/jvm/internal/KTypeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KTypeImpl implements InterfaceC35647g0 {

    /* renamed from: e */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f133889e = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(KTypeImpl.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(KTypeImpl.class), "arguments", "getArguments()Ljava/util/List;"))};

    /* renamed from: a */
    @NotNull
    public final AbstractC36466d0 f133890a;

    /* renamed from: b */
    @Nullable
    public final C36564q.a<Type> f133891b;

    /* renamed from: c */
    @NotNull
    public final C36564q.a f133892c;

    /* renamed from: d */
    @NotNull
    public final C36564q.a f133893d;

    public KTypeImpl(@NotNull AbstractC36466d0 type, @Nullable InterfaceC39199a<? extends Type> interfaceC39199a) {
        C35645f0.m144276p(type, "type");
        this.f133890a = type;
        C36564q.a<Type> aVarM149194d = null;
        C36564q.a<Type> aVar = interfaceC39199a instanceof C36564q.a ? (C36564q.a) interfaceC39199a : null;
        if (aVar != null) {
            aVarM149194d = aVar;
        } else if (interfaceC39199a != null) {
            aVarM149194d = C36564q.m149194d(interfaceC39199a);
        }
        this.f133891b = aVarM149194d;
        this.f133892c = C36564q.m149194d(new InterfaceC39199a<InterfaceC35736g>() { // from class: kotlin.reflect.jvm.internal.KTypeImpl$classifier$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final InterfaceC35736g invoke() {
                KTypeImpl kTypeImpl = this.this$0;
                return kTypeImpl.m145054d(kTypeImpl.m145055g());
            }
        });
        this.f133893d = C36564q.m149194d(new KTypeImpl$arguments$2(this, interfaceC39199a));
    }

    @Override // kotlin.jvm.internal.InterfaceC35647g0
    @Nullable
    /* renamed from: b */
    public Type mo144288b() {
        C36564q.a<Type> aVar = this.f133891b;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    @Override // kotlin.reflect.InterfaceC36578r
    /* renamed from: e */
    public boolean mo144521e() {
        return this.f133890a.mo146399K0();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof KTypeImpl)) {
            return false;
        }
        KTypeImpl kTypeImpl = (KTypeImpl) obj;
        return C35645f0.m144267g(this.f133890a, kTypeImpl.f133890a) && C35645f0.m144267g(mo144524n(), kTypeImpl.mo144524n()) && C35645f0.m144267g(getArguments(), kTypeImpl.getArguments());
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC36466d0 m145055g() {
        return this.f133890a;
    }

    @Override // kotlin.reflect.InterfaceC35723b
    @NotNull
    public List<Annotation> getAnnotations() {
        return C36569v.m149218e(this.f133890a);
    }

    @Override // kotlin.reflect.InterfaceC36578r
    @NotNull
    public List<C36580t> getArguments() {
        T tM149198b = this.f133893d.m149198b(this, f133889e[1]);
        C35645f0.m144275o(tM149198b, "<get-arguments>(...)");
        return (List) tM149198b;
    }

    public int hashCode() {
        int iHashCode = this.f133890a.hashCode() * 31;
        InterfaceC35736g interfaceC35736gMo144524n = mo144524n();
        return ((iHashCode + (interfaceC35736gMo144524n != null ? interfaceC35736gMo144524n.hashCode() : 0)) * 31) + getArguments().hashCode();
    }

    @NotNull
    /* renamed from: j */
    public final KTypeImpl m145056j(boolean z11) {
        if (!C36433b0.m148739b(this.f133890a) && mo144521e() == z11) {
            return this;
        }
        AbstractC36466d0 abstractC36466d0M148931p = C36482i1.m148931p(this.f133890a, z11);
        C35645f0.m144275o(abstractC36466d0M148931p, "makeNullableAsSpecified(type, nullable)");
        return new KTypeImpl(abstractC36466d0M148931p, this.f133891b);
    }

    @Override // kotlin.reflect.InterfaceC36578r
    @Nullable
    /* renamed from: n */
    public InterfaceC35736g mo144524n() {
        return (InterfaceC35736g) this.f133892c.m149198b(this, f133889e[0]);
    }

    @NotNull
    public String toString() {
        return ReflectionObjectRenderer.f133901a.m145067h(this.f133890a);
    }

    /* renamed from: d */
    public final InterfaceC35736g m145054d(AbstractC36466d0 abstractC36466d0) {
        AbstractC36466d0 type;
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c instanceof InterfaceC35854d) {
            Class<?> clsM149229p = C36569v.m149229p((InterfaceC35854d) interfaceC35860fMo486c);
            if (clsM149229p == null) {
                return null;
            }
            if (clsM149229p.isArray()) {
                InterfaceC36437c1 interfaceC36437c1 = (InterfaceC36437c1) C35411r0.m143362p5(abstractC36466d0.mo148011H0());
                if (interfaceC36437c1 != null && (type = interfaceC36437c1.getType()) != null) {
                    InterfaceC35736g interfaceC35736gM145054d = m145054d(type);
                    if (interfaceC35736gM145054d != null) {
                        return new KClassImpl(C36569v.m149219f(C38917b.m158879e(C35743d.m144906a(interfaceC35736gM145054d))));
                    }
                    throw new KotlinReflectionInternalError("Cannot determine classifier for array element type: " + this);
                }
                return new KClassImpl(clsM149229p);
            }
            if (!C36482i1.m148927l(abstractC36466d0)) {
                Class<?> clsM145796e = ReflectClassUtilKt.m145796e(clsM149229p);
                if (clsM145796e != null) {
                    clsM149229p = clsM145796e;
                }
                return new KClassImpl(clsM149229p);
            }
            return new KClassImpl(clsM149229p);
        }
        if (interfaceC35860fMo486c instanceof InterfaceC35967y0) {
            return new KTypeParameterImpl(null, (InterfaceC35967y0) interfaceC35860fMo486c);
        }
        if (!(interfaceC35860fMo486c instanceof InterfaceC35965x0)) {
            return null;
        }
        throw new NotImplementedError("An operation is not implemented: Type alias classifiers are not yet supported");
    }

    public /* synthetic */ KTypeImpl(AbstractC36466d0 abstractC36466d0, InterfaceC39199a interfaceC39199a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC36466d0, (i11 & 2) != 0 ? null : interfaceC39199a);
    }
}
