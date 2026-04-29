package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.TickerChannelsKt", m135786f = "TickerChannels.kt", m135787i = {0, 0, 1, 1, 2, 2}, m135788l = {106, 108, 109}, m135789m = "fixedDelayTicker", m135790n = {"channel", "delayMillis", "channel", "delayMillis", "channel", "delayMillis"}, m135791s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TickerChannelsKt$fixedDelayTicker$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return TickerChannelsKt.m151467c(0L, 0L, null, this);
    }

    public TickerChannelsKt$fixedDelayTicker$1(InterfaceC35446e<? super TickerChannelsKt$fixedDelayTicker$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
