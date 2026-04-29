package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34657b1<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super Throwable, ? extends InterfaceC34344e0<? extends T>> f131238b;

    /* renamed from: c */
    public final boolean f131239c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.b1$a */
    public static final class a<T> implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131240a;

        /* renamed from: b */
        public final InterfaceC39440o<? super Throwable, ? extends InterfaceC34344e0<? extends T>> f131241b;

        /* renamed from: c */
        public final boolean f131242c;

        /* renamed from: d */
        public final SequentialDisposable f131243d = new SequentialDisposable();

        /* renamed from: e */
        public boolean f131244e;

        /* renamed from: f */
        public boolean f131245f;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131245f) {
                return;
            }
            this.f131245f = true;
            this.f131244e = true;
            this.f131240a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131244e) {
                if (this.f131245f) {
                    C41128a.m166350Y(th2);
                    return;
                } else {
                    this.f131240a.onError(th2);
                    return;
                }
            }
            this.f131244e = true;
            if (this.f131242c && !(th2 instanceof Exception)) {
                this.f131240a.onError(th2);
                return;
            }
            try {
                InterfaceC34344e0<? extends T> interfaceC34344e0Apply = this.f131241b.apply(th2);
                if (interfaceC34344e0Apply != null) {
                    interfaceC34344e0Apply.subscribe(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th2);
                this.f131240a.onError(nullPointerException);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.f131240a.onError(new CompositeException(th2, th3));
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131245f) {
                return;
            }
            this.f131240a.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131243d.replace(interfaceC34340b);
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39440o<? super Throwable, ? extends InterfaceC34344e0<? extends T>> interfaceC39440o, boolean z11) {
            this.f131240a = interfaceC34352g0;
            this.f131241b = interfaceC39440o;
            this.f131242c = z11;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        a aVar = new a(interfaceC34352g0, this.f131238b, this.f131239c);
        interfaceC34352g0.onSubscribe(aVar.f131243d);
        this.f131219a.subscribe(aVar);
    }

    public C34657b1(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super Throwable, ? extends InterfaceC34344e0<? extends T>> interfaceC39440o, boolean z11) {
        super(interfaceC34344e0);
        this.f131238b = interfaceC39440o;
        this.f131239c = z11;
    }
}
