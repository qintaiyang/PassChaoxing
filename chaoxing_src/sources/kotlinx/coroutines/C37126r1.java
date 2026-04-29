package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37126r1 {
    @NotNull
    /* renamed from: b */
    public static final Executor m152752b(@NotNull CoroutineDispatcher coroutineDispatcher) {
        Executor executorMo151022l0;
        ExecutorCoroutineDispatcher executorCoroutineDispatcher = coroutineDispatcher instanceof ExecutorCoroutineDispatcher ? (ExecutorCoroutineDispatcher) coroutineDispatcher : null;
        return (executorCoroutineDispatcher == null || (executorMo151022l0 = executorCoroutineDispatcher.mo151022l0()) == null) ? new ExecutorC36797c1(coroutineDispatcher) : executorMo151022l0;
    }

    @InterfaceC38925j(name = "from")
    @NotNull
    /* renamed from: c */
    public static final CoroutineDispatcher m152753c(@NotNull Executor executor) {
        CoroutineDispatcher coroutineDispatcher;
        ExecutorC36797c1 executorC36797c1 = executor instanceof ExecutorC36797c1 ? (ExecutorC36797c1) executor : null;
        return (executorC36797c1 == null || (coroutineDispatcher = executorC36797c1.f136714a) == null) ? new C37121q1(executor) : coroutineDispatcher;
    }

    @InterfaceC38925j(name = "from")
    @NotNull
    /* renamed from: d */
    public static final ExecutorCoroutineDispatcher m152754d(@NotNull ExecutorService executorService) {
        return new C37121q1(executorService);
    }

    @InterfaceC37170s1
    /* renamed from: a */
    public static /* synthetic */ void m152751a() {
    }
}
