package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import t60.C40215e;
import t60.C40219i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36487k0 extends AbstractC36484j0 {

    /* renamed from: b */
    @NotNull
    public final InterfaceC36526z0 f136106b;

    /* renamed from: c */
    @NotNull
    public final List<InterfaceC36437c1> f136107c;

    /* renamed from: d */
    public final boolean f136108d;

    /* renamed from: e */
    @NotNull
    public final MemberScope f136109e;

    /* renamed from: f */
    @NotNull
    public final InterfaceC39210l<AbstractC36448f, AbstractC36484j0> f136110f;

    /* JADX WARN: Multi-variable type inference failed */
    public C36487k0(@NotNull InterfaceC36526z0 constructor, @NotNull List<? extends InterfaceC36437c1> arguments, boolean z11, @NotNull MemberScope memberScope, @NotNull InterfaceC39210l<? super AbstractC36448f, ? extends AbstractC36484j0> refinedTypeFactory) {
        C35645f0.m144276p(constructor, "constructor");
        C35645f0.m144276p(arguments, "arguments");
        C35645f0.m144276p(memberScope, "memberScope");
        C35645f0.m144276p(refinedTypeFactory, "refinedTypeFactory");
        this.f136106b = constructor;
        this.f136107c = arguments;
        this.f136108d = z11;
        this.f136109e = memberScope;
        this.f136110f = refinedTypeFactory;
        if (!(mo146279t() instanceof C40215e) || (mo146279t() instanceof C40219i)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + mo146279t() + '\n' + mo148013J0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: H0 */
    public List<InterfaceC36437c1> mo148011H0() {
        return this.f136107c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: I0 */
    public C36520w0 mo148012I0() {
        return C36520w0.f136148b.m149062h();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: J0 */
    public InterfaceC36526z0 mo148013J0() {
        return this.f136106b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    /* renamed from: K0 */
    public boolean mo146399K0() {
        return this.f136108d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: R0 */
    public AbstractC36484j0 mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new C36490l0(this, newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: S0, reason: merged with bridge method [inline-methods] */
    public AbstractC36484j0 mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC36484j0 abstractC36484j0Invoke = this.f136110f.invoke(kotlinTypeRefiner);
        return abstractC36484j0Invoke == null ? this : abstractC36484j0Invoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: t */
    public MemberScope mo146279t() {
        return this.f136109e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: Q0 */
    public AbstractC36484j0 mo146400Q0(boolean z11) {
        if (z11 == mo146399K0()) {
            return this;
        }
        if (z11) {
            return new C36478h0(this);
        }
        return new C36472f0(this);
    }
}
