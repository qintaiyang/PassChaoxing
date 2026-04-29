package com.vivo.push;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31782ag;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31617aa implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f121308a;

    /* renamed from: b */
    final /* synthetic */ C31812z f121309b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31617aa(C31812z c31812z, String str) {
        this.f121309b = c31812z;
        this.f121308a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j11;
        NBSRunnableInstrumentation.preRunMethod(this);
        Context contextM127912b = C31723a.m127910a().m127912b();
        if (contextM127912b == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (C31715m.m127857a().m127888f()) {
            j11 = 488;
        } else {
            j11 = 341;
        }
        if (!TextUtils.isEmpty(this.f121308a) && C31782ag.m128057a(contextM127912b, contextM127912b.getPackageName(), this.f121308a, j11)) {
            C31723a.m127910a().m127915e().mo127963e();
            this.f121309b.f121705d = "";
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
