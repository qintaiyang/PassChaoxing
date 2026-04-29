package com.vivo.push.p486f;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractRunnableC31762s;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31695n implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f121446a;

    /* renamed from: b */
    final /* synthetic */ List f121447b;

    /* renamed from: c */
    final /* synthetic */ List f121448c;

    /* renamed from: d */
    final /* synthetic */ String f121449d;

    /* renamed from: e */
    final /* synthetic */ C31693l f121450e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31695n(C31693l c31693l, int i11, List list, List list2, String str) {
        this.f121450e = c31693l;
        this.f121446a = i11;
        this.f121447b = list;
        this.f121448c = list2;
        this.f121449d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31693l c31693l = this.f121450e;
        ((AbstractC31673aa) c31693l).f121419b.onDelAlias(((AbstractRunnableC31762s) c31693l).f121596a, this.f121446a, this.f121447b, this.f121448c, this.f121449d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
