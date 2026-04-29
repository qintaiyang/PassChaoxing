package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlinx.coroutines.InterfaceC37127r2;
import kotlinx.coroutines.channels.InterfaceC36825s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35700o(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
@InterfaceC37127r2
/* renamed from: kotlinx.coroutines.channels.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36810d<E> extends InterfaceC36825s<E> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.channels.d$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m151478a(InterfaceC36810d interfaceC36810d, CancellationException cancellationException, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i11 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC36810d.cancel(cancellationException);
        }

        /* renamed from: b */
        public static /* synthetic */ boolean m151479b(InterfaceC36810d interfaceC36810d, Throwable th2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i11 & 1) != 0) {
                th2 = null;
            }
            return interfaceC36810d.cancel(th2);
        }

        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC36765z0(expression = "trySend(element).isSuccess", imports = {}))
        /* renamed from: c */
        public static <E> boolean m151480c(@NotNull InterfaceC36810d<E> interfaceC36810d, E e11) {
            return InterfaceC36825s.a.m151614c(interfaceC36810d, e11);
        }
    }

    void cancel(@Nullable CancellationException cancellationException);

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    /* synthetic */ boolean cancel(Throwable th2);

    @NotNull
    /* renamed from: d */
    ReceiveChannel<E> mo151187d();
}
