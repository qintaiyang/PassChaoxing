package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.p304a.C27235i;
import com.huawei.hmf.tasks.p304a.C27236j;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Tasks {
    private static C27236j IMPL = new C27236j();

    public static Task<List<Task<?>>> allOf(Collection<? extends Task<?>> collection) {
        return C27236j.m109397a(collection);
    }

    public static <TResult> TResult await(Task<TResult> task) throws ExecutionException, InterruptedException {
        C27236j.m109399a("await must not be called on the UI thread");
        if (task.isComplete()) {
            return (TResult) C27236j.m109398a((Task) task);
        }
        C27236j.a aVar = new C27236j.a();
        task.addOnSuccessListener(aVar).addOnFailureListener(aVar);
        aVar.f102523a.await();
        return (TResult) C27236j.m109398a((Task) task);
    }

    public static <TResult> Task<TResult> callInBackground(Callable<TResult> callable) {
        return IMPL.m109402a(TaskExecutors.background(), callable);
    }

    public static Task<Void> join(Collection<? extends Task<?>> collection) {
        return C27236j.m109401c(collection);
    }

    public static <TResult> Task<List<TResult>> successOf(Collection<? extends Task<TResult>> collection) {
        return C27236j.m109400b(collection);
    }

    public static Task<List<Task<?>>> allOf(Task<?>... taskArr) {
        return C27236j.m109397a((Collection<? extends Task<?>>) Arrays.asList(taskArr));
    }

    public static <TResult> TResult await(Task<TResult> task, long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        C27236j.m109399a("await must not be called on the UI thread");
        if (!task.isComplete()) {
            C27236j.a aVar = new C27236j.a();
            task.addOnSuccessListener(aVar).addOnFailureListener(aVar);
            if (!aVar.f102523a.await(j11, timeUnit)) {
                throw new TimeoutException("Timed out waiting for Task");
            }
        }
        return (TResult) C27236j.m109398a((Task) task);
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable) {
        return IMPL.m109402a(TaskExecutors.immediate(), callable);
    }

    public static <TResult> Task<TResult> callInBackground(Executor executor, Callable<TResult> callable) {
        return IMPL.m109402a(executor, callable);
    }

    public static <TResult> Task<TResult> fromCanceled() {
        C27235i c27235i = new C27235i();
        c27235i.m109395a();
        return c27235i;
    }

    public static <TResult> Task<TResult> fromException(Exception exc) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setException(exc);
        return taskCompletionSource.getTask();
    }

    public static Task<Void> join(Task<?>... taskArr) {
        return C27236j.m109401c(Arrays.asList(taskArr));
    }

    public static <TResult> Task<List<TResult>> successOf(Task<?>... taskArr) {
        return C27236j.m109400b(Arrays.asList(taskArr));
    }

    public static <TResult> Task<TResult> fromResult(TResult tresult) {
        return C27236j.m109396a(tresult);
    }
}
