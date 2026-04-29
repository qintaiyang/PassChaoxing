package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.commons.p028a.C2714l;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.fly.commons.ac */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2721ac {

    /* renamed from: a */
    public static final ThreadPoolExecutor f2838a;

    /* renamed from: b */
    public static final ThreadPoolExecutor f2839b;

    /* renamed from: c */
    public static final ExecutorService f2840c;

    /* renamed from: d */
    public static final ExecutorService f2841d;

    /* renamed from: e */
    public static final ExecutorService f2842e;

    /* renamed from: f */
    public static final ScheduledExecutorService f2843f;

    /* renamed from: cn.fly.commons.ac$b */
    public static class b implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f2844a = new AtomicInteger(1);

        /* renamed from: b */
        private final ThreadGroup f2845b;

        /* renamed from: c */
        private final AtomicInteger f2846c = new AtomicInteger(1);

        /* renamed from: d */
        private final String f2847d;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f2845b, runnable, this.f2847d + this.f2846c.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }

        public b(int i2) {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.f2845b = threadGroup;
            if (TextUtils.isEmpty("M-")) {
                this.f2847d = C2788n.m3334a("005hNbibi'e[fi") + f2844a.getAndIncrement() + C2788n.m3334a("008Xfi5gfTbh9db5bafi");
                return;
            }
            this.f2847d = "M-PL-" + i2 + "-" + f2844a.getAndIncrement() + "-";
        }
    }

    /* renamed from: cn.fly.commons.ac$a */
    public static class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            try {
                C2714l.m2749a().m2760b(500L, runnable);
            } catch (Throwable unused) {
            }
        }
    }

    static {
        int iMax = Math.max(2, 5);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f2838a = new ThreadPoolExecutor(2, iMax, 60L, timeUnit, new SynchronousQueue(), new b(0), new a());
        f2839b = new ThreadPoolExecutor(1, 1, 120L, timeUnit, new LinkedBlockingQueue(), new b(1));
        f2840c = Executors.newCachedThreadPool(new b(2));
        f2841d = Executors.newCachedThreadPool(new b(3));
        f2842e = Executors.newCachedThreadPool(new b(4));
        f2843f = Executors.newScheduledThreadPool(1, new b(5));
    }
}
