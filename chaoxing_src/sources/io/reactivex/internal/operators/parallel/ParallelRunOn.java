package io.reactivex.internal.operators.parallel;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.schedulers.InterfaceC34788i;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import t40.InterfaceC40177a;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ParallelRunOn<T> extends AbstractC40645a<T> {

    /* renamed from: a */
    public final AbstractC40645a<? extends T> f131650a;

    /* renamed from: b */
    public final AbstractC34354h0 f131651b;

    /* renamed from: c */
    public final int f131652c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static abstract class BaseRunOnSubscriber<T> extends AtomicInteger implements InterfaceC34831o<T>, Subscription, Runnable {
        private static final long serialVersionUID = 9222303586456402150L;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        Throwable error;
        final int limit;
        final int prefetch;
        final SpscArrayQueue<T> queue;
        Subscription upstream;
        final AbstractC34354h0.c worker;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicLong requested = new AtomicLong();

        public BaseRunOnSubscriber(int i11, SpscArrayQueue<T> spscArrayQueue, AbstractC34354h0.c cVar) {
            this.prefetch = i11;
            this.queue = spscArrayQueue;
            this.limit = i11 - (i11 >> 2);
            this.worker = cVar;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            schedule();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            schedule();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (this.queue.offer(t11)) {
                schedule();
            } else {
                this.upstream.cancel();
                onError(new MissingBackpressureException("Queue is full?!"));
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                schedule();
            }
        }

        public final void schedule() {
            if (getAndIncrement() == 0) {
                this.worker.schedule(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RunOnConditionalSubscriber<T> extends BaseRunOnSubscriber<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        final InterfaceC40177a<? super T> downstream;

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(this.prefetch);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th2;
            int i11 = this.consumed;
            SpscArrayQueue<T> spscArrayQueue = this.queue;
            InterfaceC40177a<? super T> interfaceC40177a = this.downstream;
            int i12 = this.limit;
            int iAddAndGet = 1;
            while (true) {
                long j11 = this.requested.get();
                long j12 = 0;
                while (j12 != j11) {
                    if (this.cancelled) {
                        spscArrayQueue.clear();
                        return;
                    }
                    boolean z11 = this.done;
                    if (z11 && (th2 = this.error) != null) {
                        spscArrayQueue.clear();
                        interfaceC40177a.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                    T tPoll = spscArrayQueue.poll();
                    boolean z12 = tPoll == null;
                    if (z11 && z12) {
                        interfaceC40177a.onComplete();
                        this.worker.dispose();
                        return;
                    } else {
                        if (z12) {
                            break;
                        }
                        if (interfaceC40177a.tryOnNext(tPoll)) {
                            j12++;
                        }
                        i11++;
                        if (i11 == i12) {
                            this.upstream.request(i11);
                            i11 = 0;
                        }
                    }
                }
                if (j12 == j11) {
                    if (this.cancelled) {
                        spscArrayQueue.clear();
                        return;
                    }
                    if (this.done) {
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            spscArrayQueue.clear();
                            interfaceC40177a.onError(th3);
                            this.worker.dispose();
                            return;
                        } else if (spscArrayQueue.isEmpty()) {
                            interfaceC40177a.onComplete();
                            this.worker.dispose();
                            return;
                        }
                    }
                }
                if (j12 != 0 && j11 != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j12);
                }
                int i13 = get();
                if (i13 == iAddAndGet) {
                    this.consumed = i11;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i13;
                }
            }
        }

        public RunOnConditionalSubscriber(InterfaceC40177a<? super T> interfaceC40177a, int i11, SpscArrayQueue<T> spscArrayQueue, AbstractC34354h0.c cVar) {
            super(i11, spscArrayQueue, cVar);
            this.downstream = interfaceC40177a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RunOnSubscriber<T> extends BaseRunOnSubscriber<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        final Subscriber<? super T> downstream;

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(this.prefetch);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th2;
            int i11 = this.consumed;
            SpscArrayQueue<T> spscArrayQueue = this.queue;
            Subscriber<? super T> subscriber = this.downstream;
            int i12 = this.limit;
            int iAddAndGet = 1;
            while (true) {
                long j11 = this.requested.get();
                long j12 = 0;
                while (j12 != j11) {
                    if (this.cancelled) {
                        spscArrayQueue.clear();
                        return;
                    }
                    boolean z11 = this.done;
                    if (z11 && (th2 = this.error) != null) {
                        spscArrayQueue.clear();
                        subscriber.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                    T tPoll = spscArrayQueue.poll();
                    boolean z12 = tPoll == null;
                    if (z11 && z12) {
                        subscriber.onComplete();
                        this.worker.dispose();
                        return;
                    } else {
                        if (z12) {
                            break;
                        }
                        subscriber.onNext(tPoll);
                        j12++;
                        i11++;
                        if (i11 == i12) {
                            this.upstream.request(i11);
                            i11 = 0;
                        }
                    }
                }
                if (j12 == j11) {
                    if (this.cancelled) {
                        spscArrayQueue.clear();
                        return;
                    }
                    if (this.done) {
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            spscArrayQueue.clear();
                            subscriber.onError(th3);
                            this.worker.dispose();
                            return;
                        } else if (spscArrayQueue.isEmpty()) {
                            subscriber.onComplete();
                            this.worker.dispose();
                            return;
                        }
                    }
                }
                if (j12 != 0 && j11 != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j12);
                }
                int i13 = get();
                if (i13 == iAddAndGet) {
                    this.consumed = i11;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i13;
                }
            }
        }

        public RunOnSubscriber(Subscriber<? super T> subscriber, int i11, SpscArrayQueue<T> spscArrayQueue, AbstractC34354h0.c cVar) {
            super(i11, spscArrayQueue, cVar);
            this.downstream = subscriber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.ParallelRunOn$a */
    public final class C34731a implements InterfaceC34788i.a {

        /* renamed from: a */
        public final Subscriber<? super T>[] f131653a;

        /* renamed from: b */
        public final Subscriber<T>[] f131654b;

        public C34731a(Subscriber<? super T>[] subscriberArr, Subscriber<T>[] subscriberArr2) {
            this.f131653a = subscriberArr;
            this.f131654b = subscriberArr2;
        }

        @Override // io.reactivex.internal.schedulers.InterfaceC34788i.a
        /* renamed from: a */
        public void mo138376a(int i11, AbstractC34354h0.c cVar) {
            ParallelRunOn.this.m138375V(i11, this.f131653a, this.f131654b, cVar);
        }
    }

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131650a.mo138371F();
    }

    /* renamed from: V */
    public void m138375V(int i11, Subscriber<? super T>[] subscriberArr, Subscriber<T>[] subscriberArr2, AbstractC34354h0.c cVar) {
        Subscriber<? super T> subscriber = subscriberArr[i11];
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.f131652c);
        if (subscriber instanceof InterfaceC40177a) {
            subscriberArr2[i11] = new RunOnConditionalSubscriber((InterfaceC40177a) subscriber, this.f131652c, spscArrayQueue, cVar);
        } else {
            subscriberArr2[i11] = new RunOnSubscriber(subscriber, this.f131652c, spscArrayQueue, cVar);
        }
    }

    public ParallelRunOn(AbstractC40645a<? extends T> abstractC40645a, AbstractC34354h0 abstractC34354h0, int i11) {
        this.f131650a = abstractC40645a;
        this.f131651b = abstractC34354h0;
        this.f131652c = i11;
    }

    @Override // v40.AbstractC40645a
    /* renamed from: Q */
    public void mo138372Q(Subscriber<? super T>[] subscriberArr) {
        if (!m165352U(subscriberArr)) {
            return;
        }
        int length = subscriberArr.length;
        Subscriber<T>[] subscriberArr2 = new Subscriber[length];
        Object obj = this.f131651b;
        if (obj instanceof InterfaceC34788i) {
            ((InterfaceC34788i) obj).mo138411a(length, new C34731a(subscriberArr, subscriberArr2));
        } else {
            for (int i11 = 0; i11 < length; i11++) {
                m138375V(i11, subscriberArr, subscriberArr2, this.f131651b.mo137964d());
            }
        }
        this.f131650a.mo138372Q(subscriberArr2);
    }
}
