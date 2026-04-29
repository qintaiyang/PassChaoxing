package anet.channel.strategy.utils;

import anet.channel.strategy.dispatch.C2494a;
import anet.channel.util.ALog;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2510a {

    /* renamed from: a */
    private static AtomicInteger f1683a = new AtomicInteger(0);

    /* renamed from: b */
    private static ScheduledThreadPoolExecutor f1684b = null;

    /* renamed from: a */
    public static ScheduledThreadPoolExecutor m1703a() {
        if (f1684b == null) {
            synchronized (C2510a.class) {
                try {
                    if (f1684b == null) {
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, new ThreadFactoryC2511b());
                        f1684b = scheduledThreadPoolExecutor;
                        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
                        f1684b.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f1684b;
    }

    /* renamed from: a */
    public static void m1704a(Runnable runnable) {
        try {
            m1703a().submit(runnable);
        } catch (Exception e10) {
            ALog.m1717e(C2494a.TAG, "submit task failed", null, e10, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m1705a(Runnable runnable, long j9) {
        try {
            m1703a().schedule(runnable, j9, TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            ALog.m1717e(C2494a.TAG, "schedule task failed", null, e10, new Object[0]);
        }
    }
}
