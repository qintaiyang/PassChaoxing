package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35901s;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36508t0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38926k;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKotlinTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypeFactory.kt\norg/jetbrains/kotlin/types/KotlinTypeFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1#2:302\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KotlinTypeFactory {

    /* renamed from: a */
    @NotNull
    public static final KotlinTypeFactory f136001a = new KotlinTypeFactory();

    /* renamed from: b */
    @NotNull
    public static final InterfaceC39210l<AbstractC36448f, AbstractC36484j0> f136002b = new InterfaceC39210l() { // from class: kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory$EMPTY_REFINED_TYPE_FACTORY$1
        @Override // q50.InterfaceC39210l
        @Nullable
        public final Void invoke(@NotNull AbstractC36448f abstractC36448f) {
            C35645f0.m144276p(abstractC36448f, "<anonymous parameter 0>");
            return null;
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory$a */
    public static final class C36422a {

        /* renamed from: a */
        @Nullable
        public final AbstractC36484j0 f136003a;

        /* renamed from: b */
        @Nullable
        public final InterfaceC36526z0 f136004b;

        @Nullable
        /* renamed from: a */
        public final AbstractC36484j0 m148655a() {
            return this.f136003a;
        }

        @Nullable
        /* renamed from: b */
        public final InterfaceC36526z0 m148656b() {
            return this.f136004b;
        }

        public C36422a(@Nullable AbstractC36484j0 abstractC36484j0, @Nullable InterfaceC36526z0 interfaceC36526z0) {
            this.f136003a = abstractC36484j0;
            this.f136004b = interfaceC36526z0;
        }
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: b */
    public static final AbstractC36484j0 m148642b(@NotNull InterfaceC35965x0 interfaceC35965x0, @NotNull List<? extends InterfaceC36437c1> arguments) {
        C35645f0.m144276p(interfaceC35965x0, "<this>");
        C35645f0.m144276p(arguments, "arguments");
        return new C36504r0(InterfaceC36508t0.a.f136138a, false).m148984i(C36506s0.f136132e.m148997a(null, interfaceC35965x0, arguments), C36520w0.f136148b.m149062h());
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: d */
    public static final AbstractC36491l1 m148643d(@NotNull AbstractC36484j0 lowerBound, @NotNull AbstractC36484j0 upperBound) {
        C35645f0.m144276p(lowerBound, "lowerBound");
        C35645f0.m144276p(upperBound, "upperBound");
        return C35645f0.m144267g(lowerBound, upperBound) ? lowerBound : new C36525z(lowerBound, upperBound);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: e */
    public static final AbstractC36484j0 m148644e(@NotNull C36520w0 attributes, @NotNull IntegerLiteralTypeConstructor constructor, boolean z11) {
        C35645f0.m144276p(attributes, "attributes");
        C35645f0.m144276p(constructor, "constructor");
        return m148651m(attributes, constructor, C35381h0.m142535J(), z11, C40218h.m163384a(ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: g */
    public static final AbstractC36484j0 m148645g(@NotNull C36520w0 attributes, @NotNull InterfaceC35854d descriptor, @NotNull List<? extends InterfaceC36437c1> arguments) {
        C35645f0.m144276p(attributes, "attributes");
        C35645f0.m144276p(descriptor, "descriptor");
        C35645f0.m144276p(arguments, "arguments");
        InterfaceC36526z0 interfaceC36526z0Mo477q = descriptor.mo477q();
        C35645f0.m144275o(interfaceC36526z0Mo477q, "descriptor.typeConstructor");
        return m148650l(attributes, interfaceC36526z0Mo477q, arguments, false, null, 16, null);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: h */
    public static final AbstractC36484j0 m148646h(@NotNull AbstractC36484j0 baseType, @NotNull C36520w0 annotations, @NotNull InterfaceC36526z0 constructor, @NotNull List<? extends InterfaceC36437c1> arguments, boolean z11) {
        C35645f0.m144276p(baseType, "baseType");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(constructor, "constructor");
        C35645f0.m144276p(arguments, "arguments");
        return m148650l(annotations, constructor, arguments, z11, null, 16, null);
    }

    @InterfaceC38926k
    @InterfaceC38930o
    @NotNull
    /* renamed from: i */
    public static final AbstractC36484j0 m148647i(@NotNull C36520w0 attributes, @NotNull InterfaceC36526z0 constructor, @NotNull List<? extends InterfaceC36437c1> arguments, boolean z11) {
        C35645f0.m144276p(attributes, "attributes");
        C35645f0.m144276p(constructor, "constructor");
        C35645f0.m144276p(arguments, "arguments");
        return m148650l(attributes, constructor, arguments, z11, null, 16, null);
    }

    @InterfaceC38926k
    @InterfaceC38930o
    @NotNull
    /* renamed from: j */
    public static final AbstractC36484j0 m148648j(@NotNull final C36520w0 attributes, @NotNull final InterfaceC36526z0 constructor, @NotNull final List<? extends InterfaceC36437c1> arguments, final boolean z11, @Nullable AbstractC36448f abstractC36448f) {
        C35645f0.m144276p(attributes, "attributes");
        C35645f0.m144276p(constructor, "constructor");
        C35645f0.m144276p(arguments, "arguments");
        if (!attributes.isEmpty() || !arguments.isEmpty() || z11 || constructor.mo486c() == null) {
            return m148652n(attributes, constructor, arguments, z11, f136001a.m148653c(constructor, arguments, abstractC36448f), new InterfaceC39210l<AbstractC36448f, AbstractC36484j0>() { // from class: kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory$simpleType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // q50.InterfaceC39210l
                @Nullable
                public final AbstractC36484j0 invoke(@NotNull AbstractC36448f refiner) {
                    C35645f0.m144276p(refiner, "refiner");
                    KotlinTypeFactory.C36422a c36422aM148654f = KotlinTypeFactory.f136001a.m148654f(constructor, refiner, arguments);
                    if (c36422aM148654f == null) {
                        return null;
                    }
                    AbstractC36484j0 abstractC36484j0M148655a = c36422aM148654f.m148655a();
                    if (abstractC36484j0M148655a != null) {
                        return abstractC36484j0M148655a;
                    }
                    C36520w0 c36520w0 = attributes;
                    InterfaceC36526z0 interfaceC36526z0M148656b = c36422aM148654f.m148656b();
                    C35645f0.m144273m(interfaceC36526z0M148656b);
                    return KotlinTypeFactory.m148648j(c36520w0, interfaceC36526z0M148656b, arguments, z11, refiner);
                }
            });
        }
        InterfaceC35860f interfaceC35860fMo486c = constructor.mo486c();
        C35645f0.m144273m(interfaceC35860fMo486c);
        AbstractC36484j0 abstractC36484j0Mo145407u = interfaceC35860fMo486c.mo145407u();
        C35645f0.m144275o(abstractC36484j0Mo145407u, "constructor.declarationDescriptor!!.defaultType");
        return abstractC36484j0Mo145407u;
    }

    /* renamed from: k */
    public static /* synthetic */ AbstractC36484j0 m148649k(AbstractC36484j0 abstractC36484j0, C36520w0 c36520w0, InterfaceC36526z0 interfaceC36526z0, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c36520w0 = abstractC36484j0.mo148012I0();
        }
        if ((i11 & 4) != 0) {
            interfaceC36526z0 = abstractC36484j0.mo148013J0();
        }
        if ((i11 & 8) != 0) {
            list = abstractC36484j0.mo148011H0();
        }
        if ((i11 & 16) != 0) {
            z11 = abstractC36484j0.mo146399K0();
        }
        return m148646h(abstractC36484j0, c36520w0, interfaceC36526z0, list, z11);
    }

    /* renamed from: l */
    public static /* synthetic */ AbstractC36484j0 m148650l(C36520w0 c36520w0, InterfaceC36526z0 interfaceC36526z0, List list, boolean z11, AbstractC36448f abstractC36448f, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            abstractC36448f = null;
        }
        return m148648j(c36520w0, interfaceC36526z0, list, z11, abstractC36448f);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: m */
    public static final AbstractC36484j0 m148651m(@NotNull final C36520w0 attributes, @NotNull final InterfaceC36526z0 constructor, @NotNull final List<? extends InterfaceC36437c1> arguments, final boolean z11, @NotNull final MemberScope memberScope) {
        C35645f0.m144276p(attributes, "attributes");
        C35645f0.m144276p(constructor, "constructor");
        C35645f0.m144276p(arguments, "arguments");
        C35645f0.m144276p(memberScope, "memberScope");
        C36487k0 c36487k0 = new C36487k0(constructor, arguments, z11, memberScope, new InterfaceC39210l<AbstractC36448f, AbstractC36484j0>() { // from class: kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory$simpleTypeWithNonTrivialMemberScope$1
            @Override // q50.InterfaceC39210l
            @Nullable
            public final AbstractC36484j0 invoke(@NotNull AbstractC36448f kotlinTypeRefiner) {
                C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
                KotlinTypeFactory.C36422a c36422aM148654f = KotlinTypeFactory.f136001a.m148654f(constructor, kotlinTypeRefiner, arguments);
                if (c36422aM148654f == null) {
                    return null;
                }
                AbstractC36484j0 abstractC36484j0M148655a = c36422aM148654f.m148655a();
                if (abstractC36484j0M148655a != null) {
                    return abstractC36484j0M148655a;
                }
                C36520w0 c36520w0 = attributes;
                InterfaceC36526z0 interfaceC36526z0M148656b = c36422aM148654f.m148656b();
                C35645f0.m144273m(interfaceC36526z0M148656b);
                return KotlinTypeFactory.m148651m(c36520w0, interfaceC36526z0M148656b, arguments, z11, memberScope);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
        return attributes.isEmpty() ? c36487k0 : new C36490l0(c36487k0, attributes);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: n */
    public static final AbstractC36484j0 m148652n(@NotNull C36520w0 attributes, @NotNull InterfaceC36526z0 constructor, @NotNull List<? extends InterfaceC36437c1> arguments, boolean z11, @NotNull MemberScope memberScope, @NotNull InterfaceC39210l<? super AbstractC36448f, ? extends AbstractC36484j0> refinedTypeFactory) {
        C35645f0.m144276p(attributes, "attributes");
        C35645f0.m144276p(constructor, "constructor");
        C35645f0.m144276p(arguments, "arguments");
        C35645f0.m144276p(memberScope, "memberScope");
        C35645f0.m144276p(refinedTypeFactory, "refinedTypeFactory");
        C36487k0 c36487k0 = new C36487k0(constructor, arguments, z11, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? c36487k0 : new C36490l0(c36487k0, attributes);
    }

    /* renamed from: c */
    public final MemberScope m148653c(InterfaceC36526z0 interfaceC36526z0, List<? extends InterfaceC36437c1> list, AbstractC36448f abstractC36448f) {
        InterfaceC35860f interfaceC35860fMo486c = interfaceC36526z0.mo486c();
        if (interfaceC35860fMo486c instanceof InterfaceC35967y0) {
            return ((InterfaceC35967y0) interfaceC35860fMo486c).mo145407u().mo146279t();
        }
        if (interfaceC35860fMo486c instanceof InterfaceC35854d) {
            if (abstractC36448f == null) {
                abstractC36448f = DescriptorUtilsKt.m148122o(DescriptorUtilsKt.m148123p(interfaceC35860fMo486c));
            }
            if (list.isEmpty()) {
                return C35901s.m145694b((InterfaceC35854d) interfaceC35860fMo486c, abstractC36448f);
            }
            return C35901s.m145693a((InterfaceC35854d) interfaceC35860fMo486c, AbstractC36431a1.f136040c.m148733b(interfaceC36526z0, list), abstractC36448f);
        }
        if (interfaceC35860fMo486c instanceof InterfaceC35965x0) {
            ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE;
            String string = ((InterfaceC35965x0) interfaceC35860fMo486c).getName().toString();
            C35645f0.m144275o(string, "descriptor.name.toString()");
            return C40218h.m163384a(errorScopeKind, true, string);
        }
        if (interfaceC36526z0 instanceof IntersectionTypeConstructor) {
            return ((IntersectionTypeConstructor) interfaceC36526z0).m148635e();
        }
        throw new IllegalStateException("Unsupported classifier: " + interfaceC35860fMo486c + " for constructor: " + interfaceC36526z0);
    }

    /* renamed from: f */
    public final C36422a m148654f(InterfaceC36526z0 interfaceC36526z0, AbstractC36448f abstractC36448f, List<? extends InterfaceC36437c1> list) {
        InterfaceC35860f interfaceC35860fMo148844f;
        InterfaceC35860f interfaceC35860fMo486c = interfaceC36526z0.mo486c();
        if (interfaceC35860fMo486c == null || (interfaceC35860fMo148844f = abstractC36448f.mo148844f(interfaceC35860fMo486c)) == null) {
            return null;
        }
        if (interfaceC35860fMo148844f instanceof InterfaceC35965x0) {
            return new C36422a(m148642b((InterfaceC35965x0) interfaceC35860fMo148844f, list), null);
        }
        InterfaceC36526z0 interfaceC36526z0Mo145450a = interfaceC35860fMo148844f.mo477q().mo145450a(abstractC36448f);
        C35645f0.m144275o(interfaceC36526z0Mo145450a, "descriptor.typeConstruct…refine(kotlinTypeRefiner)");
        return new C36422a(null, interfaceC36526z0Mo145450a);
    }
}
