package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34716v0<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131542a;

    /* renamed from: b */
    public final T f131543b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.v0$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131544a;

        /* renamed from: b */
        public final T f131545b;

        /* renamed from: c */
        public InterfaceC34340b f131546c;

        /* renamed from: d */
        public T f131547d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131546c.dispose();
            this.f131546c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131546c == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131546c = DisposableHelper.DISPOSED;
            T t11 = this.f131547d;
            if (t11 != null) {
                this.f131547d = null;
                this.f131544a.onSuccess(t11);
                return;
            }
            T t12 = this.f131545b;
            if (t12 != null) {
                this.f131544a.onSuccess(t12);
            } else {
                this.f131544a.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131546c = DisposableHelper.DISPOSED;
            this.f131547d = null;
            this.f131544a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131547d = t11;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131546c, interfaceC34340b)) {
                this.f131546c = interfaceC34340b;
                this.f131544a.onSubscribe(this);
            }
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0, T t11) {
            this.f131544a = interfaceC34826l0;
            this.f131545b = t11;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131542a.subscribe(new a(interfaceC34826l0, this.f131543b));
    }

    public C34716v0(InterfaceC34344e0<T> interfaceC34344e0, T t11) {
        this.f131542a = interfaceC34344e0;
        this.f131543b = t11;
    }
}
