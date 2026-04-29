package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36494m1 extends AbstractC36466d0 {
    public AbstractC36494m1() {
        super(null);
    }

    @NotNull
    /* renamed from: N0 */
    public abstract AbstractC36466d0 mo148658N0();

    /* renamed from: O0 */
    public boolean mo148659O0() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: H0 */
    public List<InterfaceC36437c1> mo148011H0() {
        return mo148658N0().mo148011H0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: I0 */
    public C36520w0 mo148012I0() {
        return mo148658N0().mo148012I0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: J0 */
    public InterfaceC36526z0 mo148013J0() {
        return mo148658N0().mo148013J0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    /* renamed from: K0 */
    public boolean mo146399K0() {
        return mo148658N0().mo146399K0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: M0 */
    public final AbstractC36491l1 mo148888M0() {
        AbstractC36466d0 abstractC36466d0Mo148658N0 = mo148658N0();
        while (abstractC36466d0Mo148658N0 instanceof AbstractC36494m1) {
            abstractC36466d0Mo148658N0 = ((AbstractC36494m1) abstractC36466d0Mo148658N0).mo148658N0();
        }
        C35645f0.m144274n(abstractC36466d0Mo148658N0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (AbstractC36491l1) abstractC36466d0Mo148658N0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: t */
    public MemberScope mo146279t() {
        return mo148658N0().mo146279t();
    }

    @NotNull
    public String toString() {
        if (mo148659O0()) {
            return mo148658N0().toString();
        }
        return "<Not computed yet>";
    }
}
