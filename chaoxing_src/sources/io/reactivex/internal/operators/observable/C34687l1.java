package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34687l1<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<? extends T> f131385a;

    /* renamed from: b */
    public final T f131386b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.l1$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131387a;

        /* renamed from: b */
        public final T f131388b;

        /* renamed from: c */
        public InterfaceC34340b f131389c;

        /* renamed from: d */
        public T f131390d;

        /* renamed from: e */
        public boolean f131391e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131389c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131389c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131391e) {
                return;
            }
            this.f131391e = true;
            T t11 = this.f131390d;
            this.f131390d = null;
            if (t11 == null) {
                t11 = this.f131388b;
            }
            if (t11 != null) {
                this.f131387a.onSuccess(t11);
            } else {
                this.f131387a.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131391e) {
                C41128a.m166350Y(th2);
            } else {
                this.f131391e = true;
                this.f131387a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131391e) {
                return;
            }
            if (this.f131390d == null) {
                this.f131390d = t11;
                return;
            }
            this.f131391e = true;
            this.f131389c.dispose();
            this.f131387a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131389c, interfaceC34340b)) {
                this.f131389c = interfaceC34340b;
                this.f131387a.onSubscribe(this);
            }
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0, T t11) {
            this.f131387a = interfaceC34826l0;
            this.f131388b = t11;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131385a.subscribe(new a(interfaceC34826l0, this.f131386b));
    }

    public C34687l1(InterfaceC34344e0<? extends T> interfaceC34344e0, T t11) {
        this.f131385a = interfaceC34344e0;
        this.f131386b = t11;
    }
}
