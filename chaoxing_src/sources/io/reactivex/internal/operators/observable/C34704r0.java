package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34704r0<T> extends AbstractC34652a<T, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.r0$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131489a;

        /* renamed from: b */
        public InterfaceC34340b f131490b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131490b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131490b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131489a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131489a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131490b = interfaceC34340b;
            this.f131489a.onSubscribe(this);
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.f131489a = interfaceC34352g0;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0));
    }

    public C34704r0(InterfaceC34344e0<T> interfaceC34344e0) {
        super(interfaceC34344e0);
    }
}
