package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36430a0 extends AbstractC36523y implements InterfaceC36485j1 {

    /* renamed from: d */
    @NotNull
    public final AbstractC36523y f136038d;

    /* renamed from: e */
    @NotNull
    public final AbstractC36466d0 f136039e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36430a0(@NotNull AbstractC36523y origin, @NotNull AbstractC36466d0 enhancement) {
        super(origin.m149067R0(), origin.m149068S0());
        C35645f0.m144276p(origin, "origin");
        C35645f0.m144276p(enhancement, "enhancement");
        this.f136038d = origin;
        this.f136039e = enhancement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: P0 */
    public AbstractC36491l1 mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return C36488k1.m148948d(mo148726p().mo146273P0(newAttributes), mo148727p0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y
    @NotNull
    /* renamed from: T0 */
    public String mo146275T0(@NotNull DescriptorRenderer renderer, @NotNull InterfaceC36253b options) {
        C35645f0.m144276p(renderer, "renderer");
        C35645f0.m144276p(options, "options");
        return options.mo147777b() ? renderer.mo147688y(mo148727p0()) : mo148726p().mo146275T0(renderer, options);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36485j1
    @NotNull
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public AbstractC36523y mo148726p() {
        return this.f136038d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public C36430a0 mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC36466d0 abstractC36466d0Mo148847a = kotlinTypeRefiner.mo148847a(mo148726p());
        C35645f0.m144274n(abstractC36466d0Mo148847a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new C36430a0((AbstractC36523y) abstractC36466d0Mo148847a, kotlinTypeRefiner.mo148847a(mo148727p0()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36485j1
    @NotNull
    /* renamed from: p0 */
    public AbstractC36466d0 mo148727p0() {
        return this.f136039e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y
    @NotNull
    public String toString() {
        return "[@EnhancedForWarnings(" + mo148727p0() + ")] " + mo148726p();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: N0 */
    public AbstractC36491l1 mo146400Q0(boolean z11) {
        return C36488k1.m148948d(mo148726p().mo146400Q0(z11), mo148727p0().mo148888M0().mo146400Q0(z11));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y
    @NotNull
    /* renamed from: Q0 */
    public AbstractC36484j0 mo146274Q0() {
        return mo148726p().mo146274Q0();
    }
}
