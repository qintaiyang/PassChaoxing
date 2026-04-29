package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import p40.InterfaceC38910f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableRangeLong extends AbstractC34882z<Long> {

    /* renamed from: a */
    public final long f131084a;

    /* renamed from: b */
    public final long f131085b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RangeDisposable extends BasicIntQueueDisposable<Long> {
        private static final long serialVersionUID = 396518478098735504L;
        final InterfaceC34352g0<? super Long> downstream;
        final long end;
        boolean fused;
        long index;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            set(1);
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 1) == 0) {
                return 0;
            }
            this.fused = true;
            return 1;
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.index = this.end;
            lazySet(1);
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.index == this.end;
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public Long poll() throws Exception {
            long j11 = this.index;
            if (j11 != this.end) {
                this.index = 1 + j11;
                return Long.valueOf(j11);
            }
            lazySet(1);
            return null;
        }

        public void run() {
            if (this.fused) {
                return;
            }
            InterfaceC34352g0<? super Long> interfaceC34352g0 = this.downstream;
            long j11 = this.end;
            for (long j12 = this.index; j12 != j11 && get() == 0; j12++) {
                interfaceC34352g0.onNext(Long.valueOf(j12));
            }
            if (get() == 0) {
                lazySet(1);
                interfaceC34352g0.onComplete();
            }
        }

        public RangeDisposable(InterfaceC34352g0<? super Long> interfaceC34352g0, long j11, long j12) {
            this.downstream = interfaceC34352g0;
            this.index = j11;
            this.end = j12;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super Long> interfaceC34352g0) {
        long j11 = this.f131084a;
        RangeDisposable rangeDisposable = new RangeDisposable(interfaceC34352g0, j11, this.f131085b + j11);
        interfaceC34352g0.onSubscribe(rangeDisposable);
        rangeDisposable.run();
    }

    public ObservableRangeLong(long j11, long j12) {
        this.f131084a = j11;
        this.f131085b = j12;
    }
}
