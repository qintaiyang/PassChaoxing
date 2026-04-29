package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34415c extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f129987a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.c$a */
    public static final class a implements InterfaceC34337d, InterfaceC34340b {

        /* renamed from: a */
        public InterfaceC34337d f129988a;

        /* renamed from: b */
        public InterfaceC34340b f129989b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f129988a = null;
            this.f129989b.dispose();
            this.f129989b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f129989b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.f129989b = DisposableHelper.DISPOSED;
            InterfaceC34337d interfaceC34337d = this.f129988a;
            if (interfaceC34337d != null) {
                this.f129988a = null;
                interfaceC34337d.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.f129989b = DisposableHelper.DISPOSED;
            InterfaceC34337d interfaceC34337d = this.f129988a;
            if (interfaceC34337d != null) {
                this.f129988a = null;
                interfaceC34337d.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f129989b, interfaceC34340b)) {
                this.f129989b = interfaceC34340b;
                this.f129988a.onSubscribe(this);
            }
        }

        public a(InterfaceC34337d interfaceC34337d) {
            this.f129988a = interfaceC34337d;
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f129987a.mo137903d(new a(interfaceC34337d));
    }

    public C34415c(InterfaceC34351g interfaceC34351g) {
        this.f129987a = interfaceC34351g;
    }
}
