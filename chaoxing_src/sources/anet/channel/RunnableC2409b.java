package anet.channel;

import anet.channel.entity.C2444b;
import anet.channel.entity.EventCb;
import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2409b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f1294a;

    /* renamed from: b */
    final /* synthetic */ C2444b f1295b;

    /* renamed from: c */
    final /* synthetic */ Session f1296c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2409b(Session session, int i9, C2444b c2444b) {
        this.f1296c = session;
        this.f1294a = i9;
        this.f1295b = c2444b;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Map<EventCb, Integer> map = this.f1296c.f1224b;
            if (map != null) {
                for (EventCb eventCb : map.keySet()) {
                    if (eventCb != null) {
                        int iIntValue = this.f1296c.f1224b.get(eventCb).intValue();
                        int i9 = this.f1294a;
                        if ((iIntValue & i9) != 0) {
                            try {
                                eventCb.onEvent(this.f1296c, i9, this.f1295b);
                            } catch (Exception e10) {
                                ALog.m1718e("awcn.Session", e10.toString(), this.f1296c.f1238p, new Object[0]);
                            }
                        }
                    }
                }
            }
        } catch (Exception e11) {
            ALog.m1717e("awcn.Session", "handleCallbacks", this.f1296c.f1238p, e11, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
