package io.reactivex.internal.operators.flowable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.processors.UnicastProcessor;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableWindow<T> extends AbstractC34488a<T, AbstractC34821j<T>> {

    /* renamed from: b */
    public final long f130349b;

    /* renamed from: c */
    public final long f130350c;

    /* renamed from: d */
    public final int f130351d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowExactSubscriber<T> extends AtomicInteger implements InterfaceC34831o<T>, Subscription, Runnable {
        private static final long serialVersionUID = -2365647875069161133L;
        final int bufferSize;
        final Subscriber<? super AbstractC34821j<T>> downstream;
        long index;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicBoolean once;
        final long size;
        Subscription upstream;
        UnicastProcessor<T> window;

        public WindowExactSubscriber(Subscriber<? super AbstractC34821j<T>> subscriber, long j11, int i11) {
            super(1);
            this.downstream = subscriber;
            this.size = j11;
            this.once = new AtomicBoolean();
            this.bufferSize = i11;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.once.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onComplete();
            }
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onError(th2);
            }
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            long j11 = this.index;
            UnicastProcessor<T> unicastProcessorM138653o = this.window;
            if (j11 == 0) {
                getAndIncrement();
                unicastProcessorM138653o = UnicastProcessor.m138653o(this.bufferSize, this);
                this.window = unicastProcessorM138653o;
                this.downstream.onNext(unicastProcessorM138653o);
            }
            long j12 = j11 + 1;
            unicastProcessorM138653o.onNext(t11);
            if (j12 != this.size) {
                this.index = j12;
                return;
            }
            this.index = 0L;
            this.window = null;
            unicastProcessorM138653o.onComplete();
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                this.upstream.request(C34806b.m138457d(this.size, j11));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (decrementAndGet() == 0) {
                this.upstream.cancel();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowOverlapSubscriber<T> extends AtomicInteger implements InterfaceC34831o<T>, Subscription, Runnable {
        private static final long serialVersionUID = 2428527070996323976L;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        final Subscriber<? super AbstractC34821j<T>> downstream;
        Throwable error;
        final AtomicBoolean firstRequest;
        long index;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicBoolean once;
        long produced;
        final C34772a<UnicastProcessor<T>> queue;
        final AtomicLong requested;
        final long size;
        final long skip;
        Subscription upstream;
        final ArrayDeque<UnicastProcessor<T>> windows;
        final AtomicInteger wip;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            if (this.once.compareAndSet(false, true)) {
                run();
            }
        }

        public WindowOverlapSubscriber(Subscriber<? super AbstractC34821j<T>> subscriber, long j11, long j12, int i11) {
            super(1);
            this.downstream = subscriber;
            this.size = j11;
            this.skip = j12;
            this.queue = new C34772a<>(i11);
            this.windows = new ArrayDeque<>();
            this.once = new AtomicBoolean();
            this.firstRequest = new AtomicBoolean();
            this.requested = new AtomicLong();
            this.wip = new AtomicInteger();
            this.bufferSize = i11;
        }

        public boolean checkTerminated(boolean z11, boolean z12, Subscriber<?> subscriber, C34772a<?> c34772a) {
            if (this.cancelled) {
                c34772a.clear();
                return true;
            }
            if (!z11) {
                return false;
            }
            Throwable th2 = this.error;
            if (th2 != null) {
                c34772a.clear();
                subscriber.onError(th2);
                return true;
            }
            if (!z12) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        public void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super AbstractC34821j<T>> subscriber = this.downstream;
            C34772a<UnicastProcessor<T>> c34772a = this.queue;
            int iAddAndGet = 1;
            do {
                long j11 = this.requested.get();
                long j12 = 0;
                while (j12 != j11) {
                    boolean z11 = this.done;
                    UnicastProcessor<T> unicastProcessorPoll = c34772a.poll();
                    boolean z12 = unicastProcessorPoll == null;
                    if (checkTerminated(z11, z12, subscriber, c34772a)) {
                        return;
                    }
                    if (z12) {
                        break;
                    }
                    subscriber.onNext(unicastProcessorPoll);
                    j12++;
                }
                if (j12 == j11 && checkTerminated(this.done, c34772a.isEmpty(), subscriber, c34772a)) {
                    return;
                }
                if (j12 != 0 && j11 != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j12);
                }
                iAddAndGet = this.wip.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            Iterator<UnicastProcessor<T>> it = this.windows.iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            this.windows.clear();
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            Iterator<UnicastProcessor<T>> it = this.windows.iterator();
            while (it.hasNext()) {
                it.next().onError(th2);
            }
            this.windows.clear();
            this.error = th2;
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            long j11 = this.index;
            if (j11 == 0 && !this.cancelled) {
                getAndIncrement();
                UnicastProcessor<T> unicastProcessorM138653o = UnicastProcessor.m138653o(this.bufferSize, this);
                this.windows.offer(unicastProcessorM138653o);
                this.queue.offer(unicastProcessorM138653o);
                drain();
            }
            long j12 = j11 + 1;
            Iterator<UnicastProcessor<T>> it = this.windows.iterator();
            while (it.hasNext()) {
                it.next().onNext(t11);
            }
            long j13 = this.produced + 1;
            if (j13 == this.size) {
                this.produced = j13 - this.skip;
                UnicastProcessor<T> unicastProcessorPoll = this.windows.poll();
                if (unicastProcessorPoll != null) {
                    unicastProcessorPoll.onComplete();
                }
            } else {
                this.produced = j13;
            }
            if (j12 == this.skip) {
                this.index = 0L;
            } else {
                this.index = j12;
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                if (!this.firstRequest.get() && this.firstRequest.compareAndSet(false, true)) {
                    this.upstream.request(C34806b.m138456c(this.size, C34806b.m138457d(this.skip, j11 - 1)));
                } else {
                    this.upstream.request(C34806b.m138457d(this.skip, j11));
                }
                drain();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (decrementAndGet() == 0) {
                this.upstream.cancel();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowSkipSubscriber<T> extends AtomicInteger implements InterfaceC34831o<T>, Subscription, Runnable {
        private static final long serialVersionUID = -8792836352386833856L;
        final int bufferSize;
        final Subscriber<? super AbstractC34821j<T>> downstream;
        final AtomicBoolean firstRequest;
        long index;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicBoolean once;
        final long size;
        final long skip;
        Subscription upstream;
        UnicastProcessor<T> window;

        public WindowSkipSubscriber(Subscriber<? super AbstractC34821j<T>> subscriber, long j11, long j12, int i11) {
            super(1);
            this.downstream = subscriber;
            this.size = j11;
            this.skip = j12;
            this.once = new AtomicBoolean();
            this.firstRequest = new AtomicBoolean();
            this.bufferSize = i11;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.once.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onComplete();
            }
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onError(th2);
            }
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            long j11 = this.index;
            UnicastProcessor<T> unicastProcessorM138653o = this.window;
            if (j11 == 0) {
                getAndIncrement();
                unicastProcessorM138653o = UnicastProcessor.m138653o(this.bufferSize, this);
                this.window = unicastProcessorM138653o;
                this.downstream.onNext(unicastProcessorM138653o);
            }
            long j12 = j11 + 1;
            if (unicastProcessorM138653o != null) {
                unicastProcessorM138653o.onNext(t11);
            }
            if (j12 == this.size) {
                this.window = null;
                unicastProcessorM138653o.onComplete();
            }
            if (j12 == this.skip) {
                this.index = 0L;
            } else {
                this.index = j12;
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                if (!this.firstRequest.get() && this.firstRequest.compareAndSet(false, true)) {
                    this.upstream.request(C34806b.m138456c(C34806b.m138457d(this.size, j11), C34806b.m138457d(this.skip - this.size, j11 - 1)));
                } else {
                    this.upstream.request(C34806b.m138457d(this.skip, j11));
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (decrementAndGet() == 0) {
                this.upstream.cancel();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super AbstractC34821j<T>> subscriber) {
        long j11 = this.f130350c;
        long j12 = this.f130349b;
        if (j11 == j12) {
            this.f130373a.subscribe((InterfaceC34831o) new WindowExactSubscriber(subscriber, this.f130349b, this.f130351d));
        } else if (j11 > j12) {
            this.f130373a.subscribe((InterfaceC34831o) new WindowSkipSubscriber(subscriber, this.f130349b, this.f130350c, this.f130351d));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new WindowOverlapSubscriber(subscriber, this.f130349b, this.f130350c, this.f130351d));
        }
    }

    public FlowableWindow(AbstractC34821j<T> abstractC34821j, long j11, long j12, int i11) {
        super(abstractC34821j);
        this.f130349b = j11;
        this.f130350c = j12;
        this.f130351d = i11;
    }
}
