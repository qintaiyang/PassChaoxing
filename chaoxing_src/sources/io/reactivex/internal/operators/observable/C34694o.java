package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;
import r40.InterfaceC39427b;
import t40.InterfaceC40180d;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34694o<T, U> extends AbstractC34356i0<U> implements InterfaceC40180d<U> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131434a;

    /* renamed from: b */
    public final Callable<? extends U> f131435b;

    /* renamed from: c */
    public final InterfaceC39427b<? super U, ? super T> f131436c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.o$a */
    public static final class a<T, U> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super U> f131437a;

        /* renamed from: b */
        public final InterfaceC39427b<? super U, ? super T> f131438b;

        /* renamed from: c */
        public final U f131439c;

        /* renamed from: d */
        public InterfaceC34340b f131440d;

        /* renamed from: e */
        public boolean f131441e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131440d.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131440d.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131441e) {
                return;
            }
            this.f131441e = true;
            this.f131437a.onSuccess(this.f131439c);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131441e) {
                C41128a.m166350Y(th2);
            } else {
                this.f131441e = true;
                this.f131437a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131441e) {
                return;
            }
            try {
                this.f131438b.accept(this.f131439c, t11);
            } catch (Throwable th2) {
                this.f131440d.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131440d, interfaceC34340b)) {
                this.f131440d = interfaceC34340b;
                this.f131437a.onSubscribe(this);
            }
        }

        public a(InterfaceC34826l0<? super U> interfaceC34826l0, U u11, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
            this.f131437a = interfaceC34826l0;
            this.f131438b = interfaceC39427b;
            this.f131439c = u11;
        }
    }

    @Override // t40.InterfaceC40180d
    /* renamed from: a */
    public AbstractC34882z<U> mo138299a() {
        return C41128a.m166343R(new C34691n(this.f131434a, this.f131435b, this.f131436c));
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super U> interfaceC34826l0) {
        try {
            this.f131434a.subscribe(new a(interfaceC34826l0, C34394a.m138170g(this.f131435b.call(), "The initialSupplier returned a null value"), this.f131436c));
        } catch (Throwable th2) {
            EmptyDisposable.error(th2, interfaceC34826l0);
        }
    }

    public C34694o(InterfaceC34344e0<T> interfaceC34344e0, Callable<? extends U> callable, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
        this.f131434a = interfaceC34344e0;
        this.f131435b = callable;
        this.f131436c = interfaceC39427b;
    }
}
