package anetwork.channel.aidl.adapter;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.aidl.adapter.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2534h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ byte f1787a;

    /* renamed from: b */
    final /* synthetic */ Object f1788b;

    /* renamed from: c */
    final /* synthetic */ BinderC2531e f1789c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2534h(BinderC2531e binderC2531e, byte b2, Object obj) {
        this.f1789c = binderC2531e;
        this.f1787a = b2;
        this.f1788b = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f1789c.m1755r(this.f1787a, this.f1788b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
