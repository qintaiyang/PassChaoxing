package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.p304a.C27235i;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TaskCompletionSource<TResult> {
    private final C27235i<TResult> task = new C27235i<>();

    public TaskCompletionSource() {
    }

    public TaskCompletionSource(CancellationToken cancellationToken) {
        cancellationToken.register(new Runnable() { // from class: com.huawei.hmf.tasks.TaskCompletionSource.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TaskCompletionSource.this.task.m109395a();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public Task<TResult> getTask() {
        return this.task;
    }

    public void setException(Exception exc) {
        this.task.m109393a(exc);
    }

    public void setResult(TResult tresult) {
        this.task.m109394a((C27235i<TResult>) tresult);
    }
}
