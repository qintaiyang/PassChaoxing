package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeOnErrorNext<T> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super Throwable, ? extends InterfaceC34879w<? extends T>> f130745b;

    /* renamed from: c */
    public final boolean f130746c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OnErrorNextMaybeObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T>, InterfaceC34340b {
        private static final long serialVersionUID = 2026620218879969836L;
        final boolean allowFatal;
        final InterfaceC34876t<? super T> downstream;
        final InterfaceC39440o<? super Throwable, ? extends InterfaceC34879w<? extends T>> resumeFunction;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.maybe.MaybeOnErrorNext$OnErrorNextMaybeObserver$a */
        public static final class C34560a<T> implements InterfaceC34876t<T> {

            /* renamed from: a */
            public final InterfaceC34876t<? super T> f130747a;

            /* renamed from: b */
            public final AtomicReference<InterfaceC34340b> f130748b;

            @Override // io.reactivex.InterfaceC34876t
            public void onComplete() {
                this.f130747a.onComplete();
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onError(Throwable th2) {
                this.f130747a.onError(th2);
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this.f130748b, interfaceC34340b);
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSuccess(T t11) {
                this.f130747a.onSuccess(t11);
            }

            public C34560a(InterfaceC34876t<? super T> interfaceC34876t, AtomicReference<InterfaceC34340b> atomicReference) {
                this.f130747a = interfaceC34876t;
                this.f130748b = atomicReference;
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            if (!this.allowFatal && !(th2 instanceof Exception)) {
                this.downstream.onError(th2);
                return;
            }
            try {
                InterfaceC34879w interfaceC34879w = (InterfaceC34879w) C34394a.m138170g(this.resumeFunction.apply(th2), "The resumeFunction returned a null MaybeSource");
                DisposableHelper.replace(this, null);
                interfaceC34879w.subscribe(new C34560a(this.downstream, this));
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.downstream.onSuccess(t11);
        }

        public OnErrorNextMaybeObserver(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC39440o<? super Throwable, ? extends InterfaceC34879w<? extends T>> interfaceC39440o, boolean z11) {
            this.downstream = interfaceC34876t;
            this.resumeFunction = interfaceC39440o;
            this.allowFatal = z11;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130777a.subscribe(new OnErrorNextMaybeObserver(interfaceC34876t, this.f130745b, this.f130746c));
    }

    public MaybeOnErrorNext(InterfaceC34879w<T> interfaceC34879w, InterfaceC39440o<? super Throwable, ? extends InterfaceC34879w<? extends T>> interfaceC39440o, boolean z11) {
        super(interfaceC34879w);
        this.f130745b = interfaceC39440o;
        this.f130746c = z11;
    }
}
