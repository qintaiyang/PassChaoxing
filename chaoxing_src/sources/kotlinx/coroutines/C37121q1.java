package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.InterfaceC37230w0;
import kotlinx.coroutines.internal.C37040e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37121q1 extends ExecutorCoroutineDispatcher implements InterfaceC37230w0 {

    /* renamed from: b */
    @NotNull
    public final Executor f137327b;

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C37121q1) && ((C37121q1) obj).mo151022l0() == mo151022l0();
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher
    @NotNull
    /* renamed from: l0 */
    public Executor mo151022l0() {
        return this.f137327b;
    }

    /* renamed from: m0 */
    public final void m152739m0(InterfaceC35450i interfaceC35450i, RejectedExecutionException rejectedExecutionException) {
        C36859f2.m151765f(interfaceC35450i, C37116p1.m152726a("The task was rejected", rejectedExecutionException));
    }

    /* renamed from: n0 */
    public final ScheduledFuture<?> m152740n0(ScheduledExecutorService scheduledExecutorService, Runnable runnable, InterfaceC35450i interfaceC35450i, long j11) {
        try {
            return scheduledExecutorService.schedule(runnable, j11, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e11) {
            m152739m0(interfaceC35450i, e11);
            return null;
        }
    }

    public C37121q1(@NotNull Executor executor) {
        this.f137327b = executor;
        C37040e.m152455c(mo151022l0());
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ExecutorService executorService;
        Executor executorMo151022l0 = mo151022l0();
        if (executorMo151022l0 instanceof ExecutorService) {
            executorService = (ExecutorService) executorMo151022l0;
        } else {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @Nullable
    public Object delay(long j11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return InterfaceC37230w0.a.m153174a(this, j11, interfaceC35446e);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        Runnable runnableM151125i;
        try {
            Executor executorMo151022l0 = mo151022l0();
            AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
            if (abstractC36790bM151149b == null || (runnableM151125i = abstractC36790bM151149b.m151125i(runnable)) == null) {
                runnableM151125i = runnable;
            }
            executorMo151022l0.execute(runnableM151125i);
        } catch (RejectedExecutionException e11) {
            AbstractC36790b abstractC36790bM151149b2 = C36795c.m151149b();
            if (abstractC36790bM151149b2 != null) {
                abstractC36790bM151149b2.m151122f();
            }
            m152739m0(interfaceC35450i, e11);
            C36829d1.m151621c().dispatch(interfaceC35450i, runnable);
        }
    }

    public int hashCode() {
        return System.identityHashCode(mo151022l0());
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @NotNull
    public InterfaceC37014g1 invokeOnTimeout(long j11, @NotNull Runnable runnable, @NotNull InterfaceC35450i interfaceC35450i) {
        ScheduledExecutorService scheduledExecutorService;
        long j12;
        Runnable runnable2;
        InterfaceC35450i interfaceC35450i2;
        Executor executorMo151022l0 = mo151022l0();
        ScheduledFuture<?> scheduledFutureM152740n0 = null;
        if (executorMo151022l0 instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executorMo151022l0;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            j12 = j11;
            runnable2 = runnable;
            interfaceC35450i2 = interfaceC35450i;
            scheduledFutureM152740n0 = m152740n0(scheduledExecutorService, runnable2, interfaceC35450i2, j12);
        } else {
            j12 = j11;
            runnable2 = runnable;
            interfaceC35450i2 = interfaceC35450i;
        }
        if (scheduledFutureM152740n0 != null) {
            return new C36858f1(scheduledFutureM152740n0);
        }
        return RunnableC37169s0.INSTANCE.invokeOnTimeout(j12, runnable2, interfaceC35450i2);
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    public void scheduleResumeAfterDelay(long j11, @NotNull InterfaceC37109o<? super C35487h2> interfaceC37109o) {
        ScheduledExecutorService scheduledExecutorService;
        long j12;
        Executor executorMo151022l0 = mo151022l0();
        ScheduledFuture<?> scheduledFutureM152740n0 = null;
        if (executorMo151022l0 instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executorMo151022l0;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            j12 = j11;
            scheduledFutureM152740n0 = m152740n0(scheduledExecutorService, new RunnableC37228v2(this, interfaceC37109o), interfaceC37109o.getContext(), j12);
        } else {
            j12 = j11;
        }
        if (scheduledFutureM152740n0 != null) {
            C36859f2.m151782w(interfaceC37109o, scheduledFutureM152740n0);
        } else {
            RunnableC37169s0.INSTANCE.scheduleResumeAfterDelay(j12, interfaceC37109o);
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        return mo151022l0().toString();
    }
}
