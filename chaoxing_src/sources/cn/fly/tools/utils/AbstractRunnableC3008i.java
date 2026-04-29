package cn.fly.tools.utils;

import cn.fly.tools.FlyLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

@NBSInstrumented
/* renamed from: cn.fly.tools.utils.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractRunnableC3008i implements Runnable {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public abstract void mo2871a() throws Throwable;

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            mo2871a();
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
