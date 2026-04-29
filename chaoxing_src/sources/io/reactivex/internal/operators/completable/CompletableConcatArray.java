package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableConcatArray extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g[] f129943a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatInnerObserver extends AtomicInteger implements InterfaceC34337d {
        private static final long serialVersionUID = -7965400327305809232L;
        final InterfaceC34337d downstream;
        int index;

        /* renamed from: sd */
        final SequentialDisposable f129944sd = new SequentialDisposable();
        final InterfaceC34351g[] sources;

        public void next() {
            if (!this.f129944sd.isDisposed() && getAndIncrement() == 0) {
                InterfaceC34351g[] interfaceC34351gArr = this.sources;
                while (!this.f129944sd.isDisposed()) {
                    int i11 = this.index;
                    this.index = i11 + 1;
                    if (i11 == interfaceC34351gArr.length) {
                        this.downstream.onComplete();
                        return;
                    } else {
                        interfaceC34351gArr[i11].mo137903d(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f129944sd.replace(interfaceC34340b);
        }

        public ConcatInnerObserver(InterfaceC34337d interfaceC34337d, InterfaceC34351g[] interfaceC34351gArr) {
            this.downstream = interfaceC34337d;
            this.sources = interfaceC34351gArr;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            next();
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(interfaceC34337d, this.f129943a);
        interfaceC34337d.onSubscribe(concatInnerObserver.f129944sd);
        concatInnerObserver.next();
    }

    public CompletableConcatArray(InterfaceC34351g[] interfaceC34351gArr) {
        this.f129943a = interfaceC34351gArr;
    }
}
