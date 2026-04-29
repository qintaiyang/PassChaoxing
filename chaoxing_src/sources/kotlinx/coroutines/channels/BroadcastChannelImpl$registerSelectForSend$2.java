package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.selects.InterfaceC37204j;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$registerSelectForSend$2\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,414:1\n15#2:415\n1#3:416\n*S KotlinDebug\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$registerSelectForSend$2\n*L\n304#1:415\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2", m135786f = "BroadcastChannel.kt", m135787i = {}, m135788l = {291}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BroadcastChannelImpl$registerSelectForSend$2 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ Object $element;
    final /* synthetic */ InterfaceC37204j<?> $select;
    int label;
    final /* synthetic */ BroadcastChannelImpl<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BroadcastChannelImpl$registerSelectForSend$2(BroadcastChannelImpl<E> broadcastChannelImpl, Object obj, InterfaceC37204j<?> interfaceC37204j, InterfaceC35446e<? super BroadcastChannelImpl$registerSelectForSend$2> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = broadcastChannelImpl;
        this.$element = obj;
        this.$select = interfaceC37204j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        return new BroadcastChannelImpl$registerSelectForSend$2(this.this$0, this.$element, this.$select, interfaceC35446e);
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((BroadcastChannelImpl$registerSelectForSend$2) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM151371z;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        boolean z11 = true;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                InterfaceC36813g interfaceC36813g = this.this$0;
                Object obj2 = this.$element;
                this.label = 1;
                if (interfaceC36813g.mo151192x(obj2, this) == objM143544l) {
                    return objM143544l;
                }
            }
        } catch (Throwable th2) {
            if (this.this$0.mo151190r() && ((th2 instanceof ClosedSendChannelException) || this.this$0.m151300m0() == th2)) {
                z11 = false;
            } else {
                throw th2;
            }
        }
        ReentrantLock reentrantLock = this.this$0.f136718n;
        BroadcastChannelImpl<E> broadcastChannelImpl = this.this$0;
        InterfaceC37204j<?> interfaceC37204j = this.$select;
        reentrantLock.lock();
        try {
            HashMap map = broadcastChannelImpl.f136721q;
            if (z11) {
                objM151371z = C35487h2.f133515a;
            } else {
                objM151371z = BufferedChannelKt.m151371z();
            }
            map.put(interfaceC37204j, objM151371z);
            C35645f0.m144274n(interfaceC37204j, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            Object obj3 = C35487h2.f133515a;
            if (((SelectImplementation) interfaceC37204j).m153035K(broadcastChannelImpl, obj3) != TrySelectDetailedResult.REREGISTER) {
                broadcastChannelImpl.f136721q.remove(interfaceC37204j);
            }
            reentrantLock.unlock();
            return obj3;
        } catch (Throwable th3) {
            reentrantLock.unlock();
            throw th3;
        }
    }
}
