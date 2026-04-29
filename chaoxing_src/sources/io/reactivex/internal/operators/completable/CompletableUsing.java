package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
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
public final class CompletableUsing<R> extends AbstractC34329a {

    /* renamed from: a */
    public final Callable<R> f129971a;

    /* renamed from: b */
    public final InterfaceC39440o<? super R, ? extends InterfaceC34351g> f129972b;

    /* renamed from: c */
    public final InterfaceC39432g<? super R> f129973c;

    /* renamed from: d */
    public final boolean f129974d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class UsingObserver<R> extends AtomicReference<Object> implements InterfaceC34337d, InterfaceC34340b {
        private static final long serialVersionUID = -674404550052917487L;
        final InterfaceC39432g<? super R> disposer;
        final InterfaceC34337d downstream;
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

        @Override // io.reactivex.InterfaceC34337d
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

        @Override // io.reactivex.InterfaceC34337d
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

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public UsingObserver(InterfaceC34337d interfaceC34337d, R r11, InterfaceC39432g<? super R> interfaceC39432g, boolean z11) {
            super(r11);
            this.downstream = interfaceC34337d;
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

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        try {
            R rCall = this.f129971a.call();
            try {
                ((InterfaceC34351g) C34394a.m138170g(this.f129972b.apply(rCall), "The completableFunction returned a null CompletableSource")).mo137903d(new UsingObserver(interfaceC34337d, rCall, this.f129973c, this.f129974d));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                if (this.f129974d) {
                    try {
                        this.f129973c.accept(rCall);
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        EmptyDisposable.error(new CompositeException(th2, th3), interfaceC34337d);
                        return;
                    }
                }
                EmptyDisposable.error(th2, interfaceC34337d);
                if (this.f129974d) {
                    return;
                }
                try {
                    this.f129973c.accept(rCall);
                } catch (Throwable th4) {
                    C34348a.m137958b(th4);
                    C41128a.m166350Y(th4);
                }
            }
        } catch (Throwable th5) {
            C34348a.m137958b(th5);
            EmptyDisposable.error(th5, interfaceC34337d);
        }
    }

    public CompletableUsing(Callable<R> callable, InterfaceC39440o<? super R, ? extends InterfaceC34351g> interfaceC39440o, InterfaceC39432g<? super R> interfaceC39432g, boolean z11) {
        this.f129971a = callable;
        this.f129972b = interfaceC39440o;
        this.f129973c = interfaceC39432g;
        this.f129974d = z11;
    }
}
