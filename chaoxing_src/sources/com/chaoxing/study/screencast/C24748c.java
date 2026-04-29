package com.chaoxing.study.screencast;

import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.screencast.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24748c {

    /* renamed from: e */
    public static C24748c f94048e;

    /* renamed from: b */
    public b f94050b;

    /* renamed from: a */
    public Handler f94049a = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public int f94051c = 0;

    /* renamed from: d */
    public Runnable f94052d = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.screencast.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24748c.m101149b(C24748c.this, 1);
            C24748c.this.f94050b.mo101157a(C24748c.this.f94051c);
            C24748c.this.f94049a.postDelayed(this, 1000L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.c$b */
    public interface b {
        /* renamed from: a */
        void mo101157a(int i11);
    }

    /* renamed from: b */
    public static /* synthetic */ int m101149b(C24748c c24748c, int i11) {
        int i12 = c24748c.f94051c + i11;
        c24748c.f94051c = i12;
        return i12;
    }

    /* renamed from: e */
    public static C24748c m101152e() {
        if (f94048e == null) {
            synchronized (C24748c.class) {
                try {
                    if (f94048e == null) {
                        f94048e = new C24748c();
                    }
                } finally {
                }
            }
        }
        return f94048e;
    }

    /* renamed from: f */
    public b m101153f() {
        return this.f94050b;
    }

    /* renamed from: g */
    public void m101154g(b bVar) {
        this.f94050b = bVar;
    }

    /* renamed from: h */
    public void m101155h() {
        this.f94049a.post(this.f94052d);
    }

    /* renamed from: i */
    public void m101156i() {
        this.f94049a.removeCallbacks(this.f94052d);
        this.f94050b = null;
    }
}
