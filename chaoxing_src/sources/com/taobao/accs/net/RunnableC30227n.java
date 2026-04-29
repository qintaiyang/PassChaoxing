package com.taobao.accs.net;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.base.TaoBaseService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30227n implements Runnable {

    /* renamed from: a */
    final /* synthetic */ TaoBaseService.ConnectInfo f114994a;

    /* renamed from: b */
    final /* synthetic */ AccsConnectStateListener f114995b;

    /* renamed from: c */
    final /* synthetic */ C30226m f114996c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30227n(C30226m c30226m, TaoBaseService.ConnectInfo connectInfo, AccsConnectStateListener accsConnectStateListener) {
        this.f114996c = c30226m;
        this.f114994a = connectInfo;
        this.f114995b = accsConnectStateListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        TaoBaseService.ConnectInfo connectInfo = this.f114994a;
        if (connectInfo.connected) {
            this.f114995b.onConnected(connectInfo);
        } else {
            this.f114995b.onDisconnected(connectInfo);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
