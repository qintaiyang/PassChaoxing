package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import t40.InterfaceC40182f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34571d<T> extends AbstractC34356i0<Long> implements InterfaceC40182f<T> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130794a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.d$a */
    public static final class a implements InterfaceC34876t<Object>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super Long> f130795a;

        /* renamed from: b */
        public InterfaceC34340b f130796b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130796b.dispose();
            this.f130796b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130796b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130796b = DisposableHelper.DISPOSED;
            this.f130795a.onSuccess(0L);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130796b = DisposableHelper.DISPOSED;
            this.f130795a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130796b, interfaceC34340b)) {
                this.f130796b = interfaceC34340b;
                this.f130795a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(Object obj) {
            this.f130796b = DisposableHelper.DISPOSED;
            this.f130795a.onSuccess(1L);
        }

        public a(InterfaceC34826l0<? super Long> interfaceC34826l0) {
            this.f130795a = interfaceC34826l0;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Long> interfaceC34826l0) {
        this.f130794a.subscribe(new a(interfaceC34826l0));
    }

    @Override // t40.InterfaceC40182f
    public InterfaceC34879w<T> source() {
        return this.f130794a;
    }

    public C34571d(InterfaceC34879w<T> interfaceC34879w) {
        this.f130794a = interfaceC34879w;
    }
}
