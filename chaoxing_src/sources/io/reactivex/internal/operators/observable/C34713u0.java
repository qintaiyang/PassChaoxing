package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34713u0<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131526a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.u0$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f131527a;

        /* renamed from: b */
        public InterfaceC34340b f131528b;

        /* renamed from: c */
        public T f131529c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131528b.dispose();
            this.f131528b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131528b == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131528b = DisposableHelper.DISPOSED;
            T t11 = this.f131529c;
            if (t11 == null) {
                this.f131527a.onComplete();
            } else {
                this.f131529c = null;
                this.f131527a.onSuccess(t11);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131528b = DisposableHelper.DISPOSED;
            this.f131529c = null;
            this.f131527a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131529c = t11;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131528b, interfaceC34340b)) {
                this.f131528b = interfaceC34340b;
                this.f131527a.onSubscribe(this);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t) {
            this.f131527a = interfaceC34876t;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f131526a.subscribe(new a(interfaceC34876t));
    }

    public C34713u0(InterfaceC34344e0<T> interfaceC34344e0) {
        this.f131526a = interfaceC34344e0;
    }
}
