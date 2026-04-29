package anet.channel;

import android.content.Intent;
import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2404a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Intent f1283a;

    /* renamed from: b */
    final /* synthetic */ AccsSessionManager f1284b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2404a(AccsSessionManager accsSessionManager, Intent intent) {
        this.f1284b = accsSessionManager;
        this.f1283a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Iterator it = AccsSessionManager.f1172c.iterator();
        while (it.hasNext()) {
            try {
                ((ISessionListener) it.next()).onConnectionChanged(this.f1283a);
            } catch (Exception e10) {
                ALog.m1717e("awcn.AccsSessionManager", "notifyListener exception.", null, e10, new Object[0]);
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
