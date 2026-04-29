package com.chaoxing.mobile.webapp;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23294q {

    /* renamed from: a */
    public Activity f85907a;

    /* renamed from: b */
    public Handler f85908b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public CopyOnWriteArrayList<InterfaceC23283p> f85909c = new CopyOnWriteArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.q$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C23294q.this.f85907a != null && !C23294q.this.f85907a.isFinishing()) {
                C23294q.this.f85907a.finish();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public void m93316b(InterfaceC23283p handler) {
        this.f85909c.add(handler);
    }

    /* renamed from: c */
    public void m93317c() {
        if (this.f85909c.isEmpty()) {
            return;
        }
        Iterator<InterfaceC23283p> it = this.f85909c.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo93236a();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        this.f85909c.clear();
        this.f85908b.postDelayed(new a(), 200L);
    }

    /* renamed from: d */
    public boolean m93318d() {
        return !this.f85909c.isEmpty();
    }

    /* renamed from: e */
    public void m93319e() {
        this.f85909c.clear();
    }

    /* renamed from: f */
    public void m93320f(InterfaceC23283p handler) {
        this.f85909c.remove(handler);
    }

    public C23294q(Activity activity) {
        this.f85907a = activity;
    }
}
