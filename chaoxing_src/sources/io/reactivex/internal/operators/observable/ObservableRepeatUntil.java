package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import r40.InterfaceC39430e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableRepeatUntil<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39430e f131094b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RepeatUntilObserver<T> extends AtomicInteger implements InterfaceC34352g0<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final InterfaceC34352g0<? super T> downstream;
        final InterfaceC34344e0<? extends T> source;
        final InterfaceC39430e stop;
        final SequentialDisposable upstream;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            try {
                if (this.stop.getAsBoolean()) {
                    this.downstream.onComplete();
                } else {
                    subscribeNext();
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.downstream.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.upstream.replace(interfaceC34340b);
        }

        public RepeatUntilObserver(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39430e interfaceC39430e, SequentialDisposable sequentialDisposable, InterfaceC34344e0<? extends T> interfaceC34344e0) {
            this.downstream = interfaceC34352g0;
            this.upstream = sequentialDisposable;
            this.source = interfaceC34344e0;
            this.stop = interfaceC39430e;
        }

        public void subscribeNext() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                do {
                    this.source.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        interfaceC34352g0.onSubscribe(sequentialDisposable);
        new RepeatUntilObserver(interfaceC34352g0, this.f131094b, sequentialDisposable, this.f131219a).subscribeNext();
    }

    public ObservableRepeatUntil(AbstractC34882z<T> abstractC34882z, InterfaceC39430e interfaceC39430e) {
        super(abstractC34882z);
        this.f131094b = interfaceC39430e;
    }
}
