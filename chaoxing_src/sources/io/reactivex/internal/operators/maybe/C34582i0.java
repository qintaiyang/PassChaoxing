package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;
import t40.InterfaceC40182f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34582i0<T> extends AbstractC34356i0<T> implements InterfaceC40182f<T> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130831a;

    /* renamed from: b */
    public final T f130832b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.i0$a */
    public static final class a<T> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f130833a;

        /* renamed from: b */
        public final T f130834b;

        /* renamed from: c */
        public InterfaceC34340b f130835c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130835c.dispose();
            this.f130835c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130835c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130835c = DisposableHelper.DISPOSED;
            T t11 = this.f130834b;
            if (t11 != null) {
                this.f130833a.onSuccess(t11);
            } else {
                this.f130833a.onError(new NoSuchElementException("The MaybeSource is empty"));
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130835c = DisposableHelper.DISPOSED;
            this.f130833a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130835c, interfaceC34340b)) {
                this.f130835c = interfaceC34340b;
                this.f130833a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.f130835c = DisposableHelper.DISPOSED;
            this.f130833a.onSuccess(t11);
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0, T t11) {
            this.f130833a = interfaceC34826l0;
            this.f130834b = t11;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f130831a.subscribe(new a(interfaceC34826l0, this.f130832b));
    }

    @Override // t40.InterfaceC40182f
    public InterfaceC34879w<T> source() {
        return this.f130831a;
    }

    public C34582i0(InterfaceC34879w<T> interfaceC34879w, T t11) {
        this.f130831a = interfaceC34879w;
        this.f130832b = t11;
    }
}
