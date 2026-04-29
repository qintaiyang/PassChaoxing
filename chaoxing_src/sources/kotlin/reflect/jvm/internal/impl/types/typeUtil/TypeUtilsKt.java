package kotlin.reflect.jvm.internal.impl.types.typeUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35435z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36468e;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36523y;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36476g1;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36488k1;
import kotlin.reflect.jvm.internal.impl.types.C36495n;
import kotlin.reflect.jvm.internal.impl.types.C36502q0;
import kotlin.reflect.jvm.internal.impl.types.C36522x0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38926k;
import q50.InterfaceC39210l;
import t60.C40216f;
import v60.InterfaceC40682t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,406:1\n261#1,14:433\n276#1:451\n265#1,12:452\n261#1,14:464\n276#1:482\n265#1,12:483\n272#1,3:501\n276#1:508\n272#1,3:509\n276#1:516\n272#1,3:517\n276#1:524\n397#1:550\n397#1:551\n397#1:552\n1747#2,3:407\n1549#2:410\n1620#2,3:411\n1855#2,2:414\n1603#2,9:417\n1855#2:426\n1856#2:428\n1612#2:429\n766#2:430\n857#2,2:431\n1549#2:447\n1620#2,3:448\n1549#2:478\n1620#2,3:479\n1747#2,3:495\n1747#2,3:498\n1549#2:504\n1620#2,3:505\n1549#2:512\n1620#2,3:513\n1549#2:520\n1620#2,3:521\n1549#2:525\n1620#2,3:526\n1549#2:529\n1620#2,3:530\n1747#2,3:533\n288#2,2:536\n1549#2:538\n1620#2,3:539\n1549#2:542\n1620#2,3:543\n1549#2:546\n1620#2,3:547\n1#3:416\n1#3:427\n*S KotlinDebug\n*F\n+ 1 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n*L\n200#1:433,14\n200#1:451\n200#1:452,12\n201#1:464,14\n201#1:482\n201#1:483,12\n264#1:501,3\n264#1:508\n265#1:509,3\n265#1:516\n267#1:517,3\n267#1:524\n389#1:550\n392#1:551\n395#1:552\n90#1:407,3\n141#1:410\n141#1:411,3\n157#1:414,2\n183#1:417,9\n183#1:426\n183#1:428\n183#1:429\n189#1:430\n189#1:431,2\n200#1:447\n200#1:448,3\n201#1:478\n201#1:479,3\n239#1:495,3\n251#1:498,3\n264#1:504\n264#1:505,3\n265#1:512\n265#1:513,3\n267#1:520\n267#1:521,3\n274#1:525\n274#1:526,3\n281#1:529\n281#1:530,3\n307#1:533,3\n314#1:536,2\n324#1:538\n324#1:539,3\n343#1:542\n343#1:543,3\n351#1:546\n351#1:547,3\n183#1:427\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TypeUtilsKt {
    /* renamed from: A */
    public static final boolean m149005A(@Nullable AbstractC36466d0 abstractC36466d0) {
        return abstractC36466d0 == null || m149007b(abstractC36466d0, new InterfaceC39210l<AbstractC36491l1, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt$shouldBeUpdated$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull AbstractC36491l1 it) {
                C35645f0.m144276p(it, "it");
                return Boolean.valueOf((it instanceof C36502q0) || (it.mo148013J0() instanceof InterfaceC40682t) || C36469e0.m148892a(it));
            }
        });
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC36437c1 m149006a(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return new C36470e1(abstractC36466d0);
    }

    /* renamed from: b */
    public static final boolean m149007b(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC39210l<? super AbstractC36491l1, Boolean> predicate) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        return C36482i1.m148918c(abstractC36466d0, predicate);
    }

    /* renamed from: d */
    public static final boolean m149009d(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return m149007b(abstractC36466d0, new InterfaceC39210l<AbstractC36491l1, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt$containsTypeAliasParameters$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull AbstractC36491l1 it) {
                C35645f0.m144276p(it, "it");
                InterfaceC35860f interfaceC35860fMo486c = it.mo148013J0().mo486c();
                return Boolean.valueOf(interfaceC35860fMo486c != null ? TypeUtilsKt.m149024s(interfaceC35860fMo486c) : false);
            }
        });
    }

    /* renamed from: e */
    public static final boolean m149010e(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return C36482i1.m148918c(abstractC36466d0, new InterfaceC39210l<AbstractC36491l1, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt$containsTypeParameter$1
            @Override // q50.InterfaceC39210l
            public final Boolean invoke(AbstractC36491l1 abstractC36491l1) {
                return Boolean.valueOf(C36482i1.m148928m(abstractC36491l1));
            }
        });
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC36437c1 m149011f(@NotNull AbstractC36466d0 type, @NotNull Variance projectionKind, @Nullable InterfaceC35967y0 interfaceC35967y0) {
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(projectionKind, "projectionKind");
        if ((interfaceC35967y0 != null ? interfaceC35967y0.mo145406l() : null) == projectionKind) {
            projectionKind = Variance.INVARIANT;
        }
        return new C36470e1(projectionKind, type);
    }

    @NotNull
    /* renamed from: g */
    public static final Set<InterfaceC35967y0> m149012g(@NotNull AbstractC36466d0 abstractC36466d0, @Nullable Set<? extends InterfaceC35967y0> set) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m149013h(abstractC36466d0, abstractC36466d0, linkedHashSet, set);
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: i */
    public static final AbstractC35802g m149014i(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        AbstractC35802g abstractC35802gMo145453s = abstractC36466d0.mo148013J0().mo145453s();
        C35645f0.m144275o(abstractC35802gMo145453s, "constructor.builtIns");
        return abstractC35802gMo145453s;
    }

    @NotNull
    /* renamed from: j */
    public static final AbstractC36466d0 m149015j(@NotNull InterfaceC35967y0 interfaceC35967y0) {
        Object obj;
        C35645f0.m144276p(interfaceC35967y0, "<this>");
        List<AbstractC36466d0> upperBounds = interfaceC35967y0.getUpperBounds();
        C35645f0.m144275o(upperBounds, "upperBounds");
        upperBounds.isEmpty();
        List<AbstractC36466d0> upperBounds2 = interfaceC35967y0.getUpperBounds();
        C35645f0.m144275o(upperBounds2, "upperBounds");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC35860f interfaceC35860fMo486c = ((AbstractC36466d0) next).mo148013J0().mo486c();
            InterfaceC35854d interfaceC35854d = interfaceC35860fMo486c instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo486c : null;
            if (interfaceC35854d != null && interfaceC35854d.mo470h() != ClassKind.INTERFACE && interfaceC35854d.mo470h() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        AbstractC36466d0 abstractC36466d0 = (AbstractC36466d0) obj;
        if (abstractC36466d0 != null) {
            return abstractC36466d0;
        }
        List<AbstractC36466d0> upperBounds3 = interfaceC35967y0.getUpperBounds();
        C35645f0.m144275o(upperBounds3, "upperBounds");
        Object objM143185G2 = C35411r0.m143185G2(upperBounds3);
        C35645f0.m144275o(objM143185G2, "upperBounds.first()");
        return (AbstractC36466d0) objM143185G2;
    }

    @InterfaceC38926k
    /* renamed from: k */
    public static final boolean m149016k(@NotNull InterfaceC35967y0 typeParameter) {
        C35645f0.m144276p(typeParameter, "typeParameter");
        return m149018m(typeParameter, null, null, 6, null);
    }

    @InterfaceC38926k
    /* renamed from: l */
    public static final boolean m149017l(@NotNull InterfaceC35967y0 typeParameter, @Nullable InterfaceC36526z0 interfaceC36526z0, @Nullable Set<? extends InterfaceC35967y0> set) {
        C35645f0.m144276p(typeParameter, "typeParameter");
        List<AbstractC36466d0> upperBounds = typeParameter.getUpperBounds();
        C35645f0.m144275o(upperBounds, "typeParameter.upperBounds");
        List<AbstractC36466d0> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (AbstractC36466d0 upperBound : list) {
            C35645f0.m144275o(upperBound, "upperBound");
            if (m149008c(upperBound, typeParameter.mo145407u().mo148013J0(), set) && (interfaceC36526z0 == null || C35645f0.m144267g(upperBound.mo148013J0(), interfaceC36526z0))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static /* synthetic */ boolean m149018m(InterfaceC35967y0 interfaceC35967y0, InterfaceC36526z0 interfaceC36526z0, Set set, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC36526z0 = null;
        }
        if ((i11 & 4) != 0) {
            set = null;
        }
        return m149017l(interfaceC35967y0, interfaceC36526z0, set);
    }

    /* renamed from: n */
    public static final boolean m149019n(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return AbstractC35802g.m145177f0(abstractC36466d0);
    }

    /* renamed from: o */
    public static final boolean m149020o(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return AbstractC35802g.m145185n0(abstractC36466d0);
    }

    /* renamed from: p */
    public static final boolean m149021p(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        if (abstractC36466d0 instanceof AbstractC36468e) {
            return true;
        }
        return (abstractC36466d0 instanceof C36495n) && (((C36495n) abstractC36466d0).m148954V0() instanceof AbstractC36468e);
    }

    /* renamed from: q */
    public static final boolean m149022q(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        if (abstractC36466d0 instanceof C36502q0) {
            return true;
        }
        return (abstractC36466d0 instanceof C36495n) && (((C36495n) abstractC36466d0).m148954V0() instanceof C36502q0);
    }

    /* renamed from: r */
    public static final boolean m149023r(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull AbstractC36466d0 superType) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        C35645f0.m144276p(superType, "superType");
        return InterfaceC36447e.f136058a.mo148839d(abstractC36466d0, superType);
    }

    /* renamed from: s */
    public static final boolean m149024s(@NotNull InterfaceC35860f interfaceC35860f) {
        C35645f0.m144276p(interfaceC35860f, "<this>");
        return (interfaceC35860f instanceof InterfaceC35967y0) && (((InterfaceC35967y0) interfaceC35860f).mo468b() instanceof InterfaceC35965x0);
    }

    /* renamed from: t */
    public static final boolean m149025t(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return C36482i1.m148928m(abstractC36466d0);
    }

    /* renamed from: u */
    public static final boolean m149026u(@NotNull AbstractC36466d0 type) {
        C35645f0.m144276p(type, "type");
        return (type instanceof C40216f) && ((C40216f) type).m163379T0().isUnresolved();
    }

    @NotNull
    /* renamed from: v */
    public static final AbstractC36466d0 m149027v(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        AbstractC36466d0 abstractC36466d0M148929n = C36482i1.m148929n(abstractC36466d0);
        C35645f0.m144275o(abstractC36466d0M148929n, "makeNotNullable(this)");
        return abstractC36466d0M148929n;
    }

    @NotNull
    /* renamed from: w */
    public static final AbstractC36466d0 m149028w(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        AbstractC36466d0 abstractC36466d0M148930o = C36482i1.m148930o(abstractC36466d0);
        C35645f0.m144275o(abstractC36466d0M148930o, "makeNullable(this)");
        return abstractC36466d0M148930o;
    }

    @NotNull
    /* renamed from: x */
    public static final AbstractC36466d0 m149029x(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35844e newAnnotations) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        C35645f0.m144276p(newAnnotations, "newAnnotations");
        return (abstractC36466d0.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? abstractC36466d0 : abstractC36466d0.mo148888M0().mo146273P0(C36522x0.m149065a(abstractC36466d0.mo148012I0(), newAnnotations));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [kotlin.reflect.jvm.internal.impl.types.l1] */
    @NotNull
    /* renamed from: y */
    public static final AbstractC36466d0 m149030y(@NotNull AbstractC36466d0 abstractC36466d0) {
        AbstractC36484j0 abstractC36484j0M148906f;
        C35645f0.m144276p(abstractC36466d0, "<this>");
        AbstractC36491l1 abstractC36491l1Mo148888M0 = abstractC36466d0.mo148888M0();
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36523y) {
            AbstractC36523y abstractC36523y = (AbstractC36523y) abstractC36491l1Mo148888M0;
            AbstractC36484j0 abstractC36484j0M149067R0 = abstractC36523y.m149067R0();
            if (!abstractC36484j0M149067R0.mo148013J0().getParameters().isEmpty() && abstractC36484j0M149067R0.mo148013J0().mo486c() != null) {
                List<InterfaceC35967y0> parameters = abstractC36484j0M149067R0.mo148013J0().getParameters();
                C35645f0.m144275o(parameters, "constructor.parameters");
                List<InterfaceC35967y0> list = parameters;
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new StarProjectionImpl((InterfaceC35967y0) it.next()));
                }
                abstractC36484j0M149067R0 = C36476g1.m148906f(abstractC36484j0M149067R0, arrayList, null, 2, null);
            }
            AbstractC36484j0 abstractC36484j0M149068S0 = abstractC36523y.m149068S0();
            if (!abstractC36484j0M149068S0.mo148013J0().getParameters().isEmpty() && abstractC36484j0M149068S0.mo148013J0().mo486c() != null) {
                List<InterfaceC35967y0> parameters2 = abstractC36484j0M149068S0.mo148013J0().getParameters();
                C35645f0.m144275o(parameters2, "constructor.parameters");
                List<InterfaceC35967y0> list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new StarProjectionImpl((InterfaceC35967y0) it2.next()));
                }
                abstractC36484j0M149068S0 = C36476g1.m148906f(abstractC36484j0M149068S0, arrayList2, null, 2, null);
            }
            abstractC36484j0M148906f = KotlinTypeFactory.m148643d(abstractC36484j0M149067R0, abstractC36484j0M149068S0);
        } else {
            if (!(abstractC36491l1Mo148888M0 instanceof AbstractC36484j0)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC36484j0 abstractC36484j0 = (AbstractC36484j0) abstractC36491l1Mo148888M0;
            boolean zIsEmpty = abstractC36484j0.mo148013J0().getParameters().isEmpty();
            abstractC36484j0M148906f = abstractC36484j0;
            if (!zIsEmpty) {
                InterfaceC35860f interfaceC35860fMo486c = abstractC36484j0.mo148013J0().mo486c();
                abstractC36484j0M148906f = abstractC36484j0;
                if (interfaceC35860fMo486c != null) {
                    List<InterfaceC35967y0> parameters3 = abstractC36484j0.mo148013J0().getParameters();
                    C35645f0.m144275o(parameters3, "constructor.parameters");
                    List<InterfaceC35967y0> list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new StarProjectionImpl((InterfaceC35967y0) it3.next()));
                    }
                    abstractC36484j0M148906f = C36476g1.m148906f(abstractC36484j0, arrayList3, null, 2, null);
                }
            }
        }
        return C36488k1.m148946b(abstractC36484j0M148906f, abstractC36491l1Mo148888M0);
    }

    /* renamed from: z */
    public static final boolean m149031z(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return m149007b(abstractC36466d0, new InterfaceC39210l<AbstractC36491l1, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt$requiresTypeAliasExpansion$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull AbstractC36491l1 it) {
                C35645f0.m144276p(it, "it");
                InterfaceC35860f interfaceC35860fMo486c = it.mo148013J0().mo486c();
                boolean z11 = false;
                if (interfaceC35860fMo486c != null && ((interfaceC35860fMo486c instanceof InterfaceC35965x0) || (interfaceC35860fMo486c instanceof InterfaceC35967y0))) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
            }
        });
    }

    /* renamed from: c */
    public static final boolean m149008c(AbstractC36466d0 abstractC36466d0, InterfaceC36526z0 interfaceC36526z0, Set<? extends InterfaceC35967y0> set) {
        InterfaceC35863g interfaceC35863g;
        List<InterfaceC35967y0> listMo482v;
        InterfaceC35967y0 interfaceC35967y0;
        boolean zM149008c;
        if (C35645f0.m144267g(abstractC36466d0.mo148013J0(), interfaceC36526z0)) {
            return true;
        }
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c instanceof InterfaceC35863g) {
            interfaceC35863g = (InterfaceC35863g) interfaceC35860fMo486c;
        } else {
            interfaceC35863g = null;
        }
        if (interfaceC35863g != null) {
            listMo482v = interfaceC35863g.mo482v();
        } else {
            listMo482v = null;
        }
        Iterable<C35435z0> iterableM143348m6 = C35411r0.m143348m6(abstractC36466d0.mo148011H0());
        if ((iterableM143348m6 instanceof Collection) && ((Collection) iterableM143348m6).isEmpty()) {
            return false;
        }
        for (C35435z0 c35435z0 : iterableM143348m6) {
            int iM143473a = c35435z0.m143473a();
            InterfaceC36437c1 interfaceC36437c1 = (InterfaceC36437c1) c35435z0.m143474b();
            if (listMo482v != null) {
                interfaceC35967y0 = (InterfaceC35967y0) C35411r0.m143290b3(listMo482v, iM143473a);
            } else {
                interfaceC35967y0 = null;
            }
            if ((interfaceC35967y0 != null && set != null && set.contains(interfaceC35967y0)) || interfaceC36437c1.mo148663b()) {
                zM149008c = false;
            } else {
                AbstractC36466d0 type = interfaceC36437c1.getType();
                C35645f0.m144275o(type, "argument.type");
                zM149008c = m149008c(type, interfaceC36526z0, set);
            }
            if (zM149008c) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static final void m149013h(AbstractC36466d0 abstractC36466d0, AbstractC36466d0 abstractC36466d02, Set<InterfaceC35967y0> set, Set<? extends InterfaceC35967y0> set2) {
        InterfaceC35863g interfaceC35863g;
        List<InterfaceC35967y0> listMo482v;
        InterfaceC35967y0 interfaceC35967y0;
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c instanceof InterfaceC35967y0) {
            if (!C35645f0.m144267g(abstractC36466d0.mo148013J0(), abstractC36466d02.mo148013J0())) {
                set.add(interfaceC35860fMo486c);
                return;
            }
            for (AbstractC36466d0 upperBound : ((InterfaceC35967y0) interfaceC35860fMo486c).getUpperBounds()) {
                C35645f0.m144275o(upperBound, "upperBound");
                m149013h(upperBound, abstractC36466d02, set, set2);
            }
            return;
        }
        InterfaceC35860f interfaceC35860fMo486c2 = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c2 instanceof InterfaceC35863g) {
            interfaceC35863g = (InterfaceC35863g) interfaceC35860fMo486c2;
        } else {
            interfaceC35863g = null;
        }
        if (interfaceC35863g != null) {
            listMo482v = interfaceC35863g.mo482v();
        } else {
            listMo482v = null;
        }
        int i11 = 0;
        for (InterfaceC36437c1 interfaceC36437c1 : abstractC36466d0.mo148011H0()) {
            int i12 = i11 + 1;
            if (listMo482v != null) {
                interfaceC35967y0 = (InterfaceC35967y0) C35411r0.m143290b3(listMo482v, i11);
            } else {
                interfaceC35967y0 = null;
            }
            if ((interfaceC35967y0 == null || set2 == null || !set2.contains(interfaceC35967y0)) && !interfaceC36437c1.mo148663b() && !C35411r0.m143284a2(set, interfaceC36437c1.getType().mo148013J0().mo486c()) && !C35645f0.m144267g(interfaceC36437c1.getType().mo148013J0(), abstractC36466d02.mo148013J0())) {
                AbstractC36466d0 type = interfaceC36437c1.getType();
                C35645f0.m144275o(type, "argument.type");
                m149013h(type, abstractC36466d02, set, set2);
            }
            i11 = i12;
        }
    }
}
