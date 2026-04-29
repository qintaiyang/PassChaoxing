package com.umeng.message.proguard;

import com.umeng.message.common.UPLog;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.m8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31173m8 {

    /* renamed from: a */
    public static volatile ScheduledThreadPoolExecutor f120084a;

    /* renamed from: b */
    public static volatile ScheduledThreadPoolExecutor f120085b;

    /* renamed from: c */
    public static volatile ScheduledExecutorService f120086c;

    /* renamed from: a */
    public static ScheduledThreadPoolExecutor m126778a() {
        if (f120084a == null) {
            synchronized (AbstractC31173m8.class) {
                try {
                    if (f120084a == null) {
                        f120084a = new ScheduledThreadPoolExecutor(2, new ThreadFactoryC31169m4("pool"));
                        f120084a.setKeepAliveTime(60L, TimeUnit.SECONDS);
                        f120084a.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f120084a;
    }

    /* renamed from: b */
    public static ScheduledThreadPoolExecutor m126783b() {
        if (f120085b == null) {
            synchronized (AbstractC31173m8.class) {
                try {
                    if (f120085b == null) {
                        f120085b = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC31169m4("msg"));
                        f120085b.setKeepAliveTime(30L, TimeUnit.SECONDS);
                        f120085b.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f120085b;
    }

    /* renamed from: c */
    public static ScheduledExecutorService m126784c() {
        if (f120086c == null) {
            synchronized (AbstractC31173m8.class) {
                try {
                    if (f120086c == null) {
                        f120086c = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC31169m4("single"));
                    }
                } finally {
                }
            }
        }
        return f120086c;
    }

    /* renamed from: a */
    public static void m126779a(Runnable runnable) {
        try {
            m126778a().execute(new RunnableC31171m6(runnable));
        } catch (Throwable th2) {
            UPLog.m126625e("Executors", th2);
        }
    }

    /* renamed from: b */
    public static ScheduledFuture m126782b(Runnable runnable, long j11, TimeUnit timeUnit) {
        try {
            return m126784c().schedule(new RunnableC31171m6(runnable), j11, timeUnit);
        } catch (Throwable th2) {
            UPLog.m126625e("Executors", th2);
            return null;
        }
    }

    /* renamed from: a */
    public static void m126780a(Runnable runnable, long j11, TimeUnit timeUnit) {
        try {
            m126778a().schedule(new RunnableC31171m6(runnable), j11, timeUnit);
        } catch (Throwable th2) {
            UPLog.m126625e("Executors", th2);
        }
    }

    /* renamed from: b */
    public static Future m126781b(Runnable runnable) {
        try {
            return m126784c().submit(new RunnableC31171m6(runnable));
        } catch (Throwable th2) {
            UPLog.m126625e("Executors", th2);
            return null;
        }
    }
}
