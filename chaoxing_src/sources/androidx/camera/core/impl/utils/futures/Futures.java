package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.arch.core.util.Function;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.ImmediateFuture;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import p1001uw.InterfaceFutureC40583a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Futures {
    private static final Function<?, ?> IDENTITY_FUNCTION = new Function<Object, Object>() { // from class: androidx.camera.core.impl.utils.futures.Futures.2
        @Override // androidx.arch.core.util.Function
        public Object apply(Object obj) {
            return obj;
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CallbackListener<V> implements Runnable {
        final FutureCallback<? super V> mCallback;
        final Future<V> mFuture;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.mCallback.onSuccess(Futures.getDone(this.mFuture));
            } catch (Error e11) {
                e = e11;
                this.mCallback.onFailure(e);
            } catch (RuntimeException e12) {
                e = e12;
                this.mCallback.onFailure(e);
            } catch (ExecutionException e13) {
                Throwable cause = e13.getCause();
                if (cause == null) {
                    this.mCallback.onFailure(e13);
                } else {
                    this.mCallback.onFailure(cause);
                }
            }
        }

        public String toString() {
            return CallbackListener.class.getSimpleName() + "," + this.mCallback;
        }

        public CallbackListener(Future<V> future, FutureCallback<? super V> futureCallback) {
            this.mFuture = future;
            this.mCallback = futureCallback;
        }
    }

    @Nullable
    public static <V> V getUninterruptibly(@NonNull Future<V> future) throws ExecutionException {
        V v11;
        boolean z11 = false;
        while (true) {
            try {
                v11 = future.get();
                break;
            } catch (InterruptedException unused) {
                z11 = true;
            } catch (Throwable th2) {
                if (z11) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        return v11;
    }

    public static <I, O> void propagateTransform(@NonNull InterfaceFutureC40583a<I> interfaceFutureC40583a, @NonNull Function<? super I, ? extends O> function, @NonNull CallbackToFutureAdapter.Completer<O> completer, @NonNull Executor executor) {
        propagateTransform(true, interfaceFutureC40583a, function, completer, executor);
    }

    /* renamed from: a */
    public static /* synthetic */ Object m1346a(InterfaceFutureC40583a interfaceFutureC40583a, CallbackToFutureAdapter.Completer completer) {
        propagateTransform(false, interfaceFutureC40583a, IDENTITY_FUNCTION, completer, CameraXExecutors.directExecutor());
        return "nonCancellationPropagating[" + interfaceFutureC40583a + "]";
    }

    @NonNull
    public static <V> InterfaceFutureC40583a<List<V>> allAsList(@NonNull Collection<? extends InterfaceFutureC40583a<? extends V>> collection) {
        return new ListFuture(new ArrayList(collection), true, CameraXExecutors.directExecutor());
    }

    @NonNull
    public static <V> InterfaceFutureC40583a<V> immediateFailedFuture(@NonNull Throwable th2) {
        return new ImmediateFuture.ImmediateFailedFuture(th2);
    }

    @NonNull
    public static <V> ScheduledFuture<V> immediateFailedScheduledFuture(@NonNull Throwable th2) {
        return new ImmediateFuture.ImmediateFailedScheduledFuture(th2);
    }

    @NonNull
    public static <V> InterfaceFutureC40583a<V> immediateFuture(@Nullable V v11) {
        return v11 == null ? ImmediateFuture.nullFuture() : new ImmediateFuture.ImmediateSuccessfulFuture(v11);
    }

    public static <V> void propagate(@NonNull InterfaceFutureC40583a<V> interfaceFutureC40583a, @NonNull CallbackToFutureAdapter.Completer<V> completer) {
        propagateTransform(interfaceFutureC40583a, IDENTITY_FUNCTION, completer, CameraXExecutors.directExecutor());
    }

    private static <I, O> void propagateTransform(boolean z11, @NonNull final InterfaceFutureC40583a<I> interfaceFutureC40583a, @NonNull final Function<? super I, ? extends O> function, @NonNull final CallbackToFutureAdapter.Completer<O> completer, @NonNull Executor executor) {
        Preconditions.checkNotNull(interfaceFutureC40583a);
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(completer);
        Preconditions.checkNotNull(executor);
        addCallback(interfaceFutureC40583a, new FutureCallback<I>() { // from class: androidx.camera.core.impl.utils.futures.Futures.3
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onFailure(@NonNull Throwable th2) {
                completer.setException(th2);
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onSuccess(@Nullable I i11) {
                try {
                    completer.set(function.apply(i11));
                } catch (Throwable th2) {
                    completer.setException(th2);
                }
            }
        }, executor);
        if (z11) {
            completer.addCancellationListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.Futures.4
                @Override // java.lang.Runnable
                public void run() {
                    interfaceFutureC40583a.cancel(true);
                }
            }, CameraXExecutors.directExecutor());
        }
    }

    @NonNull
    public static <V> InterfaceFutureC40583a<List<V>> successfulAsList(@NonNull Collection<? extends InterfaceFutureC40583a<? extends V>> collection) {
        return new ListFuture(new ArrayList(collection), false, CameraXExecutors.directExecutor());
    }

    @NonNull
    public static <I, O> InterfaceFutureC40583a<O> transformAsync(@NonNull InterfaceFutureC40583a<I> interfaceFutureC40583a, @NonNull AsyncFunction<? super I, ? extends O> asyncFunction, @NonNull Executor executor) {
        ChainingListenableFuture chainingListenableFuture = new ChainingListenableFuture(asyncFunction, interfaceFutureC40583a);
        interfaceFutureC40583a.addListener(chainingListenableFuture, executor);
        return chainingListenableFuture;
    }

    private Futures() {
    }

    public static <V> void addCallback(@NonNull InterfaceFutureC40583a<V> interfaceFutureC40583a, @NonNull FutureCallback<? super V> futureCallback, @NonNull Executor executor) {
        Preconditions.checkNotNull(futureCallback);
        interfaceFutureC40583a.addListener(new CallbackListener(interfaceFutureC40583a, futureCallback), executor);
    }

    @Nullable
    public static <V> V getDone(@NonNull Future<V> future) throws ExecutionException {
        Preconditions.checkState(future.isDone(), "Future was expected to be done, " + future);
        return (V) getUninterruptibly(future);
    }

    @NonNull
    public static <V> InterfaceFutureC40583a<V> nonCancellationPropagating(@NonNull final InterfaceFutureC40583a<V> interfaceFutureC40583a) {
        Preconditions.checkNotNull(interfaceFutureC40583a);
        if (interfaceFutureC40583a.isDone()) {
            return interfaceFutureC40583a;
        }
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.impl.utils.futures.a
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return Futures.m1346a(interfaceFutureC40583a, completer);
            }
        });
    }

    @NonNull
    public static <I, O> InterfaceFutureC40583a<O> transform(@NonNull InterfaceFutureC40583a<I> interfaceFutureC40583a, @NonNull final Function<? super I, ? extends O> function, @NonNull Executor executor) {
        Preconditions.checkNotNull(function);
        return transformAsync(interfaceFutureC40583a, new AsyncFunction<I, O>() { // from class: androidx.camera.core.impl.utils.futures.Futures.1
            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            @NonNull
            public InterfaceFutureC40583a<O> apply(I i11) {
                return Futures.immediateFuture(function.apply(i11));
            }
        }, executor);
    }
}
