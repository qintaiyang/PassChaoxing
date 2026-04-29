package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableFlatMapCompletable<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34351g> f131015b;

    /* renamed from: c */
    public final boolean f131016c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapCompletableMainObserver<T> extends BasicIntQueueDisposable<T> implements InterfaceC34352g0<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        final boolean delayErrors;
        volatile boolean disposed;
        final InterfaceC34352g0<? super T> downstream;
        final InterfaceC39440o<? super T, ? extends InterfaceC34351g> mapper;
        InterfaceC34340b upstream;
        final AtomicThrowable errors = new AtomicThrowable();
        final C34339a set = new C34339a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class InnerObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d, InterfaceC34340b {
            private static final long serialVersionUID = 8606673141535671828L;

            public InnerObserver() {
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onComplete() {
                FlatMapCompletableMainObserver.this.innerComplete(this);
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onError(Throwable th2) {
                FlatMapCompletableMainObserver.this.innerError(this, th2);
            }

            @Override // io.reactivex.disposables.InterfaceC34340b
            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.disposables.InterfaceC34340b
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(get());
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.disposed = true;
            this.upstream.dispose();
            this.set.dispose();
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return true;
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            return null;
        }

        public void innerComplete(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver) {
            this.set.mo137939b(innerObserver);
            onComplete();
        }

        public void innerError(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver, Throwable th2) {
            this.set.mo137939b(innerObserver);
            onError(th2);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.delayErrors) {
                if (decrementAndGet() == 0) {
                    this.downstream.onError(this.errors.terminate());
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                this.downstream.onError(this.errors.terminate());
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            try {
                InterfaceC34351g interfaceC34351g = (InterfaceC34351g) C34394a.m138170g(this.mapper.apply(t11), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.disposed || !this.set.mo137940c(innerObserver)) {
                    return;
                }
                interfaceC34351g.mo137903d(innerObserver);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.upstream.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return i11 & 2;
        }

        public FlatMapCompletableMainObserver(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11) {
            this.downstream = interfaceC34352g0;
            this.mapper = interfaceC39440o;
            this.delayErrors = z11;
            lazySet(1);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable thTerminate = this.errors.terminate();
                if (thTerminate != null) {
                    this.downstream.onError(thTerminate);
                } else {
                    this.downstream.onComplete();
                }
            }
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new FlatMapCompletableMainObserver(interfaceC34352g0, this.f131015b, this.f131016c));
    }

    public ObservableFlatMapCompletable(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11) {
        super(interfaceC34344e0);
        this.f131015b = interfaceC39440o;
        this.f131016c = z11;
    }
}
