package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import p1001uw.InterfaceFutureC40583a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ListFuture<V> implements InterfaceFutureC40583a<List<V>> {
    private final boolean mAllMustSucceed;

    @Nullable
    List<? extends InterfaceFutureC40583a<? extends V>> mFutures;

    @NonNull
    private final AtomicInteger mRemaining;

    @NonNull
    private final InterfaceFutureC40583a<List<V>> mResult = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver<List<V>>() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.1
        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
        public Object attachCompleter(@NonNull CallbackToFutureAdapter.Completer<List<V>> completer) {
            Preconditions.checkState(ListFuture.this.mResultNotifier == null, "The result can only set once!");
            ListFuture.this.mResultNotifier = completer;
            return "ListFuture[" + this + "]";
        }
    });
    CallbackToFutureAdapter.Completer<List<V>> mResultNotifier;

    @Nullable
    List<V> mValues;

    private void callAllGets() throws InterruptedException {
        List<? extends InterfaceFutureC40583a<? extends V>> list = this.mFutures;
        if (list == null || isDone()) {
            return;
        }
        for (InterfaceFutureC40583a<? extends V> interfaceFutureC40583a : list) {
            while (!interfaceFutureC40583a.isDone()) {
                try {
                    interfaceFutureC40583a.get();
                } catch (Error e11) {
                    throw e11;
                } catch (InterruptedException e12) {
                    throw e12;
                } catch (Throwable unused) {
                    if (this.mAllMustSucceed) {
                        return;
                    }
                }
            }
        }
    }

    private void init(@NonNull Executor executor) {
        addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.2
            @Override // java.lang.Runnable
            public void run() {
                ListFuture listFuture = ListFuture.this;
                listFuture.mValues = null;
                listFuture.mFutures = null;
            }
        }, CameraXExecutors.directExecutor());
        if (this.mFutures.isEmpty()) {
            this.mResultNotifier.set(new ArrayList(this.mValues));
            return;
        }
        for (int i11 = 0; i11 < this.mFutures.size(); i11++) {
            this.mValues.add(null);
        }
        List<? extends InterfaceFutureC40583a<? extends V>> list = this.mFutures;
        for (final int i12 = 0; i12 < list.size(); i12++) {
            final InterfaceFutureC40583a<? extends V> interfaceFutureC40583a = list.get(i12);
            interfaceFutureC40583a.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.3
                @Override // java.lang.Runnable
                public void run() {
                    ListFuture.this.setOneValue(i12, interfaceFutureC40583a);
                }
            }, executor);
        }
    }

    @Override // p1001uw.InterfaceFutureC40583a
    public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
        this.mResult.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        List<? extends InterfaceFutureC40583a<? extends V>> list = this.mFutures;
        if (list != null) {
            Iterator<? extends InterfaceFutureC40583a<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z11);
            }
        }
        return this.mResult.cancel(z11);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.mResult.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.mResult.isDone();
    }

    public void setOneValue(int i11, @NonNull Future<? extends V> future) {
        CallbackToFutureAdapter.Completer<List<V>> completer;
        ArrayList arrayList;
        List<V> list = this.mValues;
        if (isDone() || list == null) {
            Preconditions.checkState(this.mAllMustSucceed, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        Preconditions.checkState(future.isDone(), "Tried to set value from future which is not done");
                        list.set(i11, Futures.getUninterruptibly(future));
                        int iDecrementAndGet = this.mRemaining.decrementAndGet();
                        Preconditions.checkState(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet == 0) {
                            List<V> list2 = this.mValues;
                            if (list2 != null) {
                                this.mResultNotifier.set(new ArrayList(list2));
                            } else {
                                Preconditions.checkState(isDone());
                            }
                        }
                    } catch (ExecutionException e11) {
                        if (this.mAllMustSucceed) {
                            this.mResultNotifier.setException(e11.getCause());
                        }
                        int iDecrementAndGet2 = this.mRemaining.decrementAndGet();
                        Preconditions.checkState(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet2 == 0) {
                            List<V> list3 = this.mValues;
                            if (list3 != null) {
                                completer = this.mResultNotifier;
                                arrayList = new ArrayList(list3);
                                completer.set(arrayList);
                                return;
                            }
                            Preconditions.checkState(isDone());
                        }
                    }
                } catch (CancellationException unused) {
                    if (this.mAllMustSucceed) {
                        cancel(false);
                    }
                    int iDecrementAndGet3 = this.mRemaining.decrementAndGet();
                    Preconditions.checkState(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet3 == 0) {
                        List<V> list4 = this.mValues;
                        if (list4 != null) {
                            completer = this.mResultNotifier;
                            arrayList = new ArrayList(list4);
                            completer.set(arrayList);
                            return;
                        }
                        Preconditions.checkState(isDone());
                    }
                }
            } catch (Error e12) {
                this.mResultNotifier.setException(e12);
                int iDecrementAndGet4 = this.mRemaining.decrementAndGet();
                Preconditions.checkState(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet4 == 0) {
                    List<V> list5 = this.mValues;
                    if (list5 != null) {
                        completer = this.mResultNotifier;
                        arrayList = new ArrayList(list5);
                        completer.set(arrayList);
                        return;
                    }
                    Preconditions.checkState(isDone());
                }
            } catch (RuntimeException e13) {
                if (this.mAllMustSucceed) {
                    this.mResultNotifier.setException(e13);
                }
                int iDecrementAndGet5 = this.mRemaining.decrementAndGet();
                Preconditions.checkState(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List<V> list6 = this.mValues;
                    if (list6 != null) {
                        completer = this.mResultNotifier;
                        arrayList = new ArrayList(list6);
                        completer.set(arrayList);
                        return;
                    }
                    Preconditions.checkState(isDone());
                }
            }
        } catch (Throwable th2) {
            int iDecrementAndGet6 = this.mRemaining.decrementAndGet();
            Preconditions.checkState(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List<V> list7 = this.mValues;
                if (list7 != null) {
                    this.mResultNotifier.set(new ArrayList(list7));
                } else {
                    Preconditions.checkState(isDone());
                }
            }
            throw th2;
        }
    }

    public ListFuture(@NonNull List<? extends InterfaceFutureC40583a<? extends V>> list, boolean z11, @NonNull Executor executor) {
        this.mFutures = (List) Preconditions.checkNotNull(list);
        this.mValues = new ArrayList(list.size());
        this.mAllMustSucceed = z11;
        this.mRemaining = new AtomicInteger(list.size());
        init(executor);
    }

    @Override // java.util.concurrent.Future
    @Nullable
    public List<V> get() throws ExecutionException, InterruptedException {
        callAllGets();
        return this.mResult.get();
    }

    @Override // java.util.concurrent.Future
    public List<V> get(long j11, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.mResult.get(j11, timeUnit);
    }
}
