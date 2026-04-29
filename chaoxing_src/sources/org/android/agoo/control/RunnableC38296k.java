package org.android.agoo.control;

import android.content.Intent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: org.android.agoo.control.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class RunnableC38296k implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Intent f141250a;

    /* renamed from: b */
    final /* synthetic */ BaseIntentService f141251b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC38296k(BaseIntentService baseIntentService, Intent intent) {
        this.f141251b = baseIntentService;
        this.f141250a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f141251b.onHandleIntent(this.f141250a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
