package anet.channel;

import anet.channel.SessionRequest;
import anet.channel.util.C2525f;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2454i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Session f1413a;

    /* renamed from: b */
    final /* synthetic */ SessionRequest.C2401a f1414b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2454i(SessionRequest.C2401a c2401a, Session session) {
        this.f1414b = c2401a;
        this.f1413a = session;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            SessionRequest.C2401a c2401a = this.f1414b;
            SessionRequest.this.m1434a(c2401a.f1275c, this.f1413a.getConnType().getType(), C2525f.m1730a(SessionRequest.this.f1261a.f1252c), (SessionGetCallback) null, 0L);
        } catch (Exception unused) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
