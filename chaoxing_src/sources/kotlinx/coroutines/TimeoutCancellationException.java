package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timeout.kt\nkotlinx/coroutines/TimeoutCancellationException\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TimeoutCancellationException extends CancellationException implements InterfaceC37085j0<TimeoutCancellationException> {

    @InterfaceC38922g
    @Nullable
    public final transient InterfaceC36798c2 coroutine;

    public TimeoutCancellationException(@NotNull String str, @Nullable InterfaceC36798c2 interfaceC36798c2) {
        super(str);
        this.coroutine = interfaceC36798c2;
    }

    @Override // kotlinx.coroutines.InterfaceC37085j0
    @NotNull
    public TimeoutCancellationException createCopy() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        TimeoutCancellationException timeoutCancellationException = new TimeoutCancellationException(message, this.coroutine);
        timeoutCancellationException.initCause(this);
        return timeoutCancellationException;
    }

    public TimeoutCancellationException(@NotNull String str) {
        this(str, null);
    }
}
