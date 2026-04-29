package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.EmptyComponent;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38910f;
import q40.AbstractC39197b;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableGroupBy<T, K, V> extends AbstractC34488a<T, AbstractC39197b<K, V>> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends K> f130153b;

    /* renamed from: c */
    public final InterfaceC39440o<? super T, ? extends V> f130154c;

    /* renamed from: d */
    public final int f130155d;

    /* renamed from: e */
    public final boolean f130156e;

    /* renamed from: f */
    public final InterfaceC39440o<? super InterfaceC39432g<Object>, ? extends Map<K, Object>> f130157f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<AbstractC39197b<K, V>> implements InterfaceC34831o<T> {
        static final Object NULL_KEY = new Object();
        private static final long serialVersionUID = -3688291656102519502L;
        final int bufferSize;
        final boolean delayError;
        boolean done;
        final Subscriber<? super AbstractC39197b<K, V>> downstream;
        Throwable error;
        final Queue<C34448b<K, V>> evictedGroups;
        volatile boolean finished;
        final Map<Object, C34448b<K, V>> groups;
        final InterfaceC39440o<? super T, ? extends K> keySelector;
        boolean outputFused;
        final C34772a<AbstractC39197b<K, V>> queue;
        Subscription upstream;
        final InterfaceC39440o<? super T, ? extends V> valueSelector;
        final AtomicBoolean cancelled = new AtomicBoolean();
        final AtomicLong requested = new AtomicLong();
        final AtomicInteger groupCount = new AtomicInteger(1);

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled.compareAndSet(false, true)) {
                completeEvictions();
                if (this.groupCount.decrementAndGet() == 0) {
                    this.upstream.cancel();
                }
            }
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        private void completeEvictions() {
            if (this.evictedGroups != null) {
                int i11 = 0;
                while (true) {
                    C34448b<K, V> c34448bPoll = this.evictedGroups.poll();
                    if (c34448bPoll == null) {
                        break;
                    }
                    c34448bPoll.onComplete();
                    i11++;
                }
                if (i11 != 0) {
                    this.groupCount.addAndGet(-i11);
                }
            }
        }

        public boolean checkTerminated(boolean z11, boolean z12, Subscriber<?> subscriber, C34772a<?> c34772a) {
            if (this.cancelled.get()) {
                c34772a.clear();
                return true;
            }
            if (this.delayError) {
                if (!z11 || !z12) {
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    subscriber.onError(th2);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            if (!z11) {
                return false;
            }
            Throwable th3 = this.error;
            if (th3 != null) {
                c34772a.clear();
                subscriber.onError(th3);
                return true;
            }
            if (!z12) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.queue.clear();
        }

        public void drainFused() {
            Throwable th2;
            C34772a<AbstractC39197b<K, V>> c34772a = this.queue;
            Subscriber<? super AbstractC39197b<K, V>> subscriber = this.downstream;
            int iAddAndGet = 1;
            while (!this.cancelled.get()) {
                boolean z11 = this.finished;
                if (z11 && !this.delayError && (th2 = this.error) != null) {
                    c34772a.clear();
                    subscriber.onError(th2);
                    return;
                }
                subscriber.onNext(null);
                if (z11) {
                    Throwable th3 = this.error;
                    if (th3 != null) {
                        subscriber.onError(th3);
                        return;
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public void drainNormal() {
            C34772a<AbstractC39197b<K, V>> c34772a = this.queue;
            Subscriber<? super AbstractC39197b<K, V>> subscriber = this.downstream;
            int iAddAndGet = 1;
            do {
                long j11 = this.requested.get();
                long j12 = 0;
                while (j12 != j11) {
                    boolean z11 = this.finished;
                    AbstractC39197b<K, V> abstractC39197bPoll = c34772a.poll();
                    boolean z12 = abstractC39197bPoll == null;
                    if (checkTerminated(z11, z12, subscriber, c34772a)) {
                        return;
                    }
                    if (z12) {
                        break;
                    }
                    subscriber.onNext(abstractC39197bPoll);
                    j12++;
                }
                if (j12 == j11 && checkTerminated(this.finished, c34772a.isEmpty(), subscriber, c34772a)) {
                    return;
                }
                if (j12 != 0) {
                    if (j11 != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j12);
                    }
                    this.upstream.request(j12);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            Iterator<C34448b<K, V>> it = this.groups.values().iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            this.groups.clear();
            Queue<C34448b<K, V>> queue = this.evictedGroups;
            if (queue != null) {
                queue.clear();
            }
            this.done = true;
            this.finished = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.done = true;
            Iterator<C34448b<K, V>> it = this.groups.values().iterator();
            while (it.hasNext()) {
                it.next().onError(th2);
            }
            this.groups.clear();
            Queue<C34448b<K, V>> queue = this.evictedGroups;
            if (queue != null) {
                queue.clear();
            }
            this.error = th2;
            this.finished = true;
            drain();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            boolean z11;
            C34448b c34448b;
            if (this.done) {
                return;
            }
            C34772a<AbstractC39197b<K, V>> c34772a = this.queue;
            try {
                K kApply = this.keySelector.apply(t11);
                Object obj = kApply != null ? kApply : NULL_KEY;
                C34448b<K, V> c34448b2 = this.groups.get(obj);
                if (c34448b2 != null) {
                    z11 = false;
                    c34448b = c34448b2;
                } else {
                    if (this.cancelled.get()) {
                        return;
                    }
                    C34448b c34448bM138203h = C34448b.m138203h(kApply, this.bufferSize, this, this.delayError);
                    this.groups.put(obj, c34448bM138203h);
                    this.groupCount.getAndIncrement();
                    z11 = true;
                    c34448b = c34448bM138203h;
                }
                try {
                    c34448b.onNext(C34394a.m138170g(this.valueSelector.apply(t11), "The valueSelector returned null"));
                    completeEvictions();
                    if (z11) {
                        c34772a.offer(c34448b);
                        drain();
                    }
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.upstream.cancel();
                    onError(th2);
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
                subscription.request(this.bufferSize);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public AbstractC39197b<K, V> poll() {
            return this.queue.poll();
        }

        public GroupBySubscriber(Subscriber<? super AbstractC39197b<K, V>> subscriber, InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, int i11, boolean z11, Map<Object, C34448b<K, V>> map, Queue<C34448b<K, V>> queue) {
            this.downstream = subscriber;
            this.keySelector = interfaceC39440o;
            this.valueSelector = interfaceC39440o2;
            this.bufferSize = i11;
            this.delayError = z11;
            this.groups = map;
            this.evictedGroups = queue;
            this.queue = new C34772a<>(i11);
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                drain();
            }
        }

        public void cancel(K k11) {
            if (k11 == null) {
                k11 = (K) NULL_KEY;
            }
            this.groups.remove(k11);
            if (this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
                if (this.outputFused || getAndIncrement() != 0) {
                    return;
                }
                this.queue.clear();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class State<T, K> extends BasicIntQueueSubscription<T> implements Publisher<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final K key;
        boolean outputFused;
        final GroupBySubscriber<?, K, T> parent;
        int produced;
        final C34772a<T> queue;
        final AtomicLong requested = new AtomicLong();
        final AtomicBoolean cancelled = new AtomicBoolean();
        final AtomicReference<Subscriber<? super T>> actual = new AtomicReference<>();
        final AtomicBoolean once = new AtomicBoolean();

        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled.compareAndSet(false, true)) {
                this.parent.cancel(this.key);
                drain();
            }
        }

        public boolean checkTerminated(boolean z11, boolean z12, Subscriber<? super T> subscriber, boolean z13, long j11) {
            if (this.cancelled.get()) {
                while (this.queue.poll() != null) {
                    j11++;
                }
                if (j11 != 0) {
                    this.parent.upstream.request(j11);
                }
                return true;
            }
            if (!z11) {
                return false;
            }
            if (z13) {
                if (!z12) {
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    subscriber.onError(th2);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            Throwable th3 = this.error;
            if (th3 != null) {
                this.queue.clear();
                subscriber.onError(th3);
                return true;
            }
            if (!z12) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            C34772a<T> c34772a = this.queue;
            while (c34772a.poll() != null) {
                this.produced++;
            }
            tryReplenish();
        }

        public void drainFused() {
            Throwable th2;
            C34772a<T> c34772a = this.queue;
            Subscriber<? super T> subscriber = this.actual.get();
            int iAddAndGet = 1;
            while (true) {
                if (subscriber != null) {
                    if (this.cancelled.get()) {
                        return;
                    }
                    boolean z11 = this.done;
                    if (z11 && !this.delayError && (th2 = this.error) != null) {
                        c34772a.clear();
                        subscriber.onError(th2);
                        return;
                    }
                    subscriber.onNext(null);
                    if (z11) {
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            subscriber.onError(th3);
                            return;
                        } else {
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (subscriber == null) {
                    subscriber = this.actual.get();
                }
            }
        }

        public void drainNormal() {
            C34772a<T> c34772a = this.queue;
            boolean z11 = this.delayError;
            Subscriber<? super T> subscriber = this.actual.get();
            int iAddAndGet = 1;
            while (true) {
                if (subscriber != null) {
                    long j11 = this.requested.get();
                    long j12 = 0;
                    while (j12 != j11) {
                        boolean z12 = this.done;
                        T tPoll = c34772a.poll();
                        boolean z13 = tPoll == null;
                        if (checkTerminated(z12, z13, subscriber, z11, j12)) {
                            return;
                        }
                        if (z13) {
                            break;
                        }
                        subscriber.onNext(tPoll);
                        j12++;
                    }
                    if (j12 == j11 && checkTerminated(this.done, c34772a.isEmpty(), subscriber, z11, j12)) {
                        return;
                    }
                    if (j12 != 0) {
                        if (j11 != Long.MAX_VALUE) {
                            this.requested.addAndGet(-j12);
                        }
                        this.parent.upstream.request(j12);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (subscriber == null) {
                    subscriber = this.actual.get();
                }
            }
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            if (!this.queue.isEmpty()) {
                return false;
            }
            tryReplenish();
            return true;
        }

        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            drain();
        }

        public void onNext(T t11) {
            this.queue.offer(t11);
            drain();
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() {
            T tPoll = this.queue.poll();
            if (tPoll != null) {
                this.produced++;
                return tPoll;
            }
            tryReplenish();
            return null;
        }

        @Override // org.reactivestreams.Publisher
        public void subscribe(Subscriber<? super T> subscriber) {
            if (!this.once.compareAndSet(false, true)) {
                EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), subscriber);
                return;
            }
            subscriber.onSubscribe(this);
            this.actual.lazySet(subscriber);
            drain();
        }

        public void tryReplenish() {
            int i11 = this.produced;
            if (i11 != 0) {
                this.produced = 0;
                this.parent.upstream.request(i11);
            }
        }

        public State(int i11, GroupBySubscriber<?, K, T> groupBySubscriber, K k11, boolean z11) {
            this.queue = new C34772a<>(i11);
            this.parent = groupBySubscriber;
            this.key = k11;
            this.delayError = z11;
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                drain();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableGroupBy$a */
    public static final class C34447a<K, V> implements InterfaceC39432g<C34448b<K, V>> {

        /* renamed from: a */
        public final Queue<C34448b<K, V>> f130158a;

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(C34448b<K, V> c34448b) {
            this.f130158a.offer(c34448b);
        }

        public C34447a(Queue<C34448b<K, V>> queue) {
            this.f130158a = queue;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableGroupBy$b */
    public static final class C34448b<K, T> extends AbstractC39197b<K, T> {

        /* renamed from: b */
        public final State<T, K> f130159b;

        /* renamed from: h */
        public static <T, K> C34448b<K, T> m138203h(K k11, int i11, GroupBySubscriber<?, K, T> groupBySubscriber, boolean z11) {
            return new C34448b<>(k11, new State(i11, groupBySubscriber, k11, z11));
        }

        public void onComplete() {
            this.f130159b.onComplete();
        }

        public void onError(Throwable th2) {
            this.f130159b.onError(th2);
        }

        public void onNext(T t11) {
            this.f130159b.onNext(t11);
        }

        @Override // io.reactivex.AbstractC34821j
        public void subscribeActual(Subscriber<? super T> subscriber) {
            this.f130159b.subscribe(subscriber);
        }

        public C34448b(K k11, State<T, K> state) {
            super(k11);
            this.f130159b = state;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super AbstractC39197b<K, V>> subscriber) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Map<K, Object> mapApply;
        try {
            if (this.f130157f == null) {
                mapApply = new ConcurrentHashMap<>();
                concurrentLinkedQueue = null;
            } else {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                mapApply = this.f130157f.apply(new C34447a(concurrentLinkedQueue));
            }
            this.f130373a.subscribe((InterfaceC34831o) new GroupBySubscriber(subscriber, this.f130153b, this.f130154c, this.f130155d, this.f130156e, mapApply, concurrentLinkedQueue));
        } catch (Exception e11) {
            C34348a.m137958b(e11);
            subscriber.onSubscribe(EmptyComponent.INSTANCE);
            subscriber.onError(e11);
        }
    }

    public FlowableGroupBy(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, int i11, boolean z11, InterfaceC39440o<? super InterfaceC39432g<Object>, ? extends Map<K, Object>> interfaceC39440o3) {
        super(abstractC34821j);
        this.f130153b = interfaceC39440o;
        this.f130154c = interfaceC39440o2;
        this.f130155d = i11;
        this.f130156e = z11;
        this.f130157f = interfaceC39440o3;
    }
}
