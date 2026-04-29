package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import androidx.activity.C0264s;
import java.util.ArrayList;
import java.util.List;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35378g0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36433b0;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36517v;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.text.C36700v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRawSubstitution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RawSubstitution.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawSubstitution\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1549#2:96\n1620#2,3:97\n*S KotlinDebug\n*F\n+ 1 RawSubstitution.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawSubstitution\n*L\n73#1:96\n73#1:97,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RawSubstitution extends AbstractC36473f1 {

    /* renamed from: e */
    @NotNull
    public static final C36030a f134807e = new C36030a(null);

    /* renamed from: f */
    @NotNull
    public static final C36031a f134808f;

    /* renamed from: g */
    @NotNull
    public static final C36031a f134809g;

    /* renamed from: c */
    @NotNull
    public final C36034d f134810c;

    /* renamed from: d */
    @NotNull
    public final TypeParameterUpperBoundEraser f134811d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution$a */
    public static final class C36030a {
        public /* synthetic */ C36030a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C36030a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RawSubstitution() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    /* renamed from: f */
    public boolean mo146263f() {
        return false;
    }

    static {
        TypeUsage typeUsage = TypeUsage.COMMON;
        f134808f = C36032b.m146294b(typeUsage, false, true, null, 5, null).m146291l(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        f134809g = C36032b.m146294b(typeUsage, false, true, null, 5, null).m146291l(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }

    public RawSubstitution(@Nullable TypeParameterUpperBoundEraser typeParameterUpperBoundEraser) {
        C36034d c36034d = new C36034d();
        this.f134810c = c36034d;
        this.f134811d = typeParameterUpperBoundEraser == null ? new TypeParameterUpperBoundEraser(c36034d, null, 2, null) : typeParameterUpperBoundEraser;
    }

    /* renamed from: l */
    public static /* synthetic */ AbstractC36466d0 m146261l(RawSubstitution rawSubstitution, AbstractC36466d0 abstractC36466d0, C36031a c36031a, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c36031a = new C36031a(TypeUsage.COMMON, null, false, false, null, null, 62, null);
        }
        return rawSubstitution.m146265k(abstractC36466d0, c36031a);
    }

    /* renamed from: j */
    public final Pair<AbstractC36484j0, Boolean> m146264j(final AbstractC36484j0 abstractC36484j0, final InterfaceC35854d interfaceC35854d, final C36031a c36031a) {
        if (abstractC36484j0.mo148013J0().getParameters().isEmpty()) {
            return C35632j1.m144207a(abstractC36484j0, Boolean.FALSE);
        }
        if (AbstractC35802g.m145172c0(abstractC36484j0)) {
            InterfaceC36437c1 interfaceC36437c1 = abstractC36484j0.mo148011H0().get(0);
            Variance varianceMo148664c = interfaceC36437c1.mo148664c();
            AbstractC36466d0 type = interfaceC36437c1.getType();
            C35645f0.m144275o(type, "componentTypeProjection.type");
            return C35632j1.m144207a(KotlinTypeFactory.m148650l(abstractC36484j0.mo148012I0(), abstractC36484j0.mo148013J0(), C35378g0.m142517l(new C36470e1(varianceMo148664c, m146265k(type, c36031a))), abstractC36484j0.mo146399K0(), null, 16, null), Boolean.FALSE);
        }
        if (C36469e0.m148892a(abstractC36484j0)) {
            return C35632j1.m144207a(C40218h.m163386d(ErrorTypeKind.ERROR_RAW_TYPE, abstractC36484j0.mo148013J0().toString()), Boolean.FALSE);
        }
        MemberScope memberScopeMo145420w0 = interfaceC35854d.mo145420w0(this);
        C35645f0.m144275o(memberScopeMo145420w0, "declaration.getMemberScope(this)");
        C36520w0 c36520w0Mo148012I0 = abstractC36484j0.mo148012I0();
        InterfaceC36526z0 interfaceC36526z0Mo477q = interfaceC35854d.mo477q();
        C35645f0.m144275o(interfaceC36526z0Mo477q, "declaration.typeConstructor");
        List<InterfaceC35967y0> parameters = interfaceC35854d.mo477q().getParameters();
        C35645f0.m144275o(parameters, "declaration.typeConstructor.parameters");
        List<InterfaceC35967y0> list = parameters;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        for (InterfaceC35967y0 parameter : list) {
            C36034d c36034d = this.f134810c;
            C35645f0.m144275o(parameter, "parameter");
            arrayList.add(C36517v.m149050b(c36034d, parameter, c36031a, this.f134811d, null, 8, null));
        }
        return C35632j1.m144207a(KotlinTypeFactory.m148652n(c36520w0Mo148012I0, interfaceC36526z0Mo477q, arrayList, abstractC36484j0.mo146399K0(), memberScopeMo145420w0, new InterfaceC39210l<AbstractC36448f, AbstractC36484j0>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution$eraseInflexibleBasedOnClassDescriptor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final AbstractC36484j0 invoke(@NotNull AbstractC36448f kotlinTypeRefiner) {
                C36202b c36202bM148118k;
                InterfaceC35854d interfaceC35854dMo148840b;
                C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
                InterfaceC35854d interfaceC35854d2 = interfaceC35854d;
                if (!C0264s.m968a(interfaceC35854d2)) {
                    interfaceC35854d2 = null;
                }
                if (interfaceC35854d2 == null || (c36202bM148118k = DescriptorUtilsKt.m148118k(interfaceC35854d2)) == null || (interfaceC35854dMo148840b = kotlinTypeRefiner.mo148840b(c36202bM148118k)) == null || C35645f0.m144267g(interfaceC35854dMo148840b, interfaceC35854d)) {
                    return null;
                }
                return (AbstractC36484j0) this.m146264j(abstractC36484j0, interfaceC35854dMo148840b, c36031a).getFirst();
            }
        }), Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    @NotNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C36470e1 mo146262e(@NotNull AbstractC36466d0 key) {
        C35645f0.m144276p(key, "key");
        return new C36470e1(m146261l(this, key, null, 2, null));
    }

    /* renamed from: k */
    public final AbstractC36466d0 m146265k(AbstractC36466d0 abstractC36466d0, C36031a c36031a) {
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c instanceof InterfaceC35967y0) {
            return m146265k(this.f134811d.m148688c((InterfaceC35967y0) interfaceC35860fMo486c, c36031a.m146289j(true)), c36031a);
        }
        if (interfaceC35860fMo486c instanceof InterfaceC35854d) {
            InterfaceC35860f interfaceC35860fMo486c2 = C36433b0.m148741d(abstractC36466d0).mo148013J0().mo486c();
            if (interfaceC35860fMo486c2 instanceof InterfaceC35854d) {
                Pair<AbstractC36484j0, Boolean> pairM146264j = m146264j(C36433b0.m148740c(abstractC36466d0), (InterfaceC35854d) interfaceC35860fMo486c, f134808f);
                AbstractC36484j0 abstractC36484j0Component1 = pairM146264j.component1();
                boolean zBooleanValue = pairM146264j.component2().booleanValue();
                Pair<AbstractC36484j0, Boolean> pairM146264j2 = m146264j(C36433b0.m148741d(abstractC36466d0), (InterfaceC35854d) interfaceC35860fMo486c2, f134809g);
                AbstractC36484j0 abstractC36484j0Component12 = pairM146264j2.component1();
                boolean zBooleanValue2 = pairM146264j2.component2().booleanValue();
                if (!zBooleanValue && !zBooleanValue2) {
                    return KotlinTypeFactory.m148643d(abstractC36484j0Component1, abstractC36484j0Component12);
                }
                return new RawTypeImpl(abstractC36484j0Component1, abstractC36484j0Component12);
            }
            throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + interfaceC35860fMo486c2 + "\" while for lower it's \"" + interfaceC35860fMo486c + C36700v0.f136558b).toString());
        }
        throw new IllegalStateException(("Unexpected declaration kind: " + interfaceC35860fMo486c).toString());
    }

    public /* synthetic */ RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : typeParameterUpperBoundEraser);
    }
}
