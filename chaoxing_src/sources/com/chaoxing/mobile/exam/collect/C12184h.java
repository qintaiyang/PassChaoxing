package com.chaoxing.mobile.exam.collect;

import android.os.Handler;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.collect.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12184h {

    /* renamed from: e */
    public static C12184h f41916e;

    /* renamed from: a */
    public Handler f41917a = new Handler();

    /* renamed from: b */
    public Timer f41918b;

    /* renamed from: c */
    public c f41919c;

    /* renamed from: d */
    public b f41920d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.h$b */
    public interface b {
        /* renamed from: a */
        void mo46998a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.h$c */
    public class c extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.exam.collect.h$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C12184h.this.f41920d != null) {
                    C12184h.this.f41920d.mo46998a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C12184h.this.f41917a.post(new a());
        }
    }

    /* renamed from: d */
    public static C12184h m46992d() {
        if (f41916e == null) {
            f41916e = new C12184h();
        }
        return f41916e;
    }

    /* renamed from: c */
    public void m46993c() {
        c cVar = this.f41919c;
        if (cVar != null) {
            cVar.cancel();
            this.f41919c = null;
        }
        Timer timer = this.f41918b;
        if (timer != null) {
            timer.cancel();
            this.f41918b = null;
        }
    }

    /* renamed from: e */
    public b m46994e() {
        return this.f41920d;
    }

    /* renamed from: f */
    public void m46995f(long period) {
        if (period <= 0 || this.f41918b != null) {
            return;
        }
        this.f41918b = new Timer();
        c cVar = new c();
        this.f41919c = cVar;
        this.f41918b.schedule(cVar, 0L, period);
    }

    /* renamed from: g */
    public void m46996g() {
        if (this.f41920d != null) {
            this.f41920d = null;
        }
    }

    /* renamed from: h */
    public void m46997h(b onTimerListener) {
        this.f41920d = onTimerListener;
    }
}
