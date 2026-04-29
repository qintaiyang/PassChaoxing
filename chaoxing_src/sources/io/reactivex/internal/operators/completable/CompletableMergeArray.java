package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableMergeArray extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g[] f129958a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerCompletableObserver extends AtomicInteger implements InterfaceC34337d {
        private static final long serialVersionUID = -8360547806504310570L;
        final InterfaceC34337d downstream;
        final AtomicBoolean once;
        final C34339a set;

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.set.dispose();
            if (this.once.compareAndSet(false, true)) {
                this.downstream.onError(th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.set.mo137940c(interfaceC34340b);
        }

        public InnerCompletableObserver(InterfaceC34337d interfaceC34337d, AtomicBoolean atomicBoolean, C34339a c34339a, int i11) {
            this.downstream = interfaceC34337d;
            this.once = atomicBoolean;
            this.set = c34339a;
            lazySet(i11);
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            if (decrementAndGet() == 0 && this.once.compareAndSet(false, true)) {
                this.downstream.onComplete();
            }
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        C34339a c34339a = new C34339a();
        InnerCompletableObserver innerCompletableObserver = new InnerCompletableObserver(interfaceC34337d, new AtomicBoolean(), c34339a, this.f129958a.length + 1);
        interfaceC34337d.onSubscribe(c34339a);
        for (InterfaceC34351g interfaceC34351g : this.f129958a) {
            if (c34339a.isDisposed()) {
                return;
            }
            if (interfaceC34351g == null) {
                c34339a.dispose();
                innerCompletableObserver.onError(new NullPointerException("A completable source is null"));
                return;
            }
            interfaceC34351g.mo137903d(innerCompletableObserver);
        }
        innerCompletableObserver.onComplete();
    }

    public CompletableMergeArray(InterfaceC34351g[] interfaceC34351gArr) {
        this.f129958a = interfaceC34351gArr;
    }
}
