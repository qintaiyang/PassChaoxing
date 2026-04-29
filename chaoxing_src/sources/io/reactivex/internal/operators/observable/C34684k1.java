package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34684k1<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131369a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.k1$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f131370a;

        /* renamed from: b */
        public InterfaceC34340b f131371b;

        /* renamed from: c */
        public T f131372c;

        /* renamed from: d */
        public boolean f131373d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131371b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131371b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131373d) {
                return;
            }
            this.f131373d = true;
            T t11 = this.f131372c;
            this.f131372c = null;
            if (t11 == null) {
                this.f131370a.onComplete();
            } else {
                this.f131370a.onSuccess(t11);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131373d) {
                C41128a.m166350Y(th2);
            } else {
                this.f131373d = true;
                this.f131370a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131373d) {
                return;
            }
            if (this.f131372c == null) {
                this.f131372c = t11;
                return;
            }
            this.f131373d = true;
            this.f131371b.dispose();
            this.f131370a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131371b, interfaceC34340b)) {
                this.f131371b = interfaceC34340b;
                this.f131370a.onSubscribe(this);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t) {
            this.f131370a = interfaceC34876t;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f131369a.subscribe(new a(interfaceC34876t));
    }

    public C34684k1(InterfaceC34344e0<T> interfaceC34344e0) {
        this.f131369a = interfaceC34344e0;
    }
}
