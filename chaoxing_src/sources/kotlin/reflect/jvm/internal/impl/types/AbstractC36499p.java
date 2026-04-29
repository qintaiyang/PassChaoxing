package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36499p extends AbstractC36484j0 {
    @NotNull
    /* renamed from: S0 */
    public abstract AbstractC36484j0 mo146402S0();

    @NotNull
    /* renamed from: U0 */
    public abstract AbstractC36499p mo146403U0(@NotNull AbstractC36484j0 abstractC36484j0);

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: T0 */
    public AbstractC36484j0 mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC36466d0 abstractC36466d0Mo148847a = kotlinTypeRefiner.mo148847a(mo146402S0());
        C35645f0.m144274n(abstractC36466d0Mo148847a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return mo146403U0((AbstractC36484j0) abstractC36466d0Mo148847a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: H0 */
    public List<InterfaceC36437c1> mo148011H0() {
        return mo146402S0().mo148011H0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: I0 */
    public C36520w0 mo148012I0() {
        return mo146402S0().mo148012I0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: J0 */
    public InterfaceC36526z0 mo148013J0() {
        return mo146402S0().mo148013J0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    /* renamed from: K0 */
    public boolean mo146399K0() {
        return mo146402S0().mo146399K0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: t */
    public MemberScope mo146279t() {
        return mo146402S0().mo146279t();
    }
}
