package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.Collection;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.calls.inference.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36274c implements InterfaceC36273b {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36437c1 f135639a;

    /* renamed from: b */
    @Nullable
    public NewCapturedTypeConstructor f135640b;

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    /* renamed from: d */
    public boolean mo487d() {
        return false;
    }

    @Nullable
    /* renamed from: e */
    public Void m148017e() {
        return null;
    }

    public C36274c(@NotNull InterfaceC36437c1 projection) {
        C35645f0.m144276p(projection, "projection");
        this.f135639a = projection;
        getProjection().mo148664c();
        Variance variance = Variance.INVARIANT;
    }

    @Nullable
    /* renamed from: f */
    public final NewCapturedTypeConstructor m148018f() {
        return this.f135640b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C36274c mo145450a(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        InterfaceC36437c1 interfaceC36437c1Mo148662a = getProjection().mo148662a(kotlinTypeRefiner);
        C35645f0.m144275o(interfaceC36437c1Mo148662a, "projection.refine(kotlinTypeRefiner)");
        return new C36274c(interfaceC36437c1Mo148662a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.InterfaceC36273b
    @NotNull
    public InterfaceC36437c1 getProjection() {
        return this.f135639a;
    }

    /* renamed from: h */
    public final void m148020h(@Nullable NewCapturedTypeConstructor newCapturedTypeConstructor) {
        this.f135640b = newCapturedTypeConstructor;
    }

    @NotNull
    public String toString() {
        return "CapturedTypeConstructor(" + getProjection() + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    /* renamed from: c */
    public /* bridge */ /* synthetic */ InterfaceC35860f mo486c() {
        return (InterfaceC35860f) m148017e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    public List<InterfaceC35967y0> getParameters() {
        return C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: i */
    public Collection<AbstractC36466d0> mo145452i() {
        AbstractC36466d0 abstractC36466d0M145206I;
        if (getProjection().mo148664c() == Variance.OUT_VARIANCE) {
            abstractC36466d0M145206I = getProjection().getType();
        } else {
            abstractC36466d0M145206I = mo145453s().m145206I();
        }
        C35645f0.m144275o(abstractC36466d0M145206I, "if (projection.projectio… builtIns.nullableAnyType");
        return C35378g0.m142517l(abstractC36466d0M145206I);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: s */
    public AbstractC35802g mo145453s() {
        AbstractC35802g abstractC35802gMo145453s = getProjection().getType().mo148013J0().mo145453s();
        C35645f0.m144275o(abstractC35802gMo145453s, "projection.type.constructor.builtIns");
        return abstractC35802gMo145453s;
    }
}
