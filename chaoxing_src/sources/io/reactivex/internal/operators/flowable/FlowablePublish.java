package io.reactivex.internal.operators.flowable;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import q40.AbstractC39196a;
import r40.InterfaceC39432g;
import t40.InterfaceC40184h;
import t40.InterfaceC40188l;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowablePublish<T> extends AbstractC39196a<T> implements InterfaceC40184h<T>, InterfaceC34537s0<T> {

    /* renamed from: e */
    public static final long f130214e = Long.MIN_VALUE;

    /* renamed from: a */
    public final AbstractC34821j<T> f130215a;

    /* renamed from: b */
    public final AtomicReference<PublishSubscriber<T>> f130216b;

    /* renamed from: c */
    public final int f130217c;

    /* renamed from: d */
    public final Publisher<T> f130218d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PublishSubscriber<T> extends AtomicInteger implements InterfaceC34831o<T>, InterfaceC34340b {
        static final InnerSubscriber[] EMPTY = new InnerSubscriber[0];
        static final InnerSubscriber[] TERMINATED = new InnerSubscriber[0];
        private static final long serialVersionUID = -202316842419149694L;
        final int bufferSize;
        final AtomicReference<PublishSubscriber<T>> current;
        volatile InterfaceC40191o<T> queue;
        int sourceMode;
        volatile Object terminalEvent;
        final AtomicReference<Subscription> upstream = new AtomicReference<>();
        final AtomicReference<InnerSubscriber<T>[]> subscribers = new AtomicReference<>(EMPTY);
        final AtomicBoolean shouldConnect = new AtomicBoolean();

        public boolean checkTerminated(Object obj, boolean z11) {
            int i11 = 0;
            if (obj != null) {
                if (!NotificationLite.isComplete(obj)) {
                    Throwable error = NotificationLite.getError(obj);
                    C0959k.m1530a(this.current, this, null);
                    InnerSubscriber<T>[] andSet = this.subscribers.getAndSet(TERMINATED);
                    if (andSet.length != 0) {
                        int length = andSet.length;
                        while (i11 < length) {
                            andSet[i11].child.onError(error);
                            i11++;
                        }
                    } else {
                        C41128a.m166350Y(error);
                    }
                    return true;
                }
                if (z11) {
                    C0959k.m1530a(this.current, this, null);
                    InnerSubscriber<T>[] andSet2 = this.subscribers.getAndSet(TERMINATED);
                    int length2 = andSet2.length;
                    while (i11 < length2) {
                        andSet2[i11].child.onComplete();
                        i11++;
                    }
                    return true;
                }
            }
            return false;
        }

        public boolean add(InnerSubscriber<T> innerSubscriber) {
            InnerSubscriber<T>[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.subscribers.get();
                if (innerSubscriberArr == TERMINATED) {
                    return false;
                }
                int length = innerSubscriberArr.length;
                innerSubscriberArr2 = new InnerSubscriber[length + 1];
                System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                innerSubscriberArr2[length] = innerSubscriber;
            } while (!C0959k.m1530a(this.subscribers, innerSubscriberArr, innerSubscriberArr2));
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:75:0x0125, code lost:
        
            if (r11 == 0) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x012a, code lost:
        
            if (r26.sourceMode == 1) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x012c, code lost:
        
            r26.upstream.get().request(r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0138, code lost:
        
            r4 = r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void dispatch() {
            long j11;
            InnerSubscriber<T>[] innerSubscriberArr;
            T tPoll;
            InnerSubscriber<T>[] innerSubscriberArr2;
            T tPoll2;
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<InnerSubscriber<T>[]> atomicReference = this.subscribers;
            int i11 = 1;
            InnerSubscriber<T>[] innerSubscriberArr3 = atomicReference.get();
            int iAddAndGet = 1;
            while (true) {
                Object obj = this.terminalEvent;
                InterfaceC40191o<T> interfaceC40191o = this.queue;
                boolean z11 = interfaceC40191o == null || interfaceC40191o.isEmpty();
                if (checkTerminated(obj, z11)) {
                    return;
                }
                if (!z11) {
                    int length = innerSubscriberArr3.length;
                    int i12 = 0;
                    long jMin = Long.MAX_VALUE;
                    for (InnerSubscriber<T> innerSubscriber : innerSubscriberArr3) {
                        long j12 = innerSubscriber.get();
                        if (j12 != Long.MIN_VALUE) {
                            jMin = Math.min(jMin, j12 - innerSubscriber.emitted);
                        } else {
                            i12++;
                        }
                    }
                    long j13 = 1;
                    if (length == i12) {
                        Object objError = this.terminalEvent;
                        try {
                            tPoll2 = interfaceC40191o.poll();
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            this.upstream.get().cancel();
                            objError = NotificationLite.error(th2);
                            this.terminalEvent = objError;
                            tPoll2 = null;
                        }
                        if (checkTerminated(objError, tPoll2 == null)) {
                            return;
                        }
                        if (this.sourceMode != i11) {
                            this.upstream.get().request(1L);
                        }
                        innerSubscriberArr = innerSubscriberArr3;
                    } else {
                        int i13 = 0;
                        while (true) {
                            j11 = i13;
                            if (j11 >= jMin) {
                                break;
                            }
                            Object objError2 = this.terminalEvent;
                            try {
                                tPoll = interfaceC40191o.poll();
                            } catch (Throwable th3) {
                                C34348a.m137958b(th3);
                                this.upstream.get().cancel();
                                objError2 = NotificationLite.error(th3);
                                this.terminalEvent = objError2;
                                tPoll = null;
                            }
                            boolean z12 = tPoll == null;
                            if (checkTerminated(objError2, z12)) {
                                return;
                            }
                            if (z12) {
                                z11 = z12;
                                break;
                            }
                            Object value = NotificationLite.getValue(tPoll);
                            int length2 = innerSubscriberArr3.length;
                            int i14 = 0;
                            boolean z13 = false;
                            while (i14 < length2) {
                                long j14 = j13;
                                InnerSubscriber<T> innerSubscriber2 = innerSubscriberArr3[i14];
                                long j15 = innerSubscriber2.get();
                                if (j15 != Long.MIN_VALUE) {
                                    innerSubscriberArr2 = innerSubscriberArr3;
                                    if (j15 != Long.MAX_VALUE) {
                                        innerSubscriber2.emitted += j14;
                                    }
                                    innerSubscriber2.child.onNext(value);
                                } else {
                                    innerSubscriberArr2 = innerSubscriberArr3;
                                    z13 = true;
                                }
                                i14++;
                                innerSubscriberArr3 = innerSubscriberArr2;
                                j13 = j14;
                            }
                            InnerSubscriber<T>[] innerSubscriberArr4 = innerSubscriberArr3;
                            long j16 = j13;
                            i13++;
                            InnerSubscriber<T>[] innerSubscriberArr5 = atomicReference.get();
                            if (z13 || innerSubscriberArr5 != innerSubscriberArr4) {
                                break;
                            }
                            innerSubscriberArr3 = innerSubscriberArr4;
                            z11 = z12;
                            j13 = j16;
                        }
                        innerSubscriberArr = innerSubscriberArr3;
                        if (i13 != 0 && this.sourceMode != 1) {
                            this.upstream.get().request(j11);
                        }
                        if (jMin == 0 || z11) {
                        }
                        i11 = 1;
                    }
                    innerSubscriberArr3 = innerSubscriberArr;
                    i11 = 1;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                innerSubscriberArr3 = atomicReference.get();
                i11 = 1;
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            InnerSubscriber<T>[] innerSubscriberArr = this.subscribers.get();
            InnerSubscriber<T>[] innerSubscriberArr2 = TERMINATED;
            if (innerSubscriberArr == innerSubscriberArr2 || this.subscribers.getAndSet(innerSubscriberArr2) == innerSubscriberArr2) {
                return;
            }
            C0959k.m1530a(this.current, this, null);
            SubscriptionHelper.cancel(this.upstream);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.subscribers.get() == TERMINATED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.terminalEvent == null) {
                this.terminalEvent = NotificationLite.complete();
                dispatch();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.terminalEvent != null) {
                C41128a.m166350Y(th2);
            } else {
                this.terminalEvent = NotificationLite.error(th2);
                dispatch();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.sourceMode != 0 || this.queue.offer(t11)) {
                dispatch();
            } else {
                onError(new MissingBackpressureException("Prefetch queue is full?!"));
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this.upstream, subscription)) {
                if (subscription instanceof InterfaceC40188l) {
                    InterfaceC40188l interfaceC40188l = (InterfaceC40188l) subscription;
                    int iRequestFusion = interfaceC40188l.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC40188l;
                        this.terminalEvent = NotificationLite.complete();
                        dispatch();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC40188l;
                        subscription.request(this.bufferSize);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.bufferSize);
                subscription.request(this.bufferSize);
            }
        }

        public void remove(InnerSubscriber<T> innerSubscriber) {
            InnerSubscriber<T>[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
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
                    } else if (innerSubscriberArr[i11].equals(innerSubscriber)) {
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
                    InnerSubscriber[] innerSubscriberArr3 = new InnerSubscriber[length - 1];
                    System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr3, 0, i11);
                    System.arraycopy(innerSubscriberArr, i11 + 1, innerSubscriberArr3, i11, (length - i11) - 1);
                    innerSubscriberArr2 = innerSubscriberArr3;
                }
            } while (!C0959k.m1530a(this.subscribers, innerSubscriberArr, innerSubscriberArr2));
        }

        public PublishSubscriber(AtomicReference<PublishSubscriber<T>> atomicReference, int i11) {
            this.current = atomicReference;
            this.bufferSize = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowablePublish$a */
    public static final class C34466a<T> implements Publisher<T> {

        /* renamed from: a */
        public final AtomicReference<PublishSubscriber<T>> f130219a;

        /* renamed from: b */
        public final int f130220b;

        @Override // org.reactivestreams.Publisher
        public void subscribe(Subscriber<? super T> subscriber) {
            PublishSubscriber<T> publishSubscriber;
            InnerSubscriber<T> innerSubscriber = new InnerSubscriber<>(subscriber);
            subscriber.onSubscribe(innerSubscriber);
            while (true) {
                publishSubscriber = this.f130219a.get();
                if (publishSubscriber == null || publishSubscriber.isDisposed()) {
                    PublishSubscriber<T> publishSubscriber2 = new PublishSubscriber<>(this.f130219a, this.f130220b);
                    if (C0959k.m1530a(this.f130219a, publishSubscriber, publishSubscriber2)) {
                        publishSubscriber = publishSubscriber2;
                    } else {
                        continue;
                    }
                }
                if (publishSubscriber.add(innerSubscriber)) {
                    break;
                }
            }
            if (innerSubscriber.get() == Long.MIN_VALUE) {
                publishSubscriber.remove(innerSubscriber);
            } else {
                innerSubscriber.parent = publishSubscriber;
            }
            publishSubscriber.dispatch();
        }

        public C34466a(AtomicReference<PublishSubscriber<T>> atomicReference, int i11) {
            this.f130219a = atomicReference;
            this.f130220b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerSubscriber<T> extends AtomicLong implements Subscription {
        private static final long serialVersionUID = -4453897557930727610L;
        final Subscriber<? super T> child;
        long emitted;
        volatile PublishSubscriber<T> parent;

        public InnerSubscriber(Subscriber<? super T> subscriber) {
            this.child = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            PublishSubscriber<T> publishSubscriber;
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE && (publishSubscriber = this.parent) != null) {
                publishSubscriber.remove(this);
                publishSubscriber.dispatch();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138455b(this, j11);
                PublishSubscriber<T> publishSubscriber = this.parent;
                if (publishSubscriber != null) {
                    publishSubscriber.dispatch();
                }
            }
        }
    }

    /* renamed from: s */
    public static <T> AbstractC39196a<T> m138226s(AbstractC34821j<T> abstractC34821j, int i11) {
        AtomicReference atomicReference = new AtomicReference();
        return C41128a.m166345T(new FlowablePublish(new C34466a(atomicReference, i11), abstractC34821j, atomicReference, i11));
    }

    @Override // io.reactivex.internal.operators.flowable.InterfaceC34537s0
    /* renamed from: a */
    public Publisher<T> mo138227a() {
        return this.f130215a;
    }

    @Override // io.reactivex.internal.operators.flowable.InterfaceC34537s0
    /* renamed from: c */
    public int mo138228c() {
        return this.f130217c;
    }

    @Override // q40.AbstractC39196a
    /* renamed from: k */
    public void mo138229k(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        PublishSubscriber<T> publishSubscriber;
        while (true) {
            publishSubscriber = this.f130216b.get();
            if (publishSubscriber != null && !publishSubscriber.isDisposed()) {
                break;
            }
            PublishSubscriber<T> publishSubscriber2 = new PublishSubscriber<>(this.f130216b, this.f130217c);
            if (C0959k.m1530a(this.f130216b, publishSubscriber, publishSubscriber2)) {
                publishSubscriber = publishSubscriber2;
                break;
            }
        }
        boolean z11 = false;
        if (!publishSubscriber.shouldConnect.get() && publishSubscriber.shouldConnect.compareAndSet(false, true)) {
            z11 = true;
        }
        try {
            interfaceC39432g.accept(publishSubscriber);
            if (z11) {
                this.f130215a.subscribe((InterfaceC34831o) publishSubscriber);
            }
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            throw ExceptionHelper.m138447f(th2);
        }
    }

    @Override // t40.InterfaceC40184h
    public Publisher<T> source() {
        return this.f130215a;
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130218d.subscribe(subscriber);
    }

    public FlowablePublish(Publisher<T> publisher, AbstractC34821j<T> abstractC34821j, AtomicReference<PublishSubscriber<T>> atomicReference, int i11) {
        this.f130218d = publisher;
        this.f130215a = abstractC34821j;
        this.f130216b = atomicReference;
        this.f130217c = i11;
    }
}
