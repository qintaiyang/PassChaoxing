package com.taobao.accs.internal;

import android.content.Intent;
import android.os.Process;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.internal.ServiceImpl;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.internal.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30213e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ ServiceImpl.BinderC302081 f114939a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30213e(ServiceImpl.BinderC302081 binderC302081) {
        this.f114939a = binderC302081;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            if (ServiceImpl.this.f114928c == null || !UtilityImpl.m122504e(ServiceImpl.this.f114928c)) {
                Process.killProcess(Process.myPid());
            } else {
                Intent intent = new Intent();
                intent.setAction("org.agoo.android.intent.action.PING_V4");
                intent.setClassName(ServiceImpl.this.f114928c.getPackageName(), C30255j.channelService);
                ServiceImpl.this.f114928c.startService(intent);
                UTMini.getInstance().commitEvent(66001, "probeServiceEnabled", UtilityImpl.m122513j(ServiceImpl.this.f114928c));
                ALog.m122465d("ServiceImpl", "ReceiverImpl probeTaoBao........mContext.startService(intent) [probe][successfully]", new Object[0]);
            }
            ALog.m122465d("ServiceImpl", "ReceiverImpl probeTaoBao........messageServiceBinder [probe][end]", new Object[0]);
        } catch (Throwable th2) {
            ALog.m122465d("ServiceImpl", "ReceiverImpl probeTaoBao error........e=" + th2, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
