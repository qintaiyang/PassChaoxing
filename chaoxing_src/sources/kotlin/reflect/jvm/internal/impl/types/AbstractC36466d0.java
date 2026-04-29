package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.checker.C36458p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v60.InterfaceC40669g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36466d0 implements InterfaceC35840a, InterfaceC40669g {

    /* renamed from: a */
    public int f136083a;

    public /* synthetic */ AbstractC36466d0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: H0 */
    public abstract List<InterfaceC36437c1> mo148011H0();

    @NotNull
    /* renamed from: I0 */
    public abstract C36520w0 mo148012I0();

    @NotNull
    /* renamed from: J0 */
    public abstract InterfaceC36526z0 mo148013J0();

    /* renamed from: K0 */
    public abstract boolean mo146399K0();

    @NotNull
    /* renamed from: L0 */
    public abstract AbstractC36466d0 mo146270L0(@NotNull AbstractC36448f abstractC36448f);

    @NotNull
    /* renamed from: M0 */
    public abstract AbstractC36491l1 mo148888M0();

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC36466d0)) {
            return false;
        }
        AbstractC36466d0 abstractC36466d0 = (AbstractC36466d0) obj;
        return mo146399K0() == abstractC36466d0.mo146399K0() && C36458p.f136076a.m148870a(mo148888M0(), abstractC36466d0.mo148888M0());
    }

    @NotNull
    /* renamed from: t */
    public abstract MemberScope mo146279t();

    public AbstractC36466d0() {
    }

    public final int hashCode() {
        int i11 = this.f136083a;
        if (i11 != 0) {
            return i11;
        }
        int iM148887G0 = m148887G0();
        this.f136083a = iM148887G0;
        return iM148887G0;
    }

    /* renamed from: G0 */
    public final int m148887G0() {
        if (C36469e0.m148892a(this)) {
            return super.hashCode();
        }
        return (((mo148013J0().hashCode() * 31) + mo148011H0().hashCode()) * 31) + (mo146399K0() ? 1 : 0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    public InterfaceC35844e getAnnotations() {
        return C36480i.m148914a(mo148012I0());
    }
}
