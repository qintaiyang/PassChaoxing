package kotlinx.coroutines.channels;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36762y0;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35378g0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37116p1;
import kotlinx.coroutines.InterfaceC37127r2;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.selects.InterfaceC37199e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChannels.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,141:1\n82#1,11:142\n105#1:153\n82#1,6:154\n106#1,2:160\n92#1:162\n88#1,3:163\n33#1,5:166\n*S KotlinDebug\n*F\n+ 1 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n105#1:142,11\n116#1:153\n116#1:154,6\n116#1:160,2\n116#1:162\n116#1:163,3\n129#1:166,5\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class ChannelsKt__Channels_commonKt {
    @InterfaceC36762y0
    /* renamed from: a */
    public static final void m151375a(@NotNull ReceiveChannel<?> receiveChannel, @Nullable Throwable th2) {
        if (th2 != null) {
            cancellationExceptionM152726a = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            if (cancellationExceptionM152726a == null) {
                cancellationExceptionM152726a = C37116p1.m152726a("Channel was consumed, consumer had failed", th2);
            }
        }
        receiveChannel.cancel(cancellationExceptionM152726a);
    }

    /* renamed from: c */
    public static final <E, R> R m151377c(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC39210l<? super ReceiveChannel<? extends E>, ? extends R> interfaceC39210l) {
        try {
            R rInvoke = interfaceC39210l.invoke(receiveChannel);
            C35639c0.m144233d(1);
            C36818l.m151561b(receiveChannel, null);
            C35639c0.m144232c(1);
            return rInvoke;
        } finally {
        }
    }

    /* renamed from: g */
    public static final <E> Object m151381g(ReceiveChannel<? extends E> receiveChannel, InterfaceC39210l<? super E, C35487h2> interfaceC39210l, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        try {
            ChannelIterator<? extends E> it = receiveChannel.iterator();
            while (true) {
                C35639c0.m144234e(3);
                C35639c0.m144234e(0);
                Object objMo151332b = it.mo151332b(null);
                C35639c0.m144234e(1);
                if (!((Boolean) objMo151332b).booleanValue()) {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C35639c0.m144233d(1);
                    C36818l.m151561b(receiveChannel, null);
                    C35639c0.m144232c(1);
                    return c35487h2;
                }
                interfaceC39210l.invoke(it.next());
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:26:0x0066, B:28:0x006e, B:31:0x007b), top: B:42:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:26:0x0066, B:28:0x006e, B:31:0x007b), top: B:42:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0062 -> B:14:0x0038). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @Nullable
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object m151378d(@NotNull InterfaceC36810d<E> interfaceC36810d, @NotNull InterfaceC39210l<? super E, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        ChannelsKt__Channels_commonKt$consumeEach$3 channelsKt__Channels_commonKt$consumeEach$3;
        ReceiveChannel<E> receiveChannel;
        Throwable th2;
        ReceiveChannel<E> receiveChannel2;
        ChannelIterator it;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__Channels_commonKt$consumeEach$3) {
            channelsKt__Channels_commonKt$consumeEach$3 = (ChannelsKt__Channels_commonKt$consumeEach$3) interfaceC35446e;
            int i11 = channelsKt__Channels_commonKt$consumeEach$3.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$consumeEach$3.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__Channels_commonKt$consumeEach$3 = new ChannelsKt__Channels_commonKt$consumeEach$3(interfaceC35446e);
            }
        }
        Object obj = channelsKt__Channels_commonKt$consumeEach$3.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__Channels_commonKt$consumeEach$3.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            ReceiveChannel<E> receiveChannelMo151187d = interfaceC36810d.mo151187d();
            try {
                receiveChannel2 = receiveChannelMo151187d;
                it = receiveChannelMo151187d.iterator();
                channelsKt__Channels_commonKt$consumeEach$3.L$0 = interfaceC39210l;
                channelsKt__Channels_commonKt$consumeEach$3.L$1 = receiveChannel2;
                channelsKt__Channels_commonKt$consumeEach$3.L$2 = it;
                channelsKt__Channels_commonKt$consumeEach$3.label = 1;
                objMo151332b = it.mo151332b(channelsKt__Channels_commonKt$consumeEach$3);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel = receiveChannelMo151187d;
                th2 = th3;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__Channels_commonKt$consumeEach$3.L$2;
            receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEach$3.L$1;
            InterfaceC39210l<? super E, C35487h2> interfaceC39210l2 = (InterfaceC39210l) channelsKt__Channels_commonKt$consumeEach$3.L$0;
            try {
                C35328a1.m140697n(obj);
                ChannelsKt__Channels_commonKt$consumeEach$3 channelsKt__Channels_commonKt$consumeEach$32 = channelsKt__Channels_commonKt$consumeEach$3;
                ReceiveChannel<E> receiveChannel3 = receiveChannel;
                interfaceC39210l = interfaceC39210l2;
                ChannelsKt__Channels_commonKt$consumeEach$3 channelsKt__Channels_commonKt$consumeEach$33 = channelsKt__Channels_commonKt$consumeEach$32;
                try {
                    if (!((Boolean) obj).booleanValue()) {
                        interfaceC39210l.invoke((Object) it.next());
                        receiveChannel2 = receiveChannel3;
                        channelsKt__Channels_commonKt$consumeEach$3 = channelsKt__Channels_commonKt$consumeEach$33;
                        try {
                            channelsKt__Channels_commonKt$consumeEach$3.L$0 = interfaceC39210l;
                            channelsKt__Channels_commonKt$consumeEach$3.L$1 = receiveChannel2;
                            channelsKt__Channels_commonKt$consumeEach$3.L$2 = it;
                            channelsKt__Channels_commonKt$consumeEach$3.label = 1;
                            objMo151332b = it.mo151332b(channelsKt__Channels_commonKt$consumeEach$3);
                            if (objMo151332b != objM143544l) {
                                return objM143544l;
                            }
                            channelsKt__Channels_commonKt$consumeEach$32 = channelsKt__Channels_commonKt$consumeEach$3;
                            receiveChannel3 = receiveChannel2;
                            obj = objMo151332b;
                            ChannelsKt__Channels_commonKt$consumeEach$3 channelsKt__Channels_commonKt$consumeEach$332 = channelsKt__Channels_commonKt$consumeEach$32;
                            if (!((Boolean) obj).booleanValue()) {
                                C35487h2 c35487h2 = C35487h2.f133515a;
                                C35639c0.m144233d(1);
                                ReceiveChannel.DefaultImpls.m151457b(receiveChannel3, null, 1, null);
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
        C35639c0.m144233d(1);
        ReceiveChannel.DefaultImpls.m151457b(receiveChannel, null, 1, null);
        C35639c0.m144232c(1);
        throw th2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005d, B:27:0x0065, B:21:0x004b, B:28:0x006e), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005d, B:27:0x0065, B:21:0x004b, B:28:0x006e), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005a -> B:25:0x005d). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object m151379e(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC39210l<? super E, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        ChannelsKt__Channels_commonKt$consumeEach$1 channelsKt__Channels_commonKt$consumeEach$1;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th2;
        ChannelIterator it;
        InterfaceC39210l<? super E, C35487h2> interfaceC39210l2;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__Channels_commonKt$consumeEach$1) {
            channelsKt__Channels_commonKt$consumeEach$1 = (ChannelsKt__Channels_commonKt$consumeEach$1) interfaceC35446e;
            int i11 = channelsKt__Channels_commonKt$consumeEach$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$consumeEach$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__Channels_commonKt$consumeEach$1 = new ChannelsKt__Channels_commonKt$consumeEach$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__Channels_commonKt$consumeEach$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__Channels_commonKt$consumeEach$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                interfaceC39210l2 = interfaceC39210l;
                channelsKt__Channels_commonKt$consumeEach$1.L$0 = interfaceC39210l2;
                channelsKt__Channels_commonKt$consumeEach$1.L$1 = receiveChannel2;
                channelsKt__Channels_commonKt$consumeEach$1.L$2 = it;
                channelsKt__Channels_commonKt$consumeEach$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__Channels_commonKt$consumeEach$1);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__Channels_commonKt$consumeEach$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEach$1.L$1;
            InterfaceC39210l<? super E, C35487h2> interfaceC39210l3 = (InterfaceC39210l) channelsKt__Channels_commonKt$consumeEach$1.L$0;
            try {
                C35328a1.m140697n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    interfaceC39210l3.invoke((Object) it.next());
                    interfaceC39210l2 = interfaceC39210l3;
                    channelsKt__Channels_commonKt$consumeEach$1.L$0 = interfaceC39210l2;
                    channelsKt__Channels_commonKt$consumeEach$1.L$1 = receiveChannel2;
                    channelsKt__Channels_commonKt$consumeEach$1.L$2 = it;
                    channelsKt__Channels_commonKt$consumeEach$1.label = 1;
                    objMo151332b = it.mo151332b(channelsKt__Channels_commonKt$consumeEach$1);
                    if (objMo151332b != objM143544l) {
                        return objM143544l;
                    }
                    interfaceC39210l3 = interfaceC39210l2;
                    obj = objMo151332b;
                    if (!((Boolean) obj).booleanValue()) {
                        C35487h2 c35487h2 = C35487h2.f133515a;
                        C35639c0.m144233d(1);
                        C36818l.m151561b(receiveChannel2, null);
                        C35639c0.m144232c(1);
                        return c35487h2;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    throw th2;
                } catch (Throwable th5) {
                    C35639c0.m144233d(1);
                    C36818l.m151561b(receiveChannel2, th2);
                    C35639c0.m144232c(1);
                    throw th5;
                }
            }
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Deprecated in the favour of 'onReceiveCatching'")
    /* renamed from: h */
    public static final /* synthetic */ InterfaceC37199e m151382h(ReceiveChannel receiveChannel) {
        C35645f0.m144274n(receiveChannel, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E of kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.onReceiveOrNull?>");
        return receiveChannel.mo151294k();
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Deprecated in the favour of 'receiveCatching'", replaceWith = @InterfaceC36765z0(expression = "receiveCatching().getOrNull()", imports = {}))
    /* renamed from: i */
    public static final /* synthetic */ Object m151383i(ReceiveChannel receiveChannel, InterfaceC35446e interfaceC35446e) {
        C35645f0.m144274n(receiveChannel, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E of kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.receiveOrNull?>");
        return receiveChannel.mo151301n(interfaceC35446e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070 A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0068, B:27:0x0070, B:28:0x0079), top: B:43:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0068, B:27:0x0070, B:28:0x0079), top: B:43:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0065 -> B:25:0x0068). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object m151384j(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35446e<? super List<? extends E>> interfaceC35446e) throws Throwable {
        ChannelsKt__Channels_commonKt$toList$1 channelsKt__Channels_commonKt$toList$1;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th2;
        List list;
        ChannelIterator it;
        List list2;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__Channels_commonKt$toList$1) {
            channelsKt__Channels_commonKt$toList$1 = (ChannelsKt__Channels_commonKt$toList$1) interfaceC35446e;
            int i11 = channelsKt__Channels_commonKt$toList$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$toList$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__Channels_commonKt$toList$1 = new ChannelsKt__Channels_commonKt$toList$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__Channels_commonKt$toList$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__Channels_commonKt$toList$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                List listM142515j = C35378g0.m142515j();
                list = listM142515j;
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                list2 = listM142515j;
                channelsKt__Channels_commonKt$toList$1.L$0 = list;
                channelsKt__Channels_commonKt$toList$1.L$1 = list2;
                channelsKt__Channels_commonKt$toList$1.L$2 = receiveChannel2;
                channelsKt__Channels_commonKt$toList$1.L$3 = it;
                channelsKt__Channels_commonKt$toList$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__Channels_commonKt$toList$1);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__Channels_commonKt$toList$1.L$3;
            ReceiveChannel<? extends E> receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$toList$1.L$2;
            List list3 = (List) channelsKt__Channels_commonKt$toList$1.L$1;
            list = (List) channelsKt__Channels_commonKt$toList$1.L$0;
            try {
                C35328a1.m140697n(obj);
                List list4 = list3;
                if (!((Boolean) obj).booleanValue()) {
                    list4.add(it.next());
                    receiveChannel2 = receiveChannel3;
                    list2 = list4;
                    try {
                        channelsKt__Channels_commonKt$toList$1.L$0 = list;
                        channelsKt__Channels_commonKt$toList$1.L$1 = list2;
                        channelsKt__Channels_commonKt$toList$1.L$2 = receiveChannel2;
                        channelsKt__Channels_commonKt$toList$1.L$3 = it;
                        channelsKt__Channels_commonKt$toList$1.label = 1;
                        objMo151332b = it.mo151332b(channelsKt__Channels_commonKt$toList$1);
                        if (objMo151332b != objM143544l) {
                            return objM143544l;
                        }
                        receiveChannel3 = receiveChannel2;
                        obj = objMo151332b;
                        list4 = list2;
                        if (!((Boolean) obj).booleanValue()) {
                            C35487h2 c35487h2 = C35487h2.f133515a;
                            C36818l.m151561b(receiveChannel3, null);
                            return C35378g0.m142507b(list);
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        try {
                            throw th2;
                        } catch (Throwable th5) {
                            C36818l.m151561b(receiveChannel2, th2);
                            throw th5;
                        }
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                receiveChannel2 = receiveChannel3;
                throw th2;
            }
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @InterfaceC37127r2
    /* renamed from: b */
    public static final <E, R> R m151376b(@NotNull InterfaceC36810d<E> interfaceC36810d, @NotNull InterfaceC39210l<? super ReceiveChannel<? extends E>, ? extends R> interfaceC39210l) {
        ReceiveChannel<E> receiveChannelMo151187d = interfaceC36810d.mo151187d();
        try {
            return interfaceC39210l.invoke(receiveChannelMo151187d);
        } finally {
            C35639c0.m144233d(1);
            ReceiveChannel.DefaultImpls.m151457b(receiveChannelMo151187d, null, 1, null);
            C35639c0.m144232c(1);
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    /* renamed from: f */
    public static final <E> Object m151380f(InterfaceC36810d<E> interfaceC36810d, InterfaceC39210l<? super E, C35487h2> interfaceC39210l, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        ReceiveChannel<E> receiveChannelMo151187d = interfaceC36810d.mo151187d();
        try {
            ChannelIterator<E> it = receiveChannelMo151187d.iterator();
            while (true) {
                C35639c0.m144234e(3);
                C35639c0.m144234e(0);
                Object objMo151332b = it.mo151332b(null);
                C35639c0.m144234e(1);
                if (((Boolean) objMo151332b).booleanValue()) {
                    interfaceC39210l.invoke(it.next());
                } else {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C35639c0.m144233d(1);
                    ReceiveChannel.DefaultImpls.m151457b(receiveChannelMo151187d, null, 1, null);
                    C35639c0.m144232c(1);
                    return c35487h2;
                }
            }
        } catch (Throwable th2) {
            C35639c0.m144233d(1);
            ReceiveChannel.DefaultImpls.m151457b(receiveChannelMo151187d, null, 1, null);
            C35639c0.m144232c(1);
            throw th2;
        }
    }
}
