package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [V] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,479:1\n105#2:480\n82#2,6:481\n106#2,2:487\n92#2:489\n88#2,3:490\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2\n*L\n468#1:480\n468#1:481,6\n468#1:487,2\n468#1:489\n468#1:490,3\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2", m135786f = "Deprecated.kt", m135787i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, m135788l = {487, 469, 471}, m135789m = "invokeSuspend", m135790n = {"$this$produce", "otherIterator", "$this$consume$iv$iv", "$this$produce", "otherIterator", "$this$consume$iv$iv", "element1", "$this$produce", "otherIterator", "$this$consume$iv$iv"}, m135791s = {"L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$5", "L$0", "L$1", "L$3"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$zip$2<V> extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super V>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ ReceiveChannel<R> $other;
    final /* synthetic */ ReceiveChannel<E> $this_zip;
    final /* synthetic */ InterfaceC39214p<E, R, V> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__DeprecatedKt$zip$2(ReceiveChannel<? extends R> receiveChannel, ReceiveChannel<? extends E> receiveChannel2, InterfaceC39214p<? super E, ? super R, ? extends V> interfaceC39214p, InterfaceC35446e<? super ChannelsKt__DeprecatedKt$zip$2> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$other = receiveChannel;
        this.$this_zip = receiveChannel2;
        this.$transform = interfaceC39214p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$zip$2 channelsKt__DeprecatedKt$zip$2 = new ChannelsKt__DeprecatedKt$zip$2(this.$other, this.$this_zip, this.$transform, interfaceC35446e);
        channelsKt__DeprecatedKt$zip$2.L$0 = obj;
        return channelsKt__DeprecatedKt$zip$2;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<? super V> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$zip$2) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0089, code lost:
    
        r6 = r7;
        r7 = r8;
        r8 = r9;
        r9 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #2 {all -> 0x002a, blocks: (B:8:0x0026, B:24:0x0089, B:27:0x009e, B:29:0x00a6, B:39:0x00f0, B:20:0x006c, B:23:0x0081), top: B:50:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:33:0x00c6, B:35:0x00ce, B:15:0x004c), top: B:46:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f0 A[Catch: all -> 0x002a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x002a, blocks: (B:8:0x0026, B:24:0x0089, B:27:0x009e, B:29:0x00a6, B:39:0x00f0, B:20:0x006c, B:23:0x0081), top: B:50:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        ReceiveChannel receiveChannel;
        InterfaceC39214p interfaceC39214p;
        ChannelIterator channelIterator;
        ChannelIterator it;
        InterfaceC36823q interfaceC36823q;
        ReceiveChannel receiveChannel2;
        InterfaceC36823q interfaceC36823q2;
        ChannelIterator channelIterator2;
        InterfaceC39214p interfaceC39214p2;
        Object obj2;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            it = (ChannelIterator) this.L$4;
                            receiveChannel = (ReceiveChannel) this.L$3;
                            interfaceC39214p = (InterfaceC39214p) this.L$2;
                            channelIterator = (ChannelIterator) this.L$1;
                            interfaceC36823q = (InterfaceC36823q) this.L$0;
                            C35328a1.m140697n(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        Object obj3 = this.L$5;
                        ChannelIterator channelIterator3 = (ChannelIterator) this.L$4;
                        receiveChannel2 = (ReceiveChannel) this.L$3;
                        interfaceC39214p2 = (InterfaceC39214p) this.L$2;
                        channelIterator2 = (ChannelIterator) this.L$1;
                        interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                        try {
                            C35328a1.m140697n(obj);
                            obj2 = obj3;
                            it = channelIterator3;
                            if (!((Boolean) obj).booleanValue()) {
                                Object objInvoke = interfaceC39214p2.invoke(obj2, channelIterator2.next());
                                this.L$0 = interfaceC36823q2;
                                this.L$1 = channelIterator2;
                                this.L$2 = interfaceC39214p2;
                                this.L$3 = receiveChannel2;
                                this.L$4 = it;
                                this.L$5 = null;
                                this.label = 3;
                                if (interfaceC36823q2.mo151192x(objInvoke, this) != objM143544l) {
                                    receiveChannel = receiveChannel2;
                                    interfaceC39214p = interfaceC39214p2;
                                    channelIterator = channelIterator2;
                                    interfaceC36823q = interfaceC36823q2;
                                }
                                return objM143544l;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            receiveChannel = receiveChannel2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                C36818l.m151561b(receiveChannel, th);
                                throw th3;
                            }
                        }
                    }
                } else {
                    it = (ChannelIterator) this.L$4;
                    receiveChannel = (ReceiveChannel) this.L$3;
                    interfaceC39214p = (InterfaceC39214p) this.L$2;
                    channelIterator = (ChannelIterator) this.L$1;
                    interfaceC36823q = (InterfaceC36823q) this.L$0;
                    C35328a1.m140697n(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        Object next = it.next();
                        this.L$0 = interfaceC36823q;
                        this.L$1 = channelIterator;
                        this.L$2 = interfaceC39214p;
                        this.L$3 = receiveChannel;
                        this.L$4 = it;
                        this.L$5 = next;
                        this.label = 2;
                        Object objMo151332b = channelIterator.mo151332b(this);
                        if (objMo151332b != objM143544l) {
                            ReceiveChannel receiveChannel3 = receiveChannel;
                            obj2 = next;
                            obj = objMo151332b;
                            interfaceC36823q2 = interfaceC36823q;
                            channelIterator2 = channelIterator;
                            interfaceC39214p2 = interfaceC39214p;
                            receiveChannel2 = receiveChannel3;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                        }
                        return objM143544l;
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C36818l.m151561b(receiveChannel, null);
                    return c35487h2;
                }
            } else {
                C35328a1.m140697n(obj);
                InterfaceC36823q interfaceC36823q3 = (InterfaceC36823q) this.L$0;
                ChannelIterator it2 = this.$other.iterator();
                receiveChannel = this.$this_zip;
                interfaceC39214p = this.$transform;
                channelIterator = it2;
                it = receiveChannel.iterator();
                interfaceC36823q = interfaceC36823q3;
            }
            this.L$0 = interfaceC36823q;
            this.L$1 = channelIterator;
            this.L$2 = interfaceC39214p;
            this.L$3 = receiveChannel;
            this.L$4 = it;
            this.L$5 = null;
            this.label = 1;
            obj = it.mo151332b(this);
            if (obj != objM143544l) {
                if (!((Boolean) obj).booleanValue()) {
                }
            }
            return objM143544l;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
