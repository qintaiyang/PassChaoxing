package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableZip<T, R> extends AbstractC34882z<R> {

    /* renamed from: a */
    public final InterfaceC34344e0<? extends T>[] f131209a;

    /* renamed from: b */
    public final Iterable<? extends InterfaceC34344e0<? extends T>> f131210b;

    /* renamed from: c */
    public final InterfaceC39440o<? super Object[], ? extends R> f131211c;

    /* renamed from: d */
    public final int f131212d;

    /* renamed from: e */
    public final boolean f131213e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ZipCoordinator<T, R> extends AtomicInteger implements InterfaceC34340b {
        private static final long serialVersionUID = 2983708048395377667L;
        volatile boolean cancelled;
        final boolean delayError;
        final InterfaceC34352g0<? super R> downstream;
        final C34651a<T, R>[] observers;
        final T[] row;
        final InterfaceC39440o<? super Object[], ? extends R> zipper;

        public void cancelSources() {
            for (C34651a<T, R> c34651a : this.observers) {
                c34651a.m138343a();
            }
        }

        public boolean checkTerminated(boolean z11, boolean z12, InterfaceC34352g0<? super R> interfaceC34352g0, boolean z13, C34651a<?, ?> c34651a) {
            if (this.cancelled) {
                cancel();
                return true;
            }
            if (!z11) {
                return false;
            }
            if (z13) {
                if (!z12) {
                    return false;
                }
                Throwable th2 = c34651a.f131217d;
                this.cancelled = true;
                cancel();
                if (th2 != null) {
                    interfaceC34352g0.onError(th2);
                } else {
                    interfaceC34352g0.onComplete();
                }
                return true;
            }
            Throwable th3 = c34651a.f131217d;
            if (th3 != null) {
                this.cancelled = true;
                cancel();
                interfaceC34352g0.onError(th3);
                return true;
            }
            if (!z12) {
                return false;
            }
            this.cancelled = true;
            cancel();
            interfaceC34352g0.onComplete();
            return true;
        }

        public void clear() {
            for (C34651a<T, R> c34651a : this.observers) {
                c34651a.f131215b.clear();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelSources();
            if (getAndIncrement() == 0) {
                clear();
            }
        }

        public void drain() {
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            C34651a<T, R>[] c34651aArr = this.observers;
            InterfaceC34352g0<? super R> interfaceC34352g0 = this.downstream;
            T[] tArr = this.row;
            boolean z11 = this.delayError;
            int iAddAndGet = 1;
            while (true) {
                int i11 = 0;
                int i12 = 0;
                for (C34651a<T, R> c34651a : c34651aArr) {
                    if (tArr[i12] == null) {
                        boolean z12 = c34651a.f131216c;
                        T tPoll = c34651a.f131215b.poll();
                        boolean z13 = tPoll == null;
                        if (checkTerminated(z12, z13, interfaceC34352g0, z11, c34651a)) {
                            return;
                        }
                        if (z13) {
                            i11++;
                        } else {
                            tArr[i12] = tPoll;
                        }
                    } else if (c34651a.f131216c && !z11 && (th2 = c34651a.f131217d) != null) {
                        this.cancelled = true;
                        cancel();
                        interfaceC34352g0.onError(th2);
                        return;
                    }
                    i12++;
                }
                if (i11 != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        interfaceC34352g0.onNext((Object) C34394a.m138170g(this.zipper.apply(tArr.clone()), "The zipper returned a null value"));
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        cancel();
                        interfaceC34352g0.onError(th3);
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr, int i11) {
            C34651a<T, R>[] c34651aArr = this.observers;
            int length = c34651aArr.length;
            for (int i12 = 0; i12 < length; i12++) {
                c34651aArr[i12] = new C34651a<>(this, i11);
            }
            lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i13 = 0; i13 < length && !this.cancelled; i13++) {
                interfaceC34344e0Arr[i13].subscribe(c34651aArr[i13]);
            }
        }

        public ZipCoordinator(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11, boolean z11) {
            this.downstream = interfaceC34352g0;
            this.zipper = interfaceC39440o;
            this.observers = new C34651a[i11];
            this.row = (T[]) new Object[i11];
            this.delayError = z11;
        }

        public void cancel() {
            clear();
            cancelSources();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableZip$a */
    public static final class C34651a<T, R> implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final ZipCoordinator<T, R> f131214a;

        /* renamed from: b */
        public final C34772a<T> f131215b;

        /* renamed from: c */
        public volatile boolean f131216c;

        /* renamed from: d */
        public Throwable f131217d;

        /* renamed from: e */
        public final AtomicReference<InterfaceC34340b> f131218e = new AtomicReference<>();

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131216c = true;
            this.f131214a.drain();
        }

        /* renamed from: a */
        public void m138343a() {
            DisposableHelper.dispose(this.f131218e);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131217d = th2;
            this.f131216c = true;
            this.f131214a.drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131215b.offer(t11);
            this.f131214a.drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.f131218e, interfaceC34340b);
        }

        public C34651a(ZipCoordinator<T, R> zipCoordinator, int i11) {
            this.f131214a = zipCoordinator;
            this.f131215b = new C34772a<>(i11);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        int length;
        InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr = this.f131209a;
        if (interfaceC34344e0Arr == null) {
            interfaceC34344e0Arr = new InterfaceC34344e0[8];
            length = 0;
            for (InterfaceC34344e0<? extends T> interfaceC34344e0 : this.f131210b) {
                if (length == interfaceC34344e0Arr.length) {
                    InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr2 = new InterfaceC34344e0[(length >> 2) + length];
                    System.arraycopy(interfaceC34344e0Arr, 0, interfaceC34344e0Arr2, 0, length);
                    interfaceC34344e0Arr = interfaceC34344e0Arr2;
                }
                interfaceC34344e0Arr[length] = interfaceC34344e0;
                length++;
            }
        } else {
            length = interfaceC34344e0Arr.length;
        }
        if (length == 0) {
            EmptyDisposable.complete(interfaceC34352g0);
        } else {
            new ZipCoordinator(interfaceC34352g0, this.f131211c, length, this.f131213e).subscribe(interfaceC34344e0Arr, this.f131212d);
        }
    }

    public ObservableZip(InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr, Iterable<? extends InterfaceC34344e0<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11, boolean z11) {
        this.f131209a = interfaceC34344e0Arr;
        this.f131210b = iterable;
        this.f131211c = interfaceC39440o;
        this.f131212d = i11;
        this.f131213e = z11;
    }
}
