package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.typesApproximation.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36514b {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35967y0 f136142a;

    /* renamed from: b */
    @NotNull
    public final AbstractC36466d0 f136143b;

    /* renamed from: c */
    @NotNull
    public final AbstractC36466d0 f136144c;

    public C36514b(@NotNull InterfaceC35967y0 typeParameter, @NotNull AbstractC36466d0 inProjection, @NotNull AbstractC36466d0 outProjection) {
        C35645f0.m144276p(typeParameter, "typeParameter");
        C35645f0.m144276p(inProjection, "inProjection");
        C35645f0.m144276p(outProjection, "outProjection");
        this.f136142a = typeParameter;
        this.f136143b = inProjection;
        this.f136144c = outProjection;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC36466d0 m149045a() {
        return this.f136143b;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC36466d0 m149046b() {
        return this.f136144c;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC35967y0 m149047c() {
        return this.f136142a;
    }

    /* renamed from: d */
    public final boolean m149048d() {
        return InterfaceC36447e.f136058a.mo148839d(this.f136143b, this.f136144c);
    }
}
