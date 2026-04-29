package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39428c;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeFlatMapBiSelector<T, U, R> extends AbstractC34565a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends U>> f130720b;

    /* renamed from: c */
    public final InterfaceC39428c<? super T, ? super U, ? extends R> f130721c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapBiMainObserver<T, U, R> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends U>> f130722a;

        /* renamed from: b */
        public final InnerObserver<T, U, R> f130723b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class InnerObserver<T, U, R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<U> {
            private static final long serialVersionUID = -2897979525538174559L;
            final InterfaceC34876t<? super R> downstream;
            final InterfaceC39428c<? super T, ? super U, ? extends R> resultSelector;
            T value;

            @Override // io.reactivex.InterfaceC34876t
            public void onComplete() {
                this.downstream.onComplete();
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onError(Throwable th2) {
                this.downstream.onError(th2);
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSuccess(U u11) {
                T t11 = this.value;
                this.value = null;
                try {
                    this.downstream.onSuccess(C34394a.m138170g(this.resultSelector.apply(t11, u11), "The resultSelector returned a null value"));
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.downstream.onError(th2);
                }
            }

            public InnerObserver(InterfaceC34876t<? super R> interfaceC34876t, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
                this.downstream = interfaceC34876t;
                this.resultSelector = interfaceC39428c;
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this.f130723b);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.f130723b.get());
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130723b.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130723b.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this.f130723b, interfaceC34340b)) {
                this.f130723b.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            try {
                InterfaceC34879w interfaceC34879w = (InterfaceC34879w) C34394a.m138170g(this.f130722a.apply(t11), "The mapper returned a null MaybeSource");
                if (DisposableHelper.replace(this.f130723b, null)) {
                    InnerObserver<T, U, R> innerObserver = this.f130723b;
                    innerObserver.value = t11;
                    interfaceC34879w.subscribe(innerObserver);
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130723b.downstream.onError(th2);
            }
        }

        public FlatMapBiMainObserver(InterfaceC34876t<? super R> interfaceC34876t, InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
            this.f130723b = new InnerObserver<>(interfaceC34876t, interfaceC39428c);
            this.f130722a = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super R> interfaceC34876t) {
        this.f130777a.subscribe(new FlatMapBiMainObserver(interfaceC34876t, this.f130720b, this.f130721c));
    }

    public MaybeFlatMapBiSelector(InterfaceC34879w<T> interfaceC34879w, InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        super(interfaceC34879w);
        this.f130720b = interfaceC39440o;
        this.f130721c = interfaceC39428c;
    }
}
