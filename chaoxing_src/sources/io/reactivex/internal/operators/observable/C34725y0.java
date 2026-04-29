package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34725y0<T, R> extends AbstractC34652a<T, InterfaceC34344e0<? extends R>> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> f131590b;

    /* renamed from: c */
    public final InterfaceC39440o<? super Throwable, ? extends InterfaceC34344e0<? extends R>> f131591c;

    /* renamed from: d */
    public final Callable<? extends InterfaceC34344e0<? extends R>> f131592d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.y0$a */
    public static final class a<T, R> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super InterfaceC34344e0<? extends R>> f131593a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> f131594b;

        /* renamed from: c */
        public final InterfaceC39440o<? super Throwable, ? extends InterfaceC34344e0<? extends R>> f131595c;

        /* renamed from: d */
        public final Callable<? extends InterfaceC34344e0<? extends R>> f131596d;

        /* renamed from: e */
        public InterfaceC34340b f131597e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131597e.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131597e.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            try {
                this.f131593a.onNext((InterfaceC34344e0) C34394a.m138170g(this.f131596d.call(), "The onComplete ObservableSource returned is null"));
                this.f131593a.onComplete();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131593a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            try {
                this.f131593a.onNext((InterfaceC34344e0) C34394a.m138170g(this.f131595c.apply(th2), "The onError ObservableSource returned is null"));
                this.f131593a.onComplete();
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.f131593a.onError(new CompositeException(th2, th3));
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            try {
                this.f131593a.onNext((InterfaceC34344e0) C34394a.m138170g(this.f131594b.apply(t11), "The onNext ObservableSource returned is null"));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131593a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131597e, interfaceC34340b)) {
                this.f131597e = interfaceC34340b;
                this.f131593a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super InterfaceC34344e0<? extends R>> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, InterfaceC39440o<? super Throwable, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o2, Callable<? extends InterfaceC34344e0<? extends R>> callable) {
            this.f131593a = interfaceC34352g0;
            this.f131594b = interfaceC39440o;
            this.f131595c = interfaceC39440o2;
            this.f131596d = callable;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super InterfaceC34344e0<? extends R>> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131590b, this.f131591c, this.f131592d));
    }

    public C34725y0(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, InterfaceC39440o<? super Throwable, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o2, Callable<? extends InterfaceC34344e0<? extends R>> callable) {
        super(interfaceC34344e0);
        this.f131590b = interfaceC39440o;
        this.f131591c = interfaceC39440o2;
        this.f131592d = callable;
    }
}
