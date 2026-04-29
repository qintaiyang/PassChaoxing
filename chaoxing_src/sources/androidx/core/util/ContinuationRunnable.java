package androidx.core.util;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class ContinuationRunnable extends AtomicBoolean implements Runnable {

    @NotNull
    private final InterfaceC35446e<C35487h2> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationRunnable(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        super(false);
        this.continuation = interfaceC35446e;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (compareAndSet(false, true)) {
            InterfaceC35446e<C35487h2> interfaceC35446e = this.continuation;
            Result.C35324a c35324a = Result.Companion;
            interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @NotNull
    public String toString() {
        return "ContinuationRunnable(ran = " + get() + ')';
    }
}
