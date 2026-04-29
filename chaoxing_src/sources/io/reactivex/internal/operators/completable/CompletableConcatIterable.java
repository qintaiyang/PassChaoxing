package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableConcatIterable extends AbstractC34329a {

    /* renamed from: a */
    public final Iterable<? extends InterfaceC34351g> f129945a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatInnerObserver extends AtomicInteger implements InterfaceC34337d {
        private static final long serialVersionUID = -7965400327305809232L;
        final InterfaceC34337d downstream;

        /* renamed from: sd */
        final SequentialDisposable f129946sd = new SequentialDisposable();
        final Iterator<? extends InterfaceC34351g> sources;

        public void next() {
            if (!this.f129946sd.isDisposed() && getAndIncrement() == 0) {
                Iterator<? extends InterfaceC34351g> it = this.sources;
                while (!this.f129946sd.isDisposed()) {
                    try {
                        if (!it.hasNext()) {
                            this.downstream.onComplete();
                            return;
                        }
                        try {
                            ((InterfaceC34351g) C34394a.m138170g(it.next(), "The CompletableSource returned is null")).mo137903d(this);
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            this.downstream.onError(th2);
                            return;
                        }
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        this.downstream.onError(th3);
                        return;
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
            this.f129946sd.replace(interfaceC34340b);
        }

        public ConcatInnerObserver(InterfaceC34337d interfaceC34337d, Iterator<? extends InterfaceC34351g> it) {
            this.downstream = interfaceC34337d;
            this.sources = it;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            next();
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        try {
            ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(interfaceC34337d, (Iterator) C34394a.m138170g(this.f129945a.iterator(), "The iterator returned is null"));
            interfaceC34337d.onSubscribe(concatInnerObserver.f129946sd);
            concatInnerObserver.next();
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34337d);
        }
    }

    public CompletableConcatIterable(Iterable<? extends InterfaceC34351g> iterable) {
        this.f129945a = iterable;
    }
}
