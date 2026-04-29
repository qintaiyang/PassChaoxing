package kotlinx.coroutines.reactive;

import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.reactivestreams.Publisher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ConvertKt {
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Deprecated in the favour of consumeAsFlow()", replaceWith = @InterfaceC36765z0(expression = "this.consumeAsFlow().asPublisher(context)", imports = {"kotlinx.coroutines.flow.consumeAsFlow"}))
    /* renamed from: a */
    public static final /* synthetic */ Publisher m152780a(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i) {
        return PublishKt.m152791b(interfaceC35450i, new ConvertKt$asPublisher$1(receiveChannel, null));
    }

    /* renamed from: b */
    public static /* synthetic */ Publisher m152781b(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152780a(receiveChannel, interfaceC35450i);
    }
}
