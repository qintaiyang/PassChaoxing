package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeSwitchIfEmpty<T> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final InterfaceC34879w<? extends T> f130750b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SwitchIfEmptyMaybeObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T>, InterfaceC34340b {
        private static final long serialVersionUID = -2223459372976438024L;
        final InterfaceC34876t<? super T> downstream;
        final InterfaceC34879w<? extends T> other;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.maybe.MaybeSwitchIfEmpty$SwitchIfEmptyMaybeObserver$a */
        public static final class C34562a<T> implements InterfaceC34876t<T> {

            /* renamed from: a */
            public final InterfaceC34876t<? super T> f130751a;

            /* renamed from: b */
            public final AtomicReference<InterfaceC34340b> f130752b;

            @Override // io.reactivex.InterfaceC34876t
            public void onComplete() {
                this.f130751a.onComplete();
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onError(Throwable th2) {
                this.f130751a.onError(th2);
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this.f130752b, interfaceC34340b);
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSuccess(T t11) {
                this.f130751a.onSuccess(t11);
            }

            public C34562a(InterfaceC34876t<? super T> interfaceC34876t, AtomicReference<InterfaceC34340b> atomicReference) {
                this.f130751a = interfaceC34876t;
                this.f130752b = atomicReference;
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.downstream.onSuccess(t11);
        }

        public SwitchIfEmptyMaybeObserver(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC34879w<? extends T> interfaceC34879w) {
            this.downstream = interfaceC34876t;
            this.other = interfaceC34879w;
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
        public void onComplete() {
            InterfaceC34340b interfaceC34340b = get();
            if (interfaceC34340b != DisposableHelper.DISPOSED && compareAndSet(interfaceC34340b, null)) {
                this.other.subscribe(new C34562a(this.downstream, this));
            }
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
        this.f130777a.subscribe(new SwitchIfEmptyMaybeObserver(interfaceC34876t, this.f130750b));
    }

    public MaybeSwitchIfEmpty(InterfaceC34879w<T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2) {
        super(interfaceC34879w);
        this.f130750b = interfaceC34879w2;
    }
}
