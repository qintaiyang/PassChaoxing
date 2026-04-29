package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import t40.InterfaceC40182f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeSwitchIfEmptySingle<T> extends AbstractC34356i0<T> implements InterfaceC40182f<T> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130753a;

    /* renamed from: b */
    public final InterfaceC34832o0<? extends T> f130754b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SwitchIfEmptyMaybeObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T>, InterfaceC34340b {
        private static final long serialVersionUID = 4603919676453758899L;
        final InterfaceC34826l0<? super T> downstream;
        final InterfaceC34832o0<? extends T> other;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.maybe.MaybeSwitchIfEmptySingle$SwitchIfEmptyMaybeObserver$a */
        public static final class C34563a<T> implements InterfaceC34826l0<T> {

            /* renamed from: a */
            public final InterfaceC34826l0<? super T> f130755a;

            /* renamed from: b */
            public final AtomicReference<InterfaceC34340b> f130756b;

            @Override // io.reactivex.InterfaceC34826l0
            public void onError(Throwable th2) {
                this.f130755a.onError(th2);
            }

            @Override // io.reactivex.InterfaceC34826l0
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this.f130756b, interfaceC34340b);
            }

            @Override // io.reactivex.InterfaceC34826l0
            public void onSuccess(T t11) {
                this.f130755a.onSuccess(t11);
            }

            public C34563a(InterfaceC34826l0<? super T> interfaceC34826l0, AtomicReference<InterfaceC34340b> atomicReference) {
                this.f130755a = interfaceC34826l0;
                this.f130756b = atomicReference;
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

        public SwitchIfEmptyMaybeObserver(InterfaceC34826l0<? super T> interfaceC34826l0, InterfaceC34832o0<? extends T> interfaceC34832o0) {
            this.downstream = interfaceC34826l0;
            this.other = interfaceC34832o0;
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
                this.other.mo138075d(new C34563a(this.downstream, this));
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f130753a.subscribe(new SwitchIfEmptyMaybeObserver(interfaceC34826l0, this.f130754b));
    }

    @Override // t40.InterfaceC40182f
    public InterfaceC34879w<T> source() {
        return this.f130753a;
    }

    public MaybeSwitchIfEmptySingle(InterfaceC34879w<T> interfaceC34879w, InterfaceC34832o0<? extends T> interfaceC34832o0) {
        this.f130753a = interfaceC34879w;
        this.f130754b = interfaceC34832o0;
    }
}
