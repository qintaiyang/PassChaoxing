package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36454l;
import org.jetbrains.annotations.NotNull;
import v60.InterfaceC40672j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36502q0 extends AbstractC36468e implements InterfaceC40672j {

    /* renamed from: f */
    @NotNull
    public final InterfaceC36526z0 f136123f;

    /* renamed from: g */
    @NotNull
    public final MemberScope f136124g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36502q0(@NotNull InterfaceC36454l originalTypeVariable, boolean z11, @NotNull InterfaceC36526z0 constructor) {
        super(originalTypeVariable, z11);
        C35645f0.m144276p(originalTypeVariable, "originalTypeVariable");
        C35645f0.m144276p(constructor, "constructor");
        this.f136123f = constructor;
        this.f136124g = originalTypeVariable.mo145453s().m145224i().mo146279t();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: J0 */
    public InterfaceC36526z0 mo148013J0() {
        return this.f136123f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36468e
    @NotNull
    /* renamed from: T0 */
    public AbstractC36468e mo148890T0(boolean z11) {
        return new C36502q0(m148889S0(), z11, mo148013J0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36468e, kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: t */
    public MemberScope mo146279t() {
        return this.f136124g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0
    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Stub (BI): ");
        sb2.append(m148889S0());
        sb2.append(mo146399K0() ? "?" : "");
        return sb2.toString();
    }
}
