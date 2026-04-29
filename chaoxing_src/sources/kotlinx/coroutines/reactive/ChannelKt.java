package kotlinx.coroutines.reactive;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.channels.C36818l;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Publisher;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channel.kt\nkotlinx/coroutines/reactive/ChannelKt\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,111:1\n105#2:112\n82#2,6:113\n106#2,2:119\n92#2:121\n88#2,3:122\n82#2,6:125\n106#2,2:131\n92#2:133\n88#2,3:134\n*S KotlinDebug\n*F\n+ 1 Channel.kt\nkotlinx/coroutines/reactive/ChannelKt\n*L\n19#1:112\n19#1:113,6\n19#1:119,2\n19#1:121\n19#1:122,3\n19#1:125,6\n19#1:131,2\n19#1:133\n19#1:134,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelKt {
    /* renamed from: b */
    public static final <T> Object m152775b(Publisher<T> publisher, InterfaceC39210l<? super T, C35487h2> interfaceC39210l, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        ReceiveChannel receiveChannelM152779f = m152779f(publisher, 0, 1, null);
        try {
            ChannelIterator it = receiveChannelM152779f.iterator();
            while (true) {
                C35639c0.m144234e(3);
                C35639c0.m144234e(0);
                Object objMo151332b = it.mo151332b(null);
                C35639c0.m144234e(1);
                if (!((Boolean) objMo151332b).booleanValue()) {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C35639c0.m144233d(1);
                    C36818l.m151561b(receiveChannelM152779f, null);
                    C35639c0.m144232c(1);
                    return c35487h2;
                }
                interfaceC39210l.invoke((Object) it.next());
            }
        } finally {
        }
    }

    /* renamed from: d */
    public static /* synthetic */ ReceiveChannel m152777d(Publisher publisher, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 1;
        }
        return m152776c(publisher, i11);
    }

    /* renamed from: f */
    public static /* synthetic */ ReceiveChannel m152779f(Publisher publisher, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 1;
        }
        return m152778e(publisher, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f A[Catch: all -> 0x0079, TryCatch #2 {all -> 0x0079, blocks: (B:26:0x0067, B:28:0x006f, B:31:0x007c), top: B:46:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #2 {all -> 0x0079, blocks: (B:26:0x0067, B:28:0x006f, B:31:0x007c), top: B:46:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0063 -> B:14:0x0038). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m152774a(@NotNull Publisher<T> publisher, @NotNull InterfaceC39210l<? super T, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        ChannelKt$collect$1 channelKt$collect$1;
        ReceiveChannel receiveChannel;
        Throwable th2;
        ReceiveChannel receiveChannel2;
        ChannelIterator it;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelKt$collect$1) {
            channelKt$collect$1 = (ChannelKt$collect$1) interfaceC35446e;
            int i11 = channelKt$collect$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelKt$collect$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelKt$collect$1 = new ChannelKt$collect$1(interfaceC35446e);
            }
        }
        Object obj = channelKt$collect$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelKt$collect$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            ReceiveChannel receiveChannelM152779f = m152779f(publisher, 0, 1, null);
            try {
                receiveChannel2 = receiveChannelM152779f;
                it = receiveChannelM152779f.iterator();
                channelKt$collect$1.L$0 = interfaceC39210l;
                channelKt$collect$1.L$1 = receiveChannel2;
                channelKt$collect$1.L$2 = it;
                channelKt$collect$1.label = 1;
                objMo151332b = it.mo151332b(channelKt$collect$1);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel = receiveChannelM152779f;
                th2 = th3;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelKt$collect$1.L$2;
            receiveChannel = (ReceiveChannel) channelKt$collect$1.L$1;
            InterfaceC39210l<? super T, C35487h2> interfaceC39210l2 = (InterfaceC39210l) channelKt$collect$1.L$0;
            try {
                C35328a1.m140697n(obj);
                ChannelKt$collect$1 channelKt$collect$12 = channelKt$collect$1;
                ReceiveChannel receiveChannel3 = receiveChannel;
                interfaceC39210l = interfaceC39210l2;
                ChannelKt$collect$1 channelKt$collect$13 = channelKt$collect$12;
                try {
                    if (!((Boolean) obj).booleanValue()) {
                        interfaceC39210l.invoke((Object) it.next());
                        receiveChannel2 = receiveChannel3;
                        channelKt$collect$1 = channelKt$collect$13;
                        try {
                            channelKt$collect$1.L$0 = interfaceC39210l;
                            channelKt$collect$1.L$1 = receiveChannel2;
                            channelKt$collect$1.L$2 = it;
                            channelKt$collect$1.label = 1;
                            objMo151332b = it.mo151332b(channelKt$collect$1);
                            if (objMo151332b != objM143544l) {
                                return objM143544l;
                            }
                            channelKt$collect$12 = channelKt$collect$1;
                            receiveChannel3 = receiveChannel2;
                            obj = objMo151332b;
                            ChannelKt$collect$1 channelKt$collect$132 = channelKt$collect$12;
                            if (!((Boolean) obj).booleanValue()) {
                                C35487h2 c35487h2 = C35487h2.f133515a;
                                C35639c0.m144233d(1);
                                C36818l.m151561b(receiveChannel3, null);
                                C35639c0.m144232c(1);
                                return c35487h2;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            receiveChannel = receiveChannel2;
                        }
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    receiveChannel = receiveChannel3;
                }
            } catch (Throwable th6) {
                th2 = th6;
            }
        }
        try {
            throw th2;
        } catch (Throwable th7) {
            C35639c0.m144233d(1);
            C36818l.m151561b(receiveChannel, th2);
            C35639c0.m144232c(1);
            throw th7;
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Transforming publisher to channel is deprecated, use asFlow() instead")
    /* renamed from: c */
    public static final /* synthetic */ ReceiveChannel m152776c(Publisher publisher, int i11) {
        C37138g c37138g = new C37138g(i11);
        publisher.subscribe(c37138g);
        return c37138g;
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: e */
    public static final <T> ReceiveChannel<T> m152778e(@NotNull Publisher<T> publisher, int i11) {
        C37138g c37138g = new C37138g(i11);
        publisher.subscribe(c37138g);
        return c37138g;
    }
}
