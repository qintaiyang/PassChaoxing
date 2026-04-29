package com.umeng.message.proguard;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.m7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31172m7 {

    /* renamed from: a */
    public static volatile ScheduledThreadPoolExecutor f120081a;

    /* renamed from: b */
    public static final Handler f120082b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public static final ThreadFactoryC31167m2 f120083c = new ThreadFactoryC31167m2();

    /* renamed from: a */
    public static ScheduledThreadPoolExecutor m126774a() {
        if (f120081a == null) {
            synchronized (AbstractC31172m7.class) {
                try {
                    if (f120081a == null) {
                        f120081a = new ScheduledThreadPoolExecutor(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors(), 4)), f120083c);
                        f120081a.setKeepAliveTime(3L, TimeUnit.SECONDS);
                        f120081a.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f120081a;
    }

    /* renamed from: b */
    public static void m126776b(Runnable runnable) {
        RunnableC31170m5 runnableC31170m5 = new RunnableC31170m5(runnable);
        if (Looper.myLooper() == f120082b.getLooper()) {
            m126775a(runnableC31170m5);
        } else {
            runnableC31170m5.run();
        }
    }

    /* renamed from: c */
    public static void m126777c(Runnable runnable) {
        RunnableC31170m5 runnableC31170m5 = new RunnableC31170m5(runnable);
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = f120082b;
        if (looperMyLooper == handler.getLooper()) {
            runnableC31170m5.run();
        } else {
            handler.post(runnableC31170m5);
        }
    }

    /* renamed from: a */
    public static void m126775a(Runnable runnable) {
        try {
            m126774a().execute(runnable);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Executor"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }
}
