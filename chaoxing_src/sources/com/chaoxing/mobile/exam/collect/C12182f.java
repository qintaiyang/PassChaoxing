package com.chaoxing.mobile.exam.collect;

import android.os.Handler;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.collect.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12182f {

    /* renamed from: d */
    public static C12182f f41912d;

    /* renamed from: a */
    public Handler f41913a = new Handler();

    /* renamed from: b */
    public Timer f41914b;

    /* renamed from: c */
    public b f41915c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.f$b */
    public class b extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.exam.collect.f$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                FaceCollectManager.m46881Z().m46910C0(0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C12182f.this.f41913a.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.f$c */
    public class c extends b {
        int randomMax;
        int randomMin;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.exam.collect.f$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                FaceCollectManager.m46881Z().m46910C0(0);
                C12182f.this.m46980c();
                c cVar = c.this;
                C12182f c12182f = C12182f.this;
                int iM46981e = c12182f.m46981e(cVar.randomMin, cVar.randomMax);
                c cVar2 = c.this;
                c12182f.m46985i(iM46981e, cVar2.randomMin, cVar2.randomMax);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(int randomMax, int randomMin) {
            super();
            this.randomMax = randomMax;
            this.randomMin = randomMin;
        }

        @Override // com.chaoxing.mobile.exam.collect.C12182f.b, java.util.TimerTask, java.lang.Runnable
        public void run() {
            C12182f.this.f41913a.post(new a());
        }
    }

    /* renamed from: d */
    public static C12182f m46979d() {
        if (f41912d == null) {
            f41912d = new C12182f();
        }
        return f41912d;
    }

    /* renamed from: c */
    public void m46980c() {
        b bVar = this.f41915c;
        if (bVar != null) {
            bVar.cancel();
            this.f41915c = null;
        }
        Timer timer = this.f41914b;
        if (timer != null) {
            timer.cancel();
            this.f41914b = null;
        }
    }

    /* renamed from: e */
    public final int m46981e(int randomMin, int randomMax) {
        return (new Random().nextInt((randomMax - randomMin) + 1) + randomMin) * 60000;
    }

    /* renamed from: f */
    public void m46982f(long period) {
        m46983g(1500L, period);
    }

    /* renamed from: g */
    public void m46983g(long delay, long period) {
        if (period <= 0 || this.f41914b != null) {
            return;
        }
        this.f41914b = new Timer();
        b bVar = new b();
        this.f41915c = bVar;
        this.f41914b.schedule(bVar, delay, period);
    }

    /* renamed from: h */
    public void m46984h(int randomMin, int randomMax) {
        if (this.f41914b == null) {
            this.f41914b = new Timer();
            this.f41915c = new c(randomMax, randomMin);
            this.f41914b.schedule(this.f41915c, 0L, m46981e(randomMin, randomMax));
        }
    }

    /* renamed from: i */
    public void m46985i(int delay, int randomMin, int randomMax) {
        C6335d.m22919d().mo22905d("face_collect", "delay_" + delay);
        FaceCollectManager.m46881Z().m46914K(delay, randomMin, randomMax);
        if (this.f41914b == null) {
            this.f41914b = new Timer();
            this.f41915c = new c(randomMax, randomMin);
            this.f41914b.schedule(this.f41915c, delay, m46981e(randomMin, randomMax));
        }
    }
}
