package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36499p;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36523y;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36488k1;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36475g0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36078e extends AbstractC36499p implements InterfaceC36475g0 {

    /* renamed from: b */
    @NotNull
    public final AbstractC36484j0 f134889b;

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36489l
    /* renamed from: F0 */
    public boolean mo146398F0() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p, kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    /* renamed from: K0 */
    public boolean mo146399K0() {
        return false;
    }

    /* renamed from: V0 */
    public final AbstractC36484j0 m146404V0(AbstractC36484j0 abstractC36484j0) {
        AbstractC36484j0 abstractC36484j0Mo146400Q0 = abstractC36484j0.mo146400Q0(false);
        return !TypeUtilsKt.m149025t(abstractC36484j0) ? abstractC36484j0Mo146400Q0 : new C36078e(abstractC36484j0Mo146400Q0);
    }

    public C36078e(@NotNull AbstractC36484j0 delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.f134889b = delegate;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: Q0 */
    public AbstractC36484j0 mo146400Q0(boolean z11) {
        return z11 ? mo146402S0().mo146400Q0(true) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: S0 */
    public AbstractC36484j0 mo146402S0() {
        return this.f134889b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0
    @NotNull
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C36078e mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return new C36078e(mo146402S0().mo146273P0(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public C36078e mo146403U0(@NotNull AbstractC36484j0 delegate) {
        C35645f0.m144276p(delegate, "delegate");
        return new C36078e(delegate);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36489l
    @NotNull
    /* renamed from: q0 */
    public AbstractC36466d0 mo146407q0(@NotNull AbstractC36466d0 replacement) {
        C35645f0.m144276p(replacement, "replacement");
        AbstractC36491l1 abstractC36491l1Mo148888M0 = replacement.mo148888M0();
        if (!TypeUtilsKt.m149025t(abstractC36491l1Mo148888M0) && !C36482i1.m148927l(abstractC36491l1Mo148888M0)) {
            return abstractC36491l1Mo148888M0;
        }
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36484j0) {
            return m146404V0((AbstractC36484j0) abstractC36491l1Mo148888M0);
        }
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36523y) {
            AbstractC36523y abstractC36523y = (AbstractC36523y) abstractC36491l1Mo148888M0;
            return C36488k1.m148948d(KotlinTypeFactory.m148643d(m146404V0(abstractC36523y.m149067R0()), m146404V0(abstractC36523y.m149068S0())), C36488k1.m148945a(abstractC36491l1Mo148888M0));
        }
        throw new IllegalStateException(("Incorrect type: " + abstractC36491l1Mo148888M0).toString());
    }
}
