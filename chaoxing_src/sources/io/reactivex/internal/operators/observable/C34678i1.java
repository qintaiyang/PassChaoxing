package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;
import r40.InterfaceC39428c;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34678i1<T, R> extends AbstractC34652a<T, R> {

    /* renamed from: b */
    public final InterfaceC39428c<R, ? super T, R> f131347b;

    /* renamed from: c */
    public final Callable<R> f131348c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.i1$a */
    public static final class a<T, R> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super R> f131349a;

        /* renamed from: b */
        public final InterfaceC39428c<R, ? super T, R> f131350b;

        /* renamed from: c */
        public R f131351c;

        /* renamed from: d */
        public InterfaceC34340b f131352d;

        /* renamed from: e */
        public boolean f131353e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131352d.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131352d.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131353e) {
                return;
            }
            this.f131353e = true;
            this.f131349a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131353e) {
                C41128a.m166350Y(th2);
            } else {
                this.f131353e = true;
                this.f131349a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131353e) {
                return;
            }
            try {
                R r11 = (R) C34394a.m138170g(this.f131350b.apply(this.f131351c, t11), "The accumulator returned a null value");
                this.f131351c = r11;
                this.f131349a.onNext(r11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131352d.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131352d, interfaceC34340b)) {
                this.f131352d = interfaceC34340b;
                this.f131349a.onSubscribe(this);
                this.f131349a.onNext(this.f131351c);
            }
        }

        public a(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39428c<R, ? super T, R> interfaceC39428c, R r11) {
            this.f131349a = interfaceC34352g0;
            this.f131350b = interfaceC39428c;
            this.f131351c = r11;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        try {
            this.f131219a.subscribe(new a(interfaceC34352g0, this.f131347b, C34394a.m138170g(this.f131348c.call(), "The seed supplied is null")));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34352g0);
        }
    }

    public C34678i1(InterfaceC34344e0<T> interfaceC34344e0, Callable<R> callable, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        super(interfaceC34344e0);
        this.f131347b = interfaceC39428c;
        this.f131348c = callable;
    }
}
