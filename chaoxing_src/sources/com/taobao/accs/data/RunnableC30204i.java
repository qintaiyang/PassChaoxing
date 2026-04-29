package com.taobao.accs.data;

import android.content.Intent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30256k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.data.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30204i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f114911a;

    /* renamed from: b */
    final /* synthetic */ String f114912b;

    /* renamed from: c */
    final /* synthetic */ Intent f114913c;

    /* renamed from: d */
    final /* synthetic */ C30202g f114914d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30204i(C30202g c30202g, String str, String str2, Intent intent) {
        this.f114914d = c30202g;
        this.f114911a = str;
        this.f114912b = str2;
        this.f114913c = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (C30202g.f114907a != null && C30202g.f114907a.contains(this.f114911a)) {
            ALog.m122467e("MsgDistribute", "routing msg time out, try election", "dataId", this.f114911a, Constants.KEY_SERVICE_ID, this.f114912b);
            C30202g.f114907a.remove(this.f114911a);
            C30256k.m122538a("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "", "timeout", "pkg:" + this.f114913c.getPackage());
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
