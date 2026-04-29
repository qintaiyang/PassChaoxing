package com.vivo.push.restructure.request;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.util.C31788g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.restructure.request.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class HandlerC31760e extends Handler {

    /* renamed from: a */
    final /* synthetic */ C31759d f121593a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC31760e(C31759d c31759d, Looper looper) {
        super(looper);
        this.f121593a = c31759d;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = message.what;
        if (this.f121593a.f121588a.containsKey(Integer.valueOf(i11))) {
            C31788g.m128092a().execute(new RunnableC31761f(this, (C31757b) this.f121593a.f121588a.remove(Integer.valueOf(i11))));
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
