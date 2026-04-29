package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36476g1;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nIntegerLiteralTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n1726#2,3:182\n1747#2,3:185\n*S KotlinDebug\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor\n*L\n132#1:182,3\n176#1:185,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class IntegerLiteralTypeConstructor implements InterfaceC36526z0 {

    /* renamed from: f */
    @NotNull
    public static final Companion f135642f = new Companion(null);

    /* renamed from: a */
    public final long f135643a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35855d0 f135644b;

    /* renamed from: c */
    @NotNull
    public final Set<AbstractC36466d0> f135645c;

    /* renamed from: d */
    @NotNull
    public final AbstractC36484j0 f135646d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC35477f0 f135647e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIntegerLiteralTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n2661#2,7:182\n*S KotlinDebug\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor$Companion\n*L\n40#1:182,7\n*E\n"})
    public static final class Companion {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum Mode {
            COMMON_SUPER_TYPE,
            INTERSECTION_TYPE
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: e */
        public final AbstractC36484j0 m148037e(AbstractC36484j0 abstractC36484j0, AbstractC36484j0 abstractC36484j02, Mode mode) {
            if (abstractC36484j0 != null && abstractC36484j02 != null) {
                InterfaceC36526z0 interfaceC36526z0Mo148013J0 = abstractC36484j0.mo148013J0();
                InterfaceC36526z0 interfaceC36526z0Mo148013J02 = abstractC36484j02.mo148013J0();
                boolean z11 = interfaceC36526z0Mo148013J0 instanceof IntegerLiteralTypeConstructor;
                if (z11 && (interfaceC36526z0Mo148013J02 instanceof IntegerLiteralTypeConstructor)) {
                    return m148035c((IntegerLiteralTypeConstructor) interfaceC36526z0Mo148013J0, (IntegerLiteralTypeConstructor) interfaceC36526z0Mo148013J02, mode);
                }
                if (z11) {
                    return m148036d((IntegerLiteralTypeConstructor) interfaceC36526z0Mo148013J0, abstractC36484j02);
                }
                if (interfaceC36526z0Mo148013J02 instanceof IntegerLiteralTypeConstructor) {
                    return m148036d((IntegerLiteralTypeConstructor) interfaceC36526z0Mo148013J02, abstractC36484j0);
                }
            }
            return null;
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor$Companion$a */
        public /* synthetic */ class C36275a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f135648a;

            static {
                int[] iArr = new int[Mode.values().length];
                try {
                    iArr[Mode.COMMON_SUPER_TYPE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Mode.INTERSECTION_TYPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f135648a = iArr;
            }
        }

        public Companion() {
        }

        @Nullable
        /* renamed from: b */
        public final AbstractC36484j0 m148034b(@NotNull Collection<? extends AbstractC36484j0> types) {
            C35645f0.m144276p(types, "types");
            return m148033a(types, Mode.INTERSECTION_TYPE);
        }

        /* renamed from: c */
        public final AbstractC36484j0 m148035c(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, IntegerLiteralTypeConstructor integerLiteralTypeConstructor2, Mode mode) {
            Set setM143350n3;
            int i11 = C36275a.f135648a[mode.ordinal()];
            if (i11 == 1) {
                setM143350n3 = C35411r0.m143350n3(integerLiteralTypeConstructor.m148030j(), integerLiteralTypeConstructor2.m148030j());
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                setM143350n3 = C35411r0.m143323h6(integerLiteralTypeConstructor.m148030j(), integerLiteralTypeConstructor2.m148030j());
            }
            return KotlinTypeFactory.m148644e(C36520w0.f136148b.m149062h(), new IntegerLiteralTypeConstructor(integerLiteralTypeConstructor.f135643a, integerLiteralTypeConstructor.f135644b, setM143350n3, null), false);
        }

        /* renamed from: a */
        public final AbstractC36484j0 m148033a(Collection<? extends AbstractC36484j0> collection, Mode mode) {
            if (collection.isEmpty()) {
                return null;
            }
            Iterator<T> it = collection.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                while (it.hasNext()) {
                    AbstractC36484j0 abstractC36484j0 = (AbstractC36484j0) it.next();
                    next = IntegerLiteralTypeConstructor.f135642f.m148037e((AbstractC36484j0) next, abstractC36484j0, mode);
                }
                return (AbstractC36484j0) next;
            }
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }

        /* renamed from: d */
        public final AbstractC36484j0 m148036d(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, AbstractC36484j0 abstractC36484j0) {
            if (integerLiteralTypeConstructor.m148030j().contains(abstractC36484j0)) {
                return abstractC36484j0;
            }
            return null;
        }
    }

    public /* synthetic */ IntegerLiteralTypeConstructor(long j11, InterfaceC35855d0 interfaceC35855d0, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, interfaceC35855d0, set);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @Nullable
    /* renamed from: c */
    public InterfaceC35860f mo486c() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    /* renamed from: d */
    public boolean mo487d() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IntegerLiteralTypeConstructor(long j11, InterfaceC35855d0 interfaceC35855d0, Set<? extends AbstractC36466d0> set) {
        this.f135646d = KotlinTypeFactory.m148644e(C36520w0.f136148b.m149062h(), this, false);
        this.f135647e = C35485h0.m143661c(new InterfaceC39199a<List<AbstractC36484j0>>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor$supertypes$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<AbstractC36484j0> invoke() {
                AbstractC36484j0 abstractC36484j0Mo145407u = this.this$0.mo145453s().m145239x().mo145407u();
                C35645f0.m144275o(abstractC36484j0Mo145407u, "builtIns.comparable.defaultType");
                List<AbstractC36484j0> listM142546U = C35381h0.m142546U(C36476g1.m148906f(abstractC36484j0Mo145407u, C35378g0.m142517l(new C36470e1(Variance.IN_VARIANCE, this.this$0.f135646d)), null, 2, null));
                if (!this.this$0.m148031l()) {
                    listM142546U.add(this.this$0.mo145453s().m145209L());
                }
                return listM142546U;
            }
        });
        this.f135643a = j11;
        this.f135644b = interfaceC35855d0;
        this.f135645c = set;
    }

    /* renamed from: k */
    private final List<AbstractC36466d0> m148029k() {
        return (List) this.f135647e.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: a */
    public InterfaceC36526z0 mo145450a(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @NotNull
    /* renamed from: j */
    public final Set<AbstractC36466d0> m148030j() {
        return this.f135645c;
    }

    /* renamed from: l */
    public final boolean m148031l() {
        Collection<AbstractC36466d0> collectionM148066a = C36294r.m148066a(this.f135644b);
        if ((collectionM148066a instanceof Collection) && collectionM148066a.isEmpty()) {
            return true;
        }
        Iterator<T> it = collectionM148066a.iterator();
        while (it.hasNext()) {
            if (this.f135645c.contains((AbstractC36466d0) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public final String m148032m() {
        return '[' + C35411r0.m143370r3(this.f135645c, ",", null, null, 0, null, new InterfaceC39210l<AbstractC36466d0, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor$valueToString$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(@NotNull AbstractC36466d0 it) {
                C35645f0.m144276p(it, "it");
                return it.toString();
            }
        }, 30, null) + ']';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: s */
    public AbstractC35802g mo145453s() {
        return this.f135644b.mo145426s();
    }

    @NotNull
    public String toString() {
        return "IntegerLiteralType" + m148032m();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    public List<InterfaceC35967y0> getParameters() {
        return C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: i */
    public Collection<AbstractC36466d0> mo145452i() {
        return m148029k();
    }
}
