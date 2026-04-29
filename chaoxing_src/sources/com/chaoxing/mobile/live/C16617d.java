package com.chaoxing.mobile.live;

import android.os.Handler;
import com.chaoxing.android.log.C6335d;
import com.ndk.cxim.CXIMMessage;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16617d {

    /* renamed from: a */
    public final BlockingQueue<CXIMMessage> f59323a = new LinkedBlockingQueue(500);

    /* renamed from: b */
    public final ExecutorService f59324b = Executors.newSingleThreadExecutor();

    /* renamed from: c */
    public final b f59325c = new b();

    /* renamed from: d */
    public c f59326d = null;

    /* renamed from: e */
    public final Handler f59327e = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.d$c */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface c {
        /* renamed from: a3 */
        void mo63527a3(CXIMMessage message);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.d$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.live.d$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ CXIMMessage val$message;

            public a(final CXIMMessage val$message) {
                this.val$message = val$message;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C16617d.this.f59326d != null) {
                    C16617d.this.f59326d.mo63527a3(this.val$message);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    C16617d.this.f59327e.post(new a((CXIMMessage) C16617d.this.f59323a.take()));
                } catch (InterruptedException e11) {
                    Thread.currentThread().interrupt();
                    C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public void m64603d(CXIMMessage message) throws InterruptedException {
        this.f59323a.put(message);
    }

    /* renamed from: e */
    public void m64604e(c onReceiveCXIMMessageListener) {
        this.f59326d = onReceiveCXIMMessageListener;
    }

    /* renamed from: f */
    public void m64605f() {
        this.f59324b.execute(this.f59325c);
    }

    /* renamed from: g */
    public void m64606g() {
        if (this.f59324b.isShutdown()) {
            return;
        }
        this.f59324b.shutdownNow();
    }
}
