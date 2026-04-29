package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34428p extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f130010a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.p$a */
    public static final class a implements InterfaceC34337d, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34337d f130011a;

        /* renamed from: b */
        public InterfaceC34340b f130012b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130012b.dispose();
            this.f130012b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130012b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.f130011a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.f130011a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130012b, interfaceC34340b)) {
                this.f130012b = interfaceC34340b;
                this.f130011a.onSubscribe(this);
            }
        }

        public a(InterfaceC34337d interfaceC34337d) {
            this.f130011a = interfaceC34337d;
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f130010a.mo137903d(new a(interfaceC34337d));
    }

    public C34428p(InterfaceC34351g interfaceC34351g) {
        this.f130010a = interfaceC34351g;
    }
}
