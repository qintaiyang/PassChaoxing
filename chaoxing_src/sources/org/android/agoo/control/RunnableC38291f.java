package org.android.agoo.control;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.utl.ALog;
import org.android.agoo.control.AgooFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: org.android.agoo.control.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class RunnableC38291f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AgooFactory.ServiceConnectionC38284a f141244a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC38291f(AgooFactory.ServiceConnectionC38284a serviceConnectionC38284a) {
        this.f141244a = serviceConnectionC38284a;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            ALog.m122465d("AgooFactory", "onConnected running tid:" + Thread.currentThread().getId(), new Object[0]);
            this.f141244a.f141225c.doSend(this.f141244a.f141223a);
            ALog.m122465d("AgooFactory", "send finish. close this connection", new Object[0]);
            this.f141244a.f141225c = null;
            try {
                AgooFactory.mContext.unbindService(this.f141244a.f141226d);
            } catch (Throwable th2) {
                ALog.m122466e("AgooFactory", "unbindService error", th2, new Object[0]);
            }
        } catch (Throwable th3) {
            try {
                ALog.m122466e("AgooFactory", "send error", th3, new Object[0]);
                ALog.m122465d("AgooFactory", "send finish. close this connection", new Object[0]);
                this.f141244a.f141225c = null;
                try {
                    AgooFactory.mContext.unbindService(this.f141244a.f141226d);
                } catch (Throwable th4) {
                    ALog.m122466e("AgooFactory", "unbindService error", th4, new Object[0]);
                }
            } catch (Throwable th5) {
                ALog.m122465d("AgooFactory", "send finish. close this connection", new Object[0]);
                this.f141244a.f141225c = null;
                try {
                    AgooFactory.mContext.unbindService(this.f141244a.f141226d);
                } catch (Throwable th6) {
                    ALog.m122466e("AgooFactory", "unbindService error", th6, new Object[0]);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th5;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
