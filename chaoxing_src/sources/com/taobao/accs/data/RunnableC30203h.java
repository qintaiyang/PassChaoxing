package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.data.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC30203h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f114909a;

    /* renamed from: b */
    final /* synthetic */ Intent f114910b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30203h(Context context, Intent intent) {
        this.f114909a = context;
        this.f114910b = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C30202g.m122326a().m122337b(this.f114909a, this.f114910b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
