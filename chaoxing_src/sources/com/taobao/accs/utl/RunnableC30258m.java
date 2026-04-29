package com.taobao.accs.utl;

import android.app.Application;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.utl.C30257l;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.utl.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30258m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C30257l f115181a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30258m(C30257l c30257l) {
        this.f115181a = c30257l;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Iterator it = C30257l.f115171d.iterator();
        while (it.hasNext()) {
            C30257l.b bVar = (C30257l.b) it.next();
            if (bVar != null) {
                Application unused = C30257l.f115172e;
                bVar.mo122361a();
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
