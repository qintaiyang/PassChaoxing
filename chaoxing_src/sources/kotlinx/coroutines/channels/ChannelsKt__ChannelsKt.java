package kotlinx.coroutines.channels;

import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37022i;
import kotlinx.coroutines.channels.C36816j;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/channels/ChannelsKt__ChannelsKt\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,61:1\n514#2,6:62\n*S KotlinDebug\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/channels/ChannelsKt__ChannelsKt\n*L\n37#1:62,6\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class ChannelsKt__ChannelsKt {
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Deprecated in the favour of 'trySendBlocking'. Consider handling the result of 'trySendBlocking' explicitly and rethrow exception if necessary", replaceWith = @InterfaceC36765z0(expression = "trySendBlocking(element)", imports = {}))
    /* renamed from: a */
    public static final /* synthetic */ void m151373a(InterfaceC36825s interfaceC36825s, Object obj) throws InterruptedException {
        if (!C36816j.m151514m(interfaceC36825s.mo151188e(obj))) {
            C37022i.m152384b(null, new ChannelsKt__ChannelsKt$sendBlocking$1(interfaceC36825s, obj, null), 1, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b */
    public static final <E> Object m151374b(@NotNull InterfaceC36825s<? super E> interfaceC36825s, E e11) {
        Object objMo151188e = interfaceC36825s.mo151188e(e11);
        if (!(objMo151188e instanceof C36816j.c)) {
            return C36816j.f136798b.m151519c(C35487h2.f133515a);
        }
        return ((C36816j) C37022i.m152384b(null, new ChannelsKt__ChannelsKt$trySendBlocking$2(interfaceC36825s, e11, null), 1, null)).m151516o();
    }
}
