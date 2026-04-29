package com.efs.sdk.net.p287a;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.net.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25705b {

    /* renamed from: a */
    private static final String f98313a = "com.efs.sdk.net.a.b";

    /* renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f98314b;

    /* renamed from: c */
    private static ThreadFactory f98315c = new ThreadFactory() { // from class: com.efs.sdk.net.a.b.1

        /* renamed from: a */
        private AtomicInteger f98316a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("NetThreadPoolExecutor" + this.f98316a.addAndGet(1));
            return thread;
        }
    };

    /* renamed from: a */
    private static ScheduledThreadPoolExecutor m105112a() {
        if (f98314b == null) {
            synchronized (C25705b.class) {
                try {
                    if (f98314b == null) {
                        f98314b = new ScheduledThreadPoolExecutor(4, f98315c);
                    }
                } finally {
                }
            }
        }
        return f98314b;
    }

    /* renamed from: a */
    public static void m105113a(Runnable runnable) {
        try {
            m105112a().execute(runnable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
