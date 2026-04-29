package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.C36818l;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.InterfaceC36810d;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.C36968d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/flow/FlowKt__ChannelsKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,176:1\n107#2:177\n*S KotlinDebug\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/flow/FlowKt__ChannelsKt\n*L\n153#1:177\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__ChannelsKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Channels.kt\nkotlinx/coroutines/flow/FlowKt__ChannelsKt\n*L\n1#1,113:1\n154#2,2:114\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ChannelsKt$a */
    public static final class C36876a<T> implements InterfaceC36951e<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36810d f136915a;

        public C36876a(InterfaceC36810d interfaceC36810d) {
            this.f136915a = interfaceC36810d;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36951e
        @Nullable
        public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Object objM152191l0 = C36953g.m152191l0(interfaceC36952f, this.f136915a.mo151187d(), interfaceC35446e);
            return objM152191l0 == C35460b.m143544l() ? objM152191l0 : C35487h2.f133515a;
        }
    }

    @Nullable
    /* renamed from: d */
    public static final <T> Object m151810d(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull ReceiveChannel<? extends T> receiveChannel, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        Object objM151811e = m151811e(interfaceC36952f, receiveChannel, true, interfaceC35446e);
        return objM151811e == C35460b.m143544l() ? objM151811e : C35487h2.f133515a;
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "'BroadcastChannel' is obsolete and all corresponding operators are deprecated in the favour of StateFlow and SharedFlow")
    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC36951e<T> m151808b(@NotNull InterfaceC36810d<T> interfaceC36810d) {
        return new C36876a(interfaceC36810d);
    }

    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC36951e<T> m151809c(@NotNull ReceiveChannel<? extends T> receiveChannel) {
        return new C36948b(receiveChannel, true, null, 0, null, 28, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0092, code lost:
    
        if (r9 == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080 A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0063, B:28:0x0078, B:30:0x0080, B:20:0x0055, B:23:0x005f), top: B:42:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlinx.coroutines.flow.f] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0092 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151811e(InterfaceC36952f<? super T> interfaceC36952f, ReceiveChannel<? extends T> receiveChannel, boolean z11, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__ChannelsKt$emitAllImpl$1 flowKt__ChannelsKt$emitAllImpl$1;
        ChannelIterator<? extends T> it;
        ChannelIterator<? extends T> channelIterator;
        ?? r22;
        Object objMo151332b;
        if (interfaceC35446e instanceof FlowKt__ChannelsKt$emitAllImpl$1) {
            flowKt__ChannelsKt$emitAllImpl$1 = (FlowKt__ChannelsKt$emitAllImpl$1) interfaceC35446e;
            int i11 = flowKt__ChannelsKt$emitAllImpl$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ChannelsKt$emitAllImpl$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ChannelsKt$emitAllImpl$1 = new FlowKt__ChannelsKt$emitAllImpl$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__ChannelsKt$emitAllImpl$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ChannelsKt$emitAllImpl$1.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                C36953g.m152200o0(interfaceC36952f);
                it = receiveChannel.iterator();
                flowKt__ChannelsKt$emitAllImpl$1.L$0 = interfaceC36952f;
                flowKt__ChannelsKt$emitAllImpl$1.L$1 = receiveChannel;
                flowKt__ChannelsKt$emitAllImpl$1.L$2 = it;
                flowKt__ChannelsKt$emitAllImpl$1.Z$0 = z11;
                flowKt__ChannelsKt$emitAllImpl$1.label = 1;
                objMo151332b = it.mo151332b(flowKt__ChannelsKt$emitAllImpl$1);
                if (objMo151332b != objM143544l) {
                }
            } else if (i12 == 1) {
                z11 = flowKt__ChannelsKt$emitAllImpl$1.Z$0;
                channelIterator = (ChannelIterator) flowKt__ChannelsKt$emitAllImpl$1.L$2;
                receiveChannel = (ReceiveChannel) flowKt__ChannelsKt$emitAllImpl$1.L$1;
                InterfaceC36952f interfaceC36952f2 = (InterfaceC36952f) flowKt__ChannelsKt$emitAllImpl$1.L$0;
                C35328a1.m140697n(obj);
                r22 = interfaceC36952f2;
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z11 = flowKt__ChannelsKt$emitAllImpl$1.Z$0;
                channelIterator = (ChannelIterator) flowKt__ChannelsKt$emitAllImpl$1.L$2;
                receiveChannel = (ReceiveChannel) flowKt__ChannelsKt$emitAllImpl$1.L$1;
                InterfaceC36952f<? super T> interfaceC36952f3 = (InterfaceC36952f) flowKt__ChannelsKt$emitAllImpl$1.L$0;
                C35328a1.m140697n(obj);
                InterfaceC36952f<? super T> interfaceC36952f4 = interfaceC36952f3;
                it = channelIterator;
                interfaceC36952f = interfaceC36952f4;
                flowKt__ChannelsKt$emitAllImpl$1.L$0 = interfaceC36952f;
                flowKt__ChannelsKt$emitAllImpl$1.L$1 = receiveChannel;
                flowKt__ChannelsKt$emitAllImpl$1.L$2 = it;
                flowKt__ChannelsKt$emitAllImpl$1.Z$0 = z11;
                flowKt__ChannelsKt$emitAllImpl$1.label = 1;
                objMo151332b = it.mo151332b(flowKt__ChannelsKt$emitAllImpl$1);
                if (objMo151332b != objM143544l) {
                    return objM143544l;
                }
                r22 = interfaceC36952f;
                channelIterator = it;
                obj = objMo151332b;
                if (((Boolean) obj).booleanValue()) {
                    if (z11) {
                        C36818l.m151561b(receiveChannel, null);
                    }
                    return C35487h2.f133515a;
                }
                T next = channelIterator.next();
                flowKt__ChannelsKt$emitAllImpl$1.L$0 = r22;
                flowKt__ChannelsKt$emitAllImpl$1.L$1 = receiveChannel;
                flowKt__ChannelsKt$emitAllImpl$1.L$2 = channelIterator;
                flowKt__ChannelsKt$emitAllImpl$1.Z$0 = z11;
                flowKt__ChannelsKt$emitAllImpl$1.label = 2;
                Object objEmit = r22.emit(next, flowKt__ChannelsKt$emitAllImpl$1);
                interfaceC36952f4 = r22;
            }
        } finally {
        }
    }

    @NotNull
    /* renamed from: g */
    public static final <T> InterfaceC36951e<T> m151813g(@NotNull ReceiveChannel<? extends T> receiveChannel) {
        return new C36948b(receiveChannel, false, null, 0, null, 28, null);
    }

    @NotNull
    /* renamed from: f */
    public static final <T> ReceiveChannel<T> m151812f(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC37110o0 interfaceC37110o0) {
        return C36968d.m152275b(interfaceC36951e).mo152068m(interfaceC37110o0);
    }
}
