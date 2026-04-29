package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;
import r40.InterfaceC39427b;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34691n<T, U> extends AbstractC34652a<T, U> {

    /* renamed from: b */
    public final Callable<? extends U> f131413b;

    /* renamed from: c */
    public final InterfaceC39427b<? super U, ? super T> f131414c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.n$a */
    public static final class a<T, U> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super U> f131415a;

        /* renamed from: b */
        public final InterfaceC39427b<? super U, ? super T> f131416b;

        /* renamed from: c */
        public final U f131417c;

        /* renamed from: d */
        public InterfaceC34340b f131418d;

        /* renamed from: e */
        public boolean f131419e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131418d.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131418d.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131419e) {
                return;
            }
            this.f131419e = true;
            this.f131415a.onNext(this.f131417c);
            this.f131415a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131419e) {
                C41128a.m166350Y(th2);
            } else {
                this.f131419e = true;
                this.f131415a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131419e) {
                return;
            }
            try {
                this.f131416b.accept(this.f131417c, t11);
            } catch (Throwable th2) {
                this.f131418d.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131418d, interfaceC34340b)) {
                this.f131418d = interfaceC34340b;
                this.f131415a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super U> interfaceC34352g0, U u11, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
            this.f131415a = interfaceC34352g0;
            this.f131416b = interfaceC39427b;
            this.f131417c = u11;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super U> interfaceC34352g0) {
        try {
            this.f131219a.subscribe(new a(interfaceC34352g0, C34394a.m138170g(this.f131413b.call(), "The initialSupplier returned a null value"), this.f131414c));
        } catch (Throwable th2) {
            EmptyDisposable.error(th2, interfaceC34352g0);
        }
    }

    public C34691n(InterfaceC34344e0<T> interfaceC34344e0, Callable<? extends U> callable, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
        super(interfaceC34344e0);
        this.f131413b = callable;
        this.f131414c = interfaceC39427b;
    }
}
