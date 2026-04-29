package com.vivo.push.p483d;

import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.p483d.p484a.C31655a;
import com.vivo.push.p483d.p484a.C31656b;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.restructure.request.C31757b;
import com.vivo.push.restructure.request.C31759d;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.C31802u;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.d.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31664h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ IPushRequestCallback f121399a;

    /* renamed from: b */
    final /* synthetic */ C31660d f121400b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31664h(C31660d c31660d, IPushRequestCallback iPushRequestCallback) {
        this.f121400b = c31660d;
        this.f121399a = iPushRequestCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31802u.m128146b("query all profileIds");
        if (C31723a.m127910a().m127917g().m127733b() != 0) {
            C31802u.m128146b("core not support sync profileInfo");
            IPushRequestCallback iPushRequestCallback = this.f121399a;
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(8102);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        Context contextM127912b = C31723a.m127910a().m127912b();
        C31759d.m127996a().m128000a(new C31757b(new C31655a(new C31656b(contextM127912b.getPackageName(), new ArrayList(), 4)), new C31665i(this), (byte) 0));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
