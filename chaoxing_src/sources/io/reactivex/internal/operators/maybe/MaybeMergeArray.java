package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeMergeArray<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final InterfaceC34879w<? extends T>[] f130743a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ClqSimpleQueue<T> extends ConcurrentLinkedQueue<T> implements InterfaceC34559a<T> {
        private static final long serialVersionUID = -4025173261791142821L;
        int consumerIndex;
        final AtomicInteger producerIndex = new AtomicInteger();

        @Override // t40.InterfaceC40191o
        public boolean offer(T t11, T t12) {
            throw new UnsupportedOperationException();
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.InterfaceC34559a
        public int consumerIndex() {
            return this.consumerIndex;
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, t40.InterfaceC40191o
        public boolean offer(T t11) {
            this.producerIndex.getAndIncrement();
            return super.offer(t11);
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.InterfaceC34559a
        public int producerIndex() {
            return this.producerIndex.get();
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.InterfaceC34559a
        public void drop() {
            poll();
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.internal.operators.maybe.MaybeMergeArray.InterfaceC34559a, t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() {
            T t11 = (T) super.poll();
            if (t11 != null) {
                this.consumerIndex++;
            }
            return t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements InterfaceC34876t<T> {
        private static final long serialVersionUID = -660395290758764731L;
        volatile boolean cancelled;
        long consumed;
        final Subscriber<? super T> downstream;
        boolean outputFused;
        final InterfaceC34559a<Object> queue;
        final int sourceCount;
        final C34339a set = new C34339a();
        final AtomicLong requested = new AtomicLong();
        final AtomicThrowable error = new AtomicThrowable();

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
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.set.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.queue.clear();
        }

        public void drainFused() {
            Subscriber<? super T> subscriber = this.downstream;
            InterfaceC34559a<Object> interfaceC34559a = this.queue;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                Throwable th2 = this.error.get();
                if (th2 != null) {
                    interfaceC34559a.clear();
                    subscriber.onError(th2);
                    return;
                }
                boolean z11 = interfaceC34559a.producerIndex() == this.sourceCount;
                if (!interfaceC34559a.isEmpty()) {
                    subscriber.onNext(null);
                }
                if (z11) {
                    subscriber.onComplete();
                    return;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            interfaceC34559a.clear();
        }

        public void drainNormal() {
            Subscriber<? super T> subscriber = this.downstream;
            InterfaceC34559a<Object> interfaceC34559a = this.queue;
            long j11 = this.consumed;
            int iAddAndGet = 1;
            do {
                long j12 = this.requested.get();
                while (j11 != j12) {
                    if (this.cancelled) {
                        interfaceC34559a.clear();
                        return;
                    }
                    if (this.error.get() != null) {
                        interfaceC34559a.clear();
                        subscriber.onError(this.error.terminate());
                        return;
                    } else {
                        if (interfaceC34559a.consumerIndex() == this.sourceCount) {
                            subscriber.onComplete();
                            return;
                        }
                        Object objPoll = interfaceC34559a.poll();
                        if (objPoll == null) {
                            break;
                        } else if (objPoll != NotificationLite.COMPLETE) {
                            subscriber.onNext(objPoll);
                            j11++;
                        }
                    }
                }
                if (j11 == j12) {
                    if (this.error.get() != null) {
                        interfaceC34559a.clear();
                        subscriber.onError(this.error.terminate());
                        return;
                    } else {
                        while (interfaceC34559a.peek() == NotificationLite.COMPLETE) {
                            interfaceC34559a.drop();
                        }
                        if (interfaceC34559a.consumerIndex() == this.sourceCount) {
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                this.consumed = j11;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public boolean isCancelled() {
            return this.cancelled;
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.queue.offer(NotificationLite.COMPLETE);
            drain();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            if (!this.error.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            this.set.dispose();
            this.queue.offer(NotificationLite.COMPLETE);
            drain();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.set.mo137940c(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.queue.offer(t11);
            drain();
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            T t11;
            do {
                t11 = (T) this.queue.poll();
            } while (t11 == NotificationLite.COMPLETE);
            return t11;
        }

        public MergeMaybeObserver(Subscriber<? super T> subscriber, int i11, InterfaceC34559a<Object> interfaceC34559a) {
            this.downstream = subscriber;
            this.sourceCount = i11;
            this.queue = interfaceC34559a;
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
    public static final class MpscFillOnceSimpleQueue<T> extends AtomicReferenceArray<T> implements InterfaceC34559a<T> {
        private static final long serialVersionUID = -7969063454040569579L;
        int consumerIndex;
        final AtomicInteger producerIndex;

        @Override // t40.InterfaceC40191o
        public boolean offer(T t11) {
            C34394a.m138170g(t11, "value is null");
            int andIncrement = this.producerIndex.getAndIncrement();
            if (andIncrement >= length()) {
                return false;
            }
            lazySet(andIncrement, t11);
            return true;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.InterfaceC34559a
        public int consumerIndex() {
            return this.consumerIndex;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.InterfaceC34559a
        public void drop() {
            int i11 = this.consumerIndex;
            lazySet(i11, null);
            this.consumerIndex = i11 + 1;
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.consumerIndex == producerIndex();
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.InterfaceC34559a
        public T peek() {
            int i11 = this.consumerIndex;
            if (i11 == length()) {
                return null;
            }
            return get(i11);
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.InterfaceC34559a, java.util.Queue, t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() {
            int i11 = this.consumerIndex;
            if (i11 == length()) {
                return null;
            }
            AtomicInteger atomicInteger = this.producerIndex;
            do {
                T t11 = get(i11);
                if (t11 != null) {
                    this.consumerIndex = i11 + 1;
                    lazySet(i11, null);
                    return t11;
                }
            } while (atomicInteger.get() != i11);
            return null;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.InterfaceC34559a
        public int producerIndex() {
            return this.producerIndex.get();
        }

        public MpscFillOnceSimpleQueue(int i11) {
            super(i11);
            this.producerIndex = new AtomicInteger();
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            while (poll() != null && !isEmpty()) {
            }
        }

        @Override // t40.InterfaceC40191o
        public boolean offer(T t11, T t12) {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.MaybeMergeArray$a */
    public interface InterfaceC34559a<T> extends InterfaceC40191o<T> {
        int consumerIndex();

        void drop();

        T peek();

        @Override // java.util.Queue, io.reactivex.internal.operators.maybe.MaybeMergeArray.InterfaceC34559a, t40.InterfaceC40191o
        @InterfaceC38910f
        T poll();

        int producerIndex();
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        InterfaceC34879w[] interfaceC34879wArr = this.f130743a;
        int length = interfaceC34879wArr.length;
        MergeMaybeObserver mergeMaybeObserver = new MergeMaybeObserver(subscriber, length, length <= AbstractC34821j.bufferSize() ? new MpscFillOnceSimpleQueue(length) : new ClqSimpleQueue());
        subscriber.onSubscribe(mergeMaybeObserver);
        AtomicThrowable atomicThrowable = mergeMaybeObserver.error;
        for (InterfaceC34879w interfaceC34879w : interfaceC34879wArr) {
            if (mergeMaybeObserver.isCancelled() || atomicThrowable.get() != null) {
                return;
            }
            interfaceC34879w.subscribe(mergeMaybeObserver);
        }
    }

    public MaybeMergeArray(InterfaceC34879w<? extends T>[] interfaceC34879wArr) {
        this.f130743a = interfaceC34879wArr;
    }
}
