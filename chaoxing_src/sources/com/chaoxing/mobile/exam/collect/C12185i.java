package com.chaoxing.mobile.exam.collect;

import android.os.Handler;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.collect.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12185i {

    /* renamed from: e */
    public static C12185i f41921e;

    /* renamed from: a */
    public Handler f41922a = new Handler();

    /* renamed from: b */
    public Timer f41923b;

    /* renamed from: c */
    public b f41924c;

    /* renamed from: d */
    public d f41925d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.i$b */
    public class b extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.exam.collect.i$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C12185i.this.f41925d != null) {
                    C12185i.this.f41925d.mo47012a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C12185i.this.f41922a.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.i$c */
    public class c extends b {
        int randomMax;
        int randomMin;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.exam.collect.i$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C12185i.this.f41925d != null) {
                    C12185i.this.f41925d.mo47012a();
                }
                C12185i.this.m47003d();
                c cVar = c.this;
                C12185i c12185i = C12185i.this;
                int iM47004f = c12185i.m47004f(cVar.randomMin, cVar.randomMax);
                c cVar2 = c.this;
                c12185i.m47008j(iM47004f, cVar2.randomMin, cVar2.randomMax);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(int randomMax, int randomMin) {
            super();
            this.randomMax = randomMax;
            this.randomMin = randomMin;
        }

        @Override // com.chaoxing.mobile.exam.collect.C12185i.b, java.util.TimerTask, java.lang.Runnable
        public void run() {
            C12185i.this.f41922a.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.i$d */
    public interface d {
        /* renamed from: a */
        void mo47012a();
    }

    /* renamed from: e */
    public static C12185i m47002e() {
        if (f41921e == null) {
            f41921e = new C12185i();
        }
        return f41921e;
    }

    /* renamed from: d */
    public void m47003d() {
        b bVar = this.f41924c;
        if (bVar != null) {
            bVar.cancel();
            this.f41924c = null;
        }
        Timer timer = this.f41923b;
        if (timer != null) {
            timer.cancel();
            this.f41923b = null;
        }
    }

    /* renamed from: f */
    public final int m47004f(int randomMin, int randomMax) {
        return (new Random().nextInt((randomMax - randomMin) + 1) + randomMin) * 60000;
    }

    /* renamed from: g */
    public void m47005g(long period) {
        m47006h(1500L, period);
    }

    /* renamed from: h */
    public void m47006h(long delay, long period) {
        if (period <= 0 || this.f41923b != null) {
            return;
        }
        this.f41923b = new Timer();
        b bVar = new b();
        this.f41924c = bVar;
        this.f41923b.schedule(bVar, delay, period);
    }

    /* renamed from: i */
    public void m47007i(int randomMin, int randomMax) {
        if (this.f41923b == null) {
            this.f41923b = new Timer();
            this.f41924c = new c(randomMax, randomMin);
            this.f41923b.schedule(this.f41924c, 0L, m47004f(randomMin, randomMax));
        }
    }

    /* renamed from: j */
    public void m47008j(int delay, int randomMin, int randomMax) {
        if (this.f41923b == null) {
            this.f41923b = new Timer();
            this.f41924c = new c(randomMax, randomMin);
            this.f41923b.schedule(this.f41924c, delay, m47004f(randomMin, randomMax));
        }
    }

    /* renamed from: l */
    public void m47010l() {
        if (this.f41925d != null) {
            this.f41925d = null;
        }
    }

    /* renamed from: m */
    public void m47011m(d mOnTimerListener) {
        this.f41925d = mOnTimerListener;
    }

    /* renamed from: k */
    public void m47009k() {
        m47003d();
        m47010l();
        f41921e = null;
    }
}
