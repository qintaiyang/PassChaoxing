package com.huawei.hmf.tasks.p304a;

import android.app.Activity;
import com.huawei.hmf.tasks.Continuation;
import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.SuccessContinuation;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.huawei.hmf.tasks.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27235i<TResult> extends Task<TResult> {

    /* renamed from: b */
    private boolean f102498b;

    /* renamed from: c */
    private volatile boolean f102499c;

    /* renamed from: d */
    private TResult f102500d;

    /* renamed from: e */
    private Exception f102501e;

    /* renamed from: a */
    private final Object f102497a = new Object();

    /* renamed from: f */
    private List<ExecuteResult<TResult>> f102502f = new ArrayList();

    /* renamed from: a */
    private Task<TResult> m109391a(ExecuteResult<TResult> executeResult) {
        boolean zIsComplete;
        synchronized (this.f102497a) {
            try {
                zIsComplete = isComplete();
                if (!zIsComplete) {
                    this.f102502f.add(executeResult);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zIsComplete) {
            executeResult.onComplete(this);
        }
        return this;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCanceledListener(Activity activity, OnCanceledListener onCanceledListener) {
        C27228b c27228b = new C27228b(TaskExecutors.uiThread(), onCanceledListener);
        FragmentC27233g.m109388a(activity, c27228b);
        return m109391a((ExecuteResult) c27228b);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCompleteListener(Activity activity, OnCompleteListener<TResult> onCompleteListener) {
        C27230d c27230d = new C27230d(TaskExecutors.uiThread(), onCompleteListener);
        FragmentC27233g.m109388a(activity, c27230d);
        return m109391a((ExecuteResult) c27230d);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnFailureListener(Activity activity, OnFailureListener onFailureListener) {
        C27232f c27232f = new C27232f(TaskExecutors.uiThread(), onFailureListener);
        FragmentC27233g.m109388a(activity, c27232f);
        return m109391a((ExecuteResult) c27232f);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnSuccessListener(Activity activity, OnSuccessListener<TResult> onSuccessListener) {
        C27234h c27234h = new C27234h(TaskExecutors.uiThread(), onSuccessListener);
        FragmentC27233g.m109388a(activity, c27234h);
        return m109391a((ExecuteResult) c27234h);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> continuation) {
        return continueWith(TaskExecutors.uiThread(), continuation);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> continuation) {
        return continueWithTask(TaskExecutors.uiThread(), continuation);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        return onSuccessTask(TaskExecutors.uiThread(), successContinuation);
    }

    /* renamed from: b */
    private void m109392b() {
        synchronized (this.f102497a) {
            Iterator<ExecuteResult<TResult>> it = this.f102502f.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onComplete(this);
                } catch (RuntimeException e11) {
                    throw e11;
                } catch (Exception e12) {
                    throw new RuntimeException(e12);
                }
            }
            this.f102502f = null;
        }
    }

    /* renamed from: a */
    public final void m109393a(Exception exc) {
        synchronized (this.f102497a) {
            try {
                if (!this.f102498b) {
                    this.f102498b = true;
                    this.f102501e = exc;
                    this.f102497a.notifyAll();
                    m109392b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCanceledListener(OnCanceledListener onCanceledListener) {
        return addOnCanceledListener(TaskExecutors.uiThread(), onCanceledListener);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCompleteListener(OnCompleteListener<TResult> onCompleteListener) {
        return addOnCompleteListener(TaskExecutors.uiThread(), onCompleteListener);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnFailureListener(OnFailureListener onFailureListener) {
        return addOnFailureListener(TaskExecutors.uiThread(), onFailureListener);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnSuccessListener(OnSuccessListener<TResult> onSuccessListener) {
        return addOnSuccessListener(TaskExecutors.uiThread(), onSuccessListener);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWith(Executor executor, final Continuation<TResult, TContinuationResult> continuation) {
        final C27235i c27235i = new C27235i();
        addOnCompleteListener(executor, new OnCompleteListener<TResult>() { // from class: com.huawei.hmf.tasks.a.i.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.huawei.hmf.tasks.OnCompleteListener
            public final void onComplete(Task<TResult> task) {
                if (task.isCanceled()) {
                    c27235i.m109395a();
                    return;
                }
                try {
                    c27235i.m109394a((C27235i) continuation.then(task));
                } catch (Exception e11) {
                    c27235i.m109393a(e11);
                }
            }
        });
        return c27235i;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Executor executor, final Continuation<TResult, Task<TContinuationResult>> continuation) {
        final C27235i c27235i = new C27235i();
        addOnCompleteListener(executor, new OnCompleteListener<TResult>() { // from class: com.huawei.hmf.tasks.a.i.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.huawei.hmf.tasks.OnCompleteListener
            public final void onComplete(Task<TResult> task) {
                try {
                    Task task2 = (Task) continuation.then(task);
                    if (task2 == 0) {
                        c27235i.m109393a((Exception) new NullPointerException("Continuation returned null"));
                    } else {
                        task2.addOnCompleteListener(new OnCompleteListener<TContinuationResult>() { // from class: com.huawei.hmf.tasks.a.i.4.1
                            @Override // com.huawei.hmf.tasks.OnCompleteListener
                            public final void onComplete(Task<TContinuationResult> task3) {
                                if (task3.isSuccessful()) {
                                    c27235i.m109394a((C27235i) task3.getResult());
                                } else if (task3.isCanceled()) {
                                    c27235i.m109395a();
                                } else {
                                    c27235i.m109393a(task3.getException());
                                }
                            }
                        });
                    }
                } catch (Exception e11) {
                    c27235i.m109393a(e11);
                }
            }
        });
        return c27235i;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Exception getException() {
        Exception exc;
        synchronized (this.f102497a) {
            exc = this.f102501e;
        }
        return exc;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final TResult getResult() {
        TResult tresult;
        synchronized (this.f102497a) {
            try {
                if (this.f102501e != null) {
                    throw new RuntimeException(this.f102501e);
                }
                tresult = this.f102500d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <E extends Throwable> TResult getResultThrowException(Class<E> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f102497a) {
            if (cls != null) {
                try {
                    if (cls.isInstance(this.f102501e)) {
                        throw cls.cast(this.f102501e);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f102501e != null) {
                throw new RuntimeException(this.f102501e);
            }
            tresult = this.f102500d;
        }
        return tresult;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final boolean isCanceled() {
        return this.f102499c;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final boolean isComplete() {
        boolean z11;
        synchronized (this.f102497a) {
            z11 = this.f102498b;
        }
        return z11;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final boolean isSuccessful() {
        boolean z11;
        synchronized (this.f102497a) {
            try {
                z11 = this.f102498b && !isCanceled() && this.f102501e == null;
            } finally {
            }
        }
        return z11;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(Executor executor, final SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        final C27235i c27235i = new C27235i();
        addOnSuccessListener(executor, new OnSuccessListener<TResult>() { // from class: com.huawei.hmf.tasks.a.i.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(TResult tresult) {
                try {
                    Task taskThen = successContinuation.then(tresult);
                    if (taskThen == 0) {
                        c27235i.m109393a((Exception) new NullPointerException("SuccessContinuation returned null"));
                    } else {
                        taskThen.addOnCompleteListener(new OnCompleteListener<TContinuationResult>() { // from class: com.huawei.hmf.tasks.a.i.1.1
                            @Override // com.huawei.hmf.tasks.OnCompleteListener
                            public final void onComplete(Task<TContinuationResult> task) {
                                if (task.isSuccessful()) {
                                    c27235i.m109394a((C27235i) task.getResult());
                                } else if (task.isCanceled()) {
                                    c27235i.m109395a();
                                } else {
                                    c27235i.m109393a(task.getException());
                                }
                            }
                        });
                    }
                } catch (Exception e11) {
                    c27235i.m109393a(e11);
                }
            }
        });
        addOnFailureListener(new OnFailureListener() { // from class: com.huawei.hmf.tasks.a.i.2
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                c27235i.m109393a(exc);
            }
        });
        addOnCanceledListener(new OnCanceledListener() { // from class: com.huawei.hmf.tasks.a.i.3
            @Override // com.huawei.hmf.tasks.OnCanceledListener
            public final void onCanceled() {
                c27235i.m109395a();
            }
        });
        return c27235i;
    }

    /* renamed from: a */
    public final void m109394a(TResult tresult) {
        synchronized (this.f102497a) {
            try {
                if (!this.f102498b) {
                    this.f102498b = true;
                    this.f102500d = tresult;
                    this.f102497a.notifyAll();
                    m109392b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCanceledListener(Executor executor, OnCanceledListener onCanceledListener) {
        return m109391a((ExecuteResult) new C27228b(executor, onCanceledListener));
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCompleteListener(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        return m109391a((ExecuteResult) new C27230d(executor, onCompleteListener));
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnFailureListener(Executor executor, OnFailureListener onFailureListener) {
        return m109391a((ExecuteResult) new C27232f(executor, onFailureListener));
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnSuccessListener(Executor executor, OnSuccessListener<TResult> onSuccessListener) {
        return m109391a((ExecuteResult) new C27234h(executor, onSuccessListener));
    }

    /* renamed from: a */
    public final boolean m109395a() {
        synchronized (this.f102497a) {
            try {
                if (this.f102498b) {
                    return false;
                }
                this.f102498b = true;
                this.f102499c = true;
                this.f102497a.notifyAll();
                m109392b();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
