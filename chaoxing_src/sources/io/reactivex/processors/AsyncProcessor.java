package io.reactivex.processors;

import androidx.camera.view.C0959k;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AsyncProcessor<T> extends AbstractC34858a<T> {

    /* renamed from: d */
    public static final AsyncSubscription[] f132088d = new AsyncSubscription[0];

    /* renamed from: e */
    public static final AsyncSubscription[] f132089e = new AsyncSubscription[0];

    /* renamed from: a */
    public final AtomicReference<AsyncSubscription<T>[]> f132090a = new AtomicReference<>(f132088d);

    /* renamed from: b */
    public Throwable f132091b;

    /* renamed from: c */
    public T f132092c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class AsyncSubscription<T> extends DeferredScalarSubscription<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncProcessor<T> parent;

        public AsyncSubscription(Subscriber<? super T> subscriber, AsyncProcessor<T> asyncProcessor) {
            super(subscriber);
            this.parent = asyncProcessor;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            if (super.tryCancel()) {
                this.parent.m138603r(this);
            }
        }

        public void onComplete() {
            if (!isCancelled()) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (isCancelled()) {
                C41128a.m166350Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: m */
    public static <T> AsyncProcessor<T> m138593m() {
        return new AsyncProcessor<>();
    }

    @Override // io.reactivex.processors.AbstractC34858a
    @InterfaceC38910f
    /* renamed from: g */
    public Throwable mo138594g() {
        if (this.f132090a.get() == f132089e) {
            return this.f132091b;
        }
        return null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: h */
    public boolean mo138595h() {
        return this.f132090a.get() == f132089e && this.f132091b == null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: i */
    public boolean mo138596i() {
        return this.f132090a.get().length != 0;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: j */
    public boolean mo138597j() {
        return this.f132090a.get() == f132089e && this.f132091b != null;
    }

    /* renamed from: l */
    public boolean m138598l(AsyncSubscription<T> asyncSubscription) {
        AsyncSubscription<T>[] asyncSubscriptionArr;
        AsyncSubscription[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = this.f132090a.get();
            if (asyncSubscriptionArr == f132089e) {
                return false;
            }
            int length = asyncSubscriptionArr.length;
            asyncSubscriptionArr2 = new AsyncSubscription[length + 1];
            System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr2, 0, length);
            asyncSubscriptionArr2[length] = asyncSubscription;
        } while (!C0959k.m1530a(this.f132090a, asyncSubscriptionArr, asyncSubscriptionArr2));
        return true;
    }

    @InterfaceC38910f
    /* renamed from: n */
    public T m138599n() {
        if (this.f132090a.get() == f132089e) {
            return this.f132092c;
        }
        return null;
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        AsyncSubscription<T>[] asyncSubscriptionArr = this.f132090a.get();
        AsyncSubscription<T>[] asyncSubscriptionArr2 = f132089e;
        if (asyncSubscriptionArr == asyncSubscriptionArr2) {
            return;
        }
        T t11 = this.f132092c;
        AsyncSubscription<T>[] andSet = this.f132090a.getAndSet(asyncSubscriptionArr2);
        int i11 = 0;
        if (t11 == null) {
            int length = andSet.length;
            while (i11 < length) {
                andSet[i11].onComplete();
                i11++;
            }
            return;
        }
        int length2 = andSet.length;
        while (i11 < length2) {
            andSet[i11].complete(t11);
            i11++;
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncSubscription<T>[] asyncSubscriptionArr = this.f132090a.get();
        AsyncSubscription<T>[] asyncSubscriptionArr2 = f132089e;
        if (asyncSubscriptionArr == asyncSubscriptionArr2) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132092c = null;
        this.f132091b = th2;
        for (AsyncSubscription<T> asyncSubscription : this.f132090a.getAndSet(asyncSubscriptionArr2)) {
            asyncSubscription.onError(th2);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        C34394a.m138170g(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132090a.get() == f132089e) {
            return;
        }
        this.f132092c = t11;
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (this.f132090a.get() == f132089e) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    /* renamed from: q */
    public boolean m138602q() {
        return this.f132090a.get() == f132089e && this.f132092c != null;
    }

    /* renamed from: r */
    public void m138603r(AsyncSubscription<T> asyncSubscription) {
        AsyncSubscription<T>[] asyncSubscriptionArr;
        AsyncSubscription[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = this.f132090a.get();
            int length = asyncSubscriptionArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (asyncSubscriptionArr[i11] == asyncSubscription) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                asyncSubscriptionArr2 = f132088d;
            } else {
                AsyncSubscription[] asyncSubscriptionArr3 = new AsyncSubscription[length - 1];
                System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr3, 0, i11);
                System.arraycopy(asyncSubscriptionArr, i11 + 1, asyncSubscriptionArr3, i11, (length - i11) - 1);
                asyncSubscriptionArr2 = asyncSubscriptionArr3;
            }
        } while (!C0959k.m1530a(this.f132090a, asyncSubscriptionArr, asyncSubscriptionArr2));
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        AsyncSubscription<T> asyncSubscription = new AsyncSubscription<>(subscriber, this);
        subscriber.onSubscribe(asyncSubscription);
        if (m138598l(asyncSubscription)) {
            if (asyncSubscription.isCancelled()) {
                m138603r(asyncSubscription);
                return;
            }
            return;
        }
        Throwable th2 = this.f132091b;
        if (th2 != null) {
            subscriber.onError(th2);
            return;
        }
        T t11 = this.f132092c;
        if (t11 != null) {
            asyncSubscription.complete(t11);
        } else {
            asyncSubscription.onComplete();
        }
    }

    @Deprecated
    /* renamed from: o */
    public Object[] m138600o() {
        T tM138599n = m138599n();
        if (tM138599n != null) {
            return new Object[]{tM138599n};
        }
        return new Object[0];
    }

    @Deprecated
    /* renamed from: p */
    public T[] m138601p(T[] tArr) {
        T tM138599n = m138599n();
        if (tM138599n == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 1);
        }
        tArr[0] = tM138599n;
        if (tArr.length != 1) {
            tArr[1] = null;
        }
        return tArr;
    }
}
