package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.observers.C34851l;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39428c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableWithLatestFrom<T, U, R> extends AbstractC34652a<T, R> {

    /* renamed from: b */
    public final InterfaceC39428c<? super T, ? super U, ? extends R> f131201b;

    /* renamed from: c */
    public final InterfaceC34344e0<? extends U> f131202c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -312246233408980075L;
        final InterfaceC39428c<? super T, ? super U, ? extends R> combiner;
        final InterfaceC34352g0<? super R> downstream;
        final AtomicReference<InterfaceC34340b> upstream = new AtomicReference<>();
        final AtomicReference<InterfaceC34340b> other = new AtomicReference<>();

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.other);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            DisposableHelper.dispose(this.other);
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.other);
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.upstream, interfaceC34340b);
        }

        public void otherError(Throwable th2) {
            DisposableHelper.dispose(this.upstream);
            this.downstream.onError(th2);
        }

        public boolean setOther(InterfaceC34340b interfaceC34340b) {
            return DisposableHelper.setOnce(this.other, interfaceC34340b);
        }

        public WithLatestFromObserver(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
            this.downstream = interfaceC34352g0;
            this.combiner = interfaceC39428c;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            U u11 = get();
            if (u11 != null) {
                try {
                    this.downstream.onNext(C34394a.m138170g(this.combiner.apply(t11, u11), "The combiner returned a null value"));
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    dispose();
                    this.downstream.onError(th2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableWithLatestFrom$a */
    public final class C34649a implements InterfaceC34352g0<U> {

        /* renamed from: a */
        public final WithLatestFromObserver<T, U, R> f131203a;

        public C34649a(WithLatestFromObserver<T, U, R> withLatestFromObserver) {
            this.f131203a = withLatestFromObserver;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131203a.otherError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(U u11) {
            this.f131203a.lazySet(u11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131203a.setOther(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        C34851l c34851l = new C34851l(interfaceC34352g0);
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(c34851l, this.f131201b);
        c34851l.onSubscribe(withLatestFromObserver);
        this.f131202c.subscribe(new C34649a(withLatestFromObserver));
        this.f131219a.subscribe(withLatestFromObserver);
    }

    public ObservableWithLatestFrom(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, InterfaceC34344e0<? extends U> interfaceC34344e02) {
        super(interfaceC34344e0);
        this.f131201b = interfaceC39428c;
        this.f131202c = interfaceC34344e02;
    }
}
