package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import t40.InterfaceC40180d;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34700q<T> extends AbstractC34356i0<Long> implements InterfaceC40180d<Long> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131466a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.q$a */
    public static final class a implements InterfaceC34352g0<Object>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super Long> f131467a;

        /* renamed from: b */
        public InterfaceC34340b f131468b;

        /* renamed from: c */
        public long f131469c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131468b.dispose();
            this.f131468b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131468b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131468b = DisposableHelper.DISPOSED;
            this.f131467a.onSuccess(Long.valueOf(this.f131469c));
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131468b = DisposableHelper.DISPOSED;
            this.f131467a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(Object obj) {
            this.f131469c++;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131468b, interfaceC34340b)) {
                this.f131468b = interfaceC34340b;
                this.f131467a.onSubscribe(this);
            }
        }

        public a(InterfaceC34826l0<? super Long> interfaceC34826l0) {
            this.f131467a = interfaceC34826l0;
        }
    }

    @Override // t40.InterfaceC40180d
    /* renamed from: a */
    public AbstractC34882z<Long> mo138299a() {
        return C41128a.m166343R(new C34697p(this.f131466a));
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Long> interfaceC34826l0) {
        this.f131466a.subscribe(new a(interfaceC34826l0));
    }

    public C34700q(InterfaceC34344e0<T> interfaceC34344e0) {
        this.f131466a = interfaceC34344e0;
    }
}
