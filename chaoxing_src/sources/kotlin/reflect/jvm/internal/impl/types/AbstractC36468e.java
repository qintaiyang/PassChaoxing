package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36454l;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import org.jetbrains.annotations.NotNull;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36468e extends AbstractC36484j0 {

    /* renamed from: e */
    @NotNull
    public static final a f136084e = new a(null);

    /* renamed from: b */
    @NotNull
    public final InterfaceC36454l f136085b;

    /* renamed from: c */
    public final boolean f136086c;

    /* renamed from: d */
    @NotNull
    public final MemberScope f136087d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @NotNull
    /* renamed from: T0 */
    public abstract AbstractC36468e mo148890T0(boolean z11);

    public AbstractC36468e(@NotNull InterfaceC36454l originalTypeVariable, boolean z11) {
        C35645f0.m144276p(originalTypeVariable, "originalTypeVariable");
        this.f136085b = originalTypeVariable;
        this.f136086c = z11;
        this.f136087d = C40218h.m163385b(ErrorScopeKind.STUB_TYPE_SCOPE, originalTypeVariable.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: I0 */
    public C36520w0 mo148012I0() {
        return C36520w0.f136148b.m149062h();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    /* renamed from: K0 */
    public boolean mo146399K0() {
        return this.f136086c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: R0 */
    public AbstractC36484j0 mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return this;
    }

    @NotNull
    /* renamed from: S0 */
    public final InterfaceC36454l m148889S0() {
        return this.f136085b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public AbstractC36468e mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: t */
    public MemberScope mo146279t() {
        return this.f136087d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: H0 */
    public List<InterfaceC36437c1> mo148011H0() {
        return C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: Q0 */
    public AbstractC36484j0 mo146400Q0(boolean z11) {
        if (z11 == mo146399K0()) {
            return this;
        }
        return mo148890T0(z11);
    }
}
