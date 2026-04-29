package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", m135786f = "Emitters.kt", m135787i = {0}, m135788l = {216}, m135789m = "invokeSafely$FlowKt__EmittersKt", m135790n = {"cause"}, m135791s = {"L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__EmittersKt$invokeSafely$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FlowKt__EmittersKt.m151848c(null, null, null, this);
    }

    public FlowKt__EmittersKt$invokeSafely$1(InterfaceC35446e<? super FlowKt__EmittersKt$invokeSafely$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
