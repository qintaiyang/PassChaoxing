package com.chaoxing.mobile.fanya;

import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12277k {

    /* renamed from: e */
    public static C12277k f42215e;

    /* renamed from: b */
    public b f42217b;

    /* renamed from: a */
    public Handler f42216a = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public int f42218c = 0;

    /* renamed from: d */
    public Runnable f42219d = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.k$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C12277k.m47399b(C12277k.this, 1);
            C12277k.this.f42217b.mo47407a(C12277k.this.f42218c);
            C12277k.this.f42216a.postDelayed(this, 1000L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.k$b */
    public interface b {
        /* renamed from: a */
        void mo47407a(int count);
    }

    /* renamed from: b */
    public static /* synthetic */ int m47399b(C12277k c12277k, int i11) {
        int i12 = c12277k.f42218c + i11;
        c12277k.f42218c = i12;
        return i12;
    }

    /* renamed from: e */
    public static C12277k m47402e() {
        if (f42215e == null) {
            synchronized (C12277k.class) {
                try {
                    if (f42215e == null) {
                        f42215e = new C12277k();
                    }
                } finally {
                }
            }
        }
        return f42215e;
    }

    /* renamed from: f */
    public b m47403f() {
        return this.f42217b;
    }

    /* renamed from: g */
    public void m47404g(b onTimerListener) {
        this.f42217b = onTimerListener;
    }

    /* renamed from: h */
    public void m47405h() {
        this.f42216a.post(this.f42219d);
    }

    /* renamed from: i */
    public void m47406i() {
        this.f42216a.removeCallbacks(this.f42219d);
    }
}
