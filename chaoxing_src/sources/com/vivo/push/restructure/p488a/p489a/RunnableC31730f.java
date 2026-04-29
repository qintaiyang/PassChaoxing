package com.vivo.push.restructure.p488a.p489a;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.PushClient;
import com.vivo.push.restructure.C31723a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.restructure.a.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31730f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f121541a;

    /* renamed from: b */
    final /* synthetic */ String f121542b;

    /* renamed from: c */
    final /* synthetic */ C31729e f121543c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31730f(C31729e c31729e, int i11, String str) {
        this.f121543c = c31729e;
        this.f121541a = i11;
        this.f121542b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = this.f121541a;
        if (i11 == 3) {
            PushClient.getInstance(C31723a.m127910a().m127912b()).unBindAlias(this.f121542b, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } else {
            if (i11 == 4) {
                PushClient.getInstance(C31723a.m127910a().m127912b()).delTopic(this.f121542b, null);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
