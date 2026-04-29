package com.liulishuo.okdownload.core;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.liulishuo.okdownload.core.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractRunnableC28828b implements Runnable {
    protected final String name;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public abstract void execute() throws InterruptedException;

    public abstract void finished();

    public abstract void interrupted(InterruptedException interruptedException);

    public AbstractRunnableC28828b(String str) {
        this.name = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.name);
        try {
            try {
                execute();
            } catch (InterruptedException e11) {
                Thread.currentThread().interrupt();
                interrupted(e11);
            }
            Thread.currentThread().setName(name);
            finished();
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            Thread.currentThread().setName(name);
            finished();
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th2;
        }
    }
}
