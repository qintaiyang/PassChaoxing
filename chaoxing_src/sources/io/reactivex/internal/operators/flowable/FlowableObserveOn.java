package io.reactivex.internal.operators.flowable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38910f;
import t40.InterfaceC40177a;
import t40.InterfaceC40188l;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableObserveOn<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final AbstractC34354h0 f130199b;

    /* renamed from: c */
    public final boolean f130200c;

    /* renamed from: d */
    public final int f130201d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static abstract class BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements InterfaceC34831o<T>, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final int limit;
        boolean outputFused;
        final int prefetch;
        long produced;
        InterfaceC40191o<T> queue;
        int sourceMode;
        Subscription upstream;
        final AbstractC34354h0.c worker;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicLong requested = new AtomicLong();

        @Override // t40.InterfaceC40187k
        public final int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        public abstract void runAsync();

        public abstract void runBackfused();

        public abstract void runSync();

        public BaseObserveOnSubscriber(AbstractC34354h0.c cVar, boolean z11, int i11) {
            this.worker = cVar;
            this.delayError = z11;
            this.prefetch = i11;
            this.limit = i11 - (i11 >> 2);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        public final boolean checkTerminated(boolean z11, boolean z12, Subscriber<?> subscriber) {
            if (this.cancelled) {
                clear();
                return true;
            }
            if (!z11) {
                return false;
            }
            if (this.delayError) {
                if (!z12) {
                    return false;
                }
                this.cancelled = true;
                Throwable th2 = this.error;
                if (th2 != null) {
                    subscriber.onError(th2);
                } else {
                    subscriber.onComplete();
                }
                this.worker.dispose();
                return true;
            }
            Throwable th3 = this.error;
            if (th3 != null) {
                this.cancelled = true;
                clear();
                subscriber.onError(th3);
                this.worker.dispose();
                return true;
            }
            if (!z12) {
                return false;
            }
            this.cancelled = true;
            subscriber.onComplete();
            this.worker.dispose();
            return true;
        }

        @Override // t40.InterfaceC40191o
        public final void clear() {
            this.queue.clear();
        }

        @Override // t40.InterfaceC40191o
        public final boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            trySchedule();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            trySchedule();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (this.sourceMode == 2) {
                trySchedule();
                return;
            }
            if (!this.queue.offer(t11)) {
                this.upstream.cancel();
                this.error = new MissingBackpressureException("Queue is full?!");
                this.done = true;
            }
            trySchedule();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                trySchedule();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.outputFused) {
                runBackfused();
            } else if (this.sourceMode == 1) {
                runSync();
            } else {
                runAsync();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public final void trySchedule() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.worker.schedule(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ObserveOnConditionalSubscriber<T> extends BaseObserveOnSubscriber<T> {
        private static final long serialVersionUID = 644624475404284533L;
        long consumed;
        final InterfaceC40177a<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runBackfused() {
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z11 = this.done;
                this.downstream.onNext(null);
                if (z11) {
                    this.cancelled = true;
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.downstream.onError(th2);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                if (subscription instanceof InterfaceC40188l) {
                    InterfaceC40188l interfaceC40188l = (InterfaceC40188l) subscription;
                    int iRequestFusion = interfaceC40188l.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = 1;
                        this.queue = interfaceC40188l;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = 2;
                        this.queue = interfaceC40188l;
                        this.downstream.onSubscribe(this);
                        subscription.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.downstream.onSubscribe(this);
                subscription.request(this.prefetch);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            T tPoll = this.queue.poll();
            if (tPoll != null && this.sourceMode != 1) {
                long j11 = this.consumed + 1;
                if (j11 == this.limit) {
                    this.consumed = 0L;
                    this.upstream.request(j11);
                    return tPoll;
                }
                this.consumed = j11;
            }
            return tPoll;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runAsync() {
            InterfaceC40177a<? super T> interfaceC40177a = this.downstream;
            InterfaceC40191o<T> interfaceC40191o = this.queue;
            long j11 = this.produced;
            long j12 = this.consumed;
            int iAddAndGet = 1;
            while (true) {
                long j13 = this.requested.get();
                while (j11 != j13) {
                    boolean z11 = this.done;
                    try {
                        T tPoll = interfaceC40191o.poll();
                        boolean z12 = tPoll == null;
                        if (checkTerminated(z11, z12, interfaceC40177a)) {
                            return;
                        }
                        if (z12) {
                            break;
                        }
                        if (interfaceC40177a.tryOnNext(tPoll)) {
                            j11++;
                        }
                        j12++;
                        if (j12 == this.limit) {
                            this.upstream.request(j12);
                            j12 = 0;
                        }
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        this.cancelled = true;
                        this.upstream.cancel();
                        interfaceC40191o.clear();
                        interfaceC40177a.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                }
                if (j11 == j13 && checkTerminated(this.done, interfaceC40191o.isEmpty(), interfaceC40177a)) {
                    return;
                }
                int i11 = get();
                if (iAddAndGet == i11) {
                    this.produced = j11;
                    this.consumed = j12;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i11;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runSync() {
            InterfaceC40177a<? super T> interfaceC40177a = this.downstream;
            InterfaceC40191o<T> interfaceC40191o = this.queue;
            long j11 = this.produced;
            int iAddAndGet = 1;
            while (true) {
                long j12 = this.requested.get();
                while (j11 != j12) {
                    try {
                        T tPoll = interfaceC40191o.poll();
                        if (this.cancelled) {
                            return;
                        }
                        if (tPoll == null) {
                            this.cancelled = true;
                            interfaceC40177a.onComplete();
                            this.worker.dispose();
                            return;
                        } else if (interfaceC40177a.tryOnNext(tPoll)) {
                            j11++;
                        }
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        this.cancelled = true;
                        this.upstream.cancel();
                        interfaceC40177a.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                }
                if (this.cancelled) {
                    return;
                }
                if (interfaceC40191o.isEmpty()) {
                    this.cancelled = true;
                    interfaceC40177a.onComplete();
                    this.worker.dispose();
                    return;
                } else {
                    int i11 = get();
                    if (iAddAndGet == i11) {
                        this.produced = j11;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i11;
                    }
                }
            }
        }

        public ObserveOnConditionalSubscriber(InterfaceC40177a<? super T> interfaceC40177a, AbstractC34354h0.c cVar, boolean z11, int i11) {
            super(cVar, z11, i11);
            this.downstream = interfaceC40177a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ObserveOnSubscriber<T> extends BaseObserveOnSubscriber<T> implements InterfaceC34831o<T> {
        private static final long serialVersionUID = -4547113800637756442L;
        final Subscriber<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runBackfused() {
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z11 = this.done;
                this.downstream.onNext(null);
                if (z11) {
                    this.cancelled = true;
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.downstream.onError(th2);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                if (subscription instanceof InterfaceC40188l) {
                    InterfaceC40188l interfaceC40188l = (InterfaceC40188l) subscription;
                    int iRequestFusion = interfaceC40188l.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = 1;
                        this.queue = interfaceC40188l;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = 2;
                        this.queue = interfaceC40188l;
                        this.downstream.onSubscribe(this);
                        subscription.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.downstream.onSubscribe(this);
                subscription.request(this.prefetch);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            T tPoll = this.queue.poll();
            if (tPoll != null && this.sourceMode != 1) {
                long j11 = this.produced + 1;
                if (j11 == this.limit) {
                    this.produced = 0L;
                    this.upstream.request(j11);
                    return tPoll;
                }
                this.produced = j11;
            }
            return tPoll;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runAsync() {
            Subscriber<? super T> subscriber = this.downstream;
            InterfaceC40191o<T> interfaceC40191o = this.queue;
            long j11 = this.produced;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.requested.get();
                while (j11 != jAddAndGet) {
                    boolean z11 = this.done;
                    try {
                        T tPoll = interfaceC40191o.poll();
                        boolean z12 = tPoll == null;
                        if (checkTerminated(z11, z12, subscriber)) {
                            return;
                        }
                        if (z12) {
                            break;
                        }
                        subscriber.onNext(tPoll);
                        j11++;
                        if (j11 == this.limit) {
                            if (jAddAndGet != Long.MAX_VALUE) {
                                jAddAndGet = this.requested.addAndGet(-j11);
                            }
                            this.upstream.request(j11);
                            j11 = 0;
                        }
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        this.cancelled = true;
                        this.upstream.cancel();
                        interfaceC40191o.clear();
                        subscriber.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                }
                if (j11 == jAddAndGet && checkTerminated(this.done, interfaceC40191o.isEmpty(), subscriber)) {
                    return;
                }
                int i11 = get();
                if (iAddAndGet == i11) {
                    this.produced = j11;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i11;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runSync() {
            Subscriber<? super T> subscriber = this.downstream;
            InterfaceC40191o<T> interfaceC40191o = this.queue;
            long j11 = this.produced;
            int iAddAndGet = 1;
            while (true) {
                long j12 = this.requested.get();
                while (j11 != j12) {
                    try {
                        T tPoll = interfaceC40191o.poll();
                        if (this.cancelled) {
                            return;
                        }
                        if (tPoll == null) {
                            this.cancelled = true;
                            subscriber.onComplete();
                            this.worker.dispose();
                            return;
                        }
                        subscriber.onNext(tPoll);
                        j11++;
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        this.cancelled = true;
                        this.upstream.cancel();
                        subscriber.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                }
                if (this.cancelled) {
                    return;
                }
                if (interfaceC40191o.isEmpty()) {
                    this.cancelled = true;
                    subscriber.onComplete();
                    this.worker.dispose();
                    return;
                } else {
                    int i11 = get();
                    if (iAddAndGet == i11) {
                        this.produced = j11;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i11;
                    }
                }
            }
        }

        public ObserveOnSubscriber(Subscriber<? super T> subscriber, AbstractC34354h0.c cVar, boolean z11, int i11) {
            super(cVar, z11, i11);
            this.downstream = subscriber;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        AbstractC34354h0.c cVarMo137964d = this.f130199b.mo137964d();
        if (subscriber instanceof InterfaceC40177a) {
            this.f130373a.subscribe((InterfaceC34831o) new ObserveOnConditionalSubscriber((InterfaceC40177a) subscriber, cVarMo137964d, this.f130200c, this.f130201d));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new ObserveOnSubscriber(subscriber, cVarMo137964d, this.f130200c, this.f130201d));
        }
    }

    public FlowableObserveOn(AbstractC34821j<T> abstractC34821j, AbstractC34354h0 abstractC34354h0, boolean z11, int i11) {
        super(abstractC34821j);
        this.f130199b = abstractC34354h0;
        this.f130200c = z11;
        this.f130201d = i11;
    }
}
