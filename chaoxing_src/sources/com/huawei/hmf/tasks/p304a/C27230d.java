package com.huawei.hmf.tasks.p304a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executor;

/* renamed from: com.huawei.hmf.tasks.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27230d<TResult> implements ExecuteResult<TResult> {

    /* renamed from: a */
    Executor f102474a;

    /* renamed from: b */
    private OnCompleteListener<TResult> f102475b;

    /* renamed from: c */
    private final Object f102476c = new Object();

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f102476c) {
            this.f102475b = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> task) {
        this.f102474a.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.d.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public final void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                synchronized (C27230d.this.f102476c) {
                    try {
                        if (C27230d.this.f102475b != null) {
                            C27230d.this.f102475b.onComplete(task);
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

    public C27230d(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        this.f102475b = onCompleteListener;
        this.f102474a = executor;
    }
}
