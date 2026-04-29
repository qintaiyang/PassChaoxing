package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.bg */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31045bg implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ UMessage f119809a;

    /* renamed from: b */
    public final /* synthetic */ C31046bh f119810b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31045bg(C31046bh c31046bh, UMessage uMessage) {
        this.f119810b = c31046bh;
        this.f119809a = uMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f119810b.f119811a.onMessage(this.f119809a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            UPLog.m126625e("UmengNotifyClickActivity", th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
