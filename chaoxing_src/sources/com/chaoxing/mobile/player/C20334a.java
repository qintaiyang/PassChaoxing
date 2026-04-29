package com.chaoxing.mobile.player;

import android.os.Handler;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20334a {

    /* renamed from: e */
    public static C20334a f75055e;

    /* renamed from: a */
    public Handler f75056a = new Handler();

    /* renamed from: b */
    public ScheduledExecutorService f75057b;

    /* renamed from: c */
    public b f75058c;

    /* renamed from: d */
    public c f75059d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.a$b */
    public class b extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.a$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C20334a.this.f75059d != null) {
                    C20334a.this.f75059d.mo80577a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C20334a.this.f75056a.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.a$c */
    public interface c {
        /* renamed from: a */
        void mo80577a();
    }

    /* renamed from: d */
    public static C20334a m80572d() {
        if (f75055e == null) {
            f75055e = new C20334a();
        }
        return f75055e;
    }

    /* renamed from: c */
    public void m80573c() {
        b bVar = this.f75058c;
        if (bVar != null) {
            bVar.cancel();
            this.f75058c = null;
        }
        ScheduledExecutorService scheduledExecutorService = this.f75057b;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
            this.f75057b = null;
        }
    }

    /* renamed from: e */
    public void m80574e(long period) {
        m80575f(0L, period);
    }

    /* renamed from: f */
    public void m80575f(long delay, long period) {
        if (period <= 0 || this.f75057b != null) {
            return;
        }
        this.f75057b = Executors.newSingleThreadScheduledExecutor();
        b bVar = new b();
        this.f75058c = bVar;
        this.f75057b.scheduleAtFixedRate(bVar, delay, period, TimeUnit.MILLISECONDS);
    }

    /* renamed from: g */
    public void m80576g(c onTimerListener) {
        this.f75059d = onTimerListener;
    }
}
