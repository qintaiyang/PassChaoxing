package org.android.agoo.control;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: org.android.agoo.control.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class RunnableC38290e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f141241a;

    /* renamed from: b */
    final /* synthetic */ String f141242b;

    /* renamed from: c */
    final /* synthetic */ AgooFactory f141243c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC38290e(AgooFactory agooFactory, String str, String str2) {
        this.f141243c = agooFactory;
        this.f141241a = str;
        this.f141242b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f141243c.updateMsgStatus(this.f141241a, this.f141242b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
