package com.huawei.hmf.tasks.p304a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.Task;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executor;

/* renamed from: com.huawei.hmf.tasks.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27228b<TResult> implements ExecuteResult<TResult> {

    /* renamed from: a */
    private OnCanceledListener f102467a;

    /* renamed from: b */
    private Executor f102468b;

    /* renamed from: c */
    private final Object f102469c = new Object();

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f102469c) {
            this.f102467a = null;
        }
    }

    public C27228b(Executor executor, OnCanceledListener onCanceledListener) {
        this.f102467a = onCanceledListener;
        this.f102468b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(Task<TResult> task) {
        if (task.isCanceled()) {
            this.f102468b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.b.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public final void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (C27228b.this.f102469c) {
                        try {
                            if (C27228b.this.f102467a != null) {
                                C27228b.this.f102467a.onCanceled();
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
