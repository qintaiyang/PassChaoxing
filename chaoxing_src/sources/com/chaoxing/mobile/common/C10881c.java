package com.chaoxing.mobile.common;

import android.text.TextUtils;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.common.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10881c {

    /* renamed from: a */
    public static final ThreadPoolExecutor.DiscardOldestPolicy f36806a = new ThreadPoolExecutor.DiscardOldestPolicy();

    /* renamed from: b */
    public static final Executor f36807b = Executors.newSingleThreadExecutor();

    /* renamed from: c */
    public static final Executor f36808c = m41482b(1, 3, 10);

    /* renamed from: d */
    public static final Executor f36809d = m41488h(99);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.c$a */
    public static class a extends ThreadPoolExecutor {

        /* renamed from: a */
        public String f36810a;

        public a(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue) {
            super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue);
        }

        public a(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, ThreadFactory threadFactory) {
            super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory);
        }

        /* renamed from: a */
        public void m41489a(String name) {
            this.f36810a = name;
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void beforeExecute(Thread t11, Runnable r11) {
            if (!TextUtils.isEmpty(this.f36810a)) {
                t11.setName(this.f36810a);
            }
            super.beforeExecute(t11, r11);
        }

        public a(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, RejectedExecutionHandler handler) {
            super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, handler);
        }

        public a(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, ThreadFactory threadFactory, RejectedExecutionHandler handler) {
            super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory, handler);
        }
    }

    /* renamed from: g */
    public static final Executor m41487g() {
        return m41488h(5);
    }

    /* renamed from: h */
    public static final Executor m41488h(int queueSize) {
        return m41482b(1, 1, queueSize);
    }

    /* renamed from: a */
    public static Executor m41481a() {
        return f36809d;
    }

    /* renamed from: b */
    public static final Executor m41482b(int corePoolSize, int maximumPoolSize, int queueSize) {
        return m41485e(corePoolSize, maximumPoolSize, new ArrayBlockingQueue(queueSize));
    }

    /* renamed from: c */
    public static final Executor m41483c(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue) {
        return m41484d(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, f36806a);
    }

    /* renamed from: d */
    public static final Executor m41484d(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, RejectedExecutionHandler handler) {
        a aVar = new a(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, handler);
        aVar.allowCoreThreadTimeOut(true);
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace != null) {
            String name = C10881c.class.getName();
            for (int i11 = 2; i11 < stackTrace.length; i11++) {
                StackTraceElement stackTraceElement = stackTrace[i11];
                String className = stackTraceElement.getClassName();
                if (!TextUtils.equals(className, name)) {
                    aVar.m41489a(className + "_" + stackTraceElement.getLineNumber());
                    return aVar;
                }
            }
        }
        return aVar;
    }

    /* renamed from: e */
    public static final Executor m41485e(int corePoolSize, int maximumPoolSize, BlockingQueue<Runnable> workQueue) {
        return m41483c(corePoolSize, maximumPoolSize, 5L, TimeUnit.SECONDS, workQueue);
    }

    /* renamed from: f */
    public static final Executor m41486f() {
        return f36808c;
    }
}
