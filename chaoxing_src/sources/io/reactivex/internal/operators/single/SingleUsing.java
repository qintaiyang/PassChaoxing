package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleUsing<T, U> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final Callable<U> f131797a;

    /* renamed from: b */
    public final InterfaceC39440o<? super U, ? extends InterfaceC34832o0<? extends T>> f131798b;

    /* renamed from: c */
    public final InterfaceC39432g<? super U> f131799c;

    /* renamed from: d */
    public final boolean f131800d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class UsingSingleObserver<T, U> extends AtomicReference<Object> implements InterfaceC34826l0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -5331524057054083935L;
        final InterfaceC39432g<? super U> disposer;
        final InterfaceC34826l0<? super T> downstream;
        final boolean eager;
        InterfaceC34340b upstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
            disposeAfter();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.upstream = DisposableHelper.DISPOSED;
            if (this.eager) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.disposer.accept(andSet);
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    th2 = new CompositeException(th2, th3);
                }
            }
            this.downstream.onError(th2);
            if (this.eager) {
                return;
            }
            disposeAfter();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.upstream = DisposableHelper.DISPOSED;
            if (this.eager) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.disposer.accept(andSet);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.downstream.onError(th2);
                    return;
                }
            }
            this.downstream.onSuccess(t11);
            if (this.eager) {
                return;
            }
            disposeAfter();
        }

        public UsingSingleObserver(InterfaceC34826l0<? super T> interfaceC34826l0, U u11, boolean z11, InterfaceC39432g<? super U> interfaceC39432g) {
            super(u11);
            this.downstream = interfaceC34826l0;
            this.eager = z11;
            this.disposer = interfaceC39432g;
        }

        public void disposeAfter() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.disposer.accept(andSet);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        try {
            U uCall = this.f131797a.call();
            try {
                ((InterfaceC34832o0) C34394a.m138170g(this.f131798b.apply(uCall), "The singleFunction returned a null SingleSource")).mo138075d(new UsingSingleObserver(interfaceC34826l0, uCall, this.f131800d, this.f131799c));
            } catch (Throwable th2) {
                th = th2;
                C34348a.m137958b(th);
                if (this.f131800d) {
                    try {
                        this.f131799c.accept(uCall);
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        th = new CompositeException(th, th3);
                    }
                }
                EmptyDisposable.error(th, interfaceC34826l0);
                if (this.f131800d) {
                    return;
                }
                try {
                    this.f131799c.accept(uCall);
                } catch (Throwable th4) {
                    C34348a.m137958b(th4);
                    C41128a.m166350Y(th4);
                }
            }
        } catch (Throwable th5) {
            C34348a.m137958b(th5);
            EmptyDisposable.error(th5, interfaceC34826l0);
        }
    }

    public SingleUsing(Callable<U> callable, InterfaceC39440o<? super U, ? extends InterfaceC34832o0<? extends T>> interfaceC39440o, InterfaceC39432g<? super U> interfaceC39432g, boolean z11) {
        this.f131797a = callable;
        this.f131798b = interfaceC39440o;
        this.f131799c = interfaceC39432g;
        this.f131800d = z11;
    }
}
