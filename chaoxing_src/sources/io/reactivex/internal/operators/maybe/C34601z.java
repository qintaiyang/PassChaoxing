package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import t40.InterfaceC40179c;
import t40.InterfaceC40182f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34601z<T> extends AbstractC34356i0<Boolean> implements InterfaceC40182f<T>, InterfaceC40179c<Boolean> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130876a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.z$a */
    public static final class a<T> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super Boolean> f130877a;

        /* renamed from: b */
        public InterfaceC34340b f130878b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130878b.dispose();
            this.f130878b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130878b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130878b = DisposableHelper.DISPOSED;
            this.f130877a.onSuccess(Boolean.TRUE);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130878b = DisposableHelper.DISPOSED;
            this.f130877a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130878b, interfaceC34340b)) {
                this.f130878b = interfaceC34340b;
                this.f130877a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.f130878b = DisposableHelper.DISPOSED;
            this.f130877a.onSuccess(Boolean.FALSE);
        }

        public a(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
            this.f130877a = interfaceC34826l0;
        }
    }

    @Override // t40.InterfaceC40179c
    /* renamed from: b */
    public AbstractC34860q<Boolean> mo138279b() {
        return C41128a.m166342Q(new C34600y(this.f130876a));
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
        this.f130876a.subscribe(new a(interfaceC34826l0));
    }

    @Override // t40.InterfaceC40182f
    public InterfaceC34879w<T> source() {
        return this.f130876a;
    }

    public C34601z(InterfaceC34879w<T> interfaceC34879w) {
        this.f130876a = interfaceC34879w;
    }
}
