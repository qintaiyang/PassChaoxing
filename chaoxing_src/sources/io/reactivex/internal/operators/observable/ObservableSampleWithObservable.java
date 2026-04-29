package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.C34851l;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableSampleWithObservable<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC34344e0<?> f131121b;

    /* renamed from: c */
    public final boolean f131122c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SampleMainEmitLast<T> extends SampleMainObserver<T> {
        private static final long serialVersionUID = -3029755663834015785L;
        volatile boolean done;
        final AtomicInteger wip;

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        public void completion() {
            this.done = true;
            if (this.wip.getAndIncrement() == 0) {
                emit();
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        public void run() {
            if (this.wip.getAndIncrement() == 0) {
                do {
                    boolean z11 = this.done;
                    emit();
                    if (z11) {
                        this.downstream.onComplete();
                        return;
                    }
                } while (this.wip.decrementAndGet() != 0);
            }
        }

        public SampleMainEmitLast(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC34344e0<?> interfaceC34344e0) {
            super(interfaceC34352g0, interfaceC34344e0);
            this.wip = new AtomicInteger();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SampleMainNoLast<T> extends SampleMainObserver<T> {
        private static final long serialVersionUID = -3029755663834015785L;

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        public void completion() {
            this.downstream.onComplete();
        }

        public SampleMainNoLast(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC34344e0<?> interfaceC34344e0) {
            super(interfaceC34352g0, interfaceC34344e0);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        public void run() {
            emit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class SampleMainObserver<T> extends AtomicReference<T> implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -3517602651313910099L;
        final InterfaceC34352g0<? super T> downstream;
        final AtomicReference<InterfaceC34340b> other = new AtomicReference<>();
        final InterfaceC34344e0<?> sampler;
        InterfaceC34340b upstream;

        public abstract void completion();

        public void emit() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.downstream.onNext(andSet);
            }
        }

        public abstract void run();

        public void complete() {
            this.upstream.dispose();
            completion();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this.other);
            this.upstream.dispose();
        }

        public void error(Throwable th2) {
            this.upstream.dispose();
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.other.get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            DisposableHelper.dispose(this.other);
            completion();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.other);
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
                if (this.other.get() == null) {
                    this.sampler.subscribe(new C34637a(this));
                }
            }
        }

        public boolean setOther(InterfaceC34340b interfaceC34340b) {
            return DisposableHelper.setOnce(this.other, interfaceC34340b);
        }

        public SampleMainObserver(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC34344e0<?> interfaceC34344e0) {
            this.downstream = interfaceC34352g0;
            this.sampler = interfaceC34344e0;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            lazySet(t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableSampleWithObservable$a */
    public static final class C34637a<T> implements InterfaceC34352g0<Object> {

        /* renamed from: a */
        public final SampleMainObserver<T> f131123a;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131123a.complete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131123a.error(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(Object obj) {
            this.f131123a.run();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131123a.setOther(interfaceC34340b);
        }

        public C34637a(SampleMainObserver<T> sampleMainObserver) {
            this.f131123a = sampleMainObserver;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        C34851l c34851l = new C34851l(interfaceC34352g0);
        if (this.f131122c) {
            this.f131219a.subscribe(new SampleMainEmitLast(c34851l, this.f131121b));
        } else {
            this.f131219a.subscribe(new SampleMainNoLast(c34851l, this.f131121b));
        }
    }

    public ObservableSampleWithObservable(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34344e0<?> interfaceC34344e02, boolean z11) {
        super(interfaceC34344e0);
        this.f131121b = interfaceC34344e02;
        this.f131122c = z11;
    }
}
