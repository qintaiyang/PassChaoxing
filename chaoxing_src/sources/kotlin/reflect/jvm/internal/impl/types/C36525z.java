package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nflexibleTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 flexibleTypes.kt\norg/jetbrains/kotlin/types/FlexibleTypeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,185:1\n1#2:186\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36525z extends AbstractC36523y implements InterfaceC36489l {

    /* renamed from: e */
    @NotNull
    public static final a f136152e = new a(null);

    /* renamed from: f */
    @InterfaceC38922g
    public static boolean f136153f;

    /* renamed from: d */
    public boolean f136154d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.z$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36525z(@NotNull AbstractC36484j0 lowerBound, @NotNull AbstractC36484j0 upperBound) {
        super(lowerBound, upperBound);
        C35645f0.m144276p(lowerBound, "lowerBound");
        C35645f0.m144276p(upperBound, "upperBound");
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: P0 */
    public AbstractC36491l1 mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return KotlinTypeFactory.m148643d(m149067R0().mo146273P0(newAttributes), m149068S0().mo146273P0(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y
    @NotNull
    /* renamed from: T0 */
    public String mo146275T0(@NotNull DescriptorRenderer renderer, @NotNull InterfaceC36253b options) {
        C35645f0.m144276p(renderer, "renderer");
        C35645f0.m144276p(options, "options");
        if (!options.mo147783d()) {
            return renderer.mo147685v(renderer.mo147688y(m149067R0()), renderer.mo147688y(m149068S0()), TypeUtilsKt.m149014i(this));
        }
        return '(' + renderer.mo147688y(m149067R0()) + ".." + renderer.mo147688y(m149068S0()) + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public AbstractC36523y mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC36466d0 abstractC36466d0Mo148847a = kotlinTypeRefiner.mo148847a(m149067R0());
        C35645f0.m144274n(abstractC36466d0Mo148847a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        AbstractC36466d0 abstractC36466d0Mo148847a2 = kotlinTypeRefiner.mo148847a(m149068S0());
        C35645f0.m144274n(abstractC36466d0Mo148847a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C36525z((AbstractC36484j0) abstractC36466d0Mo148847a, (AbstractC36484j0) abstractC36466d0Mo148847a2);
    }

    /* renamed from: V0 */
    public final void m149072V0() {
        if (!f136153f || this.f136154d) {
            return;
        }
        this.f136154d = true;
        C36433b0.m148739b(m149067R0());
        C36433b0.m148739b(m149068S0());
        C35645f0.m144267g(m149067R0(), m149068S0());
        InterfaceC36447e.f136058a.mo148839d(m149067R0(), m149068S0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36489l
    @NotNull
    /* renamed from: q0 */
    public AbstractC36466d0 mo146407q0(@NotNull AbstractC36466d0 replacement) {
        AbstractC36491l1 abstractC36491l1M148643d;
        C35645f0.m144276p(replacement, "replacement");
        AbstractC36491l1 abstractC36491l1Mo148888M0 = replacement.mo148888M0();
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36523y) {
            abstractC36491l1M148643d = abstractC36491l1Mo148888M0;
        } else {
            if (!(abstractC36491l1Mo148888M0 instanceof AbstractC36484j0)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC36484j0 abstractC36484j0 = (AbstractC36484j0) abstractC36491l1Mo148888M0;
            abstractC36491l1M148643d = KotlinTypeFactory.m148643d(abstractC36484j0, abstractC36484j0.mo146400Q0(true));
        }
        return C36488k1.m148946b(abstractC36491l1M148643d, abstractC36491l1Mo148888M0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y
    @NotNull
    public String toString() {
        return '(' + m149067R0() + ".." + m149068S0() + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36489l
    /* renamed from: F0 */
    public boolean mo146398F0() {
        if ((m149067R0().mo148013J0().mo486c() instanceof InterfaceC35967y0) && C35645f0.m144267g(m149067R0().mo148013J0(), m149068S0().mo148013J0())) {
            return true;
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: N0 */
    public AbstractC36491l1 mo146400Q0(boolean z11) {
        return KotlinTypeFactory.m148643d(m149067R0().mo146400Q0(z11), m149068S0().mo146400Q0(z11));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y
    @NotNull
    /* renamed from: Q0 */
    public AbstractC36484j0 mo146274Q0() {
        m149072V0();
        return m149067R0();
    }
}
