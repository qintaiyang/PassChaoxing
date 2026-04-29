package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.C34772a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableTakeLastTimed<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final long f131159b;

    /* renamed from: c */
    public final long f131160c;

    /* renamed from: d */
    public final TimeUnit f131161d;

    /* renamed from: e */
    public final AbstractC34354h0 f131162e;

    /* renamed from: f */
    public final int f131163f;

    /* renamed from: g */
    public final boolean f131164g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TakeLastTimedObserver<T> extends AtomicBoolean implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -5677354903406201275L;
        volatile boolean cancelled;
        final long count;
        final boolean delayError;
        final InterfaceC34352g0<? super T> downstream;
        Throwable error;
        final C34772a<Object> queue;
        final AbstractC34354h0 scheduler;
        final long time;
        final TimeUnit unit;
        InterfaceC34340b upstream;

        public void drain() {
            Throwable th2;
            if (compareAndSet(false, true)) {
                InterfaceC34352g0<? super T> interfaceC34352g0 = this.downstream;
                C34772a<Object> c34772a = this.queue;
                boolean z11 = this.delayError;
                long jMo137965e = this.scheduler.mo137965e(this.unit) - this.time;
                while (!this.cancelled) {
                    if (!z11 && (th2 = this.error) != null) {
                        c34772a.clear();
                        interfaceC34352g0.onError(th2);
                        return;
                    }
                    Object objPoll = c34772a.poll();
                    if (objPoll == null) {
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            interfaceC34352g0.onError(th3);
                            return;
                        } else {
                            interfaceC34352g0.onComplete();
                            return;
                        }
                    }
                    Object objPoll2 = c34772a.poll();
                    if (((Long) objPoll).longValue() >= jMo137965e) {
                        interfaceC34352g0.onNext(objPoll2);
                    }
                }
                c34772a.clear();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                this.queue.clear();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.error = th2;
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            C34772a<Object> c34772a = this.queue;
            long jMo137965e = this.scheduler.mo137965e(this.unit);
            long j11 = this.time;
            long j12 = this.count;
            boolean z11 = j12 == Long.MAX_VALUE;
            c34772a.offer(Long.valueOf(jMo137965e), t11);
            while (!c34772a.isEmpty()) {
                if (((Long) c34772a.peek()).longValue() > jMo137965e - j11 && (z11 || (c34772a.m138406m() >> 1) <= j12)) {
                    return;
                }
                c34772a.poll();
                c34772a.poll();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public TakeLastTimedObserver(InterfaceC34352g0<? super T> interfaceC34352g0, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, boolean z11) {
            this.downstream = interfaceC34352g0;
            this.count = j11;
            this.time = j12;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
            this.queue = new C34772a<>(i11);
            this.delayError = z11;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            drain();
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new TakeLastTimedObserver(interfaceC34352g0, this.f131159b, this.f131160c, this.f131161d, this.f131162e, this.f131163f, this.f131164g));
    }

    public ObservableTakeLastTimed(InterfaceC34344e0<T> interfaceC34344e0, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, boolean z11) {
        super(interfaceC34344e0);
        this.f131159b = j11;
        this.f131160c = j12;
        this.f131161d = timeUnit;
        this.f131162e = abstractC34354h0;
        this.f131163f = i11;
        this.f131164g = z11;
    }
}
