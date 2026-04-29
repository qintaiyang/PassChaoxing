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
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableCombineLatest<T, R> extends AbstractC34882z<R> {

    /* renamed from: a */
    public final InterfaceC34344e0<? extends T>[] f130981a;

    /* renamed from: b */
    public final Iterable<? extends InterfaceC34344e0<? extends T>> f130982b;

    /* renamed from: c */
    public final InterfaceC39440o<? super Object[], ? extends R> f130983c;

    /* renamed from: d */
    public final int f130984d;

    /* renamed from: e */
    public final boolean f130985e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CombinerObserver<T, R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T> {
        private static final long serialVersionUID = -4823716997131257941L;
        final int index;
        final LatestCoordinator<T, R> parent;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.parent.innerError(this.index, th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.parent.innerNext(this.index, t11);
        }

        public CombinerObserver(LatestCoordinator<T, R> latestCoordinator, int i11) {
            this.parent = latestCoordinator;
            this.index = i11;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LatestCoordinator<T, R> extends AtomicInteger implements InterfaceC34340b {
        private static final long serialVersionUID = 8567835998786448817L;
        int active;
        volatile boolean cancelled;
        final InterfaceC39440o<? super Object[], ? extends R> combiner;
        int complete;
        final boolean delayError;
        volatile boolean done;
        final InterfaceC34352g0<? super R> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        Object[] latest;
        final CombinerObserver<T, R>[] observers;
        final C34772a<Object[]> queue;

        public void clear(C34772a<?> c34772a) {
            synchronized (this) {
                this.latest = null;
            }
            c34772a.clear();
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x001b A[Catch: all -> 0x0007, TryCatch #0 {all -> 0x0007, blocks: (B:3:0x0001, B:5:0x0005, B:9:0x0009, B:14:0x0013, B:17:0x001d, B:16:0x001b), top: B:24:0x0001 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void innerComplete(int i11) {
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    if (objArr == null) {
                        return;
                    }
                    boolean z11 = objArr[i11] == null;
                    if (!z11) {
                        int i12 = this.complete + 1;
                        this.complete = i12;
                        if (i12 == objArr.length) {
                            this.done = true;
                        }
                    }
                    if (z11) {
                        cancelSources();
                    }
                    drain();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void innerNext(int i11, T t11) {
            boolean z11;
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    if (objArr == null) {
                        return;
                    }
                    Object obj = objArr[i11];
                    int i12 = this.active;
                    if (obj == null) {
                        i12++;
                        this.active = i12;
                    }
                    objArr[i11] = t11;
                    if (i12 == objArr.length) {
                        this.queue.offer(objArr.clone());
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        drain();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void cancelSources() {
            for (CombinerObserver<T, R> combinerObserver : this.observers) {
                combinerObserver.dispose();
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
                clear(this.queue);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0027 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:7:0x000e, B:9:0x0012, B:13:0x0016, B:18:0x001f, B:21:0x0029, B:20:0x0027), top: B:31:0x000e }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void innerError(int i11, Throwable th2) {
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            boolean z11 = true;
            if (this.delayError) {
                synchronized (this) {
                    try {
                        Object[] objArr = this.latest;
                        if (objArr == null) {
                            return;
                        }
                        boolean z12 = objArr[i11] == null;
                        if (!z12) {
                            int i12 = this.complete + 1;
                            this.complete = i12;
                            if (i12 == objArr.length) {
                                this.done = true;
                            }
                            z11 = z12;
                        }
                    } finally {
                    }
                }
            }
            if (z11) {
                cancelSources();
            }
            drain();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr) {
            CombinerObserver<T, R>[] combinerObserverArr = this.observers;
            int length = combinerObserverArr.length;
            this.downstream.onSubscribe(this);
            for (int i11 = 0; i11 < length && !this.done && !this.cancelled; i11++) {
                interfaceC34344e0Arr[i11].subscribe(combinerObserverArr[i11]);
            }
        }

        public LatestCoordinator(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11, int i12, boolean z11) {
            this.downstream = interfaceC34352g0;
            this.combiner = interfaceC39440o;
            this.delayError = z11;
            this.latest = new Object[i11];
            CombinerObserver<T, R>[] combinerObserverArr = new CombinerObserver[i11];
            for (int i13 = 0; i13 < i11; i13++) {
                combinerObserverArr[i13] = new CombinerObserver<>(this, i13);
            }
            this.observers = combinerObserverArr;
            this.queue = new C34772a<>(i12);
        }

        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                C34772a<Object[]> c34772a = this.queue;
                InterfaceC34352g0<? super R> interfaceC34352g0 = this.downstream;
                boolean z12 = this.delayError;
                int iAddAndGet = 1;
                while (!this.cancelled) {
                    if (!z12 && this.errors.get() != null) {
                        cancelSources();
                        clear(c34772a);
                        interfaceC34352g0.onError(this.errors.terminate());
                        return;
                    }
                    boolean z13 = this.done;
                    Object[] objArrPoll = c34772a.poll();
                    if (objArrPoll == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z13 && z11) {
                        clear(c34772a);
                        Throwable thTerminate = this.errors.terminate();
                        if (thTerminate == null) {
                            interfaceC34352g0.onComplete();
                            return;
                        } else {
                            interfaceC34352g0.onError(thTerminate);
                            return;
                        }
                    }
                    if (z11) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        try {
                            interfaceC34352g0.onNext((Object) C34394a.m138170g(this.combiner.apply(objArrPoll), "The combiner returned a null value"));
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            this.errors.addThrowable(th2);
                            cancelSources();
                            clear(c34772a);
                            interfaceC34352g0.onError(this.errors.terminate());
                            return;
                        }
                    }
                }
                clear(c34772a);
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        int length;
        InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr = this.f130981a;
        if (interfaceC34344e0Arr == null) {
            interfaceC34344e0Arr = new InterfaceC34344e0[8];
            length = 0;
            for (InterfaceC34344e0<? extends T> interfaceC34344e0 : this.f130982b) {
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
        int i11 = length;
        if (i11 == 0) {
            EmptyDisposable.complete(interfaceC34352g0);
        } else {
            new LatestCoordinator(interfaceC34352g0, this.f130983c, i11, this.f130984d, this.f130985e).subscribe(interfaceC34344e0Arr);
        }
    }

    public ObservableCombineLatest(InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr, Iterable<? extends InterfaceC34344e0<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11, boolean z11) {
        this.f130981a = interfaceC34344e0Arr;
        this.f130982b = iterable;
        this.f130983c = interfaceC39440o;
        this.f130984d = i11;
        this.f130985e = z11;
    }
}
