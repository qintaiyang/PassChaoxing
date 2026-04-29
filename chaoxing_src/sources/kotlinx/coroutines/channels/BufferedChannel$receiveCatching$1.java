package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.BufferedChannel", m135786f = "BufferedChannel.kt", m135787i = {}, m135788l = {739}, m135789m = "receiveCatching-JP2dKIU$suspendImpl", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BufferedChannel$receiveCatching$1<E> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BufferedChannel<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferedChannel$receiveCatching$1(BufferedChannel<E> bufferedChannel, InterfaceC35446e<? super BufferedChannel$receiveCatching$1> interfaceC35446e) {
        super(interfaceC35446e);
        this.this$0 = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM151215Y0 = BufferedChannel.m151215Y0(this.this$0, this);
        return objM151215Y0 == C35460b.m143544l() ? objM151215Y0 : C36816j.m151503b(objM151215Y0);
    }
}
