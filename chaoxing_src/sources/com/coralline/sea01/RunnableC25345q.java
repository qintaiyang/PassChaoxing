package com.coralline.sea01;

import android.content.Context;
import com.coralline.sea01.C25342p;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.coralline.sea01.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RunnableC25345q implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f96464a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC25345q(C25342p.b bVar, Context context) {
        this.f96464a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C25354t.m103636a(this.f96464a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
