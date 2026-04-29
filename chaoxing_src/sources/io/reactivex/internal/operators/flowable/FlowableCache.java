package io.reactivex.internal.operators.flowable;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableCache<T> extends AbstractC34488a<T, T> implements InterfaceC34831o<T> {

    /* renamed from: k */
    public static final CacheSubscription[] f130072k = new CacheSubscription[0];

    /* renamed from: l */
    public static final CacheSubscription[] f130073l = new CacheSubscription[0];

    /* renamed from: b */
    public final AtomicBoolean f130074b;

    /* renamed from: c */
    public final int f130075c;

    /* renamed from: d */
    public final AtomicReference<CacheSubscription<T>[]> f130076d;

    /* renamed from: e */
    public volatile long f130077e;

    /* renamed from: f */
    public final C34441a<T> f130078f;

    /* renamed from: g */
    public C34441a<T> f130079g;

    /* renamed from: h */
    public int f130080h;

    /* renamed from: i */
    public Throwable f130081i;

    /* renamed from: j */
    public volatile boolean f130082j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CacheSubscription<T> extends AtomicInteger implements Subscription {
        private static final long serialVersionUID = 6770240836423125754L;
        final Subscriber<? super T> downstream;
        long index;
        C34441a<T> node;
        int offset;
        final FlowableCache<T> parent;
        final AtomicLong requested = new AtomicLong();

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.requested.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.m138195k(this);
            }
        }

        public CacheSubscription(Subscriber<? super T> subscriber, FlowableCache<T> flowableCache) {
            this.downstream = subscriber;
            this.parent = flowableCache;
            this.node = flowableCache.f130078f;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138455b(this.requested, j11);
                this.parent.m138196l(this);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        this.f130082j = true;
        for (CacheSubscription<T> cacheSubscription : this.f130076d.getAndSet(f130073l)) {
            m138196l(cacheSubscription);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableCache$a */
    public static final class C34441a<T> {

        /* renamed from: a */
        public final T[] f130083a;

        /* renamed from: b */
        public volatile C34441a<T> f130084b;

        public C34441a(int i11) {
            this.f130083a = (T[]) new Object[i11];
        }
    }

    /* renamed from: g */
    public void m138191g(CacheSubscription<T> cacheSubscription) {
        CacheSubscription<T>[] cacheSubscriptionArr;
        CacheSubscription[] cacheSubscriptionArr2;
        do {
            cacheSubscriptionArr = this.f130076d.get();
            if (cacheSubscriptionArr == f130073l) {
                return;
            }
            int length = cacheSubscriptionArr.length;
            cacheSubscriptionArr2 = new CacheSubscription[length + 1];
            System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr2, 0, length);
            cacheSubscriptionArr2[length] = cacheSubscription;
        } while (!C0959k.m1530a(this.f130076d, cacheSubscriptionArr, cacheSubscriptionArr2));
    }

    /* renamed from: h */
    public long m138192h() {
        return this.f130077e;
    }

    /* renamed from: i */
    public boolean m138193i() {
        return this.f130076d.get().length != 0;
    }

    /* renamed from: j */
    public boolean m138194j() {
        return this.f130074b.get();
    }

    /* renamed from: k */
    public void m138195k(CacheSubscription<T> cacheSubscription) {
        CacheSubscription<T>[] cacheSubscriptionArr;
        CacheSubscription[] cacheSubscriptionArr2;
        do {
            cacheSubscriptionArr = this.f130076d.get();
            int length = cacheSubscriptionArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (cacheSubscriptionArr[i11] == cacheSubscription) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                cacheSubscriptionArr2 = f130072k;
            } else {
                CacheSubscription[] cacheSubscriptionArr3 = new CacheSubscription[length - 1];
                System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr3, 0, i11);
                System.arraycopy(cacheSubscriptionArr, i11 + 1, cacheSubscriptionArr3, i11, (length - i11) - 1);
                cacheSubscriptionArr2 = cacheSubscriptionArr3;
            }
        } while (!C0959k.m1530a(this.f130076d, cacheSubscriptionArr, cacheSubscriptionArr2));
    }

    /* renamed from: l */
    public void m138196l(CacheSubscription<T> cacheSubscription) {
        if (cacheSubscription.getAndIncrement() != 0) {
            return;
        }
        long j11 = cacheSubscription.index;
        int i11 = cacheSubscription.offset;
        C34441a<T> c34441a = cacheSubscription.node;
        AtomicLong atomicLong = cacheSubscription.requested;
        Subscriber<? super T> subscriber = cacheSubscription.downstream;
        int i12 = this.f130075c;
        int iAddAndGet = 1;
        while (true) {
            boolean z11 = this.f130082j;
            boolean z12 = this.f130077e == j11;
            if (z11 && z12) {
                cacheSubscription.node = null;
                Throwable th2 = this.f130081i;
                if (th2 != null) {
                    subscriber.onError(th2);
                    return;
                } else {
                    subscriber.onComplete();
                    return;
                }
            }
            if (!z12) {
                long j12 = atomicLong.get();
                if (j12 == Long.MIN_VALUE) {
                    cacheSubscription.node = null;
                    return;
                } else if (j12 != j11) {
                    if (i11 == i12) {
                        c34441a = c34441a.f130084b;
                        i11 = 0;
                    }
                    subscriber.onNext(c34441a.f130083a[i11]);
                    i11++;
                    j11++;
                }
            }
            cacheSubscription.index = j11;
            cacheSubscription.offset = i11;
            cacheSubscription.node = c34441a;
            iAddAndGet = cacheSubscription.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        if (this.f130082j) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f130081i = th2;
        this.f130082j = true;
        for (CacheSubscription<T> cacheSubscription : this.f130076d.getAndSet(f130073l)) {
            m138196l(cacheSubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        int i11 = this.f130080h;
        if (i11 == this.f130075c) {
            C34441a<T> c34441a = new C34441a<>(i11);
            c34441a.f130083a[0] = t11;
            this.f130080h = 1;
            this.f130079g.f130084b = c34441a;
            this.f130079g = c34441a;
        } else {
            this.f130079g.f130083a[i11] = t11;
            this.f130080h = i11 + 1;
        }
        this.f130077e++;
        for (CacheSubscription<T> cacheSubscription : this.f130076d.get()) {
            m138196l(cacheSubscription);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        CacheSubscription<T> cacheSubscription = new CacheSubscription<>(subscriber, this);
        subscriber.onSubscribe(cacheSubscription);
        m138191g(cacheSubscription);
        if (this.f130074b.get() || !this.f130074b.compareAndSet(false, true)) {
            m138196l(cacheSubscription);
        } else {
            this.f130373a.subscribe((InterfaceC34831o) this);
        }
    }

    public FlowableCache(AbstractC34821j<T> abstractC34821j, int i11) {
        super(abstractC34821j);
        this.f130075c = i11;
        this.f130074b = new AtomicBoolean();
        C34441a<T> c34441a = new C34441a<>(i11);
        this.f130078f = c34441a;
        this.f130079g = c34441a;
        this.f130076d = new AtomicReference<>(f130072k);
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
    }
}
