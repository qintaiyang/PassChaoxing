package anet.channel.strategy.utils;

import anet.channel.strategy.dispatch.C2689a;
import anet.channel.util.ALog;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2705a {

    /* renamed from: a */
    private static AtomicInteger f2413a = new AtomicInteger(0);

    /* renamed from: b */
    private static ScheduledThreadPoolExecutor f2414b = null;

    /* renamed from: a */
    public static ScheduledThreadPoolExecutor m2639a() {
        if (f2414b == null) {
            synchronized (C2705a.class) {
                try {
                    if (f2414b == null) {
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, new ThreadFactoryC2706b());
                        f2414b = scheduledThreadPoolExecutor;
                        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
                        f2414b.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f2414b;
    }

    /* renamed from: a */
    public static void m2640a(Runnable runnable) {
        try {
            m2639a().submit(runnable);
        } catch (Exception e11) {
            ALog.m2653e(C2689a.TAG, "submit task failed", null, e11, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m2641a(Runnable runnable, long j11) {
        try {
            m2639a().schedule(runnable, j11, TimeUnit.MILLISECONDS);
        } catch (Exception e11) {
            ALog.m2653e(C2689a.TAG, "schedule task failed", null, e11, new Object[0]);
        }
    }
}
