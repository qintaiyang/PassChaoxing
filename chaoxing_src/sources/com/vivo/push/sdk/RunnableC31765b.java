package com.vivo.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractC31618ab;
import com.vivo.push.C31715m;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.restructure.p488a.InterfaceC31724a;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.sdk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31765b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ InterfaceC31724a f121606a;

    /* renamed from: b */
    final /* synthetic */ C31764a f121607b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31765b(C31764a c31764a, InterfaceC31724a interfaceC31724a) {
        this.f121607b = c31764a;
        this.f121606a = interfaceC31724a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31802u.m128151d("CommandWorker", " handleMessage type: ".concat(String.valueOf(this.f121606a.mo127928j())));
        C31715m.m127857a().m127871a(((AbstractC31618ab) this.f121607b).f121310a);
        C31723a.m127910a().m127914d().m127941a(this.f121606a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
