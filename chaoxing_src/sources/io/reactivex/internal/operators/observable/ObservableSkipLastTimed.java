package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.C34772a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableSkipLastTimed<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final long f131149b;

    /* renamed from: c */
    public final TimeUnit f131150c;

    /* renamed from: d */
    public final AbstractC34354h0 f131151d;

    /* renamed from: e */
    public final int f131152e;

    /* renamed from: f */
    public final boolean f131153f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SkipLastTimedObserver<T> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -5677354903406201275L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        final InterfaceC34352g0<? super T> downstream;
        Throwable error;
        final C34772a<Object> queue;
        final AbstractC34354h0 scheduler;
        final long time;
        final TimeUnit unit;
        InterfaceC34340b upstream;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC34352g0<? super T> interfaceC34352g0 = this.downstream;
            C34772a<Object> c34772a = this.queue;
            boolean z11 = this.delayError;
            TimeUnit timeUnit = this.unit;
            AbstractC34354h0 abstractC34354h0 = this.scheduler;
            long j11 = this.time;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z12 = this.done;
                Long l11 = (Long) c34772a.peek();
                boolean z13 = l11 == null;
                long jMo137965e = abstractC34354h0.mo137965e(timeUnit);
                if (!z13 && l11.longValue() > jMo137965e - j11) {
                    z13 = true;
                }
                if (z12) {
                    if (!z11) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            this.queue.clear();
                            interfaceC34352g0.onError(th2);
                            return;
                        } else if (z13) {
                            interfaceC34352g0.onComplete();
                            return;
                        }
                    } else if (z13) {
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            interfaceC34352g0.onError(th3);
                            return;
                        } else {
                            interfaceC34352g0.onComplete();
                            return;
                        }
                    }
                }
                if (z13) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    c34772a.poll();
                    interfaceC34352g0.onNext(c34772a.poll());
                }
            }
            this.queue.clear();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.queue.offer(Long.valueOf(this.scheduler.mo137965e(this.unit)), t11);
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public SkipLastTimedObserver(InterfaceC34352g0<? super T> interfaceC34352g0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, boolean z11) {
            this.downstream = interfaceC34352g0;
            this.time = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
            this.queue = new C34772a<>(i11);
            this.delayError = z11;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new SkipLastTimedObserver(interfaceC34352g0, this.f131149b, this.f131150c, this.f131151d, this.f131152e, this.f131153f));
    }

    public ObservableSkipLastTimed(InterfaceC34344e0<T> interfaceC34344e0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, boolean z11) {
        super(interfaceC34344e0);
        this.f131149b = j11;
        this.f131150c = timeUnit;
        this.f131151d = abstractC34354h0;
        this.f131152e = i11;
        this.f131153f = z11;
    }
}
