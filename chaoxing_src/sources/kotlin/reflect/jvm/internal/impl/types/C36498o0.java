package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36498o0 extends AbstractC36467d1 {

    /* renamed from: a */
    @NotNull
    public final AbstractC36466d0 f136120a;

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1
    /* renamed from: b */
    public boolean mo148663b() {
        return true;
    }

    public C36498o0(@NotNull AbstractC35802g kotlinBuiltIns) {
        C35645f0.m144276p(kotlinBuiltIns, "kotlinBuiltIns");
        AbstractC36484j0 abstractC36484j0M145206I = kotlinBuiltIns.m145206I();
        C35645f0.m144275o(abstractC36484j0M145206I, "kotlinBuiltIns.nullableAnyType");
        this.f136120a = abstractC36484j0M145206I;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1
    @NotNull
    /* renamed from: a */
    public InterfaceC36437c1 mo148662a(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1
    @NotNull
    /* renamed from: c */
    public Variance mo148664c() {
        return Variance.OUT_VARIANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1
    @NotNull
    public AbstractC36466d0 getType() {
        return this.f136120a;
    }
}
