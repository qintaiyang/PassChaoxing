package com.vivo.push.p486f;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractRunnableC31762s;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31694m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f121441a;

    /* renamed from: b */
    final /* synthetic */ List f121442b;

    /* renamed from: c */
    final /* synthetic */ List f121443c;

    /* renamed from: d */
    final /* synthetic */ String f121444d;

    /* renamed from: e */
    final /* synthetic */ C31693l f121445e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31694m(C31693l c31693l, int i11, List list, List list2, String str) {
        this.f121445e = c31693l;
        this.f121441a = i11;
        this.f121442b = list;
        this.f121443c = list2;
        this.f121444d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31693l c31693l = this.f121445e;
        ((AbstractC31673aa) c31693l).f121419b.onDelTags(((AbstractRunnableC31762s) c31693l).f121596a, this.f121441a, this.f121442b, this.f121443c, this.f121444d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
