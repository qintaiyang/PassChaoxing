package com.umeng.message.proguard;

import android.app.Activity;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.o4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31191o4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Activity f120119a;

    /* renamed from: b */
    public final /* synthetic */ C31192o5 f120120b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31191o4(C31192o5 c31192o5, Activity activity) {
        this.f120120b = c31192o5;
        this.f120119a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f120120b.f120121a.m126792a(this.f120119a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable unused) {
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
