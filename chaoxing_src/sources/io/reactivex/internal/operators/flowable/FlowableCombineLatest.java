package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.flowable.C34531p0;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableCombineLatest<T, R> extends AbstractC34821j<R> {

    /* renamed from: a */
    @InterfaceC38910f
    public final Publisher<? extends T>[] f130088a;

    /* renamed from: b */
    @InterfaceC38910f
    public final Iterable<? extends Publisher<? extends T>> f130089b;

    /* renamed from: c */
    public final InterfaceC39440o<? super Object[], ? extends R> f130090c;

    /* renamed from: d */
    public final int f130091d;

    /* renamed from: e */
    public final boolean f130092e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {
        private static final long serialVersionUID = -5082275438355852221L;
        volatile boolean cancelled;
        final InterfaceC39440o<? super Object[], ? extends R> combiner;
        int completedSources;
        final boolean delayErrors;
        volatile boolean done;
        final Subscriber<? super R> downstream;
        final AtomicReference<Throwable> error;
        final Object[] latest;
        int nonEmptySources;
        boolean outputFused;
        final C34772a<Object> queue;
        final AtomicLong requested;
        final CombineLatestInnerSubscriber<T>[] subscribers;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            cancelAll();
        }

        public void innerComplete(int i11) {
            int i12;
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    if (objArr[i11] != null && (i12 = this.completedSources + 1) != objArr.length) {
                        this.completedSources = i12;
                    } else {
                        this.done = true;
                        drain();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void innerValue(int i11, T t11) {
            boolean z11;
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    int i12 = this.nonEmptySources;
                    if (objArr[i11] == null) {
                        i12++;
                        this.nonEmptySources = i12;
                    }
                    objArr[i11] = t11;
                    if (objArr.length == i12) {
                        this.queue.offer(this.subscribers[i11], objArr.clone());
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z11) {
                this.subscribers[i11].requestOne();
            } else {
                drain();
            }
        }

        public void cancelAll() {
            for (CombineLatestInnerSubscriber<T> combineLatestInnerSubscriber : this.subscribers) {
                combineLatestInnerSubscriber.cancel();
            }
        }

        public boolean checkTerminated(boolean z11, boolean z12, Subscriber<?> subscriber, C34772a<?> c34772a) {
            if (this.cancelled) {
                cancelAll();
                c34772a.clear();
                return true;
            }
            if (!z11) {
                return false;
            }
            if (this.delayErrors) {
                if (!z12) {
                    return false;
                }
                cancelAll();
                Throwable thM138444c = ExceptionHelper.m138444c(this.error);
                if (thM138444c == null || thM138444c == ExceptionHelper.f132029a) {
                    subscriber.onComplete();
                } else {
                    subscriber.onError(thM138444c);
                }
                return true;
            }
            Throwable thM138444c2 = ExceptionHelper.m138444c(this.error);
            if (thM138444c2 != null && thM138444c2 != ExceptionHelper.f132029a) {
                cancelAll();
                c34772a.clear();
                subscriber.onError(thM138444c2);
                return true;
            }
            if (!z12) {
                return false;
            }
            cancelAll();
            subscriber.onComplete();
            return true;
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.queue.clear();
        }

        public void drainAsync() {
            Subscriber<? super R> subscriber = this.downstream;
            C34772a<?> c34772a = this.queue;
            int iAddAndGet = 1;
            do {
                long j11 = this.requested.get();
                long j12 = 0;
                while (j12 != j11) {
                    boolean z11 = this.done;
                    Object objPoll = c34772a.poll();
                    boolean z12 = objPoll == null;
                    if (checkTerminated(z11, z12, subscriber, c34772a)) {
                        return;
                    }
                    if (z12) {
                        break;
                    }
                    try {
                        subscriber.onNext((Object) C34394a.m138170g(this.combiner.apply((Object[]) c34772a.poll()), "The combiner returned a null value"));
                        ((CombineLatestInnerSubscriber) objPoll).requestOne();
                        j12++;
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        cancelAll();
                        ExceptionHelper.m138442a(this.error, th2);
                        subscriber.onError(ExceptionHelper.m138444c(this.error));
                        return;
                    }
                }
                if (j12 == j11 && checkTerminated(this.done, c34772a.isEmpty(), subscriber, c34772a)) {
                    return;
                }
                if (j12 != 0 && j11 != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j12);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void drainOutput() {
            Subscriber<? super R> subscriber = this.downstream;
            C34772a<Object> c34772a = this.queue;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                Throwable th2 = this.error.get();
                if (th2 != null) {
                    c34772a.clear();
                    subscriber.onError(th2);
                    return;
                }
                boolean z11 = this.done;
                boolean zIsEmpty = c34772a.isEmpty();
                if (!zIsEmpty) {
                    subscriber.onNext(null);
                }
                if (z11 && zIsEmpty) {
                    subscriber.onComplete();
                    return;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            c34772a.clear();
        }

        public void innerError(int i11, Throwable th2) {
            if (!ExceptionHelper.m138442a(this.error, th2)) {
                C41128a.m166350Y(th2);
            } else {
                if (this.delayErrors) {
                    innerComplete(i11);
                    return;
                }
                cancelAll();
                this.done = true;
                drain();
            }
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public R poll() throws Exception {
            Object objPoll = this.queue.poll();
            if (objPoll == null) {
                return null;
            }
            R r11 = (R) C34394a.m138170g(this.combiner.apply((Object[]) this.queue.poll()), "The combiner returned a null value");
            ((CombineLatestInnerSubscriber) objPoll).requestOne();
            return r11;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 4) != 0) {
                return 0;
            }
            int i12 = i11 & 2;
            this.outputFused = i12 != 0;
            return i12;
        }

        public void subscribe(Publisher<? extends T>[] publisherArr, int i11) {
            CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = this.subscribers;
            for (int i12 = 0; i12 < i11 && !this.done && !this.cancelled; i12++) {
                publisherArr[i12].subscribe(combineLatestInnerSubscriberArr[i12]);
            }
        }

        public CombineLatestCoordinator(Subscriber<? super R> subscriber, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11, int i12, boolean z11) {
            this.downstream = subscriber;
            this.combiner = interfaceC39440o;
            CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = new CombineLatestInnerSubscriber[i11];
            for (int i13 = 0; i13 < i11; i13++) {
                combineLatestInnerSubscriberArr[i13] = new CombineLatestInnerSubscriber<>(this, i13, i12);
            }
            this.subscribers = combineLatestInnerSubscriberArr;
            this.latest = new Object[i11];
            this.queue = new C34772a<>(i12);
            this.requested = new AtomicLong();
            this.error = new AtomicReference<>();
            this.delayErrors = z11;
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.outputFused) {
                drainOutput();
            } else {
                drainAsync();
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
    public static final class CombineLatestInnerSubscriber<T> extends AtomicReference<Subscription> implements InterfaceC34831o<T> {
        private static final long serialVersionUID = -8730235182291002949L;
        final int index;
        final int limit;
        final CombineLatestCoordinator<T, ?> parent;
        final int prefetch;
        int produced;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.parent.innerError(this.index, th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.parent.innerValue(this.index, t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this, subscription, this.prefetch);
        }

        public void requestOne() {
            int i11 = this.produced + 1;
            if (i11 != this.limit) {
                this.produced = i11;
            } else {
                this.produced = 0;
                get().request(i11);
            }
        }

        public CombineLatestInnerSubscriber(CombineLatestCoordinator<T, ?> combineLatestCoordinator, int i11, int i12) {
            this.parent = combineLatestCoordinator;
            this.index = i11;
            this.prefetch = i12;
            this.limit = i12 - (i12 >> 2);
        }

        public void cancel() {
            SubscriptionHelper.cancel(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableCombineLatest$a */
    public final class C34442a implements InterfaceC39440o<T, R> {
        public C34442a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Object[]] */
        @Override // r40.InterfaceC39440o
        public R apply(T t11) throws Exception {
            return FlowableCombineLatest.this.f130090c.apply(new Object[]{t11});
        }
    }

    public FlowableCombineLatest(@InterfaceC38909e Publisher<? extends T>[] publisherArr, @InterfaceC38909e InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11, boolean z11) {
        this.f130088a = publisherArr;
        this.f130089b = null;
        this.f130090c = interfaceC39440o;
        this.f130091d = i11;
        this.f130092e = z11;
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        int length;
        Publisher<? extends T>[] publisherArr = this.f130088a;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                Iterator it = (Iterator) C34394a.m138170g(this.f130089b.iterator(), "The iterator returned is null");
                length = 0;
                while (it.hasNext()) {
                    try {
                        try {
                            Publisher<? extends T> publisher = (Publisher) C34394a.m138170g(it.next(), "The publisher returned by the iterator is null");
                            if (length == publisherArr.length) {
                                Publisher<? extends T>[] publisherArr2 = new Publisher[(length >> 2) + length];
                                System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
                                publisherArr = publisherArr2;
                            }
                            publisherArr[length] = publisher;
                            length++;
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            EmptySubscription.error(th2, subscriber);
                            return;
                        }
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        EmptySubscription.error(th3, subscriber);
                        return;
                    }
                }
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                EmptySubscription.error(th4, subscriber);
                return;
            }
        } else {
            length = publisherArr.length;
        }
        int i11 = length;
        if (i11 == 0) {
            EmptySubscription.complete(subscriber);
        } else {
            if (i11 == 1) {
                publisherArr[0].subscribe(new C34531p0.b(subscriber, new C34442a()));
                return;
            }
            CombineLatestCoordinator combineLatestCoordinator = new CombineLatestCoordinator(subscriber, this.f130090c, i11, this.f130091d, this.f130092e);
            subscriber.onSubscribe(combineLatestCoordinator);
            combineLatestCoordinator.subscribe(publisherArr, i11);
        }
    }

    public FlowableCombineLatest(@InterfaceC38909e Iterable<? extends Publisher<? extends T>> iterable, @InterfaceC38909e InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11, boolean z11) {
        this.f130088a = null;
        this.f130089b = iterable;
        this.f130090c = interfaceC39440o;
        this.f130091d = i11;
        this.f130092e = z11;
    }
}
