package anet.channel;

import anet.channel.entity.C2639b;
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
class RunnableC2604b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f2024a;

    /* renamed from: b */
    final /* synthetic */ C2639b f2025b;

    /* renamed from: c */
    final /* synthetic */ Session f2026c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2604b(Session session, int i11, C2639b c2639b) {
        this.f2026c = session;
        this.f2024a = i11;
        this.f2025b = c2639b;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Map<EventCb, Integer> map = this.f2026c.f1954b;
            if (map != null) {
                for (EventCb eventCb : map.keySet()) {
                    if (eventCb != null) {
                        int iIntValue = this.f2026c.f1954b.get(eventCb).intValue();
                        int i11 = this.f2024a;
                        if ((iIntValue & i11) != 0) {
                            try {
                                eventCb.onEvent(this.f2026c, i11, this.f2025b);
                            } catch (Exception e11) {
                                ALog.m2654e("awcn.Session", e11.toString(), this.f2026c.f1968p, new Object[0]);
                            }
                        }
                    }
                }
            }
        } catch (Exception e12) {
            ALog.m2653e("awcn.Session", "handleCallbacks", this.f2026c.f1968p, e12, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
