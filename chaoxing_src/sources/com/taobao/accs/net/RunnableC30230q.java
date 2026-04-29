package com.taobao.accs.net;

import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.utl.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30230q implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C30224k f115002a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30230q(C30224k c30224k) {
        this.f115002a = c30224k;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f115002a.f114948g) {
            try {
                Session session = SessionCenter.getInstance(this.f115002a.f114950i.getAppKey()).get(this.f115002a.mo122376b((String) null), ConnType.TypeLevel.SPDY, 0L);
                if (session != null) {
                    ALog.m122467e(this.f115002a.mo122385d(), "try session ping", new Object[0]);
                    int pingTimeout = this.f115002a.f114950i.getPingTimeout();
                    if (pingTimeout > 0) {
                        session.ping(true, pingTimeout);
                    } else {
                        session.ping(true);
                    }
                }
            } catch (Exception e11) {
                ALog.m122466e(this.f115002a.mo122385d(), "ping error", e11, new Object[0]);
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
