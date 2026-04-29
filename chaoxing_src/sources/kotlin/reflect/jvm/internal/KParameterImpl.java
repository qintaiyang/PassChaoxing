package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.C36564q;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35914l0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKParameterImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KParameterImpl.kt\nkotlin/reflect/jvm/internal/KParameterImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KParameterImpl implements KParameter {

    /* renamed from: f */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f133860f = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(KParameterImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(KParameterImpl.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* renamed from: a */
    @NotNull
    public final KCallableImpl<?> f133861a;

    /* renamed from: b */
    public final int f133862b;

    /* renamed from: c */
    @NotNull
    public final KParameter.Kind f133863c;

    /* renamed from: d */
    @NotNull
    public final C36564q.a f133864d;

    /* renamed from: e */
    @NotNull
    public final C36564q.a f133865e;

    public KParameterImpl(@NotNull KCallableImpl<?> callable, int i11, @NotNull KParameter.Kind kind, @NotNull InterfaceC39199a<? extends InterfaceC35914l0> computeDescriptor) {
        C35645f0.m144276p(callable, "callable");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(computeDescriptor, "computeDescriptor");
        this.f133861a = callable;
        this.f133862b = i11;
        this.f133863c = kind;
        this.f133864d = C36564q.m149194d(computeDescriptor);
        this.f133865e = C36564q.m149194d(new InterfaceC39199a<List<? extends Annotation>>() { // from class: kotlin.reflect.jvm.internal.KParameterImpl$annotations$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            public final List<? extends Annotation> invoke() {
                return C36569v.m149218e(this.this$0.m145034g());
            }
        });
    }

    @NotNull
    /* renamed from: d */
    public final KCallableImpl<?> m145033d() {
        return this.f133861a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof KParameterImpl)) {
            return false;
        }
        KParameterImpl kParameterImpl = (KParameterImpl) obj;
        return C35645f0.m144267g(this.f133861a, kParameterImpl.f133861a) && getIndex() == kParameterImpl.getIndex();
    }

    /* renamed from: g */
    public final InterfaceC35914l0 m145034g() {
        T tM149198b = this.f133864d.m149198b(this, f133860f[0]);
        C35645f0.m144275o(tM149198b, "<get-descriptor>(...)");
        return (InterfaceC35914l0) tM149198b;
    }

    @Override // kotlin.reflect.InterfaceC35723b
    @NotNull
    public List<Annotation> getAnnotations() {
        T tM149198b = this.f133865e.m149198b(this, f133860f[1]);
        C35645f0.m144275o(tM149198b, "<get-annotations>(...)");
        return (List) tM149198b;
    }

    @Override // kotlin.reflect.KParameter
    public int getIndex() {
        return this.f133862b;
    }

    @Override // kotlin.reflect.KParameter
    @NotNull
    public InterfaceC36578r getType() {
        AbstractC36466d0 type = m145034g().getType();
        C35645f0.m144275o(type, "descriptor.type");
        return new KTypeImpl(type, new InterfaceC39199a<Type>() { // from class: kotlin.reflect.jvm.internal.KParameterImpl$type$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Type invoke() {
                InterfaceC35914l0 interfaceC35914l0M145034g = this.this$0.m145034g();
                if (!(interfaceC35914l0M145034g instanceof InterfaceC35926r0) || !C35645f0.m144267g(C36569v.m149222i(this.this$0.m145033d().mo145049M()), interfaceC35914l0M145034g) || this.this$0.m145033d().mo145049M().mo145351h() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                    return this.this$0.m145033d().mo144935G().mo145074a().get(this.this$0.getIndex());
                }
                InterfaceC35911k interfaceC35911kMo468b = this.this$0.m145033d().mo145049M().mo468b();
                C35645f0.m144274n(interfaceC35911kMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Class<?> clsM149229p = C36569v.m149229p((InterfaceC35854d) interfaceC35911kMo468b);
                if (clsM149229p != null) {
                    return clsM149229p;
                }
                throw new KotlinReflectionInternalError("Cannot determine receiver Java type of inherited declaration: " + interfaceC35914l0M145034g);
            }
        });
    }

    @Override // kotlin.reflect.KParameter
    @NotNull
    /* renamed from: h */
    public KParameter.Kind mo144780h() {
        return this.f133863c;
    }

    public int hashCode() {
        return (this.f133861a.hashCode() * 31) + getIndex();
    }

    @NotNull
    public String toString() {
        return ReflectionObjectRenderer.f133901a.m145065f(this);
    }

    @Override // kotlin.reflect.KParameter
    /* renamed from: a */
    public boolean mo144779a() {
        InterfaceC35914l0 interfaceC35914l0M145034g = m145034g();
        if ((interfaceC35914l0M145034g instanceof InterfaceC35850b1) && ((InterfaceC35850b1) interfaceC35914l0M145034g).mo145409A0() != null) {
            return true;
        }
        return false;
    }

    @Override // kotlin.reflect.KParameter
    @Nullable
    public String getName() {
        InterfaceC35850b1 interfaceC35850b1;
        InterfaceC35914l0 interfaceC35914l0M145034g = m145034g();
        if (interfaceC35914l0M145034g instanceof InterfaceC35850b1) {
            interfaceC35850b1 = (InterfaceC35850b1) interfaceC35914l0M145034g;
        } else {
            interfaceC35850b1 = null;
        }
        if (interfaceC35850b1 == null || interfaceC35850b1.mo468b().mo145384o0()) {
            return null;
        }
        C36206f name = interfaceC35850b1.getName();
        C35645f0.m144275o(name, "valueParameter.name");
        if (name.m147341i()) {
            return null;
        }
        return name.m147338b();
    }

    @Override // kotlin.reflect.KParameter
    /* renamed from: o */
    public boolean mo144781o() {
        InterfaceC35850b1 interfaceC35850b1;
        InterfaceC35914l0 interfaceC35914l0M145034g = m145034g();
        if (interfaceC35914l0M145034g instanceof InterfaceC35850b1) {
            interfaceC35850b1 = (InterfaceC35850b1) interfaceC35914l0M145034g;
        } else {
            interfaceC35850b1 = null;
        }
        if (interfaceC35850b1 != null) {
            return DescriptorUtilsKt.m148110c(interfaceC35850b1);
        }
        return false;
    }
}
