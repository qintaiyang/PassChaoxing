package androidx.test.espresso;

import androidx.test.espresso.core.internal.deps.guava.base.MoreObjects;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.util.concurrent.MoreExecutors;
import androidx.test.espresso.remote.NoRemoteEspressoInstanceException;
import com.chaoxing.mobile.chat.widget.C10256w;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import p1001uw.InterfaceFutureC40583a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class InteractionResultsHandler {
    private static final int LOCAL_OR_REMOTE_ERROR_PRIORITY = Integer.MAX_VALUE;
    private static final String TAG = "InteractionResultsHandl";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ExecutionResult<T> {
        private final Throwable failure;
        private final boolean priority;
        private final T result;
        private final boolean success;

        public static <T> ExecutionResult<T> error(Throwable th2) {
            return error(th2, false);
        }

        public static <T> ExecutionResult<T> error(Throwable th2, boolean z11) {
            return new ExecutionResult<>(null, false, th2, z11);
        }

        public static <T> ExecutionResult<T> success(T t11) {
            return new ExecutionResult<>(t11, true, null, true);
        }

        public Throwable getFailure() {
            Preconditions.checkState(!this.success);
            return this.failure;
        }

        public T getResult() {
            Preconditions.checkState(this.success);
            return this.result;
        }

        public boolean isPriority() {
            return this.priority;
        }

        public boolean isSuccess() {
            return this.success;
        }

        private ExecutionResult(T t11, boolean z11, Throwable th2, boolean z12) {
            this.result = t11;
            this.success = z11;
            this.failure = th2;
            this.priority = z12;
        }

        public String toString() {
            return MoreObjects.toStringHelper(this).omitNullValues().add("priority", this.priority).add("success", this.success).add("result", this.result).add(C10256w.f34831j, this.failure).toString();
        }
    }

    public static <T> T gatherAnyResult(List<InterfaceFutureC40583a<T>> list) {
        return (T) gatherAnyResult(list, MoreExecutors.directExecutor());
    }

    public static <T> T gatherAnyResult(List<InterfaceFutureC40583a<T>> list, Executor executor) {
        Preconditions.checkNotNull(list);
        Preconditions.checkState(!list.isEmpty());
        int size = list.size();
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(size);
        for (final InterfaceFutureC40583a<T> interfaceFutureC40583a : list) {
            interfaceFutureC40583a.addListener(new Runnable() { // from class: androidx.test.espresso.InteractionResultsHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    if (interfaceFutureC40583a.isCancelled()) {
                        return;
                    }
                    linkedBlockingQueue.offer(InteractionResultsHandler.adaptResult(interfaceFutureC40583a));
                }
            }, executor);
        }
        ExecutionResult executionResultPickResult = null;
        while (size != 0) {
            if (executionResultPickResult != null) {
                try {
                    try {
                        if (executionResultPickResult.isPriority()) {
                            break;
                        }
                    } catch (InterruptedException e11) {
                        throw new RuntimeException("Interrupted while interacting", e11);
                    }
                } catch (Throwable th2) {
                    Iterator<InterfaceFutureC40583a<T>> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().cancel(true);
                    }
                    throw th2;
                }
            }
            size--;
            executionResultPickResult = pickResult(executionResultPickResult, (ExecutionResult) linkedBlockingQueue.take());
        }
        T t11 = (T) finalResult(executionResultPickResult);
        Iterator<InterfaceFutureC40583a<T>> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next().cancel(true);
        }
        return t11;
    }

    private static int getPriority(Throwable th2) {
        if (th2 == null) {
            return Integer.MIN_VALUE;
        }
        if (!(th2 instanceof ExecutionException)) {
            return -2147483647;
        }
        if (th2.getCause() instanceof NoRemoteEspressoInstanceException) {
            return 0;
        }
        return th2.getCause() instanceof NoActivityResumedException ? 1 : Integer.MAX_VALUE;
    }

    private static <T> ExecutionResult<T> pickResult(ExecutionResult<T> executionResult, ExecutionResult<T> executionResult2) {
        return executionResult2 == null ? executionResult : (executionResult != null && (executionResult.isSuccess() || (!executionResult2.isSuccess() && getPriority(executionResult.getFailure()) > getPriority(executionResult2.getFailure())))) ? executionResult : executionResult2;
    }

    private InteractionResultsHandler() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> ExecutionResult<T> adaptResult(Future<T> future) {
        boolean z11;
        try {
            Preconditions.checkState(future.isDone());
            return ExecutionResult.success(future.get());
        } catch (Error e11) {
            return ExecutionResult.error(e11);
        } catch (InterruptedException e12) {
            return ExecutionResult.error(e12);
        } catch (RuntimeException e13) {
            return ExecutionResult.error(e13);
        } catch (ExecutionException e14) {
            if (getPriority(e14) == Integer.MAX_VALUE) {
                z11 = true;
            } else {
                z11 = false;
            }
            return ExecutionResult.error(e14, z11);
        }
    }

    private static <T> T finalResult(ExecutionResult<T> executionResult) {
        if (executionResult.isSuccess()) {
            return executionResult.getResult();
        }
        Throwable failure = executionResult.getFailure();
        if (failure instanceof ExecutionException) {
            Throwable cause = failure.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unknown error during interactions", executionResult.getFailure());
            }
            throw ((RuntimeException) cause);
        }
        if (failure instanceof InterruptedException) {
            throw new IllegalStateException("Interrupted while interacting remotely", failure);
        }
        throw new RuntimeException("Error interacting remotely", failure);
    }
}
