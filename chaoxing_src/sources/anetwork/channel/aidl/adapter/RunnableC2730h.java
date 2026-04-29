package anetwork.channel.aidl.adapter;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.aidl.adapter.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2730h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ byte f2517a;

    /* renamed from: b */
    final /* synthetic */ Object f2518b;

    /* renamed from: c */
    final /* synthetic */ BinderC2727e f2519c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2730h(BinderC2727e binderC2727e, byte b11, Object obj) {
        this.f2519c = binderC2727e;
        this.f2517a = b11;
        this.f2518b = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f2519c.m2691r(this.f2517a, this.f2518b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
