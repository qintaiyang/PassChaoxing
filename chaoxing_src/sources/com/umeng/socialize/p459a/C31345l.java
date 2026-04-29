package com.umeng.socialize.p459a;

import android.os.AsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.a.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31345l {

    /* renamed from: a */
    private static final String f120577a = "UMExecutor";

    /* renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f120578b;

    /* renamed from: c */
    private static volatile ExecutorService f120579c;

    /* renamed from: d */
    private static final ThreadFactory f120580d = new ThreadFactory() { // from class: com.umeng.socialize.a.l.1

        /* renamed from: a */
        private final AtomicInteger f120581a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "Azx-" + this.f120581a.incrementAndGet());
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.umeng.socialize.a.l$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private final Runnable f120582a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Runnable runnable) {
            this.f120582a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Runnable runnable = this.f120582a;
                if (runnable != null) {
                    runnable.run();
                }
            } catch (Throwable th2) {
                C31348o.m127039d(C31345l.f120577a, "error:", th2.getMessage());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    private static ScheduledThreadPoolExecutor m127012a() {
        if (f120578b == null) {
            synchronized (C31345l.class) {
                try {
                    if (f120578b == null) {
                        f120578b = new ScheduledThreadPoolExecutor(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors(), 4)), f120580d);
                        f120578b.setKeepAliveTime(3L, TimeUnit.SECONDS);
                        f120578b.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f120578b;
    }

    /* renamed from: b */
    private static ExecutorService m127015b() {
        if (f120579c == null) {
            synchronized (C31345l.class) {
                try {
                    if (f120579c == null) {
                        f120579c = Executors.newSingleThreadExecutor(f120580d);
                    }
                } finally {
                }
            }
        }
        return f120579c;
    }

    /* renamed from: d */
    private static Runnable m127018d(Runnable runnable) {
        return new a(runnable);
    }

    /* renamed from: c */
    public static Future<?> m127017c(Runnable runnable) {
        try {
            return m127012a().submit(m127018d(runnable));
        } catch (Throwable th2) {
            C31348o.m127039d(f120577a, "submit error:", th2.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public static void m127016b(Runnable runnable) {
        try {
            m127012a().execute(m127018d(runnable));
        } catch (Throwable th2) {
            C31348o.m127039d(f120577a, "execute error:", th2.getMessage());
        }
    }

    @SafeVarargs
    /* renamed from: a */
    public static <Params, Progress, Result> void m127013a(AsyncTask<Params, Progress, Result> asyncTask, Params... paramsArr) {
        if (asyncTask == null) {
            return;
        }
        try {
            asyncTask.executeOnExecutor(m127012a(), paramsArr);
        } catch (Throwable th2) {
            C31348o.m127039d(f120577a, "executeOnExecutor error:", th2.getMessage());
        }
    }

    /* renamed from: a */
    public static Future<?> m127011a(Runnable runnable) {
        try {
            return m127015b().submit(m127018d(runnable));
        } catch (Throwable th2) {
            C31348o.m127039d(f120577a, "submitSingleTask error:", th2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static void m127014a(Runnable runnable, long j11, TimeUnit timeUnit) {
        try {
            m127012a().schedule(runnable, j11, timeUnit);
        } catch (Throwable th2) {
            C31348o.m127039d(f120577a, "schedule error:", th2.getMessage());
        }
    }
}
