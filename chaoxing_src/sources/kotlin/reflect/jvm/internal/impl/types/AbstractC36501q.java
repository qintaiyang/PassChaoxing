package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36501q extends AbstractC36499p {

    /* renamed from: b */
    @NotNull
    public final AbstractC36484j0 f136122b;

    public AbstractC36501q(@NotNull AbstractC36484j0 delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.f136122b = delegate;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: R0 */
    public AbstractC36484j0 mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return newAttributes != mo148012I0() ? new C36490l0(this, newAttributes) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: S0 */
    public AbstractC36484j0 mo146402S0() {
        return this.f136122b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: Q0 */
    public AbstractC36484j0 mo146400Q0(boolean z11) {
        if (z11 == mo146399K0()) {
            return this;
        }
        return mo146402S0().mo146400Q0(z11).mo146273P0(mo148012I0());
    }
}
