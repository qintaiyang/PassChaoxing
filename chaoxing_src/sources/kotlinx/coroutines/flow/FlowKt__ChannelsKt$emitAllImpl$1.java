package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", m135786f = "Channels.kt", m135787i = {0, 0, 0, 1, 1, 1}, m135788l = {36, 37}, m135789m = "emitAllImpl$FlowKt__ChannelsKt", m135790n = {"$this$emitAllImpl", "channel", "consume", "$this$emitAllImpl", "channel", "consume"}, m135791s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ChannelsKt$emitAllImpl$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FlowKt__ChannelsKt.m151811e(null, null, false, this);
    }

    public FlowKt__ChannelsKt$emitAllImpl$1(InterfaceC35446e<? super FlowKt__ChannelsKt$emitAllImpl$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
