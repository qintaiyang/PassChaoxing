package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C34811g;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableWithLatestFromMany<T, R> extends AbstractC34652a<T, R> {

    /* renamed from: b */
    @InterfaceC38910f
    public final InterfaceC34344e0<?>[] f131205b;

    /* renamed from: c */
    @InterfaceC38910f
    public final Iterable<? extends InterfaceC34344e0<?>> f131206c;

    /* renamed from: d */
    @InterfaceC38909e
    public final InterfaceC39440o<? super Object[], R> f131207d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithLatestFromObserver<T, R> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = 1577321883966341961L;
        final InterfaceC39440o<? super Object[], R> combiner;
        volatile boolean done;
        final InterfaceC34352g0<? super R> downstream;
        final AtomicThrowable error;
        final WithLatestInnerObserver[] observers;
        final AtomicReference<InterfaceC34340b> upstream;
        final AtomicReferenceArray<Object> values;

        public void innerError(int i11, Throwable th2) {
            this.done = true;
            DisposableHelper.dispose(this.upstream);
            cancelAllBut(i11);
            C34811g.m138472c(this.downstream, th2, this, this.error);
        }

        public void cancelAllBut(int i11) {
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.observers;
            for (int i12 = 0; i12 < withLatestInnerObserverArr.length; i12++) {
                if (i12 != i11) {
                    withLatestInnerObserverArr[i12].dispose();
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            for (WithLatestInnerObserver withLatestInnerObserver : this.observers) {
                withLatestInnerObserver.dispose();
            }
        }

        public void innerComplete(int i11, boolean z11) {
            if (z11) {
                return;
            }
            this.done = true;
            cancelAllBut(i11);
            C34811g.m138470a(this.downstream, this, this.error);
        }

        public void innerNext(int i11, Object obj) {
            this.values.set(i11, obj);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            cancelAllBut(-1);
            C34811g.m138470a(this.downstream, this, this.error);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.done = true;
            cancelAllBut(-1);
            C34811g.m138472c(this.downstream, th2, this, this.error);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.values;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            int i11 = 0;
            objArr[0] = t11;
            while (i11 < length) {
                Object obj = atomicReferenceArray.get(i11);
                if (obj == null) {
                    return;
                }
                i11++;
                objArr[i11] = obj;
            }
            try {
                C34811g.m138474e(this.downstream, C34394a.m138170g(this.combiner.apply(objArr), "combiner returned a null value"), this, this.error);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.upstream, interfaceC34340b);
        }

        public void subscribe(InterfaceC34344e0<?>[] interfaceC34344e0Arr, int i11) {
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.observers;
            AtomicReference<InterfaceC34340b> atomicReference = this.upstream;
            for (int i12 = 0; i12 < i11 && !DisposableHelper.isDisposed(atomicReference.get()) && !this.done; i12++) {
                interfaceC34344e0Arr[i12].subscribe(withLatestInnerObserverArr[i12]);
            }
        }

        public WithLatestFromObserver(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super Object[], R> interfaceC39440o, int i11) {
            this.downstream = interfaceC34352g0;
            this.combiner = interfaceC39440o;
            WithLatestInnerObserver[] withLatestInnerObserverArr = new WithLatestInnerObserver[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                withLatestInnerObserverArr[i12] = new WithLatestInnerObserver(this, i12);
            }
            this.observers = withLatestInnerObserverArr;
            this.values = new AtomicReferenceArray<>(i11);
            this.upstream = new AtomicReference<>();
            this.error = new AtomicThrowable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithLatestInnerObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<Object> {
        private static final long serialVersionUID = 3256684027868224024L;
        boolean hasValue;
        final int index;
        final WithLatestFromObserver<?, ?> parent;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.parent.innerComplete(this.index, this.hasValue);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.parent.innerError(this.index, th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(Object obj) {
            if (!this.hasValue) {
                this.hasValue = true;
            }
            this.parent.innerNext(this.index, obj);
        }

        public WithLatestInnerObserver(WithLatestFromObserver<?, ?> withLatestFromObserver, int i11) {
            this.parent = withLatestFromObserver;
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
    /* renamed from: io.reactivex.internal.operators.observable.ObservableWithLatestFromMany$a */
    public final class C34650a implements InterfaceC39440o<T, R> {
        public C34650a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Object[]] */
        @Override // r40.InterfaceC39440o
        public R apply(T t11) throws Exception {
            return (R) C34394a.m138170g(ObservableWithLatestFromMany.this.f131207d.apply(new Object[]{t11}), "The combiner returned a null value");
        }
    }

    public ObservableWithLatestFromMany(@InterfaceC38909e InterfaceC34344e0<T> interfaceC34344e0, @InterfaceC38909e InterfaceC34344e0<?>[] interfaceC34344e0Arr, @InterfaceC38909e InterfaceC39440o<? super Object[], R> interfaceC39440o) {
        super(interfaceC34344e0);
        this.f131205b = interfaceC34344e0Arr;
        this.f131206c = null;
        this.f131207d = interfaceC39440o;
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        int length;
        InterfaceC34344e0<?>[] interfaceC34344e0Arr = this.f131205b;
        if (interfaceC34344e0Arr == null) {
            interfaceC34344e0Arr = new InterfaceC34344e0[8];
            try {
                length = 0;
                for (InterfaceC34344e0<?> interfaceC34344e0 : this.f131206c) {
                    if (length == interfaceC34344e0Arr.length) {
                        interfaceC34344e0Arr = (InterfaceC34344e0[]) Arrays.copyOf(interfaceC34344e0Arr, (length >> 1) + length);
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
            new C34722x0(this.f131219a, new C34650a()).subscribeActual(interfaceC34352g0);
            return;
        }
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(interfaceC34352g0, this.f131207d, length);
        interfaceC34352g0.onSubscribe(withLatestFromObserver);
        withLatestFromObserver.subscribe(interfaceC34344e0Arr, length);
        this.f131219a.subscribe(withLatestFromObserver);
    }

    public ObservableWithLatestFromMany(@InterfaceC38909e InterfaceC34344e0<T> interfaceC34344e0, @InterfaceC38909e Iterable<? extends InterfaceC34344e0<?>> iterable, @InterfaceC38909e InterfaceC39440o<? super Object[], R> interfaceC39440o) {
        super(interfaceC34344e0);
        this.f131205b = null;
        this.f131206c = iterable;
        this.f131207d = interfaceC39440o;
    }
}
