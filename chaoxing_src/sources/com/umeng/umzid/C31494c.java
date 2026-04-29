package com.umeng.umzid;

import android.util.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.umzid.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31494c {

    /* renamed from: a */
    public static volatile ScheduledThreadPoolExecutor f120919a;

    /* renamed from: b */
    public static ThreadFactory f120920b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.umzid.c$a */
    public static class a implements ThreadFactory {

        /* renamed from: a */
        public AtomicInteger f120921a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("ZIDThreadPoolExecutor" + this.f120921a.addAndGet(1));
            return thread;
        }
    }

    /* renamed from: a */
    public static ScheduledThreadPoolExecutor m127215a() {
        if (f120919a == null) {
            synchronized (C31494c.class) {
                try {
                    if (f120919a == null) {
                        f120919a = new ScheduledThreadPoolExecutor(Runtime.getRuntime().availableProcessors() * 4, f120920b);
                    }
                } finally {
                }
            }
        }
        return f120919a;
    }

    /* renamed from: a */
    public static void m127216a(Runnable runnable) {
        try {
            m127215a().execute(runnable);
        } catch (Throwable unused) {
            Log.e("com.umeng.umzid.c", "UmengThreadPoolExecutorFactory execute exception");
        }
    }
}
