package com.huawei.hmf.tasks.p304a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.Task;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executor;

/* renamed from: com.huawei.hmf.tasks.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27232f<TResult> implements ExecuteResult<TResult> {

    /* renamed from: a */
    private OnFailureListener f102485a;

    /* renamed from: b */
    private Executor f102486b;

    /* renamed from: c */
    private final Object f102487c = new Object();

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f102487c) {
            this.f102485a = null;
        }
    }

    public C27232f(Executor executor, OnFailureListener onFailureListener) {
        this.f102485a = onFailureListener;
        this.f102486b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> task) {
        if (!task.isSuccessful() && !task.isCanceled()) {
            this.f102486b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.f.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public final void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (C27232f.this.f102487c) {
                        try {
                            if (C27232f.this.f102485a != null) {
                                C27232f.this.f102485a.onFailure(task.getException());
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }
}
