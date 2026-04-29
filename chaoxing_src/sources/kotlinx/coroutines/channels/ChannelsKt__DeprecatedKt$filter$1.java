package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [E] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1", m135786f = "Deprecated.kt", m135787i = {0, 1, 1, 2}, m135788l = {198, InterfaceC32369r.f125246u1, InterfaceC32369r.f125246u1}, m135789m = "invokeSuspend", m135790n = {"$this$produce", "$this$produce", "e", "$this$produce"}, m135791s = {"L$0", "L$0", "L$2", "L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$filter$1<E> extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super E>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39214p<E, InterfaceC35446e<? super Boolean>, Object> $predicate;
    final /* synthetic */ ReceiveChannel<E> $this_filter;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__DeprecatedKt$filter$1(ReceiveChannel<? extends E> receiveChannel, InterfaceC39214p<? super E, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super ChannelsKt__DeprecatedKt$filter$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_filter = receiveChannel;
        this.$predicate = interfaceC39214p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$filter$1 channelsKt__DeprecatedKt$filter$1 = new ChannelsKt__DeprecatedKt$filter$1(this.$this_filter, this.$predicate, interfaceC35446e);
        channelsKt__DeprecatedKt$filter$1.L$0 = obj;
        return channelsKt__DeprecatedKt$filter$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<? super E> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$filter$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0052, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        ChannelIterator<E> it;
        InterfaceC36823q interfaceC36823q;
        InterfaceC36823q interfaceC36823q2;
        E e11;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        it = (ChannelIterator) this.L$1;
                        interfaceC36823q = (InterfaceC36823q) this.L$0;
                        C35328a1.m140697n(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    Object obj2 = this.L$2;
                    ChannelIterator<E> channelIterator = (ChannelIterator) this.L$1;
                    interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                    C35328a1.m140697n(obj);
                    e11 = obj2;
                    it = channelIterator;
                    if (!((Boolean) obj).booleanValue()) {
                        this.L$0 = interfaceC36823q2;
                        this.L$1 = it;
                        this.L$2 = null;
                        this.label = 3;
                        if (interfaceC36823q2.mo151192x(e11, this) != objM143544l) {
                            interfaceC36823q = interfaceC36823q2;
                        }
                        return objM143544l;
                    }
                }
            } else {
                it = (ChannelIterator) this.L$1;
                interfaceC36823q = (InterfaceC36823q) this.L$0;
                C35328a1.m140697n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    E next = it.next();
                    InterfaceC39214p<E, InterfaceC35446e<? super Boolean>, Object> interfaceC39214p = this.$predicate;
                    this.L$0 = interfaceC36823q;
                    this.L$1 = it;
                    this.L$2 = next;
                    this.label = 2;
                    Object objInvoke = interfaceC39214p.invoke(next, this);
                    if (objInvoke != objM143544l) {
                        InterfaceC36823q interfaceC36823q3 = interfaceC36823q;
                        e11 = next;
                        obj = objInvoke;
                        interfaceC36823q2 = interfaceC36823q3;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                    return objM143544l;
                }
                return C35487h2.f133515a;
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36823q interfaceC36823q4 = (InterfaceC36823q) this.L$0;
            it = this.$this_filter.iterator();
            interfaceC36823q = interfaceC36823q4;
        }
        this.L$0 = interfaceC36823q;
        this.L$1 = it;
        this.L$2 = null;
        this.label = 1;
        obj = it.mo151332b(this);
        if (obj != objM143544l) {
            if (!((Boolean) obj).booleanValue()) {
            }
        }
        return objM143544l;
    }
}
