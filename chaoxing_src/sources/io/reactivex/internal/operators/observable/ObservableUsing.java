package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableUsing<T, D> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final Callable<? extends D> f131186a;

    /* renamed from: b */
    public final InterfaceC39440o<? super D, ? extends InterfaceC34344e0<? extends T>> f131187b;

    /* renamed from: c */
    public final InterfaceC39432g<? super D> f131188c;

    /* renamed from: d */
    public final boolean f131189d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class UsingObserver<T, D> extends AtomicBoolean implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = 5904473792286235046L;
        final InterfaceC39432g<? super D> disposer;
        final InterfaceC34352g0<? super T> downstream;
        final boolean eager;
        final D resource;
        InterfaceC34340b upstream;

        public void disposeAfter() {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (!this.eager) {
                this.downstream.onComplete();
                this.upstream.dispose();
                disposeAfter();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.downstream.onError(th2);
                    return;
                }
            }
            this.upstream.dispose();
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (!this.eager) {
                this.downstream.onError(th2);
                this.upstream.dispose();
                disposeAfter();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    th2 = new CompositeException(th2, th3);
                }
            }
            this.upstream.dispose();
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public UsingObserver(InterfaceC34352g0<? super T> interfaceC34352g0, D d11, InterfaceC39432g<? super D> interfaceC39432g, boolean z11) {
            this.downstream = interfaceC34352g0;
            this.resource = d11;
            this.disposer = interfaceC39432g;
            this.eager = z11;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            disposeAfter();
            this.upstream.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return get();
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        try {
            D dCall = this.f131186a.call();
            try {
                ((InterfaceC34344e0) C34394a.m138170g(this.f131187b.apply(dCall), "The sourceSupplier returned a null ObservableSource")).subscribe(new UsingObserver(interfaceC34352g0, dCall, this.f131188c, this.f131189d));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                try {
                    this.f131188c.accept(dCall);
                    EmptyDisposable.error(th2, interfaceC34352g0);
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    EmptyDisposable.error(new CompositeException(th2, th3), interfaceC34352g0);
                }
            }
        } catch (Throwable th4) {
            C34348a.m137958b(th4);
            EmptyDisposable.error(th4, interfaceC34352g0);
        }
    }

    public ObservableUsing(Callable<? extends D> callable, InterfaceC39440o<? super D, ? extends InterfaceC34344e0<? extends T>> interfaceC39440o, InterfaceC39432g<? super D> interfaceC39432g, boolean z11) {
        this.f131186a = callable;
        this.f131187b = interfaceC39440o;
        this.f131188c = interfaceC39432g;
        this.f131189d = z11;
    }
}
