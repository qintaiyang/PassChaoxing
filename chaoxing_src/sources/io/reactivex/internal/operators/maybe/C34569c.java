package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import t40.InterfaceC40182f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34569c<T> extends AbstractC34356i0<Boolean> implements InterfaceC40182f<T> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130785a;

    /* renamed from: b */
    public final Object f130786b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.c$a */
    public static final class a implements InterfaceC34876t<Object>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super Boolean> f130787a;

        /* renamed from: b */
        public final Object f130788b;

        /* renamed from: c */
        public InterfaceC34340b f130789c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130789c.dispose();
            this.f130789c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130789c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130789c = DisposableHelper.DISPOSED;
            this.f130787a.onSuccess(Boolean.FALSE);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130789c = DisposableHelper.DISPOSED;
            this.f130787a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130789c, interfaceC34340b)) {
                this.f130789c = interfaceC34340b;
                this.f130787a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(Object obj) {
            this.f130789c = DisposableHelper.DISPOSED;
            this.f130787a.onSuccess(Boolean.valueOf(C34394a.m138166c(obj, this.f130788b)));
        }

        public a(InterfaceC34826l0<? super Boolean> interfaceC34826l0, Object obj) {
            this.f130787a = interfaceC34826l0;
            this.f130788b = obj;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
        this.f130785a.subscribe(new a(interfaceC34826l0, this.f130786b));
    }

    @Override // t40.InterfaceC40182f
    public InterfaceC34879w<T> source() {
        return this.f130785a;
    }

    public C34569c(InterfaceC34879w<T> interfaceC34879w, Object obj) {
        this.f130785a = interfaceC34879w;
        this.f130786b = obj;
    }
}
