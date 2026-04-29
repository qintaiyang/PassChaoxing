package com.chaoxing.mobile.login;

import android.os.Handler;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.login.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16764l {

    /* renamed from: a */
    public Handler f59657a = new Handler();

    /* renamed from: b */
    public c f59658b = new c();

    /* renamed from: c */
    public int f59659c = 1;

    /* renamed from: d */
    public int f59660d;

    /* renamed from: e */
    public b f59661e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.l$b */
    public interface b {
        /* renamed from: a */
        void mo34458a(int time);

        /* renamed from: b */
        void mo34459b();

        /* renamed from: c */
        void mo34460c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.l$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private boolean stop;

        private c() {
        }

        public void stop() {
            this.stop = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.stop) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C16764l.m64974b(C16764l.this);
            if (C16764l.this.f59660d == 0) {
                if (C16764l.this.f59661e != null) {
                    C16764l.this.f59661e.mo34460c();
                }
            } else {
                C16764l.this.f59657a.postDelayed(C16764l.this.f59658b, C16764l.this.f59659c * 1000);
                if (C16764l.this.f59661e != null) {
                    C16764l.this.f59661e.mo34458a(C16764l.this.f59660d);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ int m64974b(C16764l c16764l) {
        int i11 = c16764l.f59660d;
        c16764l.f59660d = i11 - 1;
        return i11;
    }

    /* renamed from: g */
    public void m64979g(b timeChangeListener) {
        this.f59661e = timeChangeListener;
    }

    /* renamed from: h */
    public void m64980h(int totalTime, int interval) {
        this.f59660d = totalTime;
        this.f59659c = interval;
        this.f59657a.postDelayed(this.f59658b, interval);
        b bVar = this.f59661e;
        if (bVar != null) {
            bVar.mo34459b();
        }
    }

    /* renamed from: i */
    public void m64981i() {
        this.f59657a.removeCallbacks(this.f59658b);
        this.f59658b.stop();
    }
}
