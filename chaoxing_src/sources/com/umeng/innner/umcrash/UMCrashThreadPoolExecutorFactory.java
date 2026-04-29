package com.umeng.innner.umcrash;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMCrashThreadPoolExecutorFactory {
    private static final String TAG = "com.umeng.innner.umcrash.UMCrashThreadPoolExecutorFactory";
    private static ThreadFactory threadFactory = new ThreadFactory() { // from class: com.umeng.innner.umcrash.UMCrashThreadPoolExecutorFactory.1
        private AtomicInteger count = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("UMCrashThreadPoolExecutor" + this.count.addAndGet(1));
            return thread;
        }
    };
    private static volatile ScheduledThreadPoolExecutor threadPoolExecutor;

    private static ScheduledThreadPoolExecutor getScheduledExecutor() {
        if (threadPoolExecutor == null) {
            synchronized (UMCrashThreadPoolExecutorFactory.class) {
                try {
                    if (threadPoolExecutor == null) {
                        threadPoolExecutor = new ScheduledThreadPoolExecutor(2, threadFactory);
                    }
                } finally {
                }
            }
        }
        return threadPoolExecutor;
    }

    public static void execute(Runnable runnable) {
        try {
            getScheduledExecutor().execute(runnable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void schedule(Runnable runnable, long j11, TimeUnit timeUnit) {
        try {
            getScheduledExecutor().schedule(runnable, j11, timeUnit);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
