package com.taobao.accs.net;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30215b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f114960a;

    /* renamed from: b */
    final /* synthetic */ boolean f114961b;

    /* renamed from: c */
    final /* synthetic */ AbstractC30214a f114962c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30215b(AbstractC30214a abstractC30214a, String str, boolean z11) {
        this.f114962c = abstractC30214a;
        this.f114960a = str;
        this.f114961b = z11;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Message messageM122307a = this.f114962c.f114946e.m122307a(this.f114960a);
        if (messageM122307a != null) {
            this.f114962c.f114946e.m122311a(messageM122307a, -9);
            this.f114962c.mo122372a(this.f114960a, this.f114961b, "receive data time out");
            ALog.m122467e(this.f114962c.mo122385d(), this.f114960a + "-> receive data time out!", new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
