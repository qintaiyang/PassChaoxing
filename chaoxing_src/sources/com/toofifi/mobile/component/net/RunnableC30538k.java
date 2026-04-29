package com.toofifi.mobile.component.net;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.component.net.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30538k implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UdpService f116330a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30538k(UdpService udpService) {
        this.f116330a = udpService;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Log.i(UdpService.f116152k1, "hide1pxTransparentWindow() set tag=hide");
        this.f116330a.f116218i1.setVisibility(8);
        UdpService udpService = this.f116330a;
        udpService.f116214g1.updateViewLayout(udpService.f116218i1, udpService.f116216h1);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
