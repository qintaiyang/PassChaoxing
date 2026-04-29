package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36490l0 extends AbstractC36501q {

    /* renamed from: c */
    @NotNull
    public final C36520w0 f136111c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36490l0(@NotNull AbstractC36484j0 delegate, @NotNull C36520w0 attributes) {
        super(delegate);
        C35645f0.m144276p(delegate, "delegate");
        C35645f0.m144276p(attributes, "attributes");
        this.f136111c = attributes;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p, kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: I0 */
    public C36520w0 mo148012I0() {
        return this.f136111c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public C36490l0 mo146403U0(@NotNull AbstractC36484j0 delegate) {
        C35645f0.m144276p(delegate, "delegate");
        return new C36490l0(delegate, mo148012I0());
    }
}
