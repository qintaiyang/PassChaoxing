package com.efs.sdk.launch;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.launch.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25560a {

    /* renamed from: a */
    private static final String f97328a = "com.efs.sdk.launch.a";

    /* renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f97329b;

    /* renamed from: c */
    private static ThreadFactory f97330c = new ThreadFactory() { // from class: com.efs.sdk.launch.a.1

        /* renamed from: a */
        private AtomicInteger f97331a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("LaunchThreadPoolExecutor" + this.f97331a.addAndGet(1));
            return thread;
        }
    };

    /* renamed from: a */
    private static ScheduledThreadPoolExecutor m104424a() {
        if (f97329b == null) {
            synchronized (C25560a.class) {
                try {
                    if (f97329b == null) {
                        f97329b = new ScheduledThreadPoolExecutor(4, f97330c);
                    }
                } finally {
                }
            }
        }
        return f97329b;
    }

    /* renamed from: a */
    public static void m104425a(Runnable runnable) {
        try {
            m104424a().execute(runnable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
