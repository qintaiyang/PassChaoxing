package com.cmic.gen.sdk.p279e;

import android.content.Context;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.auth.C25209c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.Thread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.e.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25256o {

    /* renamed from: a */
    private static final ExecutorService f95952a = new ThreadPoolExecutor(0, 30, 60, TimeUnit.SECONDS, new SynchronousQueue());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.cmic.gen.sdk.e.o$a */
    public static abstract class a implements Runnable {

        /* renamed from: a */
        private final Thread.UncaughtExceptionHandler f95953a;
        public transient NBSRunnableInspect nbsHandler;

        public a() {
            this.nbsHandler = new NBSRunnableInspect();
            this.f95953a = new Thread.UncaughtExceptionHandler() { // from class: com.cmic.gen.sdk.e.o.a.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th2) {
                    th2.printStackTrace();
                }
            };
        }

        /* renamed from: a */
        public abstract void mo102968a();

        public a(final Context context, final C25198a c25198a) {
            this.nbsHandler = new NBSRunnableInspect();
            this.f95953a = new Thread.UncaughtExceptionHandler() { // from class: com.cmic.gen.sdk.e.o.a.2
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th2) {
                    c25198a.m102895a().f95890a.add(th2);
                    C25209c.getInstance(context).callBackResult("200025", "发生未知错误", c25198a, null);
                }
            };
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Thread.currentThread().setUncaughtExceptionHandler(this.f95953a);
            mo102968a();
            Thread.currentThread().setUncaughtExceptionHandler(null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static void m103256a(a aVar) {
        try {
            f95952a.execute(aVar);
        } catch (Exception e11) {
            aVar.f95953a.uncaughtException(Thread.currentThread(), e11);
        }
    }
}
