package com.umeng.message.proguard;

import android.view.View;
import android.view.WindowManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31208q implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ WindowManager f120156a;

    /* renamed from: b */
    public final /* synthetic */ View f120157b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31208q(WindowManager windowManager, View view) {
        this.f120156a = windowManager;
        this.f120157b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f120156a.removeViewImmediate(this.f120157b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            UPLog.m126626e("Pop", "dismiss", th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
