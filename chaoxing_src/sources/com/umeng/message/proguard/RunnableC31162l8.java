package com.umeng.message.proguard;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.l8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31162l8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC31233s2 f120069a;

    /* renamed from: b */
    public final /* synthetic */ View f120070b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31162l8(C31067d1 c31067d1, View view) {
        this.f120069a = c31067d1;
        this.f120070b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f120069a.onClick(this.f120070b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
