package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36429a extends AbstractC36499p {

    /* renamed from: b */
    @NotNull
    public final AbstractC36484j0 f136036b;

    /* renamed from: c */
    @NotNull
    public final AbstractC36484j0 f136037c;

    public C36429a(@NotNull AbstractC36484j0 delegate, @NotNull AbstractC36484j0 abbreviation) {
        C35645f0.m144276p(delegate, "delegate");
        C35645f0.m144276p(abbreviation, "abbreviation");
        this.f136036b = delegate;
        this.f136037c = abbreviation;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public AbstractC36484j0 mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return new C36429a(mo146402S0().mo146273P0(newAttributes), this.f136037c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: S0 */
    public AbstractC36484j0 mo146402S0() {
        return this.f136036b;
    }

    @NotNull
    /* renamed from: V0 */
    public final AbstractC36484j0 m148719V0() {
        return this.f136037c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0
    @NotNull
    /* renamed from: W0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C36429a mo146400Q0(boolean z11) {
        return new C36429a(mo146402S0().mo146400Q0(z11), this.f136037c.mo146400Q0(z11));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: X0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C36429a mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC36466d0 abstractC36466d0Mo148847a = kotlinTypeRefiner.mo148847a(mo146402S0());
        C35645f0.m144274n(abstractC36466d0Mo148847a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        AbstractC36466d0 abstractC36466d0Mo148847a2 = kotlinTypeRefiner.mo148847a(this.f136037c);
        C35645f0.m144274n(abstractC36466d0Mo148847a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C36429a((AbstractC36484j0) abstractC36466d0Mo148847a, (AbstractC36484j0) abstractC36466d0Mo148847a2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public C36429a mo146403U0(@NotNull AbstractC36484j0 delegate) {
        C35645f0.m144276p(delegate, "delegate");
        return new C36429a(delegate, this.f136037c);
    }

    @NotNull
    /* renamed from: a0 */
    public final AbstractC36484j0 m148723a0() {
        return mo146402S0();
    }
}
