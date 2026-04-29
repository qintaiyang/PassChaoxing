package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Handler;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;

@NBSInstrumented
/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractCallableC25625c<C> extends C25598b<C> implements Callable<a> {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: b */
    private volatile boolean f97910b = true;

    /* renamed from: c */
    private final Runnable f97911c = new Runnable() { // from class: com.efs.sdk.memleaksdk.monitor.internal.c.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (AbstractCallableC25625c.this.call() == a.Terminate) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (AbstractCallableC25625c.this.f97910b) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                Handler handlerM104905a = C25652d.m104905a();
                handlerM104905a.removeCallbacks(this);
                handlerM104905a.postDelayed(this, AbstractCallableC25625c.this.mo104758b());
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable unused) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    };

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.c$a */
    public enum a {
        Continue,
        Terminate
    }

    /* renamed from: c */
    public void mo104759c() {
        this.f97910b = true;
        C25652d.m104905a().removeCallbacks(this.f97911c);
    }

    /* renamed from: a */
    public void mo104757a(long j11) {
        Handler handlerM104905a = C25652d.m104905a();
        handlerM104905a.removeCallbacks(this.f97911c);
        handlerM104905a.postDelayed(this.f97911c, j11);
        this.f97910b = false;
    }

    /* renamed from: b */
    public long mo104758b() {
        return 1000L;
    }
}
