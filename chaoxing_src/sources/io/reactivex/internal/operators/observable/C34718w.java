package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EmptyComponent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34718w<T> extends AbstractC34652a<T, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.w$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public InterfaceC34352g0<? super T> f131552a;

        /* renamed from: b */
        public InterfaceC34340b f131553b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            InterfaceC34340b interfaceC34340b = this.f131553b;
            this.f131553b = EmptyComponent.INSTANCE;
            this.f131552a = EmptyComponent.asObserver();
            interfaceC34340b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131553b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            InterfaceC34352g0<? super T> interfaceC34352g0 = this.f131552a;
            this.f131553b = EmptyComponent.INSTANCE;
            this.f131552a = EmptyComponent.asObserver();
            interfaceC34352g0.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            InterfaceC34352g0<? super T> interfaceC34352g0 = this.f131552a;
            this.f131553b = EmptyComponent.INSTANCE;
            this.f131552a = EmptyComponent.asObserver();
            interfaceC34352g0.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131552a.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131553b, interfaceC34340b)) {
                this.f131553b = interfaceC34340b;
                this.f131552a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.f131552a = interfaceC34352g0;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0));
    }

    public C34718w(InterfaceC34344e0<T> interfaceC34344e0) {
        super(interfaceC34344e0);
    }
}
