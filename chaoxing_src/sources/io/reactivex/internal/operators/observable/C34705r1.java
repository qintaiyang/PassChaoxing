package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34705r1<T> extends AbstractC34652a<T, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.r1$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131491a;

        /* renamed from: b */
        public InterfaceC34340b f131492b;

        /* renamed from: c */
        public T f131493c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131493c = null;
            this.f131492b.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131493c = null;
            this.f131491a.onError(th2);
        }

        /* renamed from: a */
        public void m138362a() {
            T t11 = this.f131493c;
            if (t11 != null) {
                this.f131493c = null;
                this.f131491a.onNext(t11);
            }
            this.f131491a.onComplete();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131492b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131493c = t11;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131492b, interfaceC34340b)) {
                this.f131492b = interfaceC34340b;
                this.f131491a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.f131491a = interfaceC34352g0;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            m138362a();
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0));
    }

    public C34705r1(InterfaceC34344e0<T> interfaceC34344e0) {
        super(interfaceC34344e0);
    }
}
