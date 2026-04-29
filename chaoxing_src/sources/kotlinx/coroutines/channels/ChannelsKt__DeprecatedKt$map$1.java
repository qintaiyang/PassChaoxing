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

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$map$1\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,479:1\n105#2:480\n82#2,6:481\n106#2,2:487\n92#2:489\n88#2,3:490\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$map$1\n*L\n332#1:480\n332#1:481,6\n332#1:487,2\n332#1:489\n332#1:490,3\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1", m135786f = "Deprecated.kt", m135787i = {0, 0, 1, 1, 2, 2}, m135788l = {487, 333, 333}, m135789m = "invokeSuspend", m135790n = {"$this$produce", "$this$consume$iv$iv", "$this$produce", "$this$consume$iv$iv", "$this$produce", "$this$consume$iv$iv"}, m135791s = {"L$0", "L$2", "L$0", "L$2", "L$0", "L$2"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$map$1<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super R>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ ReceiveChannel<E> $this_map;
    final /* synthetic */ InterfaceC39214p<E, InterfaceC35446e<? super R>, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__DeprecatedKt$map$1(ReceiveChannel<? extends E> receiveChannel, InterfaceC39214p<? super E, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super ChannelsKt__DeprecatedKt$map$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_map = receiveChannel;
        this.$transform = interfaceC39214p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$map$1 channelsKt__DeprecatedKt$map$1 = new ChannelsKt__DeprecatedKt$map$1(this.$this_map, this.$transform, interfaceC35446e);
        channelsKt__DeprecatedKt$map$1.L$0 = obj;
        return channelsKt__DeprecatedKt$map$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<? super R> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$map$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0092 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0022, B:24:0x0076, B:28:0x008a, B:30:0x0092, B:38:0x00c6, B:20:0x0060, B:23:0x006f), top: B:45:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6 A[Catch: all -> 0x0027, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0022, B:24:0x0076, B:28:0x008a, B:30:0x0092, B:38:0x00c6, B:20:0x0060, B:23:0x006f), top: B:45:0x000a }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c1 -> B:24:0x0076). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        ReceiveChannel receiveChannel;
        InterfaceC36823q interfaceC36823q;
        InterfaceC39214p interfaceC39214p;
        ChannelIterator it;
        ReceiveChannel receiveChannel2;
        InterfaceC36823q interfaceC36823q2;
        InterfaceC39214p interfaceC39214p2;
        ChannelIterator channelIterator;
        InterfaceC36823q interfaceC36823q3;
        InterfaceC36823q interfaceC36823q4;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            it = (ChannelIterator) this.L$3;
                            receiveChannel = (ReceiveChannel) this.L$2;
                            interfaceC39214p = (InterfaceC39214p) this.L$1;
                            InterfaceC36823q interfaceC36823q5 = (InterfaceC36823q) this.L$0;
                            C35328a1.m140697n(obj);
                            interfaceC36823q = interfaceC36823q5;
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        interfaceC36823q3 = (InterfaceC36823q) this.L$4;
                        channelIterator = (ChannelIterator) this.L$3;
                        receiveChannel2 = (ReceiveChannel) this.L$2;
                        interfaceC39214p2 = (InterfaceC39214p) this.L$1;
                        interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                        try {
                            C35328a1.m140697n(obj);
                            this.L$0 = interfaceC36823q2;
                            this.L$1 = interfaceC39214p2;
                            this.L$2 = receiveChannel2;
                            this.L$3 = channelIterator;
                            this.L$4 = null;
                            this.label = 3;
                            if (interfaceC36823q3.mo151192x(obj, this) != objM143544l) {
                                it = channelIterator;
                                receiveChannel = receiveChannel2;
                                interfaceC39214p = interfaceC39214p2;
                                interfaceC36823q = interfaceC36823q2;
                            }
                            return objM143544l;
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
                    it = (ChannelIterator) this.L$3;
                    receiveChannel = (ReceiveChannel) this.L$2;
                    interfaceC39214p = (InterfaceC39214p) this.L$1;
                    interfaceC36823q4 = (InterfaceC36823q) this.L$0;
                    C35328a1.m140697n(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        Object next = it.next();
                        this.L$0 = interfaceC36823q4;
                        this.L$1 = interfaceC39214p;
                        this.L$2 = receiveChannel;
                        this.L$3 = it;
                        this.L$4 = interfaceC36823q4;
                        this.label = 2;
                        obj = interfaceC39214p.invoke(next, this);
                        if (obj != objM143544l) {
                            interfaceC36823q2 = interfaceC36823q4;
                            interfaceC39214p2 = interfaceC39214p;
                            receiveChannel2 = receiveChannel;
                            channelIterator = it;
                            interfaceC36823q3 = interfaceC36823q2;
                            this.L$0 = interfaceC36823q2;
                            this.L$1 = interfaceC39214p2;
                            this.L$2 = receiveChannel2;
                            this.L$3 = channelIterator;
                            this.L$4 = null;
                            this.label = 3;
                            if (interfaceC36823q3.mo151192x(obj, this) != objM143544l) {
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
                interfaceC36823q = (InterfaceC36823q) this.L$0;
                receiveChannel = this.$this_map;
                interfaceC39214p = this.$transform;
                it = receiveChannel.iterator();
            }
            this.L$0 = interfaceC36823q;
            this.L$1 = interfaceC39214p;
            this.L$2 = receiveChannel;
            this.L$3 = it;
            this.label = 1;
            Object objMo151332b = it.mo151332b(this);
            if (objMo151332b != objM143544l) {
                interfaceC36823q4 = interfaceC36823q;
                obj = objMo151332b;
                if (!((Boolean) obj).booleanValue()) {
                }
            } else {
                return objM143544l;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
