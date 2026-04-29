package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.C34409o;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleDelayWithCompletable<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131744a;

    /* renamed from: b */
    public final InterfaceC34351g f131745b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OtherObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d, InterfaceC34340b {
        private static final long serialVersionUID = -8565274649390031272L;
        final InterfaceC34826l0<? super T> downstream;
        final InterfaceC34832o0<T> source;

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.source.mo138075d(new C34409o(this, this.downstream));
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public OtherObserver(InterfaceC34826l0<? super T> interfaceC34826l0, InterfaceC34832o0<T> interfaceC34832o0) {
            this.downstream = interfaceC34826l0;
            this.source = interfaceC34832o0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131745b.mo137903d(new OtherObserver(interfaceC34826l0, this.f131744a));
    }

    public SingleDelayWithCompletable(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC34351g interfaceC34351g) {
        this.f131744a = interfaceC34832o0;
        this.f131745b = interfaceC34351g;
    }
}
