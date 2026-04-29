package org.android.agoo.control;

import android.content.Intent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: org.android.agoo.control.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class RunnableC38293h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Intent f141246a;

    /* renamed from: b */
    final /* synthetic */ HandlerC38292g f141247b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC38293h(HandlerC38292g handlerC38292g, Intent intent) {
        this.f141247b = handlerC38292g;
        this.f141246a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f141247b.f141245a.onHandleIntent(this.f141246a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
