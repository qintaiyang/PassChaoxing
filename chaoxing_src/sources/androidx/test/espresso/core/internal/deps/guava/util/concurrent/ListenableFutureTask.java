package androidx.test.espresso.core.internal.deps.guava.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p1001uw.InterfaceFutureC40583a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ListenableFutureTask extends FutureTask implements InterfaceFutureC40583a {
    private final ExecutionList executionList;

    public ListenableFutureTask(Runnable runnable, Object obj) {
        super(runnable, obj);
        this.executionList = new ExecutionList();
    }

    public static ListenableFutureTask create(Runnable runnable, Object obj) {
        return new ListenableFutureTask(runnable, obj);
    }

    public static ListenableFutureTask create(Callable callable) {
        return new ListenableFutureTask(callable);
    }

    @Override // p1001uw.InterfaceFutureC40583a
    public void addListener(Runnable runnable, Executor executor) {
        this.executionList.add(runnable, executor);
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        this.executionList.execute();
    }

    public ListenableFutureTask(Callable callable) {
        super(callable);
        this.executionList = new ExecutionList();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public Object get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j11);
        if (nanos <= 2147483647999999999L) {
            return super.get(j11, timeUnit);
        }
        return super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
