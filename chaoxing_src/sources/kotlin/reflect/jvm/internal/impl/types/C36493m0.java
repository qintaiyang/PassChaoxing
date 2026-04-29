package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36493m0 extends AbstractC36499p implements InterfaceC36485j1 {

    /* renamed from: b */
    @NotNull
    public final AbstractC36484j0 f136113b;

    /* renamed from: c */
    @NotNull
    public final AbstractC36466d0 f136114c;

    public C36493m0(@NotNull AbstractC36484j0 delegate, @NotNull AbstractC36466d0 enhancement) {
        C35645f0.m144276p(delegate, "delegate");
        C35645f0.m144276p(enhancement, "enhancement");
        this.f136113b = delegate;
        this.f136114c = enhancement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: R0 */
    public AbstractC36484j0 mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        AbstractC36491l1 abstractC36491l1M148948d = C36488k1.m148948d(mo148726p().mo146273P0(newAttributes), mo148727p0());
        C35645f0.m144274n(abstractC36491l1M148948d, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC36484j0) abstractC36491l1M148948d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: S0 */
    public AbstractC36484j0 mo146402S0() {
        return this.f136113b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C36493m0 mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC36466d0 abstractC36466d0Mo148847a = kotlinTypeRefiner.mo148847a(mo146402S0());
        C35645f0.m144274n(abstractC36466d0Mo148847a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C36493m0((AbstractC36484j0) abstractC36466d0Mo148847a, kotlinTypeRefiner.mo148847a(mo148727p0()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public C36493m0 mo146403U0(@NotNull AbstractC36484j0 delegate) {
        C35645f0.m144276p(delegate, "delegate");
        return new C36493m0(delegate, mo148727p0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36485j1
    @NotNull
    /* renamed from: p0 */
    public AbstractC36466d0 mo148727p0() {
        return this.f136114c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0
    @NotNull
    public String toString() {
        return "[@EnhancedForWarnings(" + mo148727p0() + ")] " + mo148726p();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: Q0 */
    public AbstractC36484j0 mo146400Q0(boolean z11) {
        AbstractC36491l1 abstractC36491l1M148948d = C36488k1.m148948d(mo148726p().mo146400Q0(z11), mo148727p0().mo148888M0().mo146400Q0(z11));
        C35645f0.m144274n(abstractC36491l1M148948d, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC36484j0) abstractC36491l1M148948d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36485j1
    @NotNull
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public AbstractC36484j0 mo148726p() {
        return mo146402S0();
    }
}
