package com.taobao.accs.utl;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.utl.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC30253h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AccsDataListener f115154a;

    /* renamed from: b */
    final /* synthetic */ String f115155b;

    /* renamed from: c */
    final /* synthetic */ boolean f115156c;

    /* renamed from: d */
    final /* synthetic */ boolean f115157d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30253h(AccsDataListener accsDataListener, String str, boolean z11, boolean z12) {
        this.f115154a = accsDataListener;
        this.f115155b = str;
        this.f115156c = z11;
        this.f115157d = z12;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f115154a.onConnected(new TaoBaseService.ConnectInfo(this.f115155b, this.f115156c, this.f115157d));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
