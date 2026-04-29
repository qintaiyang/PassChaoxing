package anet.channel;

import anet.channel.entity.C2443b;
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
class RunnableC2408b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f1294a;

    /* renamed from: b */
    final /* synthetic */ C2443b f1295b;

    /* renamed from: c */
    final /* synthetic */ Session f1296c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2408b(Session session, int i2, C2443b c2443b) {
        this.f1296c = session;
        this.f1294a = i2;
        this.f1295b = c2443b;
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
                        int i2 = this.f1294a;
                        if ((iIntValue & i2) != 0) {
                            try {
                                eventCb.onEvent(this.f1296c, i2, this.f1295b);
                            } catch (Exception e2) {
                                ALog.m1718e("awcn.Session", e2.toString(), this.f1296c.f1238p, new Object[0]);
                            }
                        }
                    }
                }
            }
        } catch (Exception e3) {
            ALog.m1717e("awcn.Session", "handleCallbacks", this.f1296c.f1238p, e3, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
