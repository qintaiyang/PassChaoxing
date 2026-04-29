package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import r40.InterfaceC39429d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableRetryBiPredicate<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39429d<? super Integer, ? super Throwable> f131113b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RetryBiObserver<T> extends AtomicInteger implements InterfaceC34352g0<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final InterfaceC34352g0<? super T> downstream;
        final InterfaceC39429d<? super Integer, ? super Throwable> predicate;
        int retries;
        final InterfaceC34344e0<? extends T> source;
        final SequentialDisposable upstream;

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            try {
                InterfaceC39429d<? super Integer, ? super Throwable> interfaceC39429d = this.predicate;
                int i11 = this.retries + 1;
                this.retries = i11;
                if (interfaceC39429d.test(Integer.valueOf(i11), th2)) {
                    subscribeNext();
                } else {
                    this.downstream.onError(th2);
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.upstream.replace(interfaceC34340b);
        }

        public RetryBiObserver(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39429d<? super Integer, ? super Throwable> interfaceC39429d, SequentialDisposable sequentialDisposable, InterfaceC34344e0<? extends T> interfaceC34344e0) {
            this.downstream = interfaceC34352g0;
            this.upstream = sequentialDisposable;
            this.source = interfaceC34344e0;
            this.predicate = interfaceC39429d;
        }

        public void subscribeNext() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.upstream.isDisposed()) {
                    this.source.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        interfaceC34352g0.onSubscribe(sequentialDisposable);
        new RetryBiObserver(interfaceC34352g0, this.f131113b, sequentialDisposable, this.f131219a).subscribeNext();
    }

    public ObservableRetryBiPredicate(AbstractC34882z<T> abstractC34882z, InterfaceC39429d<? super Integer, ? super Throwable> interfaceC39429d) {
        super(abstractC34882z);
        this.f131113b = interfaceC39429d;
    }
}
