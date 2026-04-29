package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.commons.p043a.C2797l;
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
public class C2804ac {

    /* renamed from: a */
    public static final ThreadPoolExecutor f3080a;

    /* renamed from: b */
    public static final ThreadPoolExecutor f3081b;

    /* renamed from: c */
    public static final ExecutorService f3082c;

    /* renamed from: d */
    public static final ExecutorService f3083d;

    /* renamed from: e */
    public static final ExecutorService f3084e;

    /* renamed from: f */
    public static final ScheduledExecutorService f3085f;

    /* renamed from: cn.fly.commons.ac$b */
    public static class b implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f3086a = new AtomicInteger(1);

        /* renamed from: b */
        private final ThreadGroup f3087b;

        /* renamed from: c */
        private final AtomicInteger f3088c = new AtomicInteger(1);

        /* renamed from: d */
        private final String f3089d;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f3087b, runnable, this.f3089d + this.f3088c.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }

        public b(int i9) {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.f3087b = threadGroup;
            if (TextUtils.isEmpty("M-")) {
                this.f3089d = C2871n.m3606a("005hNbibi'e[fi") + f3086a.getAndIncrement() + C2871n.m3606a("008Xfi5gfTbh9db5bafi");
                return;
            }
            this.f3089d = "M-PL-" + i9 + "-" + f3086a.getAndIncrement() + "-";
        }
    }

    /* renamed from: cn.fly.commons.ac$a */
    public static class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            try {
                C2797l.m3049a().m3060b(500L, runnable);
            } catch (Throwable unused) {
            }
        }
    }

    static {
        int iMax = Math.max(2, 5);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f3080a = new ThreadPoolExecutor(2, iMax, 60L, timeUnit, new SynchronousQueue(), new b(0), new a());
        f3081b = new ThreadPoolExecutor(1, 1, 120L, timeUnit, new LinkedBlockingQueue(), new b(1));
        f3082c = Executors.newCachedThreadPool(new b(2));
        f3083d = Executors.newCachedThreadPool(new b(3));
        f3084e = Executors.newCachedThreadPool(new b(4));
        f3085f = Executors.newScheduledThreadPool(1, new b(5));
    }
}
