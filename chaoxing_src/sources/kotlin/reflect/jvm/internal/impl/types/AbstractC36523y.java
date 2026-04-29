package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;
import v60.InterfaceC40667e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36523y extends AbstractC36491l1 implements InterfaceC40667e {

    /* renamed from: b */
    @NotNull
    public final AbstractC36484j0 f136150b;

    /* renamed from: c */
    @NotNull
    public final AbstractC36484j0 f136151c;

    @NotNull
    /* renamed from: Q0 */
    public abstract AbstractC36484j0 mo146274Q0();

    @NotNull
    /* renamed from: T0 */
    public abstract String mo146275T0(@NotNull DescriptorRenderer descriptorRenderer, @NotNull InterfaceC36253b interfaceC36253b);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC36523y(@NotNull AbstractC36484j0 lowerBound, @NotNull AbstractC36484j0 upperBound) {
        super(null);
        C35645f0.m144276p(lowerBound, "lowerBound");
        C35645f0.m144276p(upperBound, "upperBound");
        this.f136150b = lowerBound;
        this.f136151c = upperBound;
    }

    @NotNull
    /* renamed from: R0 */
    public final AbstractC36484j0 m149067R0() {
        return this.f136150b;
    }

    @NotNull
    /* renamed from: S0 */
    public final AbstractC36484j0 m149068S0() {
        return this.f136151c;
    }

    @NotNull
    public String toString() {
        return DescriptorRenderer.f135542j.mo147688y(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: H0 */
    public List<InterfaceC36437c1> mo148011H0() {
        return mo146274Q0().mo148011H0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: I0 */
    public C36520w0 mo148012I0() {
        return mo146274Q0().mo148012I0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: J0 */
    public InterfaceC36526z0 mo148013J0() {
        return mo146274Q0().mo148013J0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    /* renamed from: K0 */
    public boolean mo146399K0() {
        return mo146274Q0().mo146399K0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: t */
    public MemberScope mo146279t() {
        return mo146274Q0().mo146279t();
    }
}
