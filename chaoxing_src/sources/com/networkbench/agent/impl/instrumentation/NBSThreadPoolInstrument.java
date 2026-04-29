package com.networkbench.agent.impl.instrumentation;

import androidx.activity.C0264s;
import com.networkbench.agent.impl.asyncaction.C29118h;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSThreadPoolInstrument {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private static final C29118h controller = new C29118h();

    public static Future<?> submit(ExecutorService executorService, Runnable runnable) {
        try {
            return executorService.submit(proxyRunnable(executorService, runnable));
        } catch (Throwable th2) {
            try {
                log.mo117455a("submit error:", th2);
                return executorService.submit(runnable);
            } catch (Throwable unused) {
                return executorService.submit(runnable);
            }
        }
    }

    public static void execute(ExecutorService executorService, Runnable runnable) {
        try {
            log.mo117454a("execute executorServer instanceof ExecutorService");
            executorService.execute(proxyRunnable(executorService, runnable));
        } catch (Throwable th2) {
            try {
                log.mo117455a("schedule error:", th2);
            } finally {
                executorService.execute(runnable);
            }
        }
    }

    private static Runnable proxyRunnable(Object obj, Runnable runnable) {
        C29118h c29118h = controller;
        return c29118h.m116843a() ? c29118h.m116841a(runnable) : runnable;
    }

    private static Callable proxyCallable(ExecutorService executorService, Callable callable) {
        if (C0264s.m968a(executorService)) {
            log.mo117454a("object is instanceOf ExecutorService");
            C29118h c29118h = controller;
            if (c29118h.m116843a()) {
                return c29118h.m116842a(callable);
            }
            return callable;
        }
        log.mo117454a("object is not instanceOf ExecutorService, not instrument");
        return callable;
    }

    public static ScheduledFuture<?> schedule(ScheduledExecutorService scheduledExecutorService, Runnable runnable, long j11, TimeUnit timeUnit) {
        try {
            return scheduledExecutorService.schedule(proxyRunnable(scheduledExecutorService, runnable), j11, timeUnit);
        } catch (Throwable th2) {
            try {
                log.mo117455a("schedule error:", th2);
                return scheduledExecutorService.schedule(runnable, j11, timeUnit);
            } catch (Throwable unused) {
                return scheduledExecutorService.schedule(runnable, j11, timeUnit);
            }
        }
    }

    public static ScheduledFuture<?> scheduleAtFixedRate(ScheduledExecutorService scheduledExecutorService, Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        try {
            return scheduledExecutorService.scheduleAtFixedRate(proxyRunnable(scheduledExecutorService, runnable), j11, j12, timeUnit);
        } catch (Throwable th2) {
            try {
                log.mo117455a("scheduleAtFixedRate error:", th2);
                return scheduledExecutorService.scheduleAtFixedRate(runnable, j11, j12, timeUnit);
            } catch (Throwable unused) {
                return scheduledExecutorService.scheduleAtFixedRate(runnable, j11, j12, timeUnit);
            }
        }
    }

    public static <T> Future<T> submit(ExecutorService executorService, Callable<T> callable) {
        try {
            return executorService.submit(proxyCallable(executorService, callable));
        } catch (Throwable th2) {
            try {
                log.mo117455a("submit error:", th2);
                return executorService.submit(callable);
            } catch (Throwable unused) {
                return executorService.submit(callable);
            }
        }
    }
}
