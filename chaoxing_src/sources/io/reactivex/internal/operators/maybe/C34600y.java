package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34600y<T> extends AbstractC34565a<T, Boolean> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.y$a */
    public static final class a<T> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super Boolean> f130874a;

        /* renamed from: b */
        public InterfaceC34340b f130875b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130875b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130875b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130874a.onSuccess(Boolean.TRUE);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130874a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130875b, interfaceC34340b)) {
                this.f130875b = interfaceC34340b;
                this.f130874a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.f130874a.onSuccess(Boolean.FALSE);
        }

        public a(InterfaceC34876t<? super Boolean> interfaceC34876t) {
            this.f130874a = interfaceC34876t;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super Boolean> interfaceC34876t) {
        this.f130777a.subscribe(new a(interfaceC34876t));
    }

    public C34600y(InterfaceC34879w<T> interfaceC34879w) {
        super(interfaceC34879w);
    }
}
