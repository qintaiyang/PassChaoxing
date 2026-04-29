package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34355i;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import r40.InterfaceC39428c;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34698p0<T, S> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final Callable<S> f131451a;

    /* renamed from: b */
    public final InterfaceC39428c<S, InterfaceC34355i<T>, S> f131452b;

    /* renamed from: c */
    public final InterfaceC39432g<? super S> f131453c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.p0$a */
    public static final class a<T, S> implements InterfaceC34355i<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131454a;

        /* renamed from: b */
        public final InterfaceC39428c<S, ? super InterfaceC34355i<T>, S> f131455b;

        /* renamed from: c */
        public final InterfaceC39432g<? super S> f131456c;

        /* renamed from: d */
        public S f131457d;

        /* renamed from: e */
        public volatile boolean f131458e;

        /* renamed from: f */
        public boolean f131459f;

        /* renamed from: g */
        public boolean f131460g;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131458e = true;
        }

        /* renamed from: a */
        public final void m138358a(S s11) {
            try {
                this.f131456c.accept(s11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
        }

        /* renamed from: b */
        public void m138359b() {
            S sApply = this.f131457d;
            if (this.f131458e) {
                this.f131457d = null;
                m138358a(sApply);
                return;
            }
            InterfaceC39428c<S, ? super InterfaceC34355i<T>, S> interfaceC39428c = this.f131455b;
            while (!this.f131458e) {
                this.f131460g = false;
                try {
                    sApply = interfaceC39428c.apply(sApply, this);
                    if (this.f131459f) {
                        this.f131458e = true;
                        this.f131457d = null;
                        m138358a(sApply);
                        return;
                    }
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.f131457d = null;
                    this.f131458e = true;
                    onError(th2);
                    m138358a(sApply);
                    return;
                }
            }
            this.f131457d = null;
            m138358a(sApply);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131458e;
        }

        @Override // io.reactivex.InterfaceC34355i
        public void onComplete() {
            if (this.f131459f) {
                return;
            }
            this.f131459f = true;
            this.f131454a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34355i
        public void onError(Throwable th2) {
            if (this.f131459f) {
                C41128a.m166350Y(th2);
                return;
            }
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f131459f = true;
            this.f131454a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34355i
        public void onNext(T t11) {
            if (this.f131459f) {
                return;
            }
            if (this.f131460g) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t11 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.f131460g = true;
                this.f131454a.onNext(t11);
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39428c<S, ? super InterfaceC34355i<T>, S> interfaceC39428c, InterfaceC39432g<? super S> interfaceC39432g, S s11) {
            this.f131454a = interfaceC34352g0;
            this.f131455b = interfaceC39428c;
            this.f131456c = interfaceC39432g;
            this.f131457d = s11;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        try {
            a aVar = new a(interfaceC34352g0, this.f131452b, this.f131453c, this.f131451a.call());
            interfaceC34352g0.onSubscribe(aVar);
            aVar.m138359b();
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34352g0);
        }
    }

    public C34698p0(Callable<S> callable, InterfaceC39428c<S, InterfaceC34355i<T>, S> interfaceC39428c, InterfaceC39432g<? super S> interfaceC39432g) {
        this.f131451a = callable;
        this.f131452b = interfaceC39428c;
        this.f131453c = interfaceC39432g;
    }
}
