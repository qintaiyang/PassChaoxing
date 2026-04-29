package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.C35485h0;
import kotlin.C35632j1;
import kotlin.InterfaceC35477f0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35411r0;
import kotlin.collections.C35421u1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36407f;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36431a1;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.checker.C36446d;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import t60.C40216f;
import t60.C40218h;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypeParameterUpperBoundEraser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1179#2,2:159\n1253#2,4:161\n1549#2:166\n1620#2,3:167\n1#3:165\n*S KotlinDebug\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser\n*L\n77#1:159,2\n77#1:161,4\n100#1:166\n100#1:167,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TypeParameterUpperBoundEraser {

    /* renamed from: f */
    @NotNull
    public static final C36425a f136024f = new C36425a(null);

    /* renamed from: a */
    @NotNull
    public final C36517v f136025a;

    /* renamed from: b */
    @NotNull
    public final C36434b1 f136026b;

    /* renamed from: c */
    @NotNull
    public final LockBasedStorageManager f136027c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC35477f0 f136028d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC36407f<C36426b, AbstractC36466d0> f136029e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nTypeParameterUpperBoundEraser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser$Companion\n+ 2 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n261#2,14:159\n276#2:177\n1549#3:173\n1620#3,3:174\n*S KotlinDebug\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser$Companion\n*L\n140#1:159,14\n140#1:177\n140#1:173\n140#1:174,3\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser$a */
    public static final class C36425a {
        public /* synthetic */ C36425a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C36425a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0147  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01e6  */
        @NotNull
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final AbstractC36466d0 m148692a(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull TypeSubstitutor substitutor, @Nullable Set<? extends InterfaceC35967y0> set, boolean z11) {
            AbstractC36491l1 abstractC36491l1M148906f;
            AbstractC36466d0 type;
            AbstractC36466d0 type2;
            AbstractC36466d0 type3;
            C35645f0.m144276p(abstractC36466d0, "<this>");
            C35645f0.m144276p(substitutor, "substitutor");
            AbstractC36491l1 abstractC36491l1Mo148888M0 = abstractC36466d0.mo148888M0();
            if (abstractC36491l1Mo148888M0 instanceof AbstractC36523y) {
                AbstractC36523y abstractC36523y = (AbstractC36523y) abstractC36491l1Mo148888M0;
                AbstractC36484j0 abstractC36484j0M149067R0 = abstractC36523y.m149067R0();
                if (!abstractC36484j0M149067R0.mo148013J0().getParameters().isEmpty() && abstractC36484j0M149067R0.mo148013J0().mo486c() != null) {
                    List<InterfaceC35967y0> parameters = abstractC36484j0M149067R0.mo148013J0().getParameters();
                    C35645f0.m144275o(parameters, "constructor.parameters");
                    List<InterfaceC35967y0> list = parameters;
                    ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                    for (InterfaceC35967y0 interfaceC35967y0 : list) {
                        InterfaceC36437c1 starProjectionImpl = (InterfaceC36437c1) C35411r0.m143290b3(abstractC36466d0.mo148011H0(), interfaceC35967y0.getIndex());
                        if (!z11 || starProjectionImpl == null || (type3 = starProjectionImpl.getType()) == null) {
                            boolean z12 = set != null && set.contains(interfaceC35967y0);
                            if (starProjectionImpl == null || z12) {
                                starProjectionImpl = new StarProjectionImpl(interfaceC35967y0);
                            } else {
                                AbstractC36473f1 abstractC36473f1M148706j = substitutor.m148706j();
                                AbstractC36466d0 type4 = starProjectionImpl.getType();
                                C35645f0.m144275o(type4, "argument.type");
                                if (abstractC36473f1M148706j.mo146262e(type4) == null) {
                                }
                            }
                        } else {
                            C35645f0.m144275o(type3, "type");
                            if (!TypeUtilsKt.m149010e(type3)) {
                            }
                        }
                        arrayList.add(starProjectionImpl);
                    }
                    abstractC36484j0M149067R0 = C36476g1.m148906f(abstractC36484j0M149067R0, arrayList, null, 2, null);
                }
                AbstractC36484j0 abstractC36484j0M149068S0 = abstractC36523y.m149068S0();
                if (!abstractC36484j0M149068S0.mo148013J0().getParameters().isEmpty() && abstractC36484j0M149068S0.mo148013J0().mo486c() != null) {
                    List<InterfaceC35967y0> parameters2 = abstractC36484j0M149068S0.mo148013J0().getParameters();
                    C35645f0.m144275o(parameters2, "constructor.parameters");
                    List<InterfaceC35967y0> list2 = parameters2;
                    ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list2, 10));
                    for (InterfaceC35967y0 interfaceC35967y02 : list2) {
                        InterfaceC36437c1 starProjectionImpl2 = (InterfaceC36437c1) C35411r0.m143290b3(abstractC36466d0.mo148011H0(), interfaceC35967y02.getIndex());
                        if (!z11 || starProjectionImpl2 == null || (type2 = starProjectionImpl2.getType()) == null) {
                            boolean z13 = set != null && set.contains(interfaceC35967y02);
                            if (starProjectionImpl2 == null || z13) {
                                starProjectionImpl2 = new StarProjectionImpl(interfaceC35967y02);
                            } else {
                                AbstractC36473f1 abstractC36473f1M148706j2 = substitutor.m148706j();
                                AbstractC36466d0 type5 = starProjectionImpl2.getType();
                                C35645f0.m144275o(type5, "argument.type");
                                if (abstractC36473f1M148706j2.mo146262e(type5) == null) {
                                }
                            }
                        } else {
                            C35645f0.m144275o(type2, "type");
                            if (!TypeUtilsKt.m149010e(type2)) {
                            }
                        }
                        arrayList2.add(starProjectionImpl2);
                    }
                    abstractC36484j0M149068S0 = C36476g1.m148906f(abstractC36484j0M149068S0, arrayList2, null, 2, null);
                }
                abstractC36491l1M148906f = KotlinTypeFactory.m148643d(abstractC36484j0M149067R0, abstractC36484j0M149068S0);
            } else {
                if (!(abstractC36491l1Mo148888M0 instanceof AbstractC36484j0)) {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC36484j0 abstractC36484j0 = (AbstractC36484j0) abstractC36491l1Mo148888M0;
                if (abstractC36484j0.mo148013J0().getParameters().isEmpty() || abstractC36484j0.mo148013J0().mo486c() == null) {
                    abstractC36491l1M148906f = abstractC36484j0;
                } else {
                    List<InterfaceC35967y0> parameters3 = abstractC36484j0.mo148013J0().getParameters();
                    C35645f0.m144275o(parameters3, "constructor.parameters");
                    List<InterfaceC35967y0> list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(list3, 10));
                    for (InterfaceC35967y0 interfaceC35967y03 : list3) {
                        InterfaceC36437c1 starProjectionImpl3 = (InterfaceC36437c1) C35411r0.m143290b3(abstractC36466d0.mo148011H0(), interfaceC35967y03.getIndex());
                        if (!z11 || starProjectionImpl3 == null || (type = starProjectionImpl3.getType()) == null) {
                            boolean z14 = set != null && set.contains(interfaceC35967y03);
                            if (starProjectionImpl3 == null || z14) {
                                starProjectionImpl3 = new StarProjectionImpl(interfaceC35967y03);
                            } else {
                                AbstractC36473f1 abstractC36473f1M148706j3 = substitutor.m148706j();
                                AbstractC36466d0 type6 = starProjectionImpl3.getType();
                                C35645f0.m144275o(type6, "argument.type");
                                if (abstractC36473f1M148706j3.mo146262e(type6) == null) {
                                }
                            }
                        } else {
                            C35645f0.m144275o(type, "type");
                            if (!TypeUtilsKt.m149010e(type)) {
                            }
                        }
                        arrayList3.add(starProjectionImpl3);
                    }
                    abstractC36491l1M148906f = C36476g1.m148906f(abstractC36484j0, arrayList3, null, 2, null);
                }
            }
            AbstractC36466d0 abstractC36466d0M148709n = substitutor.m148709n(C36488k1.m148946b(abstractC36491l1M148906f, abstractC36491l1Mo148888M0), Variance.OUT_VARIANCE);
            C35645f0.m144275o(abstractC36466d0M148709n, "substitutor.safeSubstitu…s, Variance.OUT_VARIANCE)");
            return abstractC36466d0M148709n;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser$b */
    public static final class C36426b {

        /* renamed from: a */
        @NotNull
        public final InterfaceC35967y0 f136030a;

        /* renamed from: b */
        @NotNull
        public final C36519w f136031b;

        public C36426b(@NotNull InterfaceC35967y0 typeParameter, @NotNull C36519w typeAttr) {
            C35645f0.m144276p(typeParameter, "typeParameter");
            C35645f0.m144276p(typeAttr, "typeAttr");
            this.f136030a = typeParameter;
            this.f136031b = typeAttr;
        }

        @NotNull
        /* renamed from: a */
        public final C36519w m148693a() {
            return this.f136031b;
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC35967y0 m148694b() {
            return this.f136030a;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof C36426b)) {
                return false;
            }
            C36426b c36426b = (C36426b) obj;
            return C35645f0.m144267g(c36426b.f136030a, this.f136030a) && C35645f0.m144267g(c36426b.f136031b, this.f136031b);
        }

        public int hashCode() {
            int iHashCode = this.f136030a.hashCode();
            return iHashCode + (iHashCode * 31) + this.f136031b.hashCode();
        }

        @NotNull
        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f136030a + ", typeAttr=" + this.f136031b + ')';
        }
    }

    public TypeParameterUpperBoundEraser(@NotNull C36517v projectionComputer, @NotNull C36434b1 options) {
        C35645f0.m144276p(projectionComputer, "projectionComputer");
        C35645f0.m144276p(options, "options");
        this.f136025a = projectionComputer;
        this.f136026b = options;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Type parameter upper bound erasure results");
        this.f136027c = lockBasedStorageManager;
        this.f136028d = C35485h0.m143661c(new InterfaceC39199a<C40216f>() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser$erroneousErasedBound$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final C40216f invoke() {
                return C40218h.m163386d(ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, this.this$0.toString());
            }
        });
        InterfaceC36407f<C36426b, AbstractC36466d0> interfaceC36407fMo148552a = lockBasedStorageManager.mo148552a(new InterfaceC39210l<C36426b, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser$getErasedUpperBound$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            public final AbstractC36466d0 invoke(TypeParameterUpperBoundEraser.C36426b c36426b) {
                return this.this$0.m148689d(c36426b.m148694b(), c36426b.m148693a());
            }
        });
        C35645f0.m144275o(interfaceC36407fMo148552a, "storage.createMemoizedFu…ameter, typeAttr) }\n    }");
        this.f136029e = interfaceC36407fMo148552a;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC36466d0 m148688c(@NotNull InterfaceC35967y0 typeParameter, @NotNull C36519w typeAttr) {
        C35645f0.m144276p(typeParameter, "typeParameter");
        C35645f0.m144276p(typeAttr, "typeAttr");
        AbstractC36466d0 abstractC36466d0Invoke = this.f136029e.invoke(new C36426b(typeParameter, typeAttr));
        C35645f0.m144275o(abstractC36466d0Invoke, "getErasedUpperBound(Data…typeParameter, typeAttr))");
        return abstractC36466d0Invoke;
    }

    /* renamed from: e */
    public final C40216f m148690e() {
        return (C40216f) this.f136028d.getValue();
    }

    /* renamed from: b */
    public final AbstractC36466d0 m148687b(C36519w c36519w) {
        AbstractC36466d0 abstractC36466d0M149030y;
        AbstractC36484j0 abstractC36484j0Mo146281a = c36519w.mo146281a();
        if (abstractC36484j0Mo146281a != null && (abstractC36466d0M149030y = TypeUtilsKt.m149030y(abstractC36484j0Mo146281a)) != null) {
            return abstractC36466d0M149030y;
        }
        return m148690e();
    }

    /* renamed from: d */
    public final AbstractC36466d0 m148689d(InterfaceC35967y0 interfaceC35967y0, C36519w c36519w) {
        InterfaceC36437c1 interfaceC36437c1Mo146296a;
        Set<InterfaceC35967y0> setMo146283c = c36519w.mo146283c();
        if (setMo146283c != null && setMo146283c.contains(interfaceC35967y0.mo145348a())) {
            return m148687b(c36519w);
        }
        AbstractC36484j0 abstractC36484j0Mo145407u = interfaceC35967y0.mo145407u();
        C35645f0.m144275o(abstractC36484j0Mo145407u, "typeParameter.defaultType");
        Set<InterfaceC35967y0> setM149012g = TypeUtilsKt.m149012g(abstractC36484j0Mo145407u, setMo146283c);
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(setM149012g, 10)), 16));
        for (InterfaceC35967y0 interfaceC35967y02 : setM149012g) {
            if (setMo146283c != null && setMo146283c.contains(interfaceC35967y02)) {
                interfaceC36437c1Mo146296a = C36482i1.m148935t(interfaceC35967y02, c36519w);
                C35645f0.m144275o(interfaceC36437c1Mo146296a, "makeStarProjection(it, typeAttr)");
            } else {
                interfaceC36437c1Mo146296a = this.f136025a.mo146296a(interfaceC35967y02, c36519w, this, m148688c(interfaceC35967y02, c36519w.mo146284d(interfaceC35967y0)));
            }
            Pair pairM144207a = C35632j1.m144207a(interfaceC35967y02.mo477q(), interfaceC36437c1Mo146296a);
            linkedHashMap.put(pairM144207a.getFirst(), pairM144207a.getSecond());
        }
        TypeSubstitutor typeSubstitutorM148701g = TypeSubstitutor.m148701g(AbstractC36431a1.a.m148731e(AbstractC36431a1.f136040c, linkedHashMap, false, 2, null));
        C35645f0.m144275o(typeSubstitutorM148701g, "create(TypeConstructorSu…ap(erasedTypeParameters))");
        List<AbstractC36466d0> upperBounds = interfaceC35967y0.getUpperBounds();
        C35645f0.m144275o(upperBounds, "typeParameter.upperBounds");
        Set<AbstractC36466d0> setM148691f = m148691f(typeSubstitutorM148701g, upperBounds, c36519w);
        if (!setM148691f.isEmpty()) {
            if (!this.f136026b.m148742a()) {
                if (setM148691f.size() == 1) {
                    return (AbstractC36466d0) C35411r0.m143337k5(setM148691f);
                }
                throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
            }
            List listM143288a6 = C35411r0.m143288a6(setM148691f);
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM143288a6, 10));
            Iterator it = listM143288a6.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC36466d0) it.next()).mo148888M0());
            }
            return C36446d.m148837a(arrayList);
        }
        return m148687b(c36519w);
    }

    /* renamed from: f */
    public final Set<AbstractC36466d0> m148691f(TypeSubstitutor typeSubstitutor, List<? extends AbstractC36466d0> list, C36519w c36519w) {
        Set setM143429d = C35421u1.m143429d();
        for (AbstractC36466d0 abstractC36466d0 : list) {
            InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
            if (interfaceC35860fMo486c instanceof InterfaceC35854d) {
                setM143429d.add(f136024f.m148692a(abstractC36466d0, typeSubstitutor, c36519w.mo146283c(), this.f136026b.m148743b()));
            } else if (interfaceC35860fMo486c instanceof InterfaceC35967y0) {
                Set<InterfaceC35967y0> setMo146283c = c36519w.mo146283c();
                if (setMo146283c != null && setMo146283c.contains(interfaceC35860fMo486c)) {
                    setM143429d.add(m148687b(c36519w));
                } else {
                    List<AbstractC36466d0> upperBounds = ((InterfaceC35967y0) interfaceC35860fMo486c).getUpperBounds();
                    C35645f0.m144275o(upperBounds, "declaration.upperBounds");
                    setM143429d.addAll(m148691f(typeSubstitutor, upperBounds, c36519w));
                }
            }
            if (!this.f136026b.m148742a()) {
                break;
            }
        }
        return C35421u1.m143426a(setM143429d);
    }

    public /* synthetic */ TypeParameterUpperBoundEraser(C36517v c36517v, C36434b1 c36434b1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36517v, (i11 & 2) != 0 ? new C36434b1(false, false) : c36434b1);
    }
}
