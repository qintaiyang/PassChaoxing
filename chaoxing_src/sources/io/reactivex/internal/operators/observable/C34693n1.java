package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.C34851l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34693n1<T, U> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC34344e0<U> f131423b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.n1$a */
    public final class a implements InterfaceC34352g0<U> {

        /* renamed from: a */
        public final ArrayCompositeDisposable f131424a;

        /* renamed from: b */
        public final b<T> f131425b;

        /* renamed from: c */
        public final C34851l<T> f131426c;

        /* renamed from: d */
        public InterfaceC34340b f131427d;

        public a(ArrayCompositeDisposable arrayCompositeDisposable, b<T> bVar, C34851l<T> c34851l) {
            this.f131424a = arrayCompositeDisposable;
            this.f131425b = bVar;
            this.f131426c = c34851l;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131425b.f131432d = true;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131424a.dispose();
            this.f131426c.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(U u11) {
            this.f131427d.dispose();
            this.f131425b.f131432d = true;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131427d, interfaceC34340b)) {
                this.f131427d = interfaceC34340b;
                this.f131424a.setResource(1, interfaceC34340b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.n1$b */
    public static final class b<T> implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131429a;

        /* renamed from: b */
        public final ArrayCompositeDisposable f131430b;

        /* renamed from: c */
        public InterfaceC34340b f131431c;

        /* renamed from: d */
        public volatile boolean f131432d;

        /* renamed from: e */
        public boolean f131433e;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131430b.dispose();
            this.f131429a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131430b.dispose();
            this.f131429a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131433e) {
                this.f131429a.onNext(t11);
            } else if (this.f131432d) {
                this.f131433e = true;
                this.f131429a.onNext(t11);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131431c, interfaceC34340b)) {
                this.f131431c = interfaceC34340b;
                this.f131430b.setResource(0, interfaceC34340b);
            }
        }

        public b(InterfaceC34352g0<? super T> interfaceC34352g0, ArrayCompositeDisposable arrayCompositeDisposable) {
            this.f131429a = interfaceC34352g0;
            this.f131430b = arrayCompositeDisposable;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        C34851l c34851l = new C34851l(interfaceC34352g0);
        ArrayCompositeDisposable arrayCompositeDisposable = new ArrayCompositeDisposable(2);
        c34851l.onSubscribe(arrayCompositeDisposable);
        b bVar = new b(c34851l, arrayCompositeDisposable);
        this.f131423b.subscribe(new a(arrayCompositeDisposable, bVar, c34851l));
        this.f131219a.subscribe(bVar);
    }

    public C34693n1(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34344e0<U> interfaceC34344e02) {
        super(interfaceC34344e0);
        this.f131423b = interfaceC34344e02;
    }
}
