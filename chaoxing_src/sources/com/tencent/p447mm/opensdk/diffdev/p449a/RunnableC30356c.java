package com.tencent.p447mm.opensdk.diffdev.p449a;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.p447mm.opensdk.diffdev.OAuthListener;
import java.util.ArrayList;
import java.util.Iterator;

@NBSInstrumented
/* renamed from: com.tencent.mm.opensdk.diffdev.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC30356c implements Runnable {

    /* renamed from: g */
    final /* synthetic */ C30355b f115571g;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30356c(C30355b c30355b) {
        this.f115571g = c30355b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f115571g.f115570f.f115567c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((OAuthListener) it.next()).onQrcodeScanned();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
