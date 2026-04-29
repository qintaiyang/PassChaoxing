package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C34811g;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableTakeUntil<T, U> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC34344e0<? extends U> f131165b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TakeUntilMainObserver<T, U> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = 1418547743690811973L;
        final InterfaceC34352g0<? super T> downstream;
        final AtomicReference<InterfaceC34340b> upstream = new AtomicReference<>();
        final TakeUntilMainObserver<T, U>.OtherObserver otherObserver = new OtherObserver();
        final AtomicThrowable error = new AtomicThrowable();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class OtherObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<U> {
            private static final long serialVersionUID = -8693423678067375039L;

            public OtherObserver() {
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onComplete() {
                TakeUntilMainObserver.this.otherComplete();
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onError(Throwable th2) {
                TakeUntilMainObserver.this.otherError(th2);
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onNext(U u11) {
                DisposableHelper.dispose(this);
                TakeUntilMainObserver.this.otherComplete();
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.otherObserver);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            DisposableHelper.dispose(this.otherObserver);
            C34811g.m138470a(this.downstream, this, this.error);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.otherObserver);
            C34811g.m138472c(this.downstream, th2, this, this.error);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            C34811g.m138474e(this.downstream, t11, this, this.error);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.upstream, interfaceC34340b);
        }

        public void otherComplete() {
            DisposableHelper.dispose(this.upstream);
            C34811g.m138470a(this.downstream, this, this.error);
        }

        public void otherError(Throwable th2) {
            DisposableHelper.dispose(this.upstream);
            C34811g.m138472c(this.downstream, th2, this, this.error);
        }

        public TakeUntilMainObserver(InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.downstream = interfaceC34352g0;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(interfaceC34352g0);
        interfaceC34352g0.onSubscribe(takeUntilMainObserver);
        this.f131165b.subscribe(takeUntilMainObserver.otherObserver);
        this.f131219a.subscribe(takeUntilMainObserver);
    }

    public ObservableTakeUntil(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34344e0<? extends U> interfaceC34344e02) {
        super(interfaceC34344e0);
        this.f131165b = interfaceC34344e02;
    }
}
