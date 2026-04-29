package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.C36853e1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.InterfaceC37170s1;
import kotlinx.coroutines.InterfaceC37239y1;
import kotlinx.coroutines.internal.C37069s0;
import kotlinx.coroutines.internal.C37073u0;
import org.jetbrains.annotations.NotNull;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.scheduling.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ExecutorC37176b extends ExecutorCoroutineDispatcher implements Executor {

    /* renamed from: b */
    @NotNull
    public static final ExecutorC37176b f137447b = new ExecutorC37176b();

    /* renamed from: c */
    @NotNull
    public static final CoroutineDispatcher f137448c = C37189o.f137478a.limitedParallelism(C37073u0.m152582e(C36853e1.f136887a, C41577u.m168385u(64, C37069s0.m152565a()), 0, 0, 12, null));

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        f137448c.dispatch(interfaceC35450i, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @InterfaceC37239y1
    public void dispatchYield(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        f137448c.dispatchYield(interfaceC35450i, runnable);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable runnable) {
        dispatch(EmptyCoroutineContext.INSTANCE, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @InterfaceC37170s1
    @NotNull
    public CoroutineDispatcher limitedParallelism(int i11) {
        return C37189o.f137478a.limitedParallelism(i11);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher
    @NotNull
    /* renamed from: l0 */
    public Executor mo151022l0() {
        return this;
    }
}
