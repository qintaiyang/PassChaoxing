package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.inapp.InAppMessageManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.a8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31000a8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f119707a;

    /* renamed from: b */
    public final /* synthetic */ String f119708b;

    /* renamed from: c */
    public final /* synthetic */ InAppMessageManager f119709c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31000a8(InAppMessageManager inAppMessageManager, String str, String str2) {
        this.f119709c = inAppMessageManager;
        this.f119707a = str;
        this.f119708b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C31286x0.m126872b(this.f119709c.f119627d.m126875a(this.f119707a), String.valueOf(this.f119708b));
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            th2.printStackTrace();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
