package io.reactivex.processors;

import androidx.camera.view.C0959k;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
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
public final class PublishProcessor<T> extends AbstractC34858a<T> {

    /* renamed from: c */
    public static final PublishSubscription[] f132117c = new PublishSubscription[0];

    /* renamed from: d */
    public static final PublishSubscription[] f132118d = new PublishSubscription[0];

    /* renamed from: a */
    public final AtomicReference<PublishSubscription<T>[]> f132119a = new AtomicReference<>(f132118d);

    /* renamed from: b */
    public Throwable f132120b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PublishSubscription<T> extends AtomicLong implements Subscription {
        private static final long serialVersionUID = 3562861878281475070L;
        final Subscriber<? super T> downstream;
        final PublishProcessor<T> parent;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.m138629o(this);
            }
        }

        public PublishSubscription(Subscriber<? super T> subscriber, PublishProcessor<T> publishProcessor) {
            this.downstream = subscriber;
            this.parent = publishProcessor;
        }

        public boolean isCancelled() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        public boolean isFull() {
            if (get() == 0) {
                return true;
            }
            return false;
        }

        public void onComplete() {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onError(th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }

        public void onNext(T t11) {
            long j11 = get();
            if (j11 == Long.MIN_VALUE) {
                return;
            }
            if (j11 != 0) {
                this.downstream.onNext(t11);
                C34806b.m138459f(this, 1L);
            } else {
                cancel();
                this.downstream.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138455b(this, j11);
            }
        }
    }

    /* renamed from: n */
    public boolean m138628n(T t11) {
        if (t11 == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        PublishSubscription<T>[] publishSubscriptionArr = this.f132119a.get();
        for (PublishSubscription<T> publishSubscription : publishSubscriptionArr) {
            if (publishSubscription.isFull()) {
                return false;
            }
        }
        for (PublishSubscription<T> publishSubscription2 : publishSubscriptionArr) {
            publishSubscription2.onNext(t11);
        }
        return true;
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: m */
    public static <T> PublishProcessor<T> m138626m() {
        return new PublishProcessor<>();
    }

    @Override // io.reactivex.processors.AbstractC34858a
    @InterfaceC38910f
    /* renamed from: g */
    public Throwable mo138594g() {
        if (this.f132119a.get() == f132117c) {
            return this.f132120b;
        }
        return null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: h */
    public boolean mo138595h() {
        return this.f132119a.get() == f132117c && this.f132120b == null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: i */
    public boolean mo138596i() {
        return this.f132119a.get().length != 0;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: j */
    public boolean mo138597j() {
        return this.f132119a.get() == f132117c && this.f132120b != null;
    }

    /* renamed from: l */
    public boolean m138627l(PublishSubscription<T> publishSubscription) {
        PublishSubscription<T>[] publishSubscriptionArr;
        PublishSubscription[] publishSubscriptionArr2;
        do {
            publishSubscriptionArr = this.f132119a.get();
            if (publishSubscriptionArr == f132117c) {
                return false;
            }
            int length = publishSubscriptionArr.length;
            publishSubscriptionArr2 = new PublishSubscription[length + 1];
            System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr2, 0, length);
            publishSubscriptionArr2[length] = publishSubscription;
        } while (!C0959k.m1530a(this.f132119a, publishSubscriptionArr, publishSubscriptionArr2));
        return true;
    }

    /* renamed from: o */
    public void m138629o(PublishSubscription<T> publishSubscription) {
        PublishSubscription<T>[] publishSubscriptionArr;
        PublishSubscription[] publishSubscriptionArr2;
        do {
            publishSubscriptionArr = this.f132119a.get();
            if (publishSubscriptionArr == f132117c || publishSubscriptionArr == f132118d) {
                return;
            }
            int length = publishSubscriptionArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (publishSubscriptionArr[i11] == publishSubscription) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                publishSubscriptionArr2 = f132118d;
            } else {
                PublishSubscription[] publishSubscriptionArr3 = new PublishSubscription[length - 1];
                System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr3, 0, i11);
                System.arraycopy(publishSubscriptionArr, i11 + 1, publishSubscriptionArr3, i11, (length - i11) - 1);
                publishSubscriptionArr2 = publishSubscriptionArr3;
            }
        } while (!C0959k.m1530a(this.f132119a, publishSubscriptionArr, publishSubscriptionArr2));
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        PublishSubscription<T>[] publishSubscriptionArr = this.f132119a.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = f132117c;
        if (publishSubscriptionArr == publishSubscriptionArr2) {
            return;
        }
        for (PublishSubscription<T> publishSubscription : this.f132119a.getAndSet(publishSubscriptionArr2)) {
            publishSubscription.onComplete();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishSubscription<T>[] publishSubscriptionArr = this.f132119a.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = f132117c;
        if (publishSubscriptionArr == publishSubscriptionArr2) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132120b = th2;
        for (PublishSubscription<T> publishSubscription : this.f132119a.getAndSet(publishSubscriptionArr2)) {
            publishSubscription.onError(th2);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        C34394a.m138170g(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishSubscription<T> publishSubscription : this.f132119a.get()) {
            publishSubscription.onNext(t11);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (this.f132119a.get() == f132117c) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        PublishSubscription<T> publishSubscription = new PublishSubscription<>(subscriber, this);
        subscriber.onSubscribe(publishSubscription);
        if (m138627l(publishSubscription)) {
            if (publishSubscription.isCancelled()) {
                m138629o(publishSubscription);
            }
        } else {
            Throwable th2 = this.f132120b;
            if (th2 != null) {
                subscriber.onError(th2);
            } else {
                subscriber.onComplete();
            }
        }
    }
}
