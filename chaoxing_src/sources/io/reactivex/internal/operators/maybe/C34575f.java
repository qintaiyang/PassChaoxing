package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34575f<T> extends AbstractC34565a<T, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.f$a */
    public static final class a<T> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public InterfaceC34876t<? super T> f130800a;

        /* renamed from: b */
        public InterfaceC34340b f130801b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130800a = null;
            this.f130801b.dispose();
            this.f130801b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130801b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130801b = DisposableHelper.DISPOSED;
            InterfaceC34876t<? super T> interfaceC34876t = this.f130800a;
            if (interfaceC34876t != null) {
                this.f130800a = null;
                interfaceC34876t.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130801b = DisposableHelper.DISPOSED;
            InterfaceC34876t<? super T> interfaceC34876t = this.f130800a;
            if (interfaceC34876t != null) {
                this.f130800a = null;
                interfaceC34876t.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130801b, interfaceC34340b)) {
                this.f130801b = interfaceC34340b;
                this.f130800a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.f130801b = DisposableHelper.DISPOSED;
            InterfaceC34876t<? super T> interfaceC34876t = this.f130800a;
            if (interfaceC34876t != null) {
                this.f130800a = null;
                interfaceC34876t.onSuccess(t11);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t) {
            this.f130800a = interfaceC34876t;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130777a.subscribe(new a(interfaceC34876t));
    }

    public C34575f(InterfaceC34879w<T> interfaceC34879w) {
        super(interfaceC34879w);
    }
}
