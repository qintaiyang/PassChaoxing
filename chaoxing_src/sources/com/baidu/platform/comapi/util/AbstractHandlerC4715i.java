package com.baidu.platform.comapi.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.baidu.platform.comapi.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractHandlerC4715i extends Handler {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public abstract void mo11247a(Message message);

    public AbstractHandlerC4715i(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (message == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.copyFrom(message);
        mo11247a(messageObtain);
        messageObtain.recycle();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
