package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import r40.InterfaceC39428c;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34666e1<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131296a;

    /* renamed from: b */
    public final InterfaceC39428c<T, T, T> f131297b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.e1$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f131298a;

        /* renamed from: b */
        public final InterfaceC39428c<T, T, T> f131299b;

        /* renamed from: c */
        public boolean f131300c;

        /* renamed from: d */
        public T f131301d;

        /* renamed from: e */
        public InterfaceC34340b f131302e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131302e.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131302e.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131300c) {
                return;
            }
            this.f131300c = true;
            T t11 = this.f131301d;
            this.f131301d = null;
            if (t11 != null) {
                this.f131298a.onSuccess(t11);
            } else {
                this.f131298a.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131300c) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f131300c = true;
            this.f131301d = null;
            this.f131298a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131300c) {
                return;
            }
            T t12 = this.f131301d;
            if (t12 == null) {
                this.f131301d = t11;
                return;
            }
            try {
                this.f131301d = (T) C34394a.m138170g(this.f131299b.apply(t12, t11), "The reducer returned a null value");
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131302e.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131302e, interfaceC34340b)) {
                this.f131302e = interfaceC34340b;
                this.f131298a.onSubscribe(this);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC39428c<T, T, T> interfaceC39428c) {
            this.f131298a = interfaceC34876t;
            this.f131299b = interfaceC39428c;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f131296a.subscribe(new a(interfaceC34876t, this.f131297b));
    }

    public C34666e1(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39428c<T, T, T> interfaceC39428c) {
        this.f131296a = interfaceC34344e0;
        this.f131297b = interfaceC39428c;
    }
}
