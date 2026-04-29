package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.C36433b0;
import kotlin.reflect.jvm.internal.impl.types.C36495n;
import kotlin.reflect.jvm.internal.impl.types.C36496n0;
import kotlin.reflect.jvm.internal.impl.types.C36502q0;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nIntersectionType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/TypeIntersector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1549#2:184\n1620#2,2:185\n1622#2:188\n1789#2,3:189\n1620#2,3:192\n1549#2:195\n1620#2,3:196\n2661#2,7:199\n1747#2,3:206\n1#3:187\n*S KotlinDebug\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/TypeIntersector\n*L\n80#1:184\n80#1:185,2\n80#1:188\n87#1:189,3\n98#1:192,3\n104#1:195\n104#1:196,3\n104#1:199,7\n137#1:206,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TypeIntersector {

    /* renamed from: a */
    @NotNull
    public static final TypeIntersector f136055a = new TypeIntersector();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ResultNullability {
        public static final ResultNullability START = new START("START", 0);
        public static final ResultNullability ACCEPT_NULL = new ACCEPT_NULL("ACCEPT_NULL", 1);
        public static final ResultNullability UNKNOWN = new UNKNOWN("UNKNOWN", 2);
        public static final ResultNullability NOT_NULL = new NOT_NULL("NOT_NULL", 3);
        private static final /* synthetic */ ResultNullability[] $VALUES = $values();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class ACCEPT_NULL extends ResultNullability {
            public ACCEPT_NULL(String str, int i11) {
                super(str, i11, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public ResultNullability combine(@NotNull AbstractC36491l1 nextType) {
                C35645f0.m144276p(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class NOT_NULL extends ResultNullability {
            public NOT_NULL(String str, int i11) {
                super(str, i11, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public NOT_NULL combine(@NotNull AbstractC36491l1 nextType) {
                C35645f0.m144276p(nextType, "nextType");
                return this;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class START extends ResultNullability {
            public START(String str, int i11) {
                super(str, i11, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public ResultNullability combine(@NotNull AbstractC36491l1 nextType) {
                C35645f0.m144276p(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class UNKNOWN extends ResultNullability {
            public UNKNOWN(String str, int i11) {
                super(str, i11, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public ResultNullability combine(@NotNull AbstractC36491l1 nextType) {
                C35645f0.m144276p(nextType, "nextType");
                ResultNullability resultNullability = getResultNullability(nextType);
                return resultNullability == ResultNullability.ACCEPT_NULL ? this : resultNullability;
            }
        }

        private static final /* synthetic */ ResultNullability[] $values() {
            return new ResultNullability[]{START, ACCEPT_NULL, UNKNOWN, NOT_NULL};
        }

        public /* synthetic */ ResultNullability(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i11);
        }

        @NotNull
        public abstract ResultNullability combine(@NotNull AbstractC36491l1 abstractC36491l1);

        private ResultNullability(String str, int i11) {
        }

        public static ResultNullability valueOf(String str) {
            return (ResultNullability) Enum.valueOf(ResultNullability.class, str);
        }

        public static ResultNullability[] values() {
            return (ResultNullability[]) $VALUES.clone();
        }

        @NotNull
        public final ResultNullability getResultNullability(@NotNull AbstractC36491l1 abstractC36491l1) {
            C35645f0.m144276p(abstractC36491l1, "<this>");
            return abstractC36491l1.mo146399K0() ? ACCEPT_NULL : ((abstractC36491l1 instanceof C36495n) && (((C36495n) abstractC36491l1).m148954V0() instanceof C36502q0)) ? NOT_NULL : abstractC36491l1 instanceof C36502q0 ? UNKNOWN : C36455m.f136073a.m148867a(abstractC36491l1) ? NOT_NULL : UNKNOWN;
        }
    }

    /* renamed from: b */
    public final Collection<AbstractC36484j0> m148760b(Collection<? extends AbstractC36484j0> collection, InterfaceC39214p<? super AbstractC36484j0, ? super AbstractC36484j0, Boolean> interfaceC39214p) {
        ArrayList arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        C35645f0.m144275o(it, "filteredTypes.iterator()");
        while (it.hasNext()) {
            AbstractC36484j0 upper = (AbstractC36484j0) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    AbstractC36484j0 lower = (AbstractC36484j0) it2.next();
                    if (lower != upper) {
                        C35645f0.m144275o(lower, "lower");
                        C35645f0.m144275o(upper, "upper");
                        if (interfaceC39214p.invoke(lower, upper).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC36484j0 m148761c(@NotNull List<? extends AbstractC36484j0> types) {
        C35645f0.m144276p(types, "types");
        types.size();
        ArrayList<AbstractC36484j0> arrayList = new ArrayList();
        for (AbstractC36484j0 abstractC36484j0 : types) {
            if (abstractC36484j0.mo148013J0() instanceof IntersectionTypeConstructor) {
                Collection<AbstractC36466d0> collectionMo145452i = abstractC36484j0.mo148013J0().mo145452i();
                C35645f0.m144275o(collectionMo145452i, "type.constructor.supertypes");
                Collection<AbstractC36466d0> collection = collectionMo145452i;
                ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(collection, 10));
                for (AbstractC36466d0 it : collection) {
                    C35645f0.m144275o(it, "it");
                    AbstractC36484j0 abstractC36484j0M148741d = C36433b0.m148741d(it);
                    if (abstractC36484j0.mo146399K0()) {
                        abstractC36484j0M148741d = abstractC36484j0M148741d.mo146400Q0(true);
                    }
                    arrayList2.add(abstractC36484j0M148741d);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(abstractC36484j0);
            }
        }
        ResultNullability resultNullabilityCombine = ResultNullability.START;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            resultNullabilityCombine = resultNullabilityCombine.combine((AbstractC36491l1) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (AbstractC36484j0 abstractC36484j0M148968i : arrayList) {
            if (resultNullabilityCombine == ResultNullability.NOT_NULL) {
                if (abstractC36484j0M148968i instanceof C36450h) {
                    abstractC36484j0M148968i = C36496n0.m148970k((C36450h) abstractC36484j0M148968i);
                }
                abstractC36484j0M148968i = C36496n0.m148968i(abstractC36484j0M148968i, false, 1, null);
            }
            linkedHashSet.add(abstractC36484j0M148968i);
        }
        List<? extends AbstractC36484j0> list = types;
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((AbstractC36484j0) it3.next()).mo148012I0());
        }
        Iterator it4 = arrayList3.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it4.next();
        while (it4.hasNext()) {
            next = ((C36520w0) next).m149056l((C36520w0) it4.next());
        }
        return m148762d(linkedHashSet).mo146273P0((C36520w0) next);
    }

    /* renamed from: e */
    public final boolean m148763e(AbstractC36466d0 abstractC36466d0, AbstractC36466d0 abstractC36466d02) {
        C36453k c36453kM148862a = InterfaceC36452j.f136067b.m148862a();
        return c36453kM148862a.mo148839d(abstractC36466d0, abstractC36466d02) && !c36453kM148862a.mo148839d(abstractC36466d02, abstractC36466d0);
    }

    /* renamed from: d */
    public final AbstractC36484j0 m148762d(final Set<? extends AbstractC36484j0> set) {
        if (set.size() == 1) {
            return (AbstractC36484j0) C35411r0.m143337k5(set);
        }
        new InterfaceC39199a<String>() { // from class: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$intersectTypesWithoutIntersectionType$errorMessage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final String invoke() {
                return "This collections cannot be empty! input types: " + C35411r0.m143370r3(set, null, null, null, 0, null, null, 63, null);
            }
        };
        Collection<AbstractC36484j0> collectionM148760b = m148760b(set, new C36441x702eebb8(this));
        collectionM148760b.isEmpty();
        AbstractC36484j0 abstractC36484j0M148034b = IntegerLiteralTypeConstructor.f135642f.m148034b(collectionM148760b);
        if (abstractC36484j0M148034b != null) {
            return abstractC36484j0M148034b;
        }
        Collection<AbstractC36484j0> collectionM148760b2 = m148760b(collectionM148760b, new C36442xc97d8c34(InterfaceC36452j.f136067b.m148862a()));
        collectionM148760b2.isEmpty();
        if (collectionM148760b2.size() < 2) {
            return (AbstractC36484j0) C35411r0.m143337k5(collectionM148760b2);
        }
        return new IntersectionTypeConstructor(set).m148636f();
    }
}
