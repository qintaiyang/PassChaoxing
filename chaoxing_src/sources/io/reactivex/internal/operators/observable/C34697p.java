package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34697p<T> extends AbstractC34652a<T, Long> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.p$a */
    public static final class a implements InterfaceC34352g0<Object>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super Long> f131448a;

        /* renamed from: b */
        public InterfaceC34340b f131449b;

        /* renamed from: c */
        public long f131450c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131449b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131449b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131448a.onNext(Long.valueOf(this.f131450c));
            this.f131448a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131448a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(Object obj) {
            this.f131450c++;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131449b, interfaceC34340b)) {
                this.f131449b = interfaceC34340b;
                this.f131448a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super Long> interfaceC34352g0) {
            this.f131448a = interfaceC34352g0;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super Long> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0));
    }

    public C34697p(InterfaceC34344e0<T> interfaceC34344e0) {
        super(interfaceC34344e0);
    }
}
