package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.List;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.C35378g0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import w60.C41138a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectionTypes.kt\norg/jetbrains/kotlin/builtins/ReflectionTypes\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,225:1\n1549#2:226\n1620#2,3:227\n*S KotlinDebug\n*F\n+ 1 ReflectionTypes.kt\norg/jetbrains/kotlin/builtins/ReflectionTypes\n*L\n94#1:226\n94#1:227,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ReflectionTypes {

    /* renamed from: a */
    @NotNull
    public final NotFoundClasses f133952a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35477f0 f133953b;

    /* renamed from: c */
    @NotNull
    public final C35792a f133954c;

    /* renamed from: d */
    @NotNull
    public final C35792a f133955d;

    /* renamed from: e */
    @NotNull
    public final C35792a f133956e;

    /* renamed from: f */
    @NotNull
    public final C35792a f133957f;

    /* renamed from: g */
    @NotNull
    public final C35792a f133958g;

    /* renamed from: h */
    @NotNull
    public final C35792a f133959h;

    /* renamed from: i */
    @NotNull
    public final C35792a f133960i;

    /* renamed from: j */
    @NotNull
    public final C35792a f133961j;

    /* renamed from: l */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f133951l = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(ReflectionTypes.class), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(ReflectionTypes.class), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(ReflectionTypes.class), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(ReflectionTypes.class), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(ReflectionTypes.class), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(ReflectionTypes.class), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(ReflectionTypes.class), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(ReflectionTypes.class), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))};

    /* renamed from: k */
    @NotNull
    public static final C35793b f133950k = new C35793b(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes$a */
    public static final class C35792a {

        /* renamed from: a */
        public final int f133962a;

        @NotNull
        /* renamed from: a */
        public final InterfaceC35854d m145125a(@NotNull ReflectionTypes types, @NotNull InterfaceC36574n<?> property) {
            C35645f0.m144276p(types, "types");
            C35645f0.m144276p(property, "property");
            return types.m145122b(C41138a.m166426a(property.getName()), this.f133962a);
        }

        public C35792a(int i11) {
            this.f133962a = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nReflectionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectionTypes.kt\norg/jetbrains/kotlin/builtins/ReflectionTypes$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,225:1\n1747#2,3:226\n*S KotlinDebug\n*F\n+ 1 ReflectionTypes.kt\norg/jetbrains/kotlin/builtins/ReflectionTypes$Companion\n*L\n122#1:226,3\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes$b */
    public static final class C35793b {
        public /* synthetic */ C35793b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35793b() {
        }

        @Nullable
        /* renamed from: a */
        public final AbstractC36466d0 m145126a(@NotNull InterfaceC35855d0 module) {
            C35645f0.m144276p(module, "module");
            InterfaceC35854d interfaceC35854dM145352a = FindClassInModuleKt.m145352a(module, C35803h.a.f134092t0);
            if (interfaceC35854dM145352a == null) {
                return null;
            }
            C36520w0 c36520w0M149062h = C36520w0.f136148b.m149062h();
            List<InterfaceC35967y0> parameters = interfaceC35854dM145352a.mo477q().getParameters();
            C35645f0.m144275o(parameters, "kPropertyClass.typeConstructor.parameters");
            Object objM143347m5 = C35411r0.m143347m5(parameters);
            C35645f0.m144275o(objM143347m5, "kPropertyClass.typeConstructor.parameters.single()");
            return KotlinTypeFactory.m148645g(c36520w0M149062h, interfaceC35854dM145352a, C35378g0.m142517l(new StarProjectionImpl((InterfaceC35967y0) objM143347m5)));
        }
    }

    public ReflectionTypes(@NotNull final InterfaceC35855d0 module, @NotNull NotFoundClasses notFoundClasses) {
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(notFoundClasses, "notFoundClasses");
        this.f133952a = notFoundClasses;
        this.f133953b = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<MemberScope>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes$kotlinReflectScope$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final MemberScope invoke() {
                return module.mo145422O(C35803h.f134008s).mo145460t();
            }
        });
        this.f133954c = new C35792a(1);
        this.f133955d = new C35792a(1);
        this.f133956e = new C35792a(1);
        this.f133957f = new C35792a(2);
        this.f133958g = new C35792a(3);
        this.f133959h = new C35792a(1);
        this.f133960i = new C35792a(2);
        this.f133961j = new C35792a(3);
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC35854d m145123c() {
        return this.f133954c.m145125a(this, f133951l[0]);
    }

    /* renamed from: d */
    public final MemberScope m145124d() {
        return (MemberScope) this.f133953b.getValue();
    }

    /* renamed from: b */
    public final InterfaceC35854d m145122b(String str, int i11) {
        InterfaceC35854d interfaceC35854d;
        C36206f c36206fM147335h = C36206f.m147335h(str);
        C35645f0.m144275o(c36206fM147335h, "identifier(className)");
        InterfaceC35860f interfaceC35860fMo146093h = m145124d().mo146093h(c36206fM147335h, NoLookupLocation.FROM_REFLECTION);
        if (interfaceC35860fMo146093h instanceof InterfaceC35854d) {
            interfaceC35854d = (InterfaceC35854d) interfaceC35860fMo146093h;
        } else {
            interfaceC35854d = null;
        }
        if (interfaceC35854d == null) {
            return this.f133952a.m145360d(new C36202b(C35803h.f134008s, c36206fM147335h), C35378g0.m142517l(Integer.valueOf(i11)));
        }
        return interfaceC35854d;
    }
}
