package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import t40.InterfaceC40181e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34593r<T> extends AbstractC34860q<T> implements InterfaceC40181e {

    /* renamed from: a */
    public final InterfaceC34351g f130858a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.r$a */
    public static final class a<T> implements InterfaceC34337d, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130859a;

        /* renamed from: b */
        public InterfaceC34340b f130860b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130860b.dispose();
            this.f130860b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130860b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.f130860b = DisposableHelper.DISPOSED;
            this.f130859a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.f130860b = DisposableHelper.DISPOSED;
            this.f130859a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130860b, interfaceC34340b)) {
                this.f130860b = interfaceC34340b;
                this.f130859a.onSubscribe(this);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t) {
            this.f130859a = interfaceC34876t;
        }
    }

    @Override // t40.InterfaceC40181e
    public InterfaceC34351g source() {
        return this.f130858a;
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130858a.mo137903d(new a(interfaceC34876t));
    }

    public C34593r(InterfaceC34351g interfaceC34351g) {
        this.f130858a = interfaceC34351g;
    }
}
