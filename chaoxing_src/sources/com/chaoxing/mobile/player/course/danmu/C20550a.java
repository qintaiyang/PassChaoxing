package com.chaoxing.mobile.player.course.danmu;

import android.os.Handler;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.course.danmu.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20550a {

    /* renamed from: f */
    public static C20550a f75594f;

    /* renamed from: a */
    public Handler f75595a = new Handler();

    /* renamed from: b */
    public ScheduledExecutorService f75596b;

    /* renamed from: c */
    public Timer f75597c;

    /* renamed from: d */
    public b f75598d;

    /* renamed from: e */
    public c f75599e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.danmu.a$b */
    public class b extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.course.danmu.a$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C20550a.this.f75599e != null) {
                    C20550a.this.f75599e.mo81117a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C20550a.this.f75595a.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.danmu.a$c */
    public interface c {
        /* renamed from: a */
        void mo81117a();
    }

    /* renamed from: d */
    public static C20550a m81363d() {
        if (f75594f == null) {
            f75594f = new C20550a();
        }
        return f75594f;
    }

    /* renamed from: c */
    public void m81364c() {
        b bVar = this.f75598d;
        if (bVar != null) {
            bVar.cancel();
            this.f75598d = null;
        }
        Timer timer = this.f75597c;
        if (timer != null) {
            timer.cancel();
            this.f75597c = null;
        }
    }

    /* renamed from: e */
    public void m81365e(long period) {
        m81366f(1500L, period);
    }

    /* renamed from: f */
    public void m81366f(long delay, long period) {
        if (period <= 0 || this.f75597c != null) {
            return;
        }
        this.f75597c = new Timer();
        b bVar = new b();
        this.f75598d = bVar;
        this.f75597c.schedule(bVar, delay, period);
    }

    /* renamed from: g */
    public void m81367g(c onTimerListener) {
        this.f75599e = onTimerListener;
    }
}
