package kotlinx.coroutines.rx2;

import h50.InterfaceC33546d;
import hk.C33666o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRxChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxChannel.kt\nkotlinx/coroutines/rx2/RxChannelKt$collect$2\n*L\n1#1,95:1\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.rx2.RxChannelKt", m135786f = "RxChannel.kt", m135787i = {0, 0}, m135788l = {103}, m135789m = C33666o.f128687U, m135790n = {"action", "$this$consume$iv$iv"}, m135791s = {"L$0", "L$1"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RxChannelKt$collect$2<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return RxChannelKt.m152850b(null, null, this);
    }

    public RxChannelKt$collect$2(InterfaceC35446e<? super RxChannelKt$collect$2> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
