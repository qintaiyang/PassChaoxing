package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import t40.InterfaceC40185i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34596u<T> extends AbstractC34860q<T> implements InterfaceC40185i<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f130864a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.u$a */
    public static final class a<T> implements InterfaceC34826l0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130865a;

        /* renamed from: b */
        public InterfaceC34340b f130866b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130866b.dispose();
            this.f130866b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130866b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f130866b = DisposableHelper.DISPOSED;
            this.f130865a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130866b, interfaceC34340b)) {
                this.f130866b = interfaceC34340b;
                this.f130865a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.f130866b = DisposableHelper.DISPOSED;
            this.f130865a.onSuccess(t11);
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t) {
            this.f130865a = interfaceC34876t;
        }
    }

    @Override // t40.InterfaceC40185i
    public InterfaceC34832o0<T> source() {
        return this.f130864a;
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130864a.mo138075d(new a(interfaceC34876t));
    }

    public C34596u(InterfaceC34832o0<T> interfaceC34832o0) {
        this.f130864a = interfaceC34832o0;
    }
}
