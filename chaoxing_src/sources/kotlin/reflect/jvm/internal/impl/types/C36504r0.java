package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36508t0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypeAliasExpander.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasExpander.kt\norg/jetbrains/kotlin/types/TypeAliasExpander\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n1#2:279\n1620#3,3:280\n1559#3:283\n1590#3,4:284\n1559#3:288\n1590#3,4:289\n1864#3,3:293\n*S KotlinDebug\n*F\n+ 1 TypeAliasExpander.kt\norg/jetbrains/kotlin/types/TypeAliasExpander\n*L\n148#1:280,3\n197#1:283\n197#1:284,4\n232#1:288\n232#1:289,4\n249#1:293,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36504r0 {

    /* renamed from: c */
    @NotNull
    public static final a f136125c = new a(null);

    /* renamed from: d */
    @NotNull
    public static final C36504r0 f136126d = new C36504r0(InterfaceC36508t0.a.f136138a, false);

    /* renamed from: a */
    @NotNull
    public final InterfaceC36508t0 f136127a;

    /* renamed from: b */
    public final boolean f136128b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.r0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: b */
        public final void m148990b(int i11, InterfaceC35965x0 interfaceC35965x0) {
            if (i11 <= 100) {
                return;
            }
            throw new AssertionError("Too deep recursion while expanding type alias " + interfaceC35965x0.getName());
        }
    }

    public C36504r0(@NotNull InterfaceC36508t0 reportStrategy, boolean z11) {
        C35645f0.m144276p(reportStrategy, "reportStrategy");
        this.f136127a = reportStrategy;
        this.f136128b = z11;
    }

    /* renamed from: a */
    public final void m148976a(InterfaceC35844e interfaceC35844e, InterfaceC35844e interfaceC35844e2) {
        HashSet hashSet = new HashSet();
        Iterator<InterfaceC35842c> it = interfaceC35844e.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().mo145389d());
        }
        for (InterfaceC35842c interfaceC35842c : interfaceC35844e2) {
            if (hashSet.contains(interfaceC35842c.mo145389d())) {
                this.f136127a.mo149003c(interfaceC35842c);
            }
        }
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC36484j0 m148984i(@NotNull C36506s0 typeAliasExpansion, @NotNull C36520w0 attributes) {
        C35645f0.m144276p(typeAliasExpansion, "typeAliasExpansion");
        C35645f0.m144276p(attributes, "attributes");
        return m148986k(typeAliasExpansion, attributes, false, 0, true);
    }

    /* renamed from: k */
    public final AbstractC36484j0 m148986k(C36506s0 c36506s0, C36520w0 c36520w0, boolean z11, int i11, boolean z12) {
        InterfaceC36437c1 interfaceC36437c1M148987l = m148987l(new C36470e1(Variance.INVARIANT, c36506s0.m148994b().mo145858z0()), c36506s0, null, i11);
        AbstractC36466d0 type = interfaceC36437c1M148987l.getType();
        C35645f0.m144275o(type, "expandedProjection.type");
        AbstractC36484j0 abstractC36484j0M148901a = C36476g1.m148901a(type);
        if (C36469e0.m148892a(abstractC36484j0M148901a)) {
            return abstractC36484j0M148901a;
        }
        interfaceC36437c1M148987l.mo148664c();
        m148976a(abstractC36484j0M148901a.getAnnotations(), C36480i.m148914a(c36520w0));
        AbstractC36484j0 abstractC36484j0M148933r = C36482i1.m148933r(m148979d(abstractC36484j0M148901a, c36520w0), z11);
        C35645f0.m144275o(abstractC36484j0M148933r, "expandedType.combineAttr…fNeeded(it, isNullable) }");
        return z12 ? C36496n0.m148969j(abstractC36484j0M148933r, m148982g(c36506s0, c36520w0, z11)) : abstractC36484j0M148933r;
    }

    /* renamed from: l */
    public final InterfaceC36437c1 m148987l(InterfaceC36437c1 interfaceC36437c1, C36506s0 c36506s0, InterfaceC35967y0 interfaceC35967y0, int i11) {
        Variance varianceMo145406l;
        Variance variance;
        Variance variance2;
        f136125c.m148990b(i11, c36506s0.m148994b());
        if (interfaceC36437c1.mo148663b()) {
            C35645f0.m144273m(interfaceC35967y0);
            InterfaceC36437c1 interfaceC36437c1M148934s = C36482i1.m148934s(interfaceC35967y0);
            C35645f0.m144275o(interfaceC36437c1M148934s, "makeStarProjection(typeParameterDescriptor!!)");
            return interfaceC36437c1M148934s;
        }
        AbstractC36466d0 type = interfaceC36437c1.getType();
        C35645f0.m144275o(type, "underlyingProjection.type");
        InterfaceC36437c1 interfaceC36437c1M148995c = c36506s0.m148995c(type.mo148013J0());
        if (interfaceC36437c1M148995c == null) {
            return m148985j(interfaceC36437c1, c36506s0, i11);
        }
        if (interfaceC36437c1M148995c.mo148663b()) {
            C35645f0.m144273m(interfaceC35967y0);
            InterfaceC36437c1 interfaceC36437c1M148934s2 = C36482i1.m148934s(interfaceC35967y0);
            C35645f0.m144275o(interfaceC36437c1M148934s2, "makeStarProjection(typeParameterDescriptor!!)");
            return interfaceC36437c1M148934s2;
        }
        AbstractC36491l1 abstractC36491l1Mo148888M0 = interfaceC36437c1M148995c.getType().mo148888M0();
        Variance varianceMo148664c = interfaceC36437c1M148995c.mo148664c();
        C35645f0.m144275o(varianceMo148664c, "argument.projectionKind");
        Variance varianceMo148664c2 = interfaceC36437c1.mo148664c();
        C35645f0.m144275o(varianceMo148664c2, "underlyingProjection.projectionKind");
        if (varianceMo148664c2 != varianceMo148664c && varianceMo148664c2 != (variance2 = Variance.INVARIANT)) {
            if (varianceMo148664c == variance2) {
                varianceMo148664c = varianceMo148664c2;
            } else {
                this.f136127a.mo149004d(c36506s0.m148994b(), interfaceC35967y0, abstractC36491l1Mo148888M0);
            }
        }
        if (interfaceC35967y0 == null || (varianceMo145406l = interfaceC35967y0.mo145406l()) == null) {
            varianceMo145406l = Variance.INVARIANT;
        }
        C35645f0.m144275o(varianceMo145406l, "typeParameterDescriptor?…nce ?: Variance.INVARIANT");
        if (varianceMo145406l != varianceMo148664c && varianceMo145406l != (variance = Variance.INVARIANT)) {
            if (varianceMo148664c == variance) {
                varianceMo148664c = variance;
            } else {
                this.f136127a.mo149004d(c36506s0.m148994b(), interfaceC35967y0, abstractC36491l1Mo148888M0);
            }
        }
        m148976a(type.getAnnotations(), abstractC36491l1Mo148888M0.getAnnotations());
        return new C36470e1(varianceMo148664c, abstractC36491l1Mo148888M0 instanceof C36507t ? m148978c((C36507t) abstractC36491l1Mo148888M0, type.mo148012I0()) : m148981f(C36476g1.m148901a(abstractC36491l1Mo148888M0), type));
    }

    /* renamed from: b */
    public final void m148977b(AbstractC36466d0 abstractC36466d0, AbstractC36466d0 abstractC36466d02) {
        TypeSubstitutor typeSubstitutorM148700f = TypeSubstitutor.m148700f(abstractC36466d02);
        C35645f0.m144275o(typeSubstitutorM148700f, "create(substitutedType)");
        int i11 = 0;
        for (Object obj : abstractC36466d02.mo148011H0()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            InterfaceC36437c1 interfaceC36437c1 = (InterfaceC36437c1) obj;
            if (!interfaceC36437c1.mo148663b()) {
                AbstractC36466d0 type = interfaceC36437c1.getType();
                C35645f0.m144275o(type, "substitutedArgument.type");
                if (!TypeUtilsKt.m149009d(type)) {
                    InterfaceC36437c1 interfaceC36437c12 = abstractC36466d0.mo148011H0().get(i11);
                    InterfaceC35967y0 typeParameter = abstractC36466d0.mo148013J0().getParameters().get(i11);
                    if (this.f136128b) {
                        InterfaceC36508t0 interfaceC36508t0 = this.f136127a;
                        AbstractC36466d0 type2 = interfaceC36437c12.getType();
                        C35645f0.m144275o(type2, "unsubstitutedArgument.type");
                        AbstractC36466d0 type3 = interfaceC36437c1.getType();
                        C35645f0.m144275o(type3, "substitutedArgument.type");
                        C35645f0.m144275o(typeParameter, "typeParameter");
                        interfaceC36508t0.mo149001a(typeSubstitutorM148700f, type2, type3, typeParameter);
                    }
                }
            }
            i11 = i12;
        }
    }

    /* renamed from: c */
    public final C36507t m148978c(C36507t c36507t, C36520w0 c36520w0) {
        return c36507t.mo146273P0(m148983h(c36507t, c36520w0));
    }

    /* renamed from: d */
    public final AbstractC36484j0 m148979d(AbstractC36484j0 abstractC36484j0, C36520w0 c36520w0) {
        if (C36469e0.m148892a(abstractC36484j0)) {
            return abstractC36484j0;
        }
        return C36476g1.m148906f(abstractC36484j0, null, m148983h(abstractC36484j0, c36520w0), 1, null);
    }

    /* renamed from: e */
    public final AbstractC36484j0 m148980e(AbstractC36484j0 abstractC36484j0, AbstractC36466d0 abstractC36466d0) {
        AbstractC36484j0 abstractC36484j0M148933r = C36482i1.m148933r(abstractC36484j0, abstractC36466d0.mo146399K0());
        C35645f0.m144275o(abstractC36484j0M148933r, "makeNullableIfNeeded(thi…romType.isMarkedNullable)");
        return abstractC36484j0M148933r;
    }

    /* renamed from: f */
    public final AbstractC36484j0 m148981f(AbstractC36484j0 abstractC36484j0, AbstractC36466d0 abstractC36466d0) {
        return m148979d(m148980e(abstractC36484j0, abstractC36466d0), abstractC36466d0.mo148012I0());
    }

    /* renamed from: g */
    public final AbstractC36484j0 m148982g(C36506s0 c36506s0, C36520w0 c36520w0, boolean z11) {
        InterfaceC36526z0 interfaceC36526z0Mo477q = c36506s0.m148994b().mo477q();
        C35645f0.m144275o(interfaceC36526z0Mo477q, "descriptor.typeConstructor");
        return KotlinTypeFactory.m148651m(c36520w0, interfaceC36526z0Mo477q, c36506s0.m148993a(), z11, MemberScope.C36317b.f135693b);
    }

    /* renamed from: h */
    public final C36520w0 m148983h(AbstractC36466d0 abstractC36466d0, C36520w0 c36520w0) {
        if (C36469e0.m148892a(abstractC36466d0)) {
            return abstractC36466d0.mo148012I0();
        }
        return c36520w0.m149054i(abstractC36466d0.mo148012I0());
    }

    /* renamed from: j */
    public final InterfaceC36437c1 m148985j(InterfaceC36437c1 interfaceC36437c1, C36506s0 c36506s0, int i11) {
        AbstractC36491l1 abstractC36491l1Mo148888M0 = interfaceC36437c1.getType().mo148888M0();
        if (!C36515u.m149049a(abstractC36491l1Mo148888M0)) {
            AbstractC36484j0 abstractC36484j0M148901a = C36476g1.m148901a(abstractC36491l1Mo148888M0);
            if (!C36469e0.m148892a(abstractC36484j0M148901a) && TypeUtilsKt.m149031z(abstractC36484j0M148901a)) {
                InterfaceC36526z0 interfaceC36526z0Mo148013J0 = abstractC36484j0M148901a.mo148013J0();
                InterfaceC35860f interfaceC35860fMo486c = interfaceC36526z0Mo148013J0.mo486c();
                interfaceC36526z0Mo148013J0.getParameters().size();
                abstractC36484j0M148901a.mo148011H0().size();
                if (!(interfaceC35860fMo486c instanceof InterfaceC35967y0)) {
                    if (interfaceC35860fMo486c instanceof InterfaceC35965x0) {
                        InterfaceC35965x0 interfaceC35965x0 = (InterfaceC35965x0) interfaceC35860fMo486c;
                        if (c36506s0.m148996d(interfaceC35965x0)) {
                            this.f136127a.mo149002b(interfaceC35965x0);
                            Variance variance = Variance.INVARIANT;
                            ErrorTypeKind errorTypeKind = ErrorTypeKind.RECURSIVE_TYPE_ALIAS;
                            String string = interfaceC35965x0.getName().toString();
                            C35645f0.m144275o(string, "typeDescriptor.name.toString()");
                            return new C36470e1(variance, C40218h.m163386d(errorTypeKind, string));
                        }
                        List<InterfaceC36437c1> listMo148011H0 = abstractC36484j0M148901a.mo148011H0();
                        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listMo148011H0, 10));
                        int i12 = 0;
                        for (Object obj : listMo148011H0) {
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                C35381h0.m142553b0();
                            }
                            arrayList.add(m148987l((InterfaceC36437c1) obj, c36506s0, interfaceC36526z0Mo148013J0.getParameters().get(i12), i11 + 1));
                            i12 = i13;
                        }
                        AbstractC36484j0 abstractC36484j0M148986k = m148986k(C36506s0.f136132e.m148997a(c36506s0, interfaceC35965x0, arrayList), abstractC36484j0M148901a.mo148012I0(), abstractC36484j0M148901a.mo146399K0(), i11 + 1, false);
                        AbstractC36484j0 abstractC36484j0M148988m = m148988m(abstractC36484j0M148901a, c36506s0, i11);
                        if (!C36515u.m149049a(abstractC36484j0M148986k)) {
                            abstractC36484j0M148986k = C36496n0.m148969j(abstractC36484j0M148986k, abstractC36484j0M148988m);
                        }
                        return new C36470e1(interfaceC36437c1.mo148664c(), abstractC36484j0M148986k);
                    }
                    AbstractC36484j0 abstractC36484j0M148988m2 = m148988m(abstractC36484j0M148901a, c36506s0, i11);
                    m148977b(abstractC36484j0M148901a, abstractC36484j0M148988m2);
                    return new C36470e1(interfaceC36437c1.mo148664c(), abstractC36484j0M148988m2);
                }
            }
        }
        return interfaceC36437c1;
    }

    /* renamed from: m */
    public final AbstractC36484j0 m148988m(AbstractC36484j0 abstractC36484j0, C36506s0 c36506s0, int i11) {
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = abstractC36484j0.mo148013J0();
        List<InterfaceC36437c1> listMo148011H0 = abstractC36484j0.mo148011H0();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listMo148011H0, 10));
        int i12 = 0;
        for (Object obj : listMo148011H0) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C35381h0.m142553b0();
            }
            InterfaceC36437c1 interfaceC36437c1 = (InterfaceC36437c1) obj;
            InterfaceC36437c1 interfaceC36437c1M148987l = m148987l(interfaceC36437c1, c36506s0, interfaceC36526z0Mo148013J0.getParameters().get(i12), i11 + 1);
            if (!interfaceC36437c1M148987l.mo148663b()) {
                interfaceC36437c1M148987l = new C36470e1(interfaceC36437c1M148987l.mo148664c(), C36482i1.m148932q(interfaceC36437c1M148987l.getType(), interfaceC36437c1.getType().mo146399K0()));
            }
            arrayList.add(interfaceC36437c1M148987l);
            i12 = i13;
        }
        return C36476g1.m148906f(abstractC36484j0, arrayList, null, 2, null);
    }
}
