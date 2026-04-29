package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMRTLog;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.av */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30752av {

    /* renamed from: a */
    private static final String f117805a = "UMExecutor";

    /* renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f117806b;

    /* renamed from: c */
    private static final ThreadFactory f117807c = new ThreadFactory() { // from class: com.umeng.analytics.pro.av.1

        /* renamed from: a */
        private final AtomicInteger f117808a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ccg-" + this.f117808a.incrementAndGet());
        }
    };

    /* renamed from: a */
    private static ScheduledThreadPoolExecutor m125190a() {
        if (f117806b == null) {
            synchronized (C30752av.class) {
                try {
                    if (f117806b == null) {
                        f117806b = new ScheduledThreadPoolExecutor(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors(), 4)), f117807c);
                        f117806b.setKeepAliveTime(3L, TimeUnit.SECONDS);
                        f117806b.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f117806b;
    }

    /* renamed from: a */
    public static void m125191a(Runnable runnable, long j11, TimeUnit timeUnit) {
        try {
            m125190a().schedule(runnable, j11, timeUnit);
        } catch (Throwable th2) {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "schedule error:" + th2.getMessage());
        }
    }
}
