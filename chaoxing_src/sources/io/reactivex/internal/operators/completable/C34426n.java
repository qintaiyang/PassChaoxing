package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34426n<T> extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f130007a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.n$a */
    public static final class a<T> implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final InterfaceC34337d f130008a;

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f130008a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f130008a.onSubscribe(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.f130008a.onComplete();
        }

        public a(InterfaceC34337d interfaceC34337d) {
            this.f130008a = interfaceC34337d;
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f130007a.mo138075d(new a(interfaceC34337d));
    }

    public C34426n(InterfaceC34832o0<T> interfaceC34832o0) {
        this.f130007a = interfaceC34832o0;
    }
}
