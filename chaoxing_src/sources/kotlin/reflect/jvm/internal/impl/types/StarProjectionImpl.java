package kotlin.reflect.jvm.internal.impl.types;

import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class StarProjectionImpl extends AbstractC36467d1 {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35967y0 f136008a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35477f0 f136009b;

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1
    /* renamed from: b */
    public boolean mo148663b() {
        return true;
    }

    public StarProjectionImpl(@NotNull InterfaceC35967y0 typeParameter) {
        C35645f0.m144276p(typeParameter, "typeParameter");
        this.f136008a = typeParameter;
        this.f136009b = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl$_type$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final AbstractC36466d0 invoke() {
                return C36500p0.m148972b(this.this$0.f136008a);
            }
        });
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

    /* renamed from: e */
    public final AbstractC36466d0 m148665e() {
        return (AbstractC36466d0) this.f136009b.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1
    @NotNull
    public AbstractC36466d0 getType() {
        return m148665e();
    }
}
