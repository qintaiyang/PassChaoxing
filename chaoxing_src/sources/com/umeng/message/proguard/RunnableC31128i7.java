package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.i7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31128i7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31119h9 f119977a;

    /* renamed from: b */
    public final /* synthetic */ int f119978b;

    /* renamed from: c */
    public final /* synthetic */ JSONObject f119979c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31128i7(C31119h9 c31119h9, int i11, JSONObject jSONObject) {
        this.f119977a = c31119h9;
        this.f119978b = i11;
        this.f119979c = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC31172m7.m126776b(new RunnableC31133j1(this.f119977a, 9, this.f119978b, null, this.f119979c));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
