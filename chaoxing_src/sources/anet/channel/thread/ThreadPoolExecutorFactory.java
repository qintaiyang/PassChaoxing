package anet.channel.thread;

import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ThreadPoolExecutorFactory {

    /* renamed from: a */
    private static ScheduledThreadPoolExecutor f2415a = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC2710b("AWCN Scheduler"));

    /* renamed from: b */
    private static ThreadPoolExecutor f2416b;

    /* renamed from: c */
    private static ThreadPoolExecutor f2417c;

    /* renamed from: d */
    private static ThreadPoolExecutor f2418d;

    /* renamed from: e */
    private static ThreadPoolExecutor f2419e;

    /* renamed from: f */
    private static ThreadPoolExecutor f2420f;

    /* renamed from: g */
    private static ThreadPoolExecutor f2421g;

    /* renamed from: h */
    private static ThreadPoolExecutor f2422h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Priority {
        public static int HIGH = 0;
        public static int LOW = 9;
        public static int NORMAL = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: anet.channel.thread.ThreadPoolExecutorFactory$a */
    public static class RunnableC2709a implements Comparable<RunnableC2709a>, Runnable {

        /* renamed from: a */
        Runnable f2423a;

        /* renamed from: b */
        int f2424b;

        /* renamed from: c */
        long f2425c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC2709a(Runnable runnable, int i11) {
            this.f2423a = null;
            this.f2424b = 0;
            this.f2425c = System.currentTimeMillis();
            this.f2423a = runnable;
            this.f2424b = i11;
            this.f2425c = System.currentTimeMillis();
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(RunnableC2709a runnableC2709a) {
            int i11 = this.f2424b;
            int i12 = runnableC2709a.f2424b;
            return i11 != i12 ? i11 - i12 : (int) (runnableC2709a.f2425c - this.f2425c);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f2423a.run();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.thread.ThreadPoolExecutorFactory$b */
    public static class ThreadFactoryC2710b implements ThreadFactory {

        /* renamed from: a */
        AtomicInteger f2426a = new AtomicInteger(0);

        /* renamed from: b */
        String f2427b;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f2427b + this.f2426a.incrementAndGet());
            ALog.m2655i("awcn.ThreadPoolExecutorFactory", "thread created!", null, "name", thread.getName());
            thread.setPriority(5);
            return thread;
        }

        public ThreadFactoryC2710b(String str) {
            this.f2427b = str;
        }
    }

    public static Future<?> submitPriorityTask(Runnable runnable, int i11) {
        if (ALog.isPrintLog(1)) {
            ALog.m2652d("awcn.ThreadPoolExecutorFactory", "submit priority task", null, "priority", Integer.valueOf(i11));
        }
        if (i11 < Priority.HIGH || i11 > Priority.LOW) {
            i11 = Priority.LOW;
        }
        return i11 == Priority.HIGH ? f2416b.submit(runnable) : i11 == Priority.LOW ? f2418d.submit(runnable) : f2417c.submit(new RunnableC2709a(runnable, i11));
    }

    public static Future<?> submitScheduledTask(Runnable runnable) {
        return f2415a.submit(runnable);
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f2416b = new ThreadPoolExecutor(2, 2, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC2710b("AWCN Worker(H)"));
        f2417c = new C2711a(16, 16, 60L, timeUnit, new PriorityBlockingQueue(), new ThreadFactoryC2710b("AWCN Worker(M)"));
        f2418d = new ThreadPoolExecutor(2, 2, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC2710b("AWCN Worker(L)"));
        f2419e = new ThreadPoolExecutor(32, 32, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC2710b("AWCN Worker(Backup)"));
        f2420f = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC2710b("AWCN Detector"));
        f2421g = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC2710b("AWCN HR"));
        f2422h = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC2710b("AWCN Cookie"));
        f2416b.allowCoreThreadTimeOut(true);
        f2417c.allowCoreThreadTimeOut(true);
        f2418d.allowCoreThreadTimeOut(true);
        f2419e.allowCoreThreadTimeOut(true);
        f2420f.allowCoreThreadTimeOut(true);
        f2421g.allowCoreThreadTimeOut(true);
        f2422h.allowCoreThreadTimeOut(true);
    }

    public static void removeScheduleTask(Runnable runnable) {
        f2415a.remove(runnable);
    }

    public static synchronized void setNormalExecutorPoolSize(int i11) {
        if (i11 < 6) {
            i11 = 6;
        }
        f2417c.setCorePoolSize(i11);
        f2417c.setMaximumPoolSize(i11);
    }

    public static Future<?> submitBackupTask(Runnable runnable) {
        return f2419e.submit(runnable);
    }

    public static Future<?> submitCookieMonitor(Runnable runnable) {
        return f2422h.submit(runnable);
    }

    public static Future<?> submitDetectTask(Runnable runnable) {
        return f2420f.submit(runnable);
    }

    public static Future<?> submitHRTask(Runnable runnable) {
        return f2421g.submit(runnable);
    }

    public static Future<?> submitScheduledTask(Runnable runnable, long j11, TimeUnit timeUnit) {
        return f2415a.schedule(runnable, j11, timeUnit);
    }
}
