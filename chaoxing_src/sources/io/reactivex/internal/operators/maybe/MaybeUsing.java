package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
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
public final class MaybeUsing<T, D> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final Callable<? extends D> f130770a;

    /* renamed from: b */
    public final InterfaceC39440o<? super D, ? extends InterfaceC34879w<? extends T>> f130771b;

    /* renamed from: c */
    public final InterfaceC39432g<? super D> f130772c;

    /* renamed from: d */
    public final boolean f130773d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class UsingObserver<T, D> extends AtomicReference<Object> implements InterfaceC34876t<T>, InterfaceC34340b {
        private static final long serialVersionUID = -674404550052917487L;
        final InterfaceC39432g<? super D> disposer;
        final InterfaceC34876t<? super T> downstream;
        final boolean eager;
        InterfaceC34340b upstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
            disposeResourceAfter();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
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
            this.downstream.onComplete();
            if (this.eager) {
                return;
            }
            disposeResourceAfter();
        }

        @Override // io.reactivex.InterfaceC34876t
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
            disposeResourceAfter();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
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
            disposeResourceAfter();
        }

        public UsingObserver(InterfaceC34876t<? super T> interfaceC34876t, D d11, InterfaceC39432g<? super D> interfaceC39432g, boolean z11) {
            super(d11);
            this.downstream = interfaceC34876t;
            this.disposer = interfaceC39432g;
            this.eager = z11;
        }

        public void disposeResourceAfter() {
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

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        try {
            D dCall = this.f130770a.call();
            try {
                ((InterfaceC34879w) C34394a.m138170g(this.f130771b.apply(dCall), "The sourceSupplier returned a null MaybeSource")).subscribe(new UsingObserver(interfaceC34876t, dCall, this.f130772c, this.f130773d));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                if (this.f130773d) {
                    try {
                        this.f130772c.accept(dCall);
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        EmptyDisposable.error(new CompositeException(th2, th3), interfaceC34876t);
                        return;
                    }
                }
                EmptyDisposable.error(th2, interfaceC34876t);
                if (this.f130773d) {
                    return;
                }
                try {
                    this.f130772c.accept(dCall);
                } catch (Throwable th4) {
                    C34348a.m137958b(th4);
                    C41128a.m166350Y(th4);
                }
            }
        } catch (Throwable th5) {
            C34348a.m137958b(th5);
            EmptyDisposable.error(th5, interfaceC34876t);
        }
    }

    public MaybeUsing(Callable<? extends D> callable, InterfaceC39440o<? super D, ? extends InterfaceC34879w<? extends T>> interfaceC39440o, InterfaceC39432g<? super D> interfaceC39432g, boolean z11) {
        this.f130770a = callable;
        this.f130771b = interfaceC39440o;
        this.f130772c = interfaceC39432g;
        this.f130773d = z11;
    }
}
