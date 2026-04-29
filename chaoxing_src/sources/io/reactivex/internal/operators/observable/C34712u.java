package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.SequentialDisposable;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34712u<T, U> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<? extends T> f131519a;

    /* renamed from: b */
    public final InterfaceC34344e0<U> f131520b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.u$a */
    public final class a implements InterfaceC34352g0<U> {

        /* renamed from: a */
        public final SequentialDisposable f131521a;

        /* renamed from: b */
        public final InterfaceC34352g0<? super T> f131522b;

        /* renamed from: c */
        public boolean f131523c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.observable.u$a$a, reason: collision with other inner class name */
        public final class C42241a implements InterfaceC34352g0<T> {
            public C42241a() {
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onComplete() {
                a.this.f131522b.onComplete();
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onError(Throwable th2) {
                a.this.f131522b.onError(th2);
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onNext(T t11) {
                a.this.f131522b.onNext(t11);
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                a.this.f131521a.update(interfaceC34340b);
            }
        }

        public a(SequentialDisposable sequentialDisposable, InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.f131521a = sequentialDisposable;
            this.f131522b = interfaceC34352g0;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131523c) {
                return;
            }
            this.f131523c = true;
            C34712u.this.f131519a.subscribe(new C42241a());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131523c) {
                C41128a.m166350Y(th2);
            } else {
                this.f131523c = true;
                this.f131522b.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131521a.update(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(U u11) {
            onComplete();
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        interfaceC34352g0.onSubscribe(sequentialDisposable);
        this.f131520b.subscribe(new a(sequentialDisposable, interfaceC34352g0));
    }

    public C34712u(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<U> interfaceC34344e02) {
        this.f131519a = interfaceC34344e0;
        this.f131520b = interfaceC34344e02;
    }
}
