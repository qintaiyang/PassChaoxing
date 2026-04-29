package androidx.test.core.app;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.test.internal.util.Checks;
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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ListFuture<V> implements InterfaceFutureC40583a<List<V>> {
    private final boolean mAllMustSucceed;

    @Nullable
    List<? extends InterfaceFutureC40583a<? extends V>> mFutures;

    @NonNull
    private final AtomicInteger mRemaining;

    @NonNull
    private final InterfaceFutureC40583a<List<V>> mResult = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver<List<V>>() { // from class: androidx.test.core.app.ListFuture.1
        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
        public Object attachCompleter(@NonNull CallbackToFutureAdapter.Completer<List<V>> completer) {
            Checks.checkState(ListFuture.this.mResultNotifier == null, "The result can only set once!");
            ListFuture.this.mResultNotifier = completer;
            return "ListFuture[" + String.valueOf(this) + "]";
        }
    });
    CallbackToFutureAdapter.Completer<List<V>> mResultNotifier;

    @Nullable
    List<V> mValues;

    @Nullable
    private static <V> V getUninterruptibly(@NonNull Future<V> future) throws ExecutionException {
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

    private static Executor directExecutor() {
        return DirectExecutor.INSTANCE;
    }

    private void init(@NonNull Executor listenerExecutor) {
        addListener(new Runnable() { // from class: androidx.test.core.app.ListFuture.2
            @Override // java.lang.Runnable
            public void run() {
                ListFuture listFuture = ListFuture.this;
                listFuture.mValues = null;
                listFuture.mFutures = null;
            }
        }, directExecutor());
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
            interfaceFutureC40583a.addListener(new Runnable() { // from class: androidx.test.core.app.ListFuture.3
                @Override // java.lang.Runnable
                public void run() {
                    ListFuture.this.setOneValue(i12, interfaceFutureC40583a);
                }
            }, listenerExecutor);
        }
    }

    @Override // p1001uw.InterfaceFutureC40583a
    public void addListener(@NonNull Runnable listener, @NonNull Executor executor) {
        this.mResult.addListener(listener, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        List<? extends InterfaceFutureC40583a<? extends V>> list = this.mFutures;
        if (list != null) {
            Iterator<? extends InterfaceFutureC40583a<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(mayInterruptIfRunning);
            }
        }
        return this.mResult.cancel(mayInterruptIfRunning);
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
            Checks.checkState(this.mAllMustSucceed, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        Checks.checkState(future.isDone(), "Tried to set value from future which is not done");
                        list.set(i11, getUninterruptibly(future));
                        int iDecrementAndGet = this.mRemaining.decrementAndGet();
                        Checks.checkState(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet == 0) {
                            List<V> list2 = this.mValues;
                            if (list2 != null) {
                                this.mResultNotifier.set(new ArrayList(list2));
                            } else {
                                Checks.checkState(isDone());
                            }
                        }
                    } catch (ExecutionException e11) {
                        if (this.mAllMustSucceed) {
                            this.mResultNotifier.setException(e11.getCause());
                        }
                        int iDecrementAndGet2 = this.mRemaining.decrementAndGet();
                        Checks.checkState(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet2 == 0) {
                            List<V> list3 = this.mValues;
                            if (list3 != null) {
                                completer = this.mResultNotifier;
                                arrayList = new ArrayList(list3);
                                completer.set(arrayList);
                                return;
                            }
                            Checks.checkState(isDone());
                        }
                    }
                } catch (CancellationException unused) {
                    if (this.mAllMustSucceed) {
                        cancel(false);
                    }
                    int iDecrementAndGet3 = this.mRemaining.decrementAndGet();
                    Checks.checkState(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet3 == 0) {
                        List<V> list4 = this.mValues;
                        if (list4 != null) {
                            completer = this.mResultNotifier;
                            arrayList = new ArrayList(list4);
                            completer.set(arrayList);
                            return;
                        }
                        Checks.checkState(isDone());
                    }
                }
            } catch (Error e12) {
                this.mResultNotifier.setException(e12);
                int iDecrementAndGet4 = this.mRemaining.decrementAndGet();
                Checks.checkState(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet4 == 0) {
                    List<V> list5 = this.mValues;
                    if (list5 != null) {
                        completer = this.mResultNotifier;
                        arrayList = new ArrayList(list5);
                        completer.set(arrayList);
                        return;
                    }
                    Checks.checkState(isDone());
                }
            } catch (RuntimeException e13) {
                if (this.mAllMustSucceed) {
                    this.mResultNotifier.setException(e13);
                }
                int iDecrementAndGet5 = this.mRemaining.decrementAndGet();
                Checks.checkState(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List<V> list6 = this.mValues;
                    if (list6 != null) {
                        completer = this.mResultNotifier;
                        arrayList = new ArrayList(list6);
                        completer.set(arrayList);
                        return;
                    }
                    Checks.checkState(isDone());
                }
            }
        } catch (Throwable th2) {
            int iDecrementAndGet6 = this.mRemaining.decrementAndGet();
            Checks.checkState(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List<V> list7 = this.mValues;
                if (list7 != null) {
                    this.mResultNotifier.set(new ArrayList(list7));
                } else {
                    Checks.checkState(isDone());
                }
            }
            throw th2;
        }
    }

    public ListFuture(@NonNull List<? extends InterfaceFutureC40583a<? extends V>> futures, boolean allMustSucceed, @NonNull Executor listenerExecutor) {
        this.mFutures = (List) Checks.checkNotNull(futures);
        this.mValues = new ArrayList(futures.size());
        this.mAllMustSucceed = allMustSucceed;
        this.mRemaining = new AtomicInteger(futures.size());
        init(listenerExecutor);
    }

    @Override // java.util.concurrent.Future
    @Nullable
    public List<V> get() throws ExecutionException, InterruptedException {
        callAllGets();
        return this.mResult.get();
    }

    @Override // java.util.concurrent.Future
    public List<V> get(long timeout, @NonNull TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.mResult.get(timeout, unit);
    }
}
