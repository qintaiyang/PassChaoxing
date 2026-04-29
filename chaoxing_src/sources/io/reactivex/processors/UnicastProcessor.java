package io.reactivex.processors;

import io.reactivex.AbstractC34821j;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class UnicastProcessor<T> extends AbstractC34858a<T> {

    /* renamed from: a */
    public final C34772a<T> f132146a;

    /* renamed from: b */
    public final AtomicReference<Runnable> f132147b;

    /* renamed from: c */
    public final boolean f132148c;

    /* renamed from: d */
    public volatile boolean f132149d;

    /* renamed from: e */
    public Throwable f132150e;

    /* renamed from: f */
    public final AtomicReference<Subscriber<? super T>> f132151f;

    /* renamed from: g */
    public volatile boolean f132152g;

    /* renamed from: h */
    public final AtomicBoolean f132153h;

    /* renamed from: i */
    public final BasicIntQueueSubscription<T> f132154i;

    /* renamed from: j */
    public final AtomicLong f132155j;

    /* renamed from: k */
    public boolean f132156k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class UnicastQueueSubscription extends BasicIntQueueSubscription<T> {
        private static final long serialVersionUID = -4896760517184205454L;

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            UnicastProcessor.this.f132156k = true;
            return 2;
        }

        public UnicastQueueSubscription() {
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (UnicastProcessor.this.f132152g) {
                return;
            }
            UnicastProcessor.this.f132152g = true;
            UnicastProcessor.this.m138657r();
            UnicastProcessor.this.f132151f.lazySet(null);
            if (UnicastProcessor.this.f132154i.getAndIncrement() == 0) {
                UnicastProcessor.this.f132151f.lazySet(null);
                UnicastProcessor unicastProcessor = UnicastProcessor.this;
                if (unicastProcessor.f132156k) {
                    return;
                }
                unicastProcessor.f132146a.clear();
            }
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            UnicastProcessor.this.f132146a.clear();
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return UnicastProcessor.this.f132146a.isEmpty();
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() {
            return UnicastProcessor.this.f132146a.poll();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(UnicastProcessor.this.f132155j, j11);
                UnicastProcessor.this.m138658s();
            }
        }
    }

    public UnicastProcessor(int i11) {
        this(i11, null, true);
    }

    public UnicastProcessor(int i11, Runnable runnable) {
        this(i11, runnable, true);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: m */
    public static <T> UnicastProcessor<T> m138651m() {
        return new UnicastProcessor<>(AbstractC34821j.bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: n */
    public static <T> UnicastProcessor<T> m138652n(int i11) {
        return new UnicastProcessor<>(i11);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: o */
    public static <T> UnicastProcessor<T> m138653o(int i11, Runnable runnable) {
        C34394a.m138170g(runnable, "onTerminate");
        return new UnicastProcessor<>(i11, runnable);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: p */
    public static <T> UnicastProcessor<T> m138654p(int i11, Runnable runnable, boolean z11) {
        C34394a.m138170g(runnable, "onTerminate");
        return new UnicastProcessor<>(i11, runnable, z11);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: q */
    public static <T> UnicastProcessor<T> m138655q(boolean z11) {
        return new UnicastProcessor<>(AbstractC34821j.bufferSize(), null, z11);
    }

    @Override // io.reactivex.processors.AbstractC34858a
    @InterfaceC38910f
    /* renamed from: g */
    public Throwable mo138594g() {
        if (this.f132149d) {
            return this.f132150e;
        }
        return null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: h */
    public boolean mo138595h() {
        return this.f132149d && this.f132150e == null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: i */
    public boolean mo138596i() {
        return this.f132151f.get() != null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: j */
    public boolean mo138597j() {
        return this.f132149d && this.f132150e != null;
    }

    /* renamed from: l */
    public boolean m138656l(boolean z11, boolean z12, boolean z13, Subscriber<? super T> subscriber, C34772a<T> c34772a) {
        if (this.f132152g) {
            c34772a.clear();
            this.f132151f.lazySet(null);
            return true;
        }
        if (!z12) {
            return false;
        }
        if (z11 && this.f132150e != null) {
            c34772a.clear();
            this.f132151f.lazySet(null);
            subscriber.onError(this.f132150e);
            return true;
        }
        if (!z13) {
            return false;
        }
        Throwable th2 = this.f132150e;
        this.f132151f.lazySet(null);
        if (th2 != null) {
            subscriber.onError(th2);
        } else {
            subscriber.onComplete();
        }
        return true;
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f132149d || this.f132152g) {
            return;
        }
        this.f132149d = true;
        m138657r();
        m138658s();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132149d || this.f132152g) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132150e = th2;
        this.f132149d = true;
        m138657r();
        m138658s();
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        C34394a.m138170g(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132149d || this.f132152g) {
            return;
        }
        this.f132146a.offer(t11);
        m138658s();
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (this.f132149d || this.f132152g) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    /* renamed from: r */
    public void m138657r() {
        Runnable andSet = this.f132147b.getAndSet(null);
        if (andSet != null) {
            andSet.run();
        }
    }

    /* renamed from: s */
    public void m138658s() {
        if (this.f132154i.getAndIncrement() != 0) {
            return;
        }
        Subscriber<? super T> subscriber = this.f132151f.get();
        int iAddAndGet = 1;
        while (subscriber == null) {
            iAddAndGet = this.f132154i.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                subscriber = this.f132151f.get();
            }
        }
        if (this.f132156k) {
            m138659t(subscriber);
        } else {
            m138660u(subscriber);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        if (this.f132153h.get() || !this.f132153h.compareAndSet(false, true)) {
            EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), subscriber);
            return;
        }
        subscriber.onSubscribe(this.f132154i);
        this.f132151f.set(subscriber);
        if (this.f132152g) {
            this.f132151f.lazySet(null);
        } else {
            m138658s();
        }
    }

    /* renamed from: t */
    public void m138659t(Subscriber<? super T> subscriber) {
        C34772a<T> c34772a = this.f132146a;
        boolean z11 = this.f132148c;
        int iAddAndGet = 1;
        while (!this.f132152g) {
            boolean z12 = this.f132149d;
            if (!z11 && z12 && this.f132150e != null) {
                c34772a.clear();
                this.f132151f.lazySet(null);
                subscriber.onError(this.f132150e);
                return;
            }
            subscriber.onNext(null);
            if (z12) {
                this.f132151f.lazySet(null);
                Throwable th2 = this.f132150e;
                if (th2 != null) {
                    subscriber.onError(th2);
                    return;
                } else {
                    subscriber.onComplete();
                    return;
                }
            }
            iAddAndGet = this.f132154i.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        this.f132151f.lazySet(null);
    }

    /* renamed from: u */
    public void m138660u(Subscriber<? super T> subscriber) {
        C34772a<T> c34772a = this.f132146a;
        boolean z11 = !this.f132148c;
        int iAddAndGet = 1;
        do {
            long j11 = this.f132155j.get();
            long j12 = 0;
            while (j11 != j12) {
                boolean z12 = this.f132149d;
                T tPoll = c34772a.poll();
                boolean z13 = tPoll == null;
                if (m138656l(z11, z12, z13, subscriber, c34772a)) {
                    return;
                }
                if (z13) {
                    break;
                }
                subscriber.onNext(tPoll);
                j12++;
            }
            if (j11 == j12 && m138656l(z11, this.f132149d, c34772a.isEmpty(), subscriber, c34772a)) {
                return;
            }
            if (j12 != 0 && j11 != Long.MAX_VALUE) {
                this.f132155j.addAndGet(-j12);
            }
            iAddAndGet = this.f132154i.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public UnicastProcessor(int i11, Runnable runnable, boolean z11) {
        this.f132146a = new C34772a<>(C34394a.m138171h(i11, "capacityHint"));
        this.f132147b = new AtomicReference<>(runnable);
        this.f132148c = z11;
        this.f132151f = new AtomicReference<>();
        this.f132153h = new AtomicBoolean();
        this.f132154i = new UnicastQueueSubscription();
        this.f132155j = new AtomicLong();
    }
}
