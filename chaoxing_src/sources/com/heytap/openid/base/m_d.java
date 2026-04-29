package com.heytap.openid.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class m_d extends Handler {
    public final /* synthetic */ m_c m_a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @Override // android.os.Handler
    public native void handleMessage(Message message);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m_d(m_c m_cVar, Looper looper) {
        super(looper);
        this.m_a = m_cVar;
    }
}
