package com.taobao.accs.net;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.common.Constants;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30261p;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30225l implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C30224k f114992a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30225l(C30224k c30224k) {
        this.f114992a = c30224k;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ALog.m122465d(this.f114992a.mo122385d(), "sendAccsHeartbeatMessage", new Object[0]);
        try {
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, null, new C30261p.a().m122549a("dataType", "pingreq").m122548a("timeInterval", Long.valueOf(this.f114992a.f114981p)).m122550a().toString().getBytes("utf-8"), UUID.randomUUID().toString());
            accsRequest.setTarget("accs-iot");
            accsRequest.setTargetServiceName("sal");
            C30224k c30224k = this.f114992a;
            this.f114992a.mo122370a(Message.buildRequest(c30224k.f114945d, c30224k.mo122376b((String) null), this.f114992a.mo122385d(), this.f114992a.f114950i.getStoreId(), this.f114992a.f114945d.getPackageName(), Constants.TARGET_SERVICE, accsRequest, true), true);
        } catch (Exception e11) {
            ALog.m122466e(this.f114992a.mo122385d(), "send accs heartbeat message", e11, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
