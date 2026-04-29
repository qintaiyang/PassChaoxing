package kotlinx.coroutines.channels;

import j50.InterfaceC35066i;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37127r2;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.selects.InterfaceC37199e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC37127r2
/* renamed from: kotlinx.coroutines.channels.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36809c<E> extends InterfaceC37110o0, ReceiveChannel<E> {
    @NotNull
    /* renamed from: g */
    InterfaceC36813g<E> m151473g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.channels.c$a */
    public static final class a {
        @NotNull
        /* renamed from: b */
        public static <E> InterfaceC37199e<E> m151475b(@NotNull InterfaceC36809c<E> interfaceC36809c) {
            return ReceiveChannel.DefaultImpls.m151459d(interfaceC36809c);
        }

        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC36765z0(expression = "tryReceive().getOrNull()", imports = {}))
        @Nullable
        /* renamed from: c */
        public static <E> E m151476c(@NotNull InterfaceC36809c<E> interfaceC36809c) {
            return (E) ReceiveChannel.DefaultImpls.m151463h(interfaceC36809c);
        }

        @InterfaceC35066i
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC36765z0(expression = "receiveCatching().getOrNull()", imports = {}))
        @Nullable
        /* renamed from: d */
        public static <E> Object m151477d(@NotNull InterfaceC36809c<E> interfaceC36809c, @NotNull InterfaceC35446e<? super E> interfaceC35446e) {
            return ReceiveChannel.DefaultImpls.m151464i(interfaceC36809c, interfaceC35446e);
        }
    }
}
