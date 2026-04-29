package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.utils.C36556f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import v60.InterfaceC40664b;
import v60.InterfaceC40669g;
import v60.InterfaceC40671i;
import v60.InterfaceC40678p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,835:1\n1#2:836\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TypeCheckerState {

    /* renamed from: a */
    public final boolean f136010a;

    /* renamed from: b */
    public final boolean f136011b;

    /* renamed from: c */
    public final boolean f136012c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC40678p f136013d;

    /* renamed from: e */
    @NotNull
    public final AbstractC36471f f136014e;

    /* renamed from: f */
    @NotNull
    public final AbstractC36474g f136015f;

    /* renamed from: g */
    public int f136016g;

    /* renamed from: h */
    public boolean f136017h;

    /* renamed from: i */
    @Nullable
    public ArrayDeque<InterfaceC40671i> f136018i;

    /* renamed from: j */
    @Nullable
    public Set<InterfaceC40671i> f136019j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LowerCapturedTypePolicy {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$a */
    public interface InterfaceC36423a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$a$a */
        public static final class a implements InterfaceC36423a {

            /* renamed from: a */
            public boolean f136020a;

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.InterfaceC36423a
            /* renamed from: a */
            public void mo148682a(@NotNull InterfaceC39199a<Boolean> block) {
                C35645f0.m144276p(block, "block");
                if (this.f136020a) {
                    return;
                }
                this.f136020a = block.invoke().booleanValue();
            }

            /* renamed from: b */
            public final boolean m148683b() {
                return this.f136020a;
            }
        }

        /* renamed from: a */
        void mo148682a(@NotNull InterfaceC39199a<Boolean> interfaceC39199a);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$b */
    public static abstract class AbstractC36424b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$b$a */
        public static abstract class a extends AbstractC36424b {
            public a() {
                super(null);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState$SupertypesPolicy$LowerIfFlexible\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,835:1\n1#2:836\n*E\n"})
        /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$b$b */
        public static final class b extends AbstractC36424b {

            /* renamed from: a */
            @NotNull
            public static final b f136021a = new b();

            public b() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.AbstractC36424b
            @NotNull
            /* renamed from: a */
            public InterfaceC40671i mo148684a(@NotNull TypeCheckerState state, @NotNull InterfaceC40669g type) {
                C35645f0.m144276p(state, "state");
                C35645f0.m144276p(type, "type");
                return state.m148674j().mo148230x(type);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$b$c */
        public static final class c extends AbstractC36424b {

            /* renamed from: a */
            @NotNull
            public static final c f136022a = new c();

            public c() {
                super(null);
            }

            @NotNull
            /* renamed from: b */
            public Void m148685b(@NotNull TypeCheckerState state, @NotNull InterfaceC40669g type) {
                C35645f0.m144276p(state, "state");
                C35645f0.m144276p(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.AbstractC36424b
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InterfaceC40671i mo148684a(TypeCheckerState typeCheckerState, InterfaceC40669g interfaceC40669g) {
                return (InterfaceC40671i) m148685b(typeCheckerState, interfaceC40669g);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState$SupertypesPolicy$UpperIfFlexible\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,835:1\n1#2:836\n*E\n"})
        /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$b$d */
        public static final class d extends AbstractC36424b {

            /* renamed from: a */
            @NotNull
            public static final d f136023a = new d();

            public d() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.AbstractC36424b
            @NotNull
            /* renamed from: a */
            public InterfaceC40671i mo148684a(@NotNull TypeCheckerState state, @NotNull InterfaceC40669g type) {
                C35645f0.m144276p(state, "state");
                C35645f0.m144276p(type, "type");
                return state.m148674j().mo148197g0(type);
            }
        }

        public /* synthetic */ AbstractC36424b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public abstract InterfaceC40671i mo148684a(@NotNull TypeCheckerState typeCheckerState, @NotNull InterfaceC40669g interfaceC40669g);

        public AbstractC36424b() {
        }
    }

    /* renamed from: k */
    public final void m148675k() {
        this.f136017h = true;
        if (this.f136018i == null) {
            this.f136018i = new ArrayDeque<>(4);
        }
        if (this.f136019j == null) {
            this.f136019j = C36556f.f136268c.m149144a();
        }
    }

    public TypeCheckerState(boolean z11, boolean z12, boolean z13, @NotNull InterfaceC40678p typeSystemContext, @NotNull AbstractC36471f kotlinTypePreparator, @NotNull AbstractC36474g kotlinTypeRefiner) {
        C35645f0.m144276p(typeSystemContext, "typeSystemContext");
        C35645f0.m144276p(kotlinTypePreparator, "kotlinTypePreparator");
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f136010a = z11;
        this.f136011b = z12;
        this.f136012c = z13;
        this.f136013d = typeSystemContext;
        this.f136014e = kotlinTypePreparator;
        this.f136015f = kotlinTypeRefiner;
    }

    /* renamed from: d */
    public static /* synthetic */ Boolean m148668d(TypeCheckerState typeCheckerState, InterfaceC40669g interfaceC40669g, InterfaceC40669g interfaceC40669g2, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return typeCheckerState.m148669c(interfaceC40669g, interfaceC40669g2, z11);
    }

    @Nullable
    /* renamed from: c */
    public Boolean m148669c(@NotNull InterfaceC40669g subType, @NotNull InterfaceC40669g superType, boolean z11) {
        C35645f0.m144276p(subType, "subType");
        C35645f0.m144276p(superType, "superType");
        return null;
    }

    /* renamed from: e */
    public final void m148670e() {
        ArrayDeque<InterfaceC40671i> arrayDeque = this.f136018i;
        C35645f0.m144273m(arrayDeque);
        arrayDeque.clear();
        Set<InterfaceC40671i> set = this.f136019j;
        C35645f0.m144273m(set);
        set.clear();
        this.f136017h = false;
    }

    /* renamed from: f */
    public boolean mo148236f(@NotNull InterfaceC40669g subType, @NotNull InterfaceC40669g superType) {
        C35645f0.m144276p(subType, "subType");
        C35645f0.m144276p(superType, "superType");
        return true;
    }

    @NotNull
    /* renamed from: g */
    public LowerCapturedTypePolicy m148671g(@NotNull InterfaceC40671i subType, @NotNull InterfaceC40664b superType) {
        C35645f0.m144276p(subType, "subType");
        C35645f0.m144276p(superType, "superType");
        return LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER;
    }

    @Nullable
    /* renamed from: h */
    public final ArrayDeque<InterfaceC40671i> m148672h() {
        return this.f136018i;
    }

    @Nullable
    /* renamed from: i */
    public final Set<InterfaceC40671i> m148673i() {
        return this.f136019j;
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC40678p m148674j() {
        return this.f136013d;
    }

    /* renamed from: l */
    public final boolean m148676l(@NotNull InterfaceC40669g type) {
        C35645f0.m144276p(type, "type");
        return this.f136012c && this.f136013d.mo148216q(type);
    }

    /* renamed from: m */
    public final boolean m148677m() {
        return this.f136010a;
    }

    /* renamed from: n */
    public final boolean m148678n() {
        return this.f136011b;
    }

    @NotNull
    /* renamed from: o */
    public final InterfaceC40669g m148679o(@NotNull InterfaceC40669g type) {
        C35645f0.m144276p(type, "type");
        return this.f136014e.mo148751a(type);
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC40669g m148680p(@NotNull InterfaceC40669g type) {
        C35645f0.m144276p(type, "type");
        return this.f136015f.mo148847a(type);
    }

    /* renamed from: q */
    public boolean m148681q(@NotNull InterfaceC39210l<? super InterfaceC36423a, C35487h2> block) {
        C35645f0.m144276p(block, "block");
        InterfaceC36423a.a aVar = new InterfaceC36423a.a();
        block.invoke(aVar);
        return aVar.m148683b();
    }
}
