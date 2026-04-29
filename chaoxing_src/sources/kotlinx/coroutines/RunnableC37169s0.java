package kotlinx.coroutines;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC37096l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDefaultExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultExecutor.kt\nkotlinx/coroutines/DefaultExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
@NBSInstrumented
/* renamed from: kotlinx.coroutines.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RunnableC37169s0 extends AbstractC37096l1 implements Runnable {
    private static final int ACTIVE = 1;
    private static final long DEFAULT_KEEP_ALIVE_MS = 1000;
    private static final int FRESH = 0;

    @NotNull
    public static final RunnableC37169s0 INSTANCE;
    private static final long KEEP_ALIVE_NANOS;
    private static final int SHUTDOWN = 4;
    private static final int SHUTDOWN_ACK = 3;
    private static final int SHUTDOWN_REQ = 2;

    @NotNull
    public static final String THREAD_NAME = "kotlinx.coroutines.DefaultExecutor";

    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    private final synchronized void acknowledgeShutdownIfNeeded() {
        if (isShutdownRequested()) {
            debugStatus = 3;
            resetAll();
            C35645f0.m144274n(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread createThreadSync() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, THREAD_NAME);
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final synchronized boolean notifyStartup() {
        if (isShutdownRequested()) {
            return false;
        }
        debugStatus = 1;
        C35645f0.m144274n(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    public final synchronized void ensureStarted$kotlinx_coroutines_core() {
        debugStatus = 0;
        createThreadSync();
        while (debugStatus == 0) {
            C35645f0.m144274n(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        }
    }

    @Override // kotlinx.coroutines.AbstractC37096l1, kotlinx.coroutines.AbstractC37091k1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    public final synchronized void shutdownForTests(long j11) {
        C35487h2 c35487h2;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() + j11;
            if (!isShutdownRequested()) {
                debugStatus = 2;
            }
            while (debugStatus != 3 && _thread != null) {
                Thread thread = _thread;
                if (thread != null) {
                    AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
                    if (abstractC36790bM151149b != null) {
                        abstractC36790bM151149b.m151123g(thread);
                        c35487h2 = C35487h2.f133515a;
                    } else {
                        c35487h2 = null;
                    }
                    if (c35487h2 == null) {
                        LockSupport.unpark(thread);
                    }
                }
                if (jCurrentTimeMillis - System.currentTimeMillis() <= 0) {
                    break;
                }
                C35645f0.m144274n(this, "null cannot be cast to non-null type java.lang.Object");
                wait(j11);
            }
            debugStatus = 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    static {
        Long l11;
        RunnableC37169s0 runnableC37169s0 = new RunnableC37169s0();
        INSTANCE = runnableC37169s0;
        AbstractC37091k1.incrementUseCount$default(runnableC37169s0, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l11 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l11 = 1000L;
        }
        KEEP_ALIVE_NANOS = timeUnit.toNanos(l11.longValue());
    }

    private RunnableC37169s0() {
    }

    private final boolean isShutDown() {
        return debugStatus == 4;
    }

    private final boolean isShutdownRequested() {
        int i11 = debugStatus;
        return i11 == 2 || i11 == 3;
    }

    private final void shutdownError() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.AbstractC37101m1
    @NotNull
    public Thread getThread() {
        Thread thread = _thread;
        return thread == null ? createThreadSync() : thread;
    }

    public final boolean isThreadPresent$kotlinx_coroutines_core() {
        return _thread != null;
    }

    @Override // kotlinx.coroutines.AbstractC37096l1
    public void enqueue(@NotNull Runnable runnable) {
        if (isShutDown()) {
            shutdownError();
        }
        super.enqueue(runnable);
    }

    @Override // kotlinx.coroutines.AbstractC37096l1, kotlinx.coroutines.InterfaceC37230w0
    @NotNull
    public InterfaceC37014g1 invokeOnTimeout(long j11, @NotNull Runnable runnable, @NotNull InterfaceC35450i interfaceC35450i) {
        return scheduleInvokeOnTimeout(j11, runnable);
    }

    @Override // kotlinx.coroutines.AbstractC37101m1
    public void reschedule(long j11, @NotNull AbstractC37096l1.c cVar) {
        shutdownError();
    }

    @Override // java.lang.Runnable
    public void run() {
        C35487h2 c35487h2;
        long jNanoTime;
        NBSRunnableInstrumentation.preRunMethod(this);
        C36855e3.f136889a.m151752d(this);
        AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
        if (abstractC36790bM151149b != null) {
            abstractC36790bM151149b.m151120d();
        }
        try {
            if (!notifyStartup()) {
                _thread = null;
                acknowledgeShutdownIfNeeded();
                AbstractC36790b abstractC36790bM151149b2 = C36795c.m151149b();
                if (abstractC36790bM151149b2 != null) {
                    abstractC36790bM151149b2.m151124h();
                }
                if (!isEmpty()) {
                    getThread();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            long j11 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jProcessNextEvent = processNextEvent();
                if (jProcessNextEvent == Long.MAX_VALUE) {
                    AbstractC36790b abstractC36790bM151149b3 = C36795c.m151149b();
                    if (abstractC36790bM151149b3 != null) {
                        jNanoTime = abstractC36790bM151149b3.m151118b();
                    } else {
                        jNanoTime = System.nanoTime();
                    }
                    if (j11 == Long.MAX_VALUE) {
                        j11 = KEEP_ALIVE_NANOS + jNanoTime;
                    }
                    long j12 = j11 - jNanoTime;
                    if (j12 <= 0) {
                        _thread = null;
                        acknowledgeShutdownIfNeeded();
                        AbstractC36790b abstractC36790bM151149b4 = C36795c.m151149b();
                        if (abstractC36790bM151149b4 != null) {
                            abstractC36790bM151149b4.m151124h();
                        }
                        if (!isEmpty()) {
                            getThread();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    jProcessNextEvent = C41577u.m168254C(jProcessNextEvent, j12);
                } else {
                    j11 = Long.MAX_VALUE;
                }
                if (jProcessNextEvent > 0) {
                    if (isShutdownRequested()) {
                        _thread = null;
                        acknowledgeShutdownIfNeeded();
                        AbstractC36790b abstractC36790bM151149b5 = C36795c.m151149b();
                        if (abstractC36790bM151149b5 != null) {
                            abstractC36790bM151149b5.m151124h();
                        }
                        if (!isEmpty()) {
                            getThread();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    AbstractC36790b abstractC36790bM151149b6 = C36795c.m151149b();
                    if (abstractC36790bM151149b6 != null) {
                        abstractC36790bM151149b6.m151119c(this, jProcessNextEvent);
                        c35487h2 = C35487h2.f133515a;
                    } else {
                        c35487h2 = null;
                    }
                    if (c35487h2 == null) {
                        LockSupport.parkNanos(this, jProcessNextEvent);
                    }
                }
            }
        } catch (Throwable th2) {
            _thread = null;
            acknowledgeShutdownIfNeeded();
            AbstractC36790b abstractC36790bM151149b7 = C36795c.m151149b();
            if (abstractC36790bM151149b7 != null) {
                abstractC36790bM151149b7.m151124h();
            }
            if (!isEmpty()) {
                getThread();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th2;
        }
    }

    private static /* synthetic */ void get_thread$annotations() {
    }
}
