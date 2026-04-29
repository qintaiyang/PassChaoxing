package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableAmb<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final Publisher<? extends T>[] f130053a;

    /* renamed from: b */
    public final Iterable<? extends Publisher<? extends T>> f130054b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class AmbInnerSubscriber<T> extends AtomicReference<Subscription> implements InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = -1185974347409665484L;
        final Subscriber<? super T> downstream;
        final int index;
        final AtomicLong missedRequested = new AtomicLong();
        final C34439a<T> parent;
        boolean won;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.won) {
                this.downstream.onComplete();
            } else if (!this.parent.m138190b(this.index)) {
                get().cancel();
            } else {
                this.won = true;
                this.downstream.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.won) {
                this.downstream.onError(th2);
            } else if (this.parent.m138190b(this.index)) {
                this.won = true;
                this.downstream.onError(th2);
            } else {
                get().cancel();
                C41128a.m166350Y(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.won) {
                this.downstream.onNext(t11);
            } else if (!this.parent.m138190b(this.index)) {
                get().cancel();
            } else {
                this.won = true;
                this.downstream.onNext(t11);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.deferredSetOnce(this, this.missedRequested, subscription);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            SubscriptionHelper.deferredRequest(this, this.missedRequested, j11);
        }

        public AmbInnerSubscriber(C34439a<T> c34439a, int i11, Subscriber<? super T> subscriber) {
            this.parent = c34439a;
            this.index = i11;
            this.downstream = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableAmb$a */
    public static final class C34439a<T> implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f130055a;

        /* renamed from: b */
        public final AmbInnerSubscriber<T>[] f130056b;

        /* renamed from: c */
        public final AtomicInteger f130057c = new AtomicInteger();

        /* renamed from: a */
        public void m138189a(Publisher<? extends T>[] publisherArr) {
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.f130056b;
            int length = ambInnerSubscriberArr.length;
            int i11 = 0;
            while (i11 < length) {
                int i12 = i11 + 1;
                ambInnerSubscriberArr[i11] = new AmbInnerSubscriber<>(this, i12, this.f130055a);
                i11 = i12;
            }
            this.f130057c.lazySet(0);
            this.f130055a.onSubscribe(this);
            for (int i13 = 0; i13 < length && this.f130057c.get() == 0; i13++) {
                publisherArr[i13].subscribe(ambInnerSubscriberArr[i13]);
            }
        }

        /* renamed from: b */
        public boolean m138190b(int i11) {
            int i12 = 0;
            if (this.f130057c.get() != 0 || !this.f130057c.compareAndSet(0, i11)) {
                return false;
            }
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.f130056b;
            int length = ambInnerSubscriberArr.length;
            while (i12 < length) {
                int i13 = i12 + 1;
                if (i13 != i11) {
                    ambInnerSubscriberArr[i12].cancel();
                }
                i12 = i13;
            }
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f130057c.get() != -1) {
                this.f130057c.lazySet(-1);
                for (AmbInnerSubscriber<T> ambInnerSubscriber : this.f130056b) {
                    ambInnerSubscriber.cancel();
                }
            }
        }

        public C34439a(Subscriber<? super T> subscriber, int i11) {
            this.f130055a = subscriber;
            this.f130056b = new AmbInnerSubscriber[i11];
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                int i11 = this.f130057c.get();
                if (i11 > 0) {
                    this.f130056b[i11 - 1].request(j11);
                    return;
                }
                if (i11 == 0) {
                    for (AmbInnerSubscriber<T> ambInnerSubscriber : this.f130056b) {
                        ambInnerSubscriber.request(j11);
                    }
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        int length;
        Publisher<? extends T>[] publisherArr = this.f130053a;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                length = 0;
                for (Publisher<? extends T> publisher : this.f130054b) {
                    if (publisher == null) {
                        EmptySubscription.error(new NullPointerException("One of the sources is null"), subscriber);
                        return;
                    }
                    if (length == publisherArr.length) {
                        Publisher<? extends T>[] publisherArr2 = new Publisher[(length >> 2) + length];
                        System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
                        publisherArr = publisherArr2;
                    }
                    int i11 = length + 1;
                    publisherArr[length] = publisher;
                    length = i11;
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                EmptySubscription.error(th2, subscriber);
                return;
            }
        } else {
            length = publisherArr.length;
        }
        if (length == 0) {
            EmptySubscription.complete(subscriber);
        } else if (length == 1) {
            publisherArr[0].subscribe(subscriber);
        } else {
            new C34439a(subscriber, length).m138189a(publisherArr);
        }
    }

    public FlowableAmb(Publisher<? extends T>[] publisherArr, Iterable<? extends Publisher<? extends T>> iterable) {
        this.f130053a = publisherArr;
        this.f130054b = iterable;
    }
}
