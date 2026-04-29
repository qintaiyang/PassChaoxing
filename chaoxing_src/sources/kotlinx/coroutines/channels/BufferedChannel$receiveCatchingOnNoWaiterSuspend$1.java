package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.BufferedChannel", m135786f = "BufferedChannel.kt", m135787i = {0, 0, 0, 0}, m135788l = {3056}, m135789m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk", m135790n = {"this", "segment", "index", "r"}, m135791s = {"L$0", "L$1", "I$0", "J$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BufferedChannel<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(BufferedChannel<E> bufferedChannel, InterfaceC35446e<? super BufferedChannel$receiveCatchingOnNoWaiterSuspend$1> interfaceC35446e) {
        super(interfaceC35446e);
        this.this$0 = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM151278Z0 = this.this$0.m151278Z0(null, 0, 0L, this);
        return objM151278Z0 == C35460b.m143544l() ? objM151278Z0 : C36816j.m151503b(objM151278Z0);
    }
}
