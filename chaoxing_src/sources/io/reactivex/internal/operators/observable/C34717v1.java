package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import java.util.Collection;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34717v1<T, U extends Collection<? super T>> extends AbstractC34652a<T, U> {

    /* renamed from: b */
    public final Callable<U> f131548b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.v1$a */
    public static final class a<T, U extends Collection<? super T>> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super U> f131549a;

        /* renamed from: b */
        public InterfaceC34340b f131550b;

        /* renamed from: c */
        public U f131551c;

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131551c = null;
            this.f131549a.onError(th2);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131550b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131550b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            U u11 = this.f131551c;
            this.f131551c = null;
            this.f131549a.onNext(u11);
            this.f131549a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131551c.add(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131550b, interfaceC34340b)) {
                this.f131550b = interfaceC34340b;
                this.f131549a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super U> interfaceC34352g0, U u11) {
            this.f131549a = interfaceC34352g0;
            this.f131551c = u11;
        }
    }

    public C34717v1(InterfaceC34344e0<T> interfaceC34344e0, int i11) {
        super(interfaceC34344e0);
        this.f131548b = Functions.m138125f(i11);
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super U> interfaceC34352g0) {
        try {
            this.f131219a.subscribe(new a(interfaceC34352g0, (Collection) C34394a.m138170g(this.f131548b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34352g0);
        }
    }

    public C34717v1(InterfaceC34344e0<T> interfaceC34344e0, Callable<U> callable) {
        super(interfaceC34344e0);
        this.f131548b = callable;
    }
}
