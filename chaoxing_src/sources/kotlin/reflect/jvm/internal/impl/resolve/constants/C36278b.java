package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36278b extends AbstractC36283g<List<? extends AbstractC36283g<?>>> {

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<InterfaceC35855d0, AbstractC36466d0> f135650b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C36278b(@NotNull List<? extends AbstractC36283g<?>> value, @NotNull InterfaceC39210l<? super InterfaceC35855d0, ? extends AbstractC36466d0> computeType) {
        super(value);
        C35645f0.m144276p(value, "value");
        C35645f0.m144276p(computeType, "computeType");
        this.f135650b = computeType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    /* renamed from: a */
    public AbstractC36466d0 mo148039a(@NotNull InterfaceC35855d0 module) {
        C35645f0.m144276p(module, "module");
        AbstractC36466d0 abstractC36466d0Invoke = this.f135650b.invoke(module);
        if (!AbstractC35802g.m145172c0(abstractC36466d0Invoke) && !AbstractC35802g.m145188q0(abstractC36466d0Invoke)) {
            AbstractC35802g.m145163D0(abstractC36466d0Invoke);
        }
        return abstractC36466d0Invoke;
    }
}
