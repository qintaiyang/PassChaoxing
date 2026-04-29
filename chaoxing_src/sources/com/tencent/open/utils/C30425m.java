package com.tencent.open.utils;

import android.os.Handler;
import android.os.HandlerThread;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30425m {

    /* renamed from: c */
    private static Handler f115822c;

    /* renamed from: d */
    private static HandlerThread f115823d;

    /* renamed from: b */
    private static Object f115821b = new Object();

    /* renamed from: a */
    public static final Executor f115820a = m123266c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.open.utils.m$a */
    public static class a implements Executor {

        /* renamed from: a */
        final Queue<Runnable> f115824a;

        /* renamed from: b */
        Runnable f115825b;

        private a() {
            this.f115824a = new LinkedList();
        }

        /* renamed from: a */
        public synchronized void m123267a() {
            Runnable runnablePoll = this.f115824a.poll();
            this.f115825b = runnablePoll;
            if (runnablePoll != null) {
                C30425m.f115820a.execute(runnablePoll);
            }
        }

        @Override // java.util.concurrent.Executor
        public synchronized void execute(final Runnable runnable) {
            this.f115824a.offer(new Runnable() { // from class: com.tencent.open.utils.m.a.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        runnable.run();
                    } finally {
                        a.this.m123267a();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            });
            if (this.f115825b == null) {
                m123267a();
            }
        }
    }

    /* renamed from: a */
    public static void m123263a(Runnable runnable) {
        try {
            f115820a.execute(runnable);
        } catch (RejectedExecutionException unused) {
        }
    }

    /* renamed from: b */
    public static void m123265b(Runnable runnable) {
        m123262a().post(runnable);
    }

    /* renamed from: a */
    public static Handler m123262a() {
        if (f115822c == null) {
            synchronized (C30425m.class) {
                HandlerThread handlerThread = new HandlerThread("SDK_SUB");
                f115823d = handlerThread;
                handlerThread.start();
                f115822c = new Handler(f115823d.getLooper());
            }
        }
        return f115822c;
    }

    /* renamed from: b */
    public static Executor m123264b() {
        return new a();
    }

    /* renamed from: c */
    private static Executor m123266c() {
        return new ThreadPoolExecutor(0, 3, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }
}
