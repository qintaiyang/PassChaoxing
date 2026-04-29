package androidx.core.os;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.C35328a1;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(31)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class ContinuationOutcomeReceiver<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver<R, E> {

    @NotNull
    private final InterfaceC35446e<R> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationOutcomeReceiver(@NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        super(false);
        this.continuation = interfaceC35446e;
    }

    @Override // android.os.OutcomeReceiver
    public void onError(@NotNull E e11) {
        if (compareAndSet(false, true)) {
            InterfaceC35446e<R> interfaceC35446e = this.continuation;
            Result.C35324a c35324a = Result.Companion;
            interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(e11)));
        }
    }

    @Override // android.os.OutcomeReceiver
    public void onResult(R r11) {
        if (compareAndSet(false, true)) {
            InterfaceC35446e<R> interfaceC35446e = this.continuation;
            Result.C35324a c35324a = Result.Companion;
            interfaceC35446e.resumeWith(Result.m170506constructorimpl(r11));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @NotNull
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
