package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import java.util.Collection;
import java.util.concurrent.Callable;
import t40.InterfaceC40180d;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34720w1<T, U extends Collection<? super T>> extends AbstractC34356i0<U> implements InterfaceC40180d<U> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131555a;

    /* renamed from: b */
    public final Callable<U> f131556b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.w1$a */
    public static final class a<T, U extends Collection<? super T>> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super U> f131557a;

        /* renamed from: b */
        public U f131558b;

        /* renamed from: c */
        public InterfaceC34340b f131559c;

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131558b = null;
            this.f131557a.onError(th2);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131559c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131559c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            U u11 = this.f131558b;
            this.f131558b = null;
            this.f131557a.onSuccess(u11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131558b.add(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131559c, interfaceC34340b)) {
                this.f131559c = interfaceC34340b;
                this.f131557a.onSubscribe(this);
            }
        }

        public a(InterfaceC34826l0<? super U> interfaceC34826l0, U u11) {
            this.f131557a = interfaceC34826l0;
            this.f131558b = u11;
        }
    }

    public C34720w1(InterfaceC34344e0<T> interfaceC34344e0, int i11) {
        this.f131555a = interfaceC34344e0;
        this.f131556b = Functions.m138125f(i11);
    }

    @Override // t40.InterfaceC40180d
    /* renamed from: a */
    public AbstractC34882z<U> mo138299a() {
        return C41128a.m166343R(new C34717v1(this.f131555a, this.f131556b));
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super U> interfaceC34826l0) {
        try {
            this.f131555a.subscribe(new a(interfaceC34826l0, (Collection) C34394a.m138170g(this.f131556b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34826l0);
        }
    }

    public C34720w1(InterfaceC34344e0<T> interfaceC34344e0, Callable<U> callable) {
        this.f131555a = interfaceC34344e0;
        this.f131556b = callable;
    }
}
