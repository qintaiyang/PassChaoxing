package com.umeng.crash;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.crash.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30972b {

    /* renamed from: a */
    private static volatile ScheduledThreadPoolExecutor f119504a;

    /* renamed from: b */
    private static final ThreadFactory f119505b = new ThreadFactory() { // from class: com.umeng.crash.b.1

        /* renamed from: a */
        private final AtomicInteger f119506a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "UCrash #" + this.f119506a.addAndGet(1));
        }
    };

    /* renamed from: a */
    private static ScheduledThreadPoolExecutor m126516a() {
        if (f119504a == null) {
            synchronized (C30972b.class) {
                try {
                    if (f119504a == null) {
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, f119505b);
                        f119504a = scheduledThreadPoolExecutor;
                        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f119504a;
    }

    /* renamed from: b */
    public static void m126518b(Runnable runnable) {
        try {
            m126516a().schedule(runnable, 3L, TimeUnit.SECONDS);
        } catch (Throwable th2) {
            UCrash.m126512a().mo126527a("UCrash.Executor", "schedule", th2);
        }
    }

    /* renamed from: a */
    public static void m126517a(Runnable runnable) {
        try {
            m126516a().execute(runnable);
        } catch (Throwable th2) {
            UCrash.m126512a().mo126527a("UCrash.Executor", "execute", th2);
        }
    }
}
