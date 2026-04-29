package com.taobao.accs.net;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30229p implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f114999a;

    /* renamed from: b */
    final /* synthetic */ boolean f115000b;

    /* renamed from: c */
    final /* synthetic */ C30224k f115001c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30229p(C30224k c30224k, String str, boolean z11) {
        this.f115001c = c30224k;
        this.f114999a = str;
        this.f115000b = z11;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Message messageM122307a = this.f115001c.f114946e.m122307a(this.f114999a);
        if (messageM122307a != null) {
            this.f115001c.f114946e.m122311a(messageM122307a, -9);
            this.f115001c.mo122372a(this.f114999a, this.f115000b, "receive data time out");
            ALog.m122467e(this.f115001c.mo122385d(), this.f114999a + "-> receive data time out!", new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
