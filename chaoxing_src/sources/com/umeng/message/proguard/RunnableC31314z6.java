package com.umeng.message.proguard;

import android.content.Context;
import android.widget.Toast;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.z6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31314z6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f120399a;

    /* renamed from: b */
    public final /* synthetic */ Context f120400b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31314z6(Context context, String str) {
        this.f120399a = str;
        this.f120400b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        UPLog.m126626e("SelfCheck", this.f120399a);
        Toast.makeText(this.f120400b, this.f120399a, 1).show();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
