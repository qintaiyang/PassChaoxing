package com.taobao.accs.utl;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.base.AccsDataListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.utl.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC30252g implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AccsDataListener f115152a;

    /* renamed from: b */
    final /* synthetic */ boolean f115153b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30252g(AccsDataListener accsDataListener, boolean z11) {
        this.f115152a = accsDataListener;
        this.f115153b = z11;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f115152a.onAntiBrush(this.f115153b, null);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
