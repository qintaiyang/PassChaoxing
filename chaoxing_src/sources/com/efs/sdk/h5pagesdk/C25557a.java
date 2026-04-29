package com.efs.sdk.h5pagesdk;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.h5pagesdk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25557a {
    private static final String TAG = "com.efs.sdk.h5pagesdk.a";

    /* renamed from: i */
    private static volatile ScheduledThreadPoolExecutor f97311i;

    /* renamed from: j */
    private static ThreadFactory f97312j = new ThreadFactory() { // from class: com.efs.sdk.h5pagesdk.a.1

        /* renamed from: k */
        private AtomicInteger f97313k = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("H5ThreadPoolExecutor" + this.f97313k.addAndGet(1));
            return thread;
        }
    };

    /* renamed from: a */
    private static ScheduledThreadPoolExecutor m104420a() {
        if (f97311i == null) {
            synchronized (C25557a.class) {
                try {
                    if (f97311i == null) {
                        f97311i = new ScheduledThreadPoolExecutor(4, f97312j);
                    }
                } finally {
                }
            }
        }
        return f97311i;
    }

    public static void execute(Runnable runnable) {
        try {
            m104420a().execute(runnable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
