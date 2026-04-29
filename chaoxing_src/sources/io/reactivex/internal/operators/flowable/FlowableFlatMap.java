package io.reactivex.internal.operators.flowable;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;
import t40.InterfaceC40188l;
import t40.InterfaceC40190n;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableFlatMap<T, U> extends AbstractC34488a<T, U> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Publisher<? extends U>> f130127b;

    /* renamed from: c */
    public final boolean f130128c;

    /* renamed from: d */
    public final int f130129d;

    /* renamed from: e */
    public final int f130130e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerSubscriber<T, U> extends AtomicReference<Subscription> implements InterfaceC34831o<U>, InterfaceC34340b {
        private static final long serialVersionUID = -4606175640614850599L;
        final int bufferSize;
        volatile boolean done;
        int fusionMode;

        /* renamed from: id */
        final long f130131id;
        final int limit;
        final MergeSubscriber<T, U> parent;
        long produced;
        volatile InterfaceC40191o<U> queue;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            lazySet(SubscriptionHelper.CANCELLED);
            this.parent.innerError(this, th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(U u11) {
            if (this.fusionMode != 2) {
                this.parent.tryEmit(u11, this);
            } else {
                this.parent.drain();
            }
        }

        public void requestMore(long j11) {
            if (this.fusionMode != 1) {
                long j12 = this.produced + j11;
                if (j12 < this.limit) {
                    this.produced = j12;
                } else {
                    this.produced = 0L;
                    get().request(j12);
                }
            }
        }

        public InnerSubscriber(MergeSubscriber<T, U> mergeSubscriber, long j11) {
            this.f130131id = j11;
            this.parent = mergeSubscriber;
            int i11 = mergeSubscriber.bufferSize;
            this.bufferSize = i11;
            this.limit = i11 >> 2;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == SubscriptionHelper.CANCELLED) {
                return true;
            }
            return false;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this, subscription)) {
                if (subscription instanceof InterfaceC40188l) {
                    InterfaceC40188l interfaceC40188l = (InterfaceC40188l) subscription;
                    int iRequestFusion = interfaceC40188l.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.fusionMode = iRequestFusion;
                        this.queue = interfaceC40188l;
                        this.done = true;
                        this.parent.drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.fusionMode = iRequestFusion;
                        this.queue = interfaceC40188l;
                    }
                }
                subscription.request(this.bufferSize);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MergeSubscriber<T, U> extends AtomicInteger implements InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = -2117620485640801370L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final Subscriber<? super U> downstream;
        final AtomicThrowable errs = new AtomicThrowable();
        long lastId;
        int lastIndex;
        final InterfaceC39440o<? super T, ? extends Publisher<? extends U>> mapper;
        final int maxConcurrency;
        volatile InterfaceC40190n<U> queue;
        final AtomicLong requested;
        int scalarEmitted;
        final int scalarLimit;
        final AtomicReference<InnerSubscriber<?, ?>[]> subscribers;
        long uniqueId;
        Subscription upstream;
        static final InnerSubscriber<?, ?>[] EMPTY = new InnerSubscriber[0];
        static final InnerSubscriber<?, ?>[] CANCELLED = new InnerSubscriber[0];

        public boolean addInner(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.subscribers.get();
                if (innerSubscriberArr == CANCELLED) {
                    innerSubscriber.dispose();
                    return false;
                }
                int length = innerSubscriberArr.length;
                innerSubscriberArr2 = new InnerSubscriber[length + 1];
                System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                innerSubscriberArr2[length] = innerSubscriber;
            } while (!C0959k.m1530a(this.subscribers, innerSubscriberArr, innerSubscriberArr2));
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            InterfaceC40190n<U> interfaceC40190n;
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            disposeAll();
            if (getAndIncrement() != 0 || (interfaceC40190n = this.queue) == null) {
                return;
            }
            interfaceC40190n.clear();
        }

        public boolean checkTerminate() {
            if (this.cancelled) {
                clearScalarQueue();
                return true;
            }
            if (this.delayErrors || this.errs.get() == null) {
                return false;
            }
            clearScalarQueue();
            Throwable thTerminate = this.errs.terminate();
            if (thTerminate != ExceptionHelper.f132029a) {
                this.downstream.onError(thTerminate);
            }
            return true;
        }

        public void clearScalarQueue() {
            InterfaceC40190n<U> interfaceC40190n = this.queue;
            if (interfaceC40190n != null) {
                interfaceC40190n.clear();
            }
        }

        public void disposeAll() {
            InnerSubscriber<?, ?>[] andSet;
            InnerSubscriber<?, ?>[] innerSubscriberArr = this.subscribers.get();
            InnerSubscriber<?, ?>[] innerSubscriberArr2 = CANCELLED;
            if (innerSubscriberArr == innerSubscriberArr2 || (andSet = this.subscribers.getAndSet(innerSubscriberArr2)) == innerSubscriberArr2) {
                return;
            }
            for (InnerSubscriber<?, ?> innerSubscriber : andSet) {
                innerSubscriber.dispose();
            }
            Throwable thTerminate = this.errs.terminate();
            if (thTerminate == null || thTerminate == ExceptionHelper.f132029a) {
                return;
            }
            C41128a.m166350Y(thTerminate);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:154:0x0184 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00dd  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drainLoop() {
            long j11;
            long j12;
            boolean z11;
            long j13;
            int i11;
            Object obj;
            Subscriber<? super U> subscriber = this.downstream;
            int iAddAndGet = 1;
            while (!checkTerminate()) {
                InterfaceC40190n<U> interfaceC40190n = this.queue;
                long jAddAndGet = this.requested.get();
                boolean z12 = jAddAndGet == Long.MAX_VALUE;
                long j14 = 0;
                if (interfaceC40190n != null) {
                    j11 = 0;
                    do {
                        long j15 = 0;
                        obj = null;
                        while (true) {
                            if (jAddAndGet == 0) {
                                break;
                            }
                            U uPoll = interfaceC40190n.poll();
                            if (checkTerminate()) {
                                return;
                            }
                            if (uPoll == null) {
                                obj = uPoll;
                                break;
                            }
                            subscriber.onNext(uPoll);
                            j11++;
                            j15++;
                            jAddAndGet--;
                            obj = uPoll;
                        }
                        if (j15 != 0) {
                            jAddAndGet = z12 ? Long.MAX_VALUE : this.requested.addAndGet(-j15);
                        }
                        if (jAddAndGet == 0) {
                            break;
                        }
                    } while (obj != null);
                } else {
                    j11 = 0;
                }
                boolean z13 = this.done;
                InterfaceC40190n<U> interfaceC40190n2 = this.queue;
                InnerSubscriber<?, ?>[] innerSubscriberArr = this.subscribers.get();
                int length = innerSubscriberArr.length;
                if (z13 && ((interfaceC40190n2 == null || interfaceC40190n2.isEmpty()) && length == 0)) {
                    Throwable thTerminate = this.errs.terminate();
                    if (thTerminate != ExceptionHelper.f132029a) {
                        if (thTerminate == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(thTerminate);
                            return;
                        }
                    }
                    return;
                }
                if (length != 0) {
                    boolean z14 = z12;
                    long j16 = this.lastId;
                    int i12 = this.lastIndex;
                    if (length > i12) {
                        j13 = 1;
                        if (innerSubscriberArr[i12].f130131id != j16) {
                        }
                        int i13 = i12;
                        boolean z15 = false;
                        i11 = 0;
                        while (true) {
                            if (i11 < length) {
                                j12 = j14;
                                break;
                            }
                            if (checkTerminate()) {
                                return;
                            }
                            InnerSubscriber<T, U> innerSubscriber = innerSubscriberArr[i13];
                            U uPoll2 = null;
                            while (!checkTerminate()) {
                                InterfaceC40191o<U> interfaceC40191o = innerSubscriber.queue;
                                if (interfaceC40191o == null) {
                                    j12 = j14;
                                } else {
                                    j12 = j14;
                                    while (jAddAndGet != j12) {
                                        try {
                                            uPoll2 = interfaceC40191o.poll();
                                            if (uPoll2 == null) {
                                                break;
                                            }
                                            subscriber.onNext(uPoll2);
                                            if (checkTerminate()) {
                                                return;
                                            }
                                            jAddAndGet -= j13;
                                            j14 += j13;
                                        } catch (Throwable th2) {
                                            C34348a.m137958b(th2);
                                            innerSubscriber.dispose();
                                            this.errs.addThrowable(th2);
                                            if (!this.delayErrors) {
                                                this.upstream.cancel();
                                            }
                                            if (checkTerminate()) {
                                                return;
                                            }
                                            removeInner(innerSubscriber);
                                            i11++;
                                            z15 = true;
                                        }
                                    }
                                    if (j14 != j12) {
                                        jAddAndGet = !z14 ? this.requested.addAndGet(-j14) : Long.MAX_VALUE;
                                        innerSubscriber.requestMore(j14);
                                    }
                                    if (jAddAndGet != j12 && uPoll2 != null) {
                                        j14 = j12;
                                    }
                                }
                                boolean z16 = innerSubscriber.done;
                                InterfaceC40191o<U> interfaceC40191o2 = innerSubscriber.queue;
                                if (z16 && (interfaceC40191o2 == null || interfaceC40191o2.isEmpty())) {
                                    removeInner(innerSubscriber);
                                    if (checkTerminate()) {
                                        return;
                                    }
                                    j11 += j13;
                                    z15 = true;
                                }
                                if (jAddAndGet == j12) {
                                    break;
                                }
                                i13++;
                                if (i13 == length) {
                                    i13 = 0;
                                }
                                i11++;
                                j14 = j12;
                            }
                            return;
                        }
                        z11 = z15;
                        this.lastIndex = i13;
                        this.lastId = innerSubscriberArr[i13].f130131id;
                    } else {
                        j13 = 1;
                    }
                    if (length <= i12) {
                        i12 = 0;
                    }
                    for (int i14 = 0; i14 < length && innerSubscriberArr[i12].f130131id != j16; i14++) {
                        i12++;
                        if (i12 == length) {
                            i12 = 0;
                        }
                    }
                    this.lastIndex = i12;
                    this.lastId = innerSubscriberArr[i12].f130131id;
                    int i132 = i12;
                    boolean z152 = false;
                    i11 = 0;
                    while (true) {
                        if (i11 < length) {
                        }
                        i11++;
                        j14 = j12;
                    }
                    z11 = z152;
                    this.lastIndex = i132;
                    this.lastId = innerSubscriberArr[i132].f130131id;
                } else {
                    j12 = 0;
                    z11 = false;
                }
                long j17 = j11;
                if (j17 != j12 && !this.cancelled) {
                    this.upstream.request(j17);
                }
                if (!z11 && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                    return;
                }
            }
        }

        public InterfaceC40191o<U> getInnerQueue(InnerSubscriber<T, U> innerSubscriber) {
            InterfaceC40191o<U> interfaceC40191o = innerSubscriber.queue;
            if (interfaceC40191o != null) {
                return interfaceC40191o;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.bufferSize);
            innerSubscriber.queue = spscArrayQueue;
            return spscArrayQueue;
        }

        public InterfaceC40191o<U> getMainQueue() {
            InterfaceC40190n<U> c34772a = this.queue;
            if (c34772a == null) {
                c34772a = this.maxConcurrency == Integer.MAX_VALUE ? new C34772a<>(this.bufferSize) : new SpscArrayQueue<>(this.maxConcurrency);
                this.queue = c34772a;
            }
            return c34772a;
        }

        public void innerError(InnerSubscriber<T, U> innerSubscriber, Throwable th2) {
            if (!this.errs.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            innerSubscriber.done = true;
            if (!this.delayErrors) {
                this.upstream.cancel();
                for (InnerSubscriber<?, ?> innerSubscriber2 : this.subscribers.getAndSet(CANCELLED)) {
                    innerSubscriber2.dispose();
                }
            }
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            if (!this.errs.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            this.done = true;
            if (!this.delayErrors) {
                for (InnerSubscriber<?, ?> innerSubscriber : this.subscribers.getAndSet(CANCELLED)) {
                    innerSubscriber.dispose();
                }
            }
            drain();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            try {
                Publisher publisher = (Publisher) C34394a.m138170g(this.mapper.apply(t11), "The mapper returned a null Publisher");
                if (!(publisher instanceof Callable)) {
                    long j11 = this.uniqueId;
                    this.uniqueId = 1 + j11;
                    InnerSubscriber innerSubscriber = new InnerSubscriber(this, j11);
                    if (addInner(innerSubscriber)) {
                        publisher.subscribe(innerSubscriber);
                        return;
                    }
                    return;
                }
                try {
                    Object objCall = ((Callable) publisher).call();
                    if (objCall != null) {
                        tryEmitScalar(objCall);
                        return;
                    }
                    if (this.maxConcurrency == Integer.MAX_VALUE || this.cancelled) {
                        return;
                    }
                    int i11 = this.scalarEmitted + 1;
                    this.scalarEmitted = i11;
                    int i12 = this.scalarLimit;
                    if (i11 == i12) {
                        this.scalarEmitted = 0;
                        this.upstream.request(i12);
                    }
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.errs.addThrowable(th2);
                    drain();
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.upstream.cancel();
                onError(th3);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                if (this.cancelled) {
                    return;
                }
                int i11 = this.maxConcurrency;
                if (i11 == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i11);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void removeInner(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber<?, ?>[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.subscribers.get();
                int length = innerSubscriberArr.length;
                if (length == 0) {
                    return;
                }
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    } else if (innerSubscriberArr[i11] == innerSubscriber) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriberArr2 = EMPTY;
                } else {
                    InnerSubscriber<?, ?>[] innerSubscriberArr3 = new InnerSubscriber[length - 1];
                    System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr3, 0, i11);
                    System.arraycopy(innerSubscriberArr, i11 + 1, innerSubscriberArr3, i11, (length - i11) - 1);
                    innerSubscriberArr2 = innerSubscriberArr3;
                }
            } while (!C0959k.m1530a(this.subscribers, innerSubscriberArr, innerSubscriberArr2));
        }

        public MergeSubscriber(Subscriber<? super U> subscriber, InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o, boolean z11, int i11, int i12) {
            AtomicReference<InnerSubscriber<?, ?>[]> atomicReference = new AtomicReference<>();
            this.subscribers = atomicReference;
            this.requested = new AtomicLong();
            this.downstream = subscriber;
            this.mapper = interfaceC39440o;
            this.delayErrors = z11;
            this.maxConcurrency = i11;
            this.bufferSize = i12;
            this.scalarLimit = Math.max(1, i11 >> 1);
            atomicReference.lazySet(EMPTY);
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                drain();
            }
        }

        public void tryEmit(U u11, InnerSubscriber<T, U> innerSubscriber) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j11 = this.requested.get();
                InterfaceC40191o<U> innerQueue = innerSubscriber.queue;
                if (j11 != 0 && (innerQueue == null || innerQueue.isEmpty())) {
                    this.downstream.onNext(u11);
                    if (j11 != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    innerSubscriber.requestMore(1L);
                } else {
                    if (innerQueue == null) {
                        innerQueue = getInnerQueue(innerSubscriber);
                    }
                    if (!innerQueue.offer(u11)) {
                        onError(new MissingBackpressureException("Inner queue full?!"));
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                InterfaceC40191o spscArrayQueue = innerSubscriber.queue;
                if (spscArrayQueue == null) {
                    spscArrayQueue = new SpscArrayQueue(this.bufferSize);
                    innerSubscriber.queue = spscArrayQueue;
                }
                if (!spscArrayQueue.offer(u11)) {
                    onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                } else if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        public void tryEmitScalar(U u11) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j11 = this.requested.get();
                InterfaceC40191o<U> mainQueue = this.queue;
                if (j11 != 0 && (mainQueue == null || mainQueue.isEmpty())) {
                    this.downstream.onNext(u11);
                    if (j11 != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                        int i11 = this.scalarEmitted + 1;
                        this.scalarEmitted = i11;
                        int i12 = this.scalarLimit;
                        if (i11 == i12) {
                            this.scalarEmitted = 0;
                            this.upstream.request(i12);
                        }
                    }
                } else {
                    if (mainQueue == null) {
                        mainQueue = getMainQueue();
                    }
                    if (!mainQueue.offer(u11)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!getMainQueue().offer(u11)) {
                onError(new IllegalStateException("Scalar queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            drainLoop();
        }
    }

    /* renamed from: g */
    public static <T, U> InterfaceC34831o<T> m138199g(Subscriber<? super U> subscriber, InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o, boolean z11, int i11, int i12) {
        return new MergeSubscriber(subscriber, interfaceC39440o, z11, i11, i12);
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super U> subscriber) {
        if (C34545w0.m138271b(this.f130373a, subscriber, this.f130127b)) {
            return;
        }
        this.f130373a.subscribe((InterfaceC34831o) m138199g(subscriber, this.f130127b, this.f130128c, this.f130129d, this.f130130e));
    }

    public FlowableFlatMap(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o, boolean z11, int i11, int i12) {
        super(abstractC34821j);
        this.f130127b = interfaceC39440o;
        this.f130128c = z11;
        this.f130129d = i11;
        this.f130130e = i12;
    }
}
