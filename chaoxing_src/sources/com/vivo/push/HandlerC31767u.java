package com.vivo.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class HandlerC31767u extends Handler {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public HandlerC31767u(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Object obj = message.obj;
        if (obj instanceof AbstractRunnableC31762s) {
            AbstractRunnableC31762s abstractRunnableC31762s = (AbstractRunnableC31762s) obj;
            C31802u.m128148c("PushClientThread", "PushClientThread-handleMessage, task = ".concat(String.valueOf(abstractRunnableC31762s)));
            abstractRunnableC31762s.run();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
