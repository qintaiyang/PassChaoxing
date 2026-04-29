package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import r40.InterfaceC39428c;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34669f1<T, R> extends AbstractC34356i0<R> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131309a;

    /* renamed from: b */
    public final R f131310b;

    /* renamed from: c */
    public final InterfaceC39428c<R, ? super T, R> f131311c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.f1$a */
    public static final class a<T, R> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super R> f131312a;

        /* renamed from: b */
        public final InterfaceC39428c<R, ? super T, R> f131313b;

        /* renamed from: c */
        public R f131314c;

        /* renamed from: d */
        public InterfaceC34340b f131315d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131315d.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131315d.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            R r11 = this.f131314c;
            if (r11 != null) {
                this.f131314c = null;
                this.f131312a.onSuccess(r11);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131314c == null) {
                C41128a.m166350Y(th2);
            } else {
                this.f131314c = null;
                this.f131312a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            R r11 = this.f131314c;
            if (r11 != null) {
                try {
                    this.f131314c = (R) C34394a.m138170g(this.f131313b.apply(r11, t11), "The reducer returned a null value");
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.f131315d.dispose();
                    onError(th2);
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131315d, interfaceC34340b)) {
                this.f131315d = interfaceC34340b;
                this.f131312a.onSubscribe(this);
            }
        }

        public a(InterfaceC34826l0<? super R> interfaceC34826l0, InterfaceC39428c<R, ? super T, R> interfaceC39428c, R r11) {
            this.f131312a = interfaceC34826l0;
            this.f131314c = r11;
            this.f131313b = interfaceC39428c;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super R> interfaceC34826l0) {
        this.f131309a.subscribe(new a(interfaceC34826l0, this.f131311c, this.f131310b));
    }

    public C34669f1(InterfaceC34344e0<T> interfaceC34344e0, R r11, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        this.f131309a = interfaceC34344e0;
        this.f131310b = r11;
        this.f131311c = interfaceC39428c;
    }
}
