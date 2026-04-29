package com.huawei.hmf.tasks.p304a;

import android.os.Looper;
import com.huawei.hmf.tasks.Continuation;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hmf.tasks.TaskExecutors;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: com.huawei.hmf.tasks.a.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27236j {

    /* renamed from: com.huawei.hmf.tasks.a.j$a */
    public static class a<TResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TResult> {

        /* renamed from: a */
        public final CountDownLatch f102523a = new CountDownLatch(1);

        @Override // com.huawei.hmf.tasks.OnCanceledListener
        public final void onCanceled() {
            this.f102523a.countDown();
        }

        @Override // com.huawei.hmf.tasks.OnFailureListener
        public final void onFailure(Exception exc) {
            this.f102523a.countDown();
        }

        @Override // com.huawei.hmf.tasks.OnSuccessListener
        public final void onSuccess(TResult tresult) {
            this.f102523a.countDown();
        }
    }

    /* renamed from: a */
    public static <TResult> Task<TResult> m109396a(TResult tresult) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setResult(tresult);
        return taskCompletionSource.getTask();
    }

    /* renamed from: a */
    public static Task<List<Task<?>>> m109397a(final Collection<? extends Task<?>> collection) {
        return m109401c(collection).continueWith(new Continuation<Void, List<Task<?>>>() { // from class: com.huawei.hmf.tasks.a.j.2
            @Override // com.huawei.hmf.tasks.Continuation
            public final /* synthetic */ List<Task<?>> then(Task<Void> task) throws Exception {
                ArrayList arrayList = new ArrayList(collection.size());
                arrayList.addAll(collection);
                return arrayList;
            }
        });
    }

    /* renamed from: b */
    public static <TResult> Task<List<TResult>> m109400b(final Collection<? extends Task<?>> collection) {
        return (Task<List<TResult>>) m109401c(collection).continueWith(new Continuation<Void, List<TResult>>() { // from class: com.huawei.hmf.tasks.a.j.3
            @Override // com.huawei.hmf.tasks.Continuation
            public final /* synthetic */ Object then(Task<Void> task) throws Exception {
                ArrayList arrayList = new ArrayList();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Task) it.next()).getResult());
                }
                return arrayList;
            }
        });
    }

    /* renamed from: c */
    public static Task<Void> m109401c(Collection<? extends Task<?>> collection) {
        if (collection.isEmpty()) {
            return m109396a((Object) null);
        }
        Iterator<? extends Task<?>> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("task can not is null");
            }
        }
        C27235i c27235i = new C27235i();
        C27231e c27231e = new C27231e(collection.size(), c27235i);
        for (Task<?> task : collection) {
            task.addOnSuccessListener(TaskExecutors.immediate(), c27231e);
            task.addOnFailureListener(TaskExecutors.immediate(), c27231e);
            task.addOnCanceledListener(TaskExecutors.immediate(), c27231e);
        }
        return c27235i;
    }

    /* renamed from: a */
    public final <TResult> Task<TResult> m109402a(Executor executor, final Callable<TResult> callable) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            executor.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.j.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public final void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        taskCompletionSource.setResult(callable.call());
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Exception e11) {
                        taskCompletionSource.setException(e11);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            });
        } catch (Exception e11) {
            taskCompletionSource.setException(e11);
        }
        return taskCompletionSource.getTask();
    }

    /* renamed from: a */
    public static <TResult> TResult m109398a(Task<TResult> task) throws ExecutionException {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        throw new ExecutionException(task.getException());
    }

    /* renamed from: a */
    public static void m109399a(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException(str);
        }
    }
}
