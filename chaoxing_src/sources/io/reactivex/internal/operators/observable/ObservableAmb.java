package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableAmb<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<? extends T>[] f130951a;

    /* renamed from: b */
    public final Iterable<? extends InterfaceC34344e0<? extends T>> f130952b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class AmbInnerObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T> {
        private static final long serialVersionUID = -1185974347409665484L;
        final InterfaceC34352g0<? super T> downstream;
        final int index;
        final C34604a<T> parent;
        boolean won;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.won) {
                this.downstream.onComplete();
            } else if (this.parent.m138290b(this.index)) {
                this.won = true;
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.won) {
                this.downstream.onError(th2);
            } else if (!this.parent.m138290b(this.index)) {
                C41128a.m166350Y(th2);
            } else {
                this.won = true;
                this.downstream.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.won) {
                this.downstream.onNext(t11);
            } else if (!this.parent.m138290b(this.index)) {
                get().dispose();
            } else {
                this.won = true;
                this.downstream.onNext(t11);
            }
        }

        public AmbInnerObserver(C34604a<T> c34604a, int i11, InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.parent = c34604a;
            this.index = i11;
            this.downstream = interfaceC34352g0;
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
    /* renamed from: io.reactivex.internal.operators.observable.ObservableAmb$a */
    public static final class C34604a<T> implements InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f130953a;

        /* renamed from: b */
        public final AmbInnerObserver<T>[] f130954b;

        /* renamed from: c */
        public final AtomicInteger f130955c = new AtomicInteger();

        /* renamed from: a */
        public void m138289a(InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr) {
            AmbInnerObserver<T>[] ambInnerObserverArr = this.f130954b;
            int length = ambInnerObserverArr.length;
            int i11 = 0;
            while (i11 < length) {
                int i12 = i11 + 1;
                ambInnerObserverArr[i11] = new AmbInnerObserver<>(this, i12, this.f130953a);
                i11 = i12;
            }
            this.f130955c.lazySet(0);
            this.f130953a.onSubscribe(this);
            for (int i13 = 0; i13 < length && this.f130955c.get() == 0; i13++) {
                interfaceC34344e0Arr[i13].subscribe(ambInnerObserverArr[i13]);
            }
        }

        /* renamed from: b */
        public boolean m138290b(int i11) {
            int i12 = this.f130955c.get();
            int i13 = 0;
            if (i12 != 0) {
                return i12 == i11;
            }
            if (!this.f130955c.compareAndSet(0, i11)) {
                return false;
            }
            AmbInnerObserver<T>[] ambInnerObserverArr = this.f130954b;
            int length = ambInnerObserverArr.length;
            while (i13 < length) {
                int i14 = i13 + 1;
                if (i14 != i11) {
                    ambInnerObserverArr[i13].dispose();
                }
                i13 = i14;
            }
            return true;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.f130955c.get() != -1) {
                this.f130955c.lazySet(-1);
                for (AmbInnerObserver<T> ambInnerObserver : this.f130954b) {
                    ambInnerObserver.dispose();
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130955c.get() == -1;
        }

        public C34604a(InterfaceC34352g0<? super T> interfaceC34352g0, int i11) {
            this.f130953a = interfaceC34352g0;
            this.f130954b = new AmbInnerObserver[i11];
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        int length;
        InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr = this.f130951a;
        if (interfaceC34344e0Arr == null) {
            interfaceC34344e0Arr = new InterfaceC34344e0[8];
            try {
                length = 0;
                for (InterfaceC34344e0<? extends T> interfaceC34344e0 : this.f130952b) {
                    if (interfaceC34344e0 == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), interfaceC34352g0);
                        return;
                    }
                    if (length == interfaceC34344e0Arr.length) {
                        InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr2 = new InterfaceC34344e0[(length >> 2) + length];
                        System.arraycopy(interfaceC34344e0Arr, 0, interfaceC34344e0Arr2, 0, length);
                        interfaceC34344e0Arr = interfaceC34344e0Arr2;
                    }
                    int i11 = length + 1;
                    interfaceC34344e0Arr[length] = interfaceC34344e0;
                    length = i11;
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                EmptyDisposable.error(th2, interfaceC34352g0);
                return;
            }
        } else {
            length = interfaceC34344e0Arr.length;
        }
        if (length == 0) {
            EmptyDisposable.complete(interfaceC34352g0);
        } else if (length == 1) {
            interfaceC34344e0Arr[0].subscribe(interfaceC34352g0);
        } else {
            new C34604a(interfaceC34352g0, length).m138289a(interfaceC34344e0Arr);
        }
    }

    public ObservableAmb(InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr, Iterable<? extends InterfaceC34344e0<? extends T>> iterable) {
        this.f130951a = interfaceC34344e0Arr;
        this.f130952b = iterable;
    }
}
