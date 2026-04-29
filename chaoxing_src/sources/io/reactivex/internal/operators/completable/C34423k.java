package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34423k<T> extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f130001a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.k$a */
    public static final class a<T> implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final InterfaceC34337d f130002a;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f130002a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f130002a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f130002a.onSubscribe(interfaceC34340b);
        }

        public a(InterfaceC34337d interfaceC34337d) {
            this.f130002a = interfaceC34337d;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f130001a.subscribe(new a(interfaceC34337d));
    }

    public C34423k(InterfaceC34344e0<T> interfaceC34344e0) {
        this.f130001a = interfaceC34344e0;
    }
}
