package com.umeng.message.proguard;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.k6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HandlerC31149k6 extends Handler {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public HandlerC31149k6(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = message.what;
        if (1 == i11) {
            AbstractC31150k7.f120032b += message.arg1;
            removeMessages(2);
            Message messageObtainMessage = obtainMessage(2);
            messageObtainMessage.obj = message.obj;
            message.obj = null;
            sendMessageDelayed(messageObtainMessage, 500L);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (2 == i11) {
            int i12 = AbstractC31150k7.f120032b;
            AbstractC31150k7.f120032b = 0;
            Context context = (Context) message.obj;
            message.obj = null;
            if (context != null) {
                AbstractC31173m8.m126779a(new RunnableC31148k5(i12, context));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
