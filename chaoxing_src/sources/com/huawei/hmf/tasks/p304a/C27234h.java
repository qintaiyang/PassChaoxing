package com.huawei.hmf.tasks.p304a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executor;

/* renamed from: com.huawei.hmf.tasks.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27234h<TResult> implements ExecuteResult<TResult> {

    /* renamed from: a */
    private OnSuccessListener<TResult> f102492a;

    /* renamed from: b */
    private Executor f102493b;

    /* renamed from: c */
    private final Object f102494c = new Object();

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f102494c) {
            this.f102492a = null;
        }
    }

    public C27234h(Executor executor, OnSuccessListener<TResult> onSuccessListener) {
        this.f102492a = onSuccessListener;
        this.f102493b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> task) {
        if (task.isSuccessful() && !task.isCanceled()) {
            this.f102493b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.h.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (C27234h.this.f102494c) {
                        try {
                            if (C27234h.this.f102492a != null) {
                                C27234h.this.f102492a.onSuccess(task.getResult());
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
