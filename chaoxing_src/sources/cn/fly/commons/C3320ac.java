package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.commons.p076a.C3313l;
import com.xiaomi.mipush.sdk.Constants;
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
public class C3320ac {

    /* renamed from: a */
    public static final ThreadPoolExecutor f4787a;

    /* renamed from: b */
    public static final ThreadPoolExecutor f4788b;

    /* renamed from: c */
    public static final ExecutorService f4789c;

    /* renamed from: d */
    public static final ExecutorService f4790d;

    /* renamed from: e */
    public static final ExecutorService f4791e;

    /* renamed from: f */
    public static final ScheduledExecutorService f4792f;

    /* renamed from: cn.fly.commons.ac$b */
    public static class b implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f4793a = new AtomicInteger(1);

        /* renamed from: b */
        private final ThreadGroup f4794b;

        /* renamed from: c */
        private final AtomicInteger f4795c = new AtomicInteger(1);

        /* renamed from: d */
        private final String f4796d;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f4794b, runnable, this.f4796d + this.f4795c.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }

        public b(int i11) {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.f4794b = threadGroup;
            if (TextUtils.isEmpty("M-")) {
                this.f4796d = C3387n.m6897a("005hNbibi'e[fi") + f4793a.getAndIncrement() + C3387n.m6897a("008Xfi5gfTbh9db5bafi");
                return;
            }
            this.f4796d = "M-PL-" + i11 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + f4793a.getAndIncrement() + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
    }

    /* renamed from: cn.fly.commons.ac$a */
    public static class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            try {
                C3313l.m6340a().m6351b(500L, runnable);
            } catch (Throwable unused) {
            }
        }
    }

    static {
        int iMax = Math.max(2, 5);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f4787a = new ThreadPoolExecutor(2, iMax, 60L, timeUnit, new SynchronousQueue(), new b(0), new a());
        f4788b = new ThreadPoolExecutor(1, 1, 120L, timeUnit, new LinkedBlockingQueue(), new b(1));
        f4789c = Executors.newCachedThreadPool(new b(2));
        f4790d = Executors.newCachedThreadPool(new b(3));
        f4791e = Executors.newCachedThreadPool(new b(4));
        f4792f = Executors.newScheduledThreadPool(1, new b(5));
    }
}
