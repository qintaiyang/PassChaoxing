package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [E] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.BroadcastKt$broadcast$2", m135786f = "Broadcast.kt", m135787i = {0, 1}, m135788l = {56, 57}, m135789m = "invokeSuspend", m135790n = {"$this$broadcast", "$this$broadcast"}, m135791s = {"L$0", "L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BroadcastKt$broadcast$2<E> extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super E>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ ReceiveChannel<E> $channel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BroadcastKt$broadcast$2(ReceiveChannel<? extends E> receiveChannel, InterfaceC35446e<? super BroadcastKt$broadcast$2> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$channel = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        BroadcastKt$broadcast$2 broadcastKt$broadcast$2 = new BroadcastKt$broadcast$2(this.$channel, interfaceC35446e);
        broadcastKt$broadcast$2.L$0 = obj;
        return broadcastKt$broadcast$2;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<? super E> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((BroadcastKt$broadcast$2) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r4.mo151192x(r7, r6) == r0) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0063 -> B:7:0x0019). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        InterfaceC36823q interfaceC36823q;
        ChannelIterator<E> it;
        InterfaceC36823q interfaceC36823q2;
        Object objMo151332b;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    it = (ChannelIterator) this.L$1;
                    interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                    C35328a1.m140697n(obj);
                    interfaceC36823q = interfaceC36823q2;
                    this.L$0 = interfaceC36823q;
                    this.L$1 = it;
                    this.label = 1;
                    objMo151332b = it.mo151332b(this);
                    if (objMo151332b != objM143544l) {
                        interfaceC36823q2 = interfaceC36823q;
                        obj = objMo151332b;
                        if (!((Boolean) obj).booleanValue()) {
                            E next = it.next();
                            this.L$0 = interfaceC36823q2;
                            this.L$1 = it;
                            this.label = 2;
                        } else {
                            return C35487h2.f133515a;
                        }
                    }
                    return objM143544l;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) this.L$1;
            interfaceC36823q2 = (InterfaceC36823q) this.L$0;
            C35328a1.m140697n(obj);
            if (!((Boolean) obj).booleanValue()) {
            }
        } else {
            C35328a1.m140697n(obj);
            interfaceC36823q = (InterfaceC36823q) this.L$0;
            it = this.$channel.iterator();
            this.L$0 = interfaceC36823q;
            this.L$1 = it;
            this.label = 1;
            objMo151332b = it.mo151332b(this);
            if (objMo151332b != objM143544l) {
            }
            return objM143544l;
        }
    }
}
