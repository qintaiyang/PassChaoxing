package com.chaoxing.mobile.exam.collect;

import android.os.Handler;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.collect.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12177a {

    /* renamed from: e */
    public static C12177a f41903e;

    /* renamed from: a */
    public Handler f41904a = new Handler();

    /* renamed from: b */
    public Timer f41905b;

    /* renamed from: c */
    public c f41906c;

    /* renamed from: d */
    public b f41907d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.a$b */
    public interface b {
        /* renamed from: a */
        void mo46968a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.a$c */
    public class c extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.exam.collect.a$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C12177a.this.f41907d != null) {
                    C12177a.this.f41907d.mo46968a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C12177a.this.f41904a.post(new a());
        }
    }

    /* renamed from: e */
    public static C12177a m46962e() {
        if (f41903e == null) {
            f41903e = new C12177a();
        }
        return f41903e;
    }

    /* renamed from: c */
    public void m46963c() {
        c cVar = this.f41906c;
        if (cVar != null) {
            cVar.cancel();
            this.f41906c = null;
        }
        Timer timer = this.f41905b;
        if (timer != null) {
            timer.cancel();
            this.f41905b = null;
        }
    }

    /* renamed from: d */
    public b m46964d() {
        return this.f41907d;
    }

    /* renamed from: f */
    public void m46965f(long period) {
        m46966g(1500L, period);
    }

    /* renamed from: g */
    public void m46966g(long delay, long period) {
        if (period <= 0 || this.f41905b != null) {
            return;
        }
        this.f41905b = new Timer();
        c cVar = new c();
        this.f41906c = cVar;
        this.f41905b.schedule(cVar, delay, period);
    }

    /* renamed from: h */
    public void m46967h(b callBack) {
        this.f41907d = callBack;
    }
}
