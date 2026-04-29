package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import r40.InterfaceC39426a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34581i<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130827a;

    /* renamed from: b */
    public final InterfaceC39426a f130828b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.i$a */
    public final class a implements InterfaceC34876t<T> {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130829a;

        public a(InterfaceC34876t<? super T> interfaceC34876t) {
            this.f130829a = interfaceC34876t;
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            try {
                C34581i.this.f130828b.run();
                this.f130829a.onComplete();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130829a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            try {
                C34581i.this.f130828b.run();
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f130829a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f130829a.onSubscribe(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            try {
                C34581i.this.f130828b.run();
                this.f130829a.onSuccess(t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130829a.onError(th2);
            }
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130827a.subscribe(new a(interfaceC34876t));
    }

    public C34581i(InterfaceC34879w<T> interfaceC34879w, InterfaceC39426a interfaceC39426a) {
        this.f130827a = interfaceC34879w;
        this.f130828b = interfaceC39426a;
    }
}
