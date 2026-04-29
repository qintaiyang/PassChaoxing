package anetwork.channel.unified;

import anet.channel.thread.ThreadPoolExecutorFactory;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.unified.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2578h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2577g f1954a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2578h(C2577g c2577g) {
        this.f1954a = c2577g;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ThreadPoolExecutorFactory.submitPriorityTask(this.f1954a, ThreadPoolExecutorFactory.Priority.HIGH);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
