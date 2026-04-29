package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableMergeIterable extends AbstractC34329a {

    /* renamed from: a */
    public final Iterable<? extends InterfaceC34351g> f129959a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MergeCompletableObserver extends AtomicBoolean implements InterfaceC34337d {
        private static final long serialVersionUID = -7730517613164279224L;
        final InterfaceC34337d downstream;
        final C34339a set;
        final AtomicInteger wip;

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            if (this.wip.decrementAndGet() == 0 && compareAndSet(false, true)) {
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.set.dispose();
            if (compareAndSet(false, true)) {
                this.downstream.onError(th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.set.mo137940c(interfaceC34340b);
        }

        public MergeCompletableObserver(InterfaceC34337d interfaceC34337d, C34339a c34339a, AtomicInteger atomicInteger) {
            this.downstream = interfaceC34337d;
            this.set = c34339a;
            this.wip = atomicInteger;
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        C34339a c34339a = new C34339a();
        interfaceC34337d.onSubscribe(c34339a);
        try {
            Iterator it = (Iterator) C34394a.m138170g(this.f129959a.iterator(), "The source iterator returned is null");
            AtomicInteger atomicInteger = new AtomicInteger(1);
            MergeCompletableObserver mergeCompletableObserver = new MergeCompletableObserver(interfaceC34337d, c34339a, atomicInteger);
            while (!c34339a.isDisposed()) {
                try {
                    if (!it.hasNext()) {
                        mergeCompletableObserver.onComplete();
                        return;
                    }
                    if (c34339a.isDisposed()) {
                        return;
                    }
                    try {
                        InterfaceC34351g interfaceC34351g = (InterfaceC34351g) C34394a.m138170g(it.next(), "The iterator returned a null CompletableSource");
                        if (c34339a.isDisposed()) {
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        interfaceC34351g.mo137903d(mergeCompletableObserver);
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        c34339a.dispose();
                        mergeCompletableObserver.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    c34339a.dispose();
                    mergeCompletableObserver.onError(th3);
                    return;
                }
            }
        } catch (Throwable th4) {
            C34348a.m137958b(th4);
            interfaceC34337d.onError(th4);
        }
    }

    public CompletableMergeIterable(Iterable<? extends InterfaceC34351g> iterable) {
        this.f129959a = iterable;
    }
}
