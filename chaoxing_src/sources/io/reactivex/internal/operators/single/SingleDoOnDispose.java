package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39426a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleDoOnDispose<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131754a;

    /* renamed from: b */
    public final InterfaceC39426a f131755b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DoOnDisposeObserver<T> extends AtomicReference<InterfaceC39426a> implements InterfaceC34826l0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -8583764624474935784L;
        final InterfaceC34826l0<? super T> downstream;
        InterfaceC34340b upstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            InterfaceC39426a andSet = getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
                this.upstream.dispose();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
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
            this.downstream.onSuccess(t11);
        }

        public DoOnDisposeObserver(InterfaceC34826l0<? super T> interfaceC34826l0, InterfaceC39426a interfaceC39426a) {
            this.downstream = interfaceC34826l0;
            lazySet(interfaceC39426a);
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131754a.mo138075d(new DoOnDisposeObserver(interfaceC34826l0, this.f131755b));
    }

    public SingleDoOnDispose(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39426a interfaceC39426a) {
        this.f131754a = interfaceC34832o0;
        this.f131755b = interfaceC39426a;
    }
}
