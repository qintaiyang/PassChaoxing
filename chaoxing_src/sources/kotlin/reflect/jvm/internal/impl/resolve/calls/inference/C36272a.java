package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import org.jetbrains.annotations.NotNull;
import t60.C40218h;
import v60.InterfaceC40664b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.calls.inference.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36272a extends AbstractC36484j0 implements InterfaceC40664b {

    /* renamed from: b */
    @NotNull
    public final InterfaceC36437c1 f135635b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36273b f135636c;

    /* renamed from: d */
    public final boolean f135637d;

    /* renamed from: e */
    @NotNull
    public final C36520w0 f135638e;

    public /* synthetic */ C36272a(InterfaceC36437c1 interfaceC36437c1, InterfaceC36273b interfaceC36273b, boolean z11, C36520w0 c36520w0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36437c1, (i11 & 2) != 0 ? new C36274c(interfaceC36437c1) : interfaceC36273b, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? C36520w0.f136148b.m149062h() : c36520w0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: I0 */
    public C36520w0 mo148012I0() {
        return this.f135638e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    /* renamed from: K0 */
    public boolean mo146399K0() {
        return this.f135637d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: R0 */
    public AbstractC36484j0 mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return new C36272a(this.f135635b, mo148013J0(), mo146399K0(), newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: S0, reason: merged with bridge method [inline-methods] */
    public InterfaceC36273b mo148013J0() {
        return this.f135636c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public C36272a mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        InterfaceC36437c1 interfaceC36437c1Mo148662a = this.f135635b.mo148662a(kotlinTypeRefiner);
        C35645f0.m144275o(interfaceC36437c1Mo148662a, "typeProjection.refine(kotlinTypeRefiner)");
        return new C36272a(interfaceC36437c1Mo148662a, mo148013J0(), mo146399K0(), mo148012I0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: t */
    public MemberScope mo146279t() {
        return C40218h.m163384a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0
    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Captured(");
        sb2.append(this.f135635b);
        sb2.append(')');
        sb2.append(mo146399K0() ? "?" : "");
        return sb2.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: H0 */
    public List<InterfaceC36437c1> mo148011H0() {
        return C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0
    @NotNull
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public C36272a mo146400Q0(boolean z11) {
        if (z11 == mo146399K0()) {
            return this;
        }
        return new C36272a(this.f135635b, mo148013J0(), z11, mo148012I0());
    }

    public C36272a(@NotNull InterfaceC36437c1 typeProjection, @NotNull InterfaceC36273b constructor, boolean z11, @NotNull C36520w0 attributes) {
        C35645f0.m144276p(typeProjection, "typeProjection");
        C35645f0.m144276p(constructor, "constructor");
        C35645f0.m144276p(attributes, "attributes");
        this.f135635b = typeProjection;
        this.f135636c = constructor;
        this.f135637d = z11;
        this.f135638e = attributes;
    }
}
