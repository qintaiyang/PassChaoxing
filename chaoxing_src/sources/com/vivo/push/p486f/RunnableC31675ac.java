package com.vivo.push.p486f;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractRunnableC31762s;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.ac */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31675ac implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f121421a;

    /* renamed from: b */
    final /* synthetic */ List f121422b;

    /* renamed from: c */
    final /* synthetic */ List f121423c;

    /* renamed from: d */
    final /* synthetic */ String f121424d;

    /* renamed from: e */
    final /* synthetic */ C31674ab f121425e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31675ac(C31674ab c31674ab, int i11, List list, List list2, String str) {
        this.f121425e = c31674ab;
        this.f121421a = i11;
        this.f121422b = list;
        this.f121423c = list2;
        this.f121424d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31674ab c31674ab = this.f121425e;
        ((AbstractC31673aa) c31674ab).f121419b.onSetTags(((AbstractRunnableC31762s) c31674ab).f121596a, this.f121421a, this.f121422b, this.f121423c, this.f121424d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
