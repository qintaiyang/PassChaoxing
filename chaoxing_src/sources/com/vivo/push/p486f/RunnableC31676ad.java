package com.vivo.push.p486f;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractRunnableC31762s;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31676ad implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f121426a;

    /* renamed from: b */
    final /* synthetic */ List f121427b;

    /* renamed from: c */
    final /* synthetic */ List f121428c;

    /* renamed from: d */
    final /* synthetic */ String f121429d;

    /* renamed from: e */
    final /* synthetic */ C31674ab f121430e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31676ad(C31674ab c31674ab, int i11, List list, List list2, String str) {
        this.f121430e = c31674ab;
        this.f121426a = i11;
        this.f121427b = list;
        this.f121428c = list2;
        this.f121429d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31674ab c31674ab = this.f121430e;
        ((AbstractC31673aa) c31674ab).f121419b.onSetAlias(((AbstractRunnableC31762s) c31674ab).f121596a, this.f121426a, this.f121427b, this.f121428c, this.f121429d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
