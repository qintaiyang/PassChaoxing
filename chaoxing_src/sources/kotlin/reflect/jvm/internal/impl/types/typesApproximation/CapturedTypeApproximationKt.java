package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.InterfaceC36273b;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36431a1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.C36433b0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36476g1;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36488k1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCapturedTypeApproximation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapturedTypeApproximation.kt\norg/jetbrains/kotlin/types/typesApproximation/CapturedTypeApproximationKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1747#2,3:179\n1549#2:183\n1620#2,3:184\n1#3:182\n*S KotlinDebug\n*F\n+ 1 CapturedTypeApproximation.kt\norg/jetbrains/kotlin/types/typesApproximation/CapturedTypeApproximationKt\n*L\n158#1:179,3\n167#1:183\n167#1:184,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CapturedTypeApproximationKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt$b */
    public static final class C36511b extends AbstractC36431a1 {
        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36431a1
        @Nullable
        /* renamed from: k */
        public InterfaceC36437c1 mo148730k(@NotNull InterfaceC36526z0 key) {
            C35645f0.m144276p(key, "key");
            InterfaceC36273b interfaceC36273b = key instanceof InterfaceC36273b ? (InterfaceC36273b) key : null;
            if (interfaceC36273b == null) {
                return null;
            }
            return interfaceC36273b.getProjection().mo148663b() ? new C36470e1(Variance.OUT_VARIANCE, interfaceC36273b.getProjection().getType()) : interfaceC36273b.getProjection();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt$a */
    public /* synthetic */ class C36509a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f136139a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f136139a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C36513a<AbstractC36466d0> m149032a(@NotNull AbstractC36466d0 type) {
        Object objM149036e;
        C35645f0.m144276p(type, "type");
        if (C36433b0.m148739b(type)) {
            C36513a<AbstractC36466d0> c36513aM149032a = m149032a(C36433b0.m148740c(type));
            C36513a<AbstractC36466d0> c36513aM149032a2 = m149032a(C36433b0.m148741d(type));
            return new C36513a<>(C36488k1.m148946b(KotlinTypeFactory.m148643d(C36433b0.m148740c(c36513aM149032a.m149043c()), C36433b0.m148741d(c36513aM149032a2.m149043c())), type), C36488k1.m148946b(KotlinTypeFactory.m148643d(C36433b0.m148740c(c36513aM149032a.m149044d()), C36433b0.m148741d(c36513aM149032a2.m149044d())), type));
        }
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = type.mo148013J0();
        if (CapturedTypeConstructorKt.m148007d(type)) {
            C35645f0.m144274n(interfaceC36526z0Mo148013J0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            InterfaceC36437c1 projection = ((InterfaceC36273b) interfaceC36526z0Mo148013J0).getProjection();
            AbstractC36466d0 type2 = projection.getType();
            C35645f0.m144275o(type2, "typeProjection.type");
            AbstractC36466d0 abstractC36466d0M149033b = m149033b(type2, type);
            int i11 = C36509a.f136139a[projection.mo148664c().ordinal()];
            if (i11 == 2) {
                AbstractC36484j0 abstractC36484j0M145206I = TypeUtilsKt.m149014i(type).m145206I();
                C35645f0.m144275o(abstractC36484j0M145206I, "type.builtIns.nullableAnyType");
                return new C36513a<>(abstractC36466d0M149033b, abstractC36484j0M145206I);
            }
            if (i11 == 3) {
                AbstractC36484j0 abstractC36484j0M145205H = TypeUtilsKt.m149014i(type).m145205H();
                C35645f0.m144275o(abstractC36484j0M145205H, "type.builtIns.nothingType");
                return new C36513a<>(m149033b(abstractC36484j0M145205H, type), abstractC36466d0M149033b);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + projection);
        }
        if (type.mo148011H0().isEmpty() || type.mo148011H0().size() != interfaceC36526z0Mo148013J0.getParameters().size()) {
            return new C36513a<>(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<InterfaceC36437c1> listMo148011H0 = type.mo148011H0();
        List<InterfaceC35967y0> parameters = interfaceC36526z0Mo148013J0.getParameters();
        C35645f0.m144275o(parameters, "typeConstructor.parameters");
        for (Pair pair : C35411r0.m143358o6(listMo148011H0, parameters)) {
            InterfaceC36437c1 interfaceC36437c1 = (InterfaceC36437c1) pair.component1();
            InterfaceC35967y0 typeParameter = (InterfaceC35967y0) pair.component2();
            C35645f0.m144275o(typeParameter, "typeParameter");
            C36514b c36514bM149038g = m149038g(interfaceC36437c1, typeParameter);
            if (interfaceC36437c1.mo148663b()) {
                arrayList.add(c36514bM149038g);
                arrayList2.add(c36514bM149038g);
            } else {
                C36513a<C36514b> c36513aM149035d = m149035d(c36514bM149038g);
                C36514b c36514bM149041a = c36513aM149035d.m149041a();
                C36514b c36514bM149042b = c36513aM149035d.m149042b();
                arrayList.add(c36514bM149041a);
                arrayList2.add(c36514bM149042b);
            }
        }
        boolean z11 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!((C36514b) it.next()).m149048d()) {
                    z11 = true;
                    break;
                }
            }
        }
        if (z11) {
            objM149036e = TypeUtilsKt.m149014i(type).m145205H();
            C35645f0.m144275o(objM149036e, "type.builtIns.nothingType");
        } else {
            objM149036e = m149036e(type, arrayList);
        }
        return new C36513a<>(objM149036e, m149036e(type, arrayList2));
    }

    @Nullable
    /* renamed from: c */
    public static final InterfaceC36437c1 m149034c(@Nullable InterfaceC36437c1 interfaceC36437c1, boolean z11) {
        if (interfaceC36437c1 == null) {
            return null;
        }
        if (!interfaceC36437c1.mo148663b()) {
            AbstractC36466d0 type = interfaceC36437c1.getType();
            C35645f0.m144275o(type, "typeProjection.type");
            if (C36482i1.m148918c(type, new InterfaceC39210l<AbstractC36491l1, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt$approximateCapturedTypesIfNecessary$1
                @Override // q50.InterfaceC39210l
                public final Boolean invoke(AbstractC36491l1 it) {
                    C35645f0.m144275o(it, "it");
                    return Boolean.valueOf(CapturedTypeConstructorKt.m148007d(it));
                }
            })) {
                Variance varianceMo148664c = interfaceC36437c1.mo148664c();
                C35645f0.m144275o(varianceMo148664c, "typeProjection.projectionKind");
                return varianceMo148664c == Variance.OUT_VARIANCE ? new C36470e1(varianceMo148664c, m149032a(type).m149044d()) : z11 ? new C36470e1(varianceMo148664c, m149032a(type).m149043c()) : m149037f(interfaceC36437c1);
            }
        }
        return interfaceC36437c1;
    }

    /* renamed from: f */
    public static final InterfaceC36437c1 m149037f(InterfaceC36437c1 interfaceC36437c1) {
        TypeSubstitutor typeSubstitutorM148701g = TypeSubstitutor.m148701g(new C36511b());
        C35645f0.m144275o(typeSubstitutorM148701g, "create(object : TypeCons…ojection\n        }\n    })");
        return typeSubstitutorM148701g.m148714t(interfaceC36437c1);
    }

    /* renamed from: b */
    public static final AbstractC36466d0 m149033b(AbstractC36466d0 abstractC36466d0, AbstractC36466d0 abstractC36466d02) {
        AbstractC36466d0 abstractC36466d0M148932q = C36482i1.m148932q(abstractC36466d0, abstractC36466d02.mo146399K0());
        C35645f0.m144275o(abstractC36466d0M148932q, "makeNullableIfNeeded(this, type.isMarkedNullable)");
        return abstractC36466d0M148932q;
    }

    /* renamed from: d */
    public static final C36513a<C36514b> m149035d(C36514b c36514b) {
        C36513a<AbstractC36466d0> c36513aM149032a = m149032a(c36514b.m149045a());
        AbstractC36466d0 abstractC36466d0M149041a = c36513aM149032a.m149041a();
        AbstractC36466d0 abstractC36466d0M149042b = c36513aM149032a.m149042b();
        C36513a<AbstractC36466d0> c36513aM149032a2 = m149032a(c36514b.m149046b());
        return new C36513a<>(new C36514b(c36514b.m149047c(), abstractC36466d0M149042b, c36513aM149032a2.m149041a()), new C36514b(c36514b.m149047c(), abstractC36466d0M149041a, c36513aM149032a2.m149042b()));
    }

    /* renamed from: e */
    public static final AbstractC36466d0 m149036e(AbstractC36466d0 abstractC36466d0, List<C36514b> list) {
        abstractC36466d0.mo148011H0().size();
        list.size();
        List<C36514b> list2 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m149039h((C36514b) it.next()));
        }
        return C36476g1.m148905e(abstractC36466d0, arrayList, null, null, 6, null);
    }

    /* renamed from: g */
    public static final C36514b m149038g(InterfaceC36437c1 interfaceC36437c1, InterfaceC35967y0 interfaceC35967y0) {
        int i11 = C36509a.f136139a[TypeSubstitutor.m148697c(interfaceC35967y0.mo145406l(), interfaceC36437c1).ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    AbstractC36484j0 abstractC36484j0M145205H = DescriptorUtilsKt.m148117j(interfaceC35967y0).m145205H();
                    C35645f0.m144275o(abstractC36484j0M145205H, "typeParameter.builtIns.nothingType");
                    AbstractC36466d0 type = interfaceC36437c1.getType();
                    C35645f0.m144275o(type, "type");
                    return new C36514b(interfaceC35967y0, abstractC36484j0M145205H, type);
                }
                throw new NoWhenBranchMatchedException();
            }
            AbstractC36466d0 type2 = interfaceC36437c1.getType();
            C35645f0.m144275o(type2, "type");
            AbstractC36484j0 abstractC36484j0M145206I = DescriptorUtilsKt.m148117j(interfaceC35967y0).m145206I();
            C35645f0.m144275o(abstractC36484j0M145206I, "typeParameter.builtIns.nullableAnyType");
            return new C36514b(interfaceC35967y0, type2, abstractC36484j0M145206I);
        }
        AbstractC36466d0 type3 = interfaceC36437c1.getType();
        C35645f0.m144275o(type3, "type");
        AbstractC36466d0 type4 = interfaceC36437c1.getType();
        C35645f0.m144275o(type4, "type");
        return new C36514b(interfaceC35967y0, type3, type4);
    }

    /* renamed from: h */
    public static final InterfaceC36437c1 m149039h(C36514b c36514b) {
        c36514b.m149048d();
        if (!C35645f0.m144267g(c36514b.m149045a(), c36514b.m149046b())) {
            Variance varianceMo145406l = c36514b.m149047c().mo145406l();
            Variance variance = Variance.IN_VARIANCE;
            if (varianceMo145406l != variance) {
                if (AbstractC35802g.m145185n0(c36514b.m149045a()) && c36514b.m149047c().mo145406l() != variance) {
                    return new C36470e1(m149040i(c36514b, Variance.OUT_VARIANCE), c36514b.m149046b());
                }
                if (AbstractC35802g.m145187p0(c36514b.m149046b())) {
                    return new C36470e1(m149040i(c36514b, variance), c36514b.m149045a());
                }
                return new C36470e1(m149040i(c36514b, Variance.OUT_VARIANCE), c36514b.m149046b());
            }
        }
        return new C36470e1(c36514b.m149045a());
    }

    /* renamed from: i */
    public static final Variance m149040i(C36514b c36514b, Variance variance) {
        if (variance == c36514b.m149047c().mo145406l()) {
            return Variance.INVARIANT;
        }
        return variance;
    }
}
