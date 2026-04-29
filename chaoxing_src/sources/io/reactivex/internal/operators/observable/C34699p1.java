package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.SequentialDisposable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34699p1<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC34344e0<? extends T> f131461b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.p1$a */
    public static final class a<T> implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131462a;

        /* renamed from: b */
        public final InterfaceC34344e0<? extends T> f131463b;

        /* renamed from: d */
        public boolean f131465d = true;

        /* renamed from: c */
        public final SequentialDisposable f131464c = new SequentialDisposable();

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (!this.f131465d) {
                this.f131462a.onComplete();
            } else {
                this.f131465d = false;
                this.f131463b.subscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131462a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131465d) {
                this.f131465d = false;
            }
            this.f131462a.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131464c.update(interfaceC34340b);
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC34344e0<? extends T> interfaceC34344e0) {
            this.f131462a = interfaceC34352g0;
            this.f131463b = interfaceC34344e0;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        a aVar = new a(interfaceC34352g0, this.f131461b);
        interfaceC34352g0.onSubscribe(aVar.f131464c);
        this.f131219a.subscribe(aVar);
    }

    public C34699p1(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02) {
        super(interfaceC34344e0);
        this.f131461b = interfaceC34344e02;
    }
}
