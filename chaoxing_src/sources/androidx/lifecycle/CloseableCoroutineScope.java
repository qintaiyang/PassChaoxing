package androidx.lifecycle;

import java.io.Closeable;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.C37020h2;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CloseableCoroutineScope implements Closeable, InterfaceC37110o0 {

    @NotNull
    private final InterfaceC35450i coroutineContext;

    public CloseableCoroutineScope(@NotNull InterfaceC35450i context) {
        C35645f0.m144276p(context, "context");
        this.coroutineContext = context;
    }

    @Override // kotlinx.coroutines.InterfaceC37110o0
    @NotNull
    public InterfaceC35450i getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C37020h2.m152365i(getCoroutineContext(), null, 1, null);
    }
}
