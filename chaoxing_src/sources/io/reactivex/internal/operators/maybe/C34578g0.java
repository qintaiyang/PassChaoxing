package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34578g0<T> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super Throwable, ? extends T> f130810b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.g0$a */
    public static final class a<T> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130811a;

        /* renamed from: b */
        public final InterfaceC39440o<? super Throwable, ? extends T> f130812b;

        /* renamed from: c */
        public InterfaceC34340b f130813c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130813c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130813c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130811a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            try {
                this.f130811a.onSuccess(C34394a.m138170g(this.f130812b.apply(th2), "The valueSupplier returned a null value"));
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.f130811a.onError(new CompositeException(th2, th3));
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130813c, interfaceC34340b)) {
                this.f130813c = interfaceC34340b;
                this.f130811a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.f130811a.onSuccess(t11);
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC39440o<? super Throwable, ? extends T> interfaceC39440o) {
            this.f130811a = interfaceC34876t;
            this.f130812b = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130777a.subscribe(new a(interfaceC34876t, this.f130810b));
    }

    public C34578g0(InterfaceC34879w<T> interfaceC34879w, InterfaceC39440o<? super Throwable, ? extends T> interfaceC39440o) {
        super(interfaceC34879w);
        this.f130810b = interfaceC39440o;
    }
}
