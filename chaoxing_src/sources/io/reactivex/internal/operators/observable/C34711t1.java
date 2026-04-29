package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39443r;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34711t1<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f131514b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.t1$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131515a;

        /* renamed from: b */
        public final InterfaceC39443r<? super T> f131516b;

        /* renamed from: c */
        public InterfaceC34340b f131517c;

        /* renamed from: d */
        public boolean f131518d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131517c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131517c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131518d) {
                return;
            }
            this.f131518d = true;
            this.f131515a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131518d) {
                C41128a.m166350Y(th2);
            } else {
                this.f131518d = true;
                this.f131515a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131518d) {
                return;
            }
            try {
                if (this.f131516b.test(t11)) {
                    this.f131515a.onNext(t11);
                    return;
                }
                this.f131518d = true;
                this.f131517c.dispose();
                this.f131515a.onComplete();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131517c.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131517c, interfaceC34340b)) {
                this.f131517c = interfaceC34340b;
                this.f131515a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39443r<? super T> interfaceC39443r) {
            this.f131515a = interfaceC34352g0;
            this.f131516b = interfaceC39443r;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131514b));
    }

    public C34711t1(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39443r<? super T> interfaceC39443r) {
        super(interfaceC34344e0);
        this.f131514b = interfaceC39443r;
    }
}
