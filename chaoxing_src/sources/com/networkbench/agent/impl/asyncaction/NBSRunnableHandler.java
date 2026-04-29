package com.networkbench.agent.impl.asyncaction;

import com.networkbench.agent.impl.instrumentation.MetricEventListener;
import com.networkbench.agent.impl.instrumentation.NBSUnit;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSRunnableHandler implements InterfaceC29114d {

    /* renamed from: a */
    private static final String f109791a = "NBSAgent.NBSRunnableHandler";

    /* renamed from: b */
    private NBSUnit f109792b;

    /* renamed from: c */
    private MetricEventListener f109793c;

    /* renamed from: d */
    private C29126p f109794d;

    /* renamed from: a */
    private void m116816a() {
        if (this.f109792b != null) {
            Logger.debug(f109791a, "runnable handler push rootTrac:" + this.f109792b.metricName);
            this.f109794d.m116881a(this.f109792b);
            MetricEventListener metricEventListener = this.f109793c;
            if (metricEventListener != null) {
                this.f109794d.m116879a(metricEventListener);
            }
        }
    }

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29114d
    public void preMethod() {
        Logger.debug(f109791a, "preMethod invoke");
        if (m116817a(Thread.currentThread())) {
            Logger.debug(f109791a, "preMethod invoke in rootUnit same thread, skip");
        } else {
            m116816a();
        }
    }

    public NBSRunnableHandler(C29126p c29126p) {
        this.f109794d = c29126p;
        NBSUnit nBSUnitM116885d = c29126p.m116885d();
        this.f109792b = nBSUnitM116885d;
        if (nBSUnitM116885d == null) {
            Logger.warning(f109791a, "error root trace is null, please check");
        }
        try {
            this.f109793c = c29126p.m116882b();
        } catch (C29116f unused) {
            Logger.warning(f109791a, "error metricEventListener is set, please check");
        }
    }

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29114d
    public void sufMethod() {
        Logger.debug(f109791a, "sufMethod invoke");
        if (m116817a(Thread.currentThread())) {
            Logger.debug(f109791a, "sufMethod invoke in rootUnit same thread, skip");
        } else if (this.f109792b != null) {
            this.f109794d.m116886e();
            this.f109792b = null;
            this.f109793c = null;
        }
    }

    /* renamed from: a */
    public boolean m116817a(Thread thread) {
        NBSUnit nBSUnit = this.f109792b;
        return nBSUnit != null && thread != null && nBSUnit.threadId == thread.getId() && this.f109792b.threadName.equals(thread.getName());
    }
}
