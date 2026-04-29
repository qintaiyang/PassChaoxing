package com.umeng.message.proguard;

import android.content.Context;
import android.content.Intent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.y7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31304y7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Intent f120383a;

    /* renamed from: b */
    public final /* synthetic */ Context f120384b;

    /* renamed from: c */
    public final /* synthetic */ C31305y8 f120385c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31304y7(C31305y8 c31305y8, Intent intent, Context context) {
        this.f120385c = c31305y8;
        this.f120383a = intent;
        this.f120384b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f120385c.f120386a.onReceive(this.f120384b, this.f120383a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            UPLog.m126625e("ReceiverHelper", th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
