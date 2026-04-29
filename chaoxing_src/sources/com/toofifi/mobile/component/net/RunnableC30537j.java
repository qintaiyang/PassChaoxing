package com.toofifi.mobile.component.net;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.component.net.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30537j implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UdpService f116329a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30537j(UdpService udpService) {
        this.f116329a = udpService;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Log.i(UdpService.f116152k1, "init ok to show1pxTransparentWindow() set tag=show");
        this.f116329a.f116218i1.setVisibility(0);
        UdpService udpService = this.f116329a;
        udpService.f116214g1.updateViewLayout(udpService.f116218i1, udpService.f116216h1);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
