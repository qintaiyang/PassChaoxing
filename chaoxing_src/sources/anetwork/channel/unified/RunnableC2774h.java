package anetwork.channel.unified;

import anet.channel.thread.ThreadPoolExecutorFactory;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.unified.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2774h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2773g f2684a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2774h(C2773g c2773g) {
        this.f2684a = c2773g;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ThreadPoolExecutorFactory.submitPriorityTask(this.f2684a, ThreadPoolExecutorFactory.Priority.HIGH);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
