package com.taobao.accs.net;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30237x implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C30235v f115048a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30237x(C30235v c30235v) {
        this.f115048a = c30235v;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f115048a.m122445o();
        if (this.f115048a.f115022I != null) {
            this.f115048a.f115022I.setCloseReason("shut down");
        }
        synchronized (this.f115048a.f115035u) {
            try {
                try {
                    this.f115048a.f115035u.notifyAll();
                } catch (Exception unused) {
                }
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
