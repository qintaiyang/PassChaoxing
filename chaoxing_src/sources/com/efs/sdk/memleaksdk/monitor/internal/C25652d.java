package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25652d {

    /* renamed from: a */
    private static final Handler f98118a;

    /* renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f98119b;

    /* renamed from: c */
    private static final ThreadFactory f98120c;

    /* renamed from: a */
    public static Handler m104905a() {
        return f98118a;
    }

    static {
        HandlerThread handlerThread = new HandlerThread("UMonitor Loop");
        handlerThread.start();
        f98118a = new Handler(handlerThread.getLooper());
        f98120c = new ThreadFactory() { // from class: com.efs.sdk.memleaksdk.monitor.internal.d.1

            /* renamed from: a */
            private final AtomicInteger f98121a = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "UMonitor #" + this.f98121a.addAndGet(1));
            }
        };
    }

    /* renamed from: a */
    public static void m104906a(Runnable runnable, long j11) {
        try {
            m104907b().schedule(runnable, j11, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            C25661g.m104974b("UMonitor.Executor", "schedule", th2);
        }
    }

    /* renamed from: b */
    private static ScheduledThreadPoolExecutor m104907b() {
        if (f98119b == null) {
            synchronized (C25652d.class) {
                try {
                    if (f98119b == null) {
                        f98119b = new ScheduledThreadPoolExecutor(2, f98120c);
                        f98119b.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f98119b;
    }
}
