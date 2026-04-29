package io.reactivex.processors;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34821j;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38905a;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38911g;
import t40.InterfaceC40188l;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38911g("none")
@InterfaceC38905a(BackpressureKind.FULL)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MulticastProcessor<T> extends AbstractC34858a<T> {

    /* renamed from: m */
    public static final MulticastSubscription[] f132103m = new MulticastSubscription[0];

    /* renamed from: n */
    public static final MulticastSubscription[] f132104n = new MulticastSubscription[0];

    /* renamed from: a */
    public final AtomicInteger f132105a;

    /* renamed from: b */
    public final AtomicReference<Subscription> f132106b;

    /* renamed from: c */
    public final AtomicReference<MulticastSubscription<T>[]> f132107c;

    /* renamed from: d */
    public final AtomicBoolean f132108d;

    /* renamed from: e */
    public final int f132109e;

    /* renamed from: f */
    public final int f132110f;

    /* renamed from: g */
    public final boolean f132111g;

    /* renamed from: h */
    public volatile InterfaceC40191o<T> f132112h;

    /* renamed from: i */
    public volatile boolean f132113i;

    /* renamed from: j */
    public volatile Throwable f132114j;

    /* renamed from: k */
    public int f132115k;

    /* renamed from: l */
    public int f132116l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MulticastSubscription<T> extends AtomicLong implements Subscription {
        private static final long serialVersionUID = -363282618957264509L;
        final Subscriber<? super T> downstream;
        long emitted;
        final MulticastProcessor<T> parent;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.m138623s(this);
            }
        }

        public MulticastSubscription(Subscriber<? super T> subscriber, MulticastProcessor<T> multicastProcessor) {
            this.downstream = subscriber;
            this.parent = multicastProcessor;
        }

        public void onComplete() {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onError(th2);
            }
        }

        public void onNext(T t11) {
            if (get() != Long.MIN_VALUE) {
                this.emitted++;
                this.downstream.onNext(t11);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            long j12;
            long j13;
            if (SubscriptionHelper.validate(j11)) {
                do {
                    j12 = get();
                    if (j12 != Long.MIN_VALUE) {
                        j13 = Long.MAX_VALUE;
                        if (j12 != Long.MAX_VALUE) {
                            long j14 = j12 + j11;
                            if (j14 >= 0) {
                                j13 = j14;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } while (!compareAndSet(j12, j13));
                this.parent.m138621q();
            }
        }
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: m */
    public static <T> MulticastProcessor<T> m138616m() {
        return new MulticastProcessor<>(AbstractC34821j.bufferSize(), false);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: n */
    public static <T> MulticastProcessor<T> m138617n(int i11) {
        return new MulticastProcessor<>(i11, false);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: o */
    public static <T> MulticastProcessor<T> m138618o(int i11, boolean z11) {
        return new MulticastProcessor<>(i11, z11);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: p */
    public static <T> MulticastProcessor<T> m138619p(boolean z11) {
        return new MulticastProcessor<>(AbstractC34821j.bufferSize(), z11);
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: g */
    public Throwable mo138594g() {
        if (this.f132108d.get()) {
            return this.f132114j;
        }
        return null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: h */
    public boolean mo138595h() {
        return this.f132108d.get() && this.f132114j == null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: i */
    public boolean mo138596i() {
        return this.f132107c.get().length != 0;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: j */
    public boolean mo138597j() {
        return this.f132108d.get() && this.f132114j != null;
    }

    /* renamed from: l */
    public boolean m138620l(MulticastSubscription<T> multicastSubscription) {
        MulticastSubscription<T>[] multicastSubscriptionArr;
        MulticastSubscription[] multicastSubscriptionArr2;
        do {
            multicastSubscriptionArr = this.f132107c.get();
            if (multicastSubscriptionArr == f132104n) {
                return false;
            }
            int length = multicastSubscriptionArr.length;
            multicastSubscriptionArr2 = new MulticastSubscription[length + 1];
            System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
            multicastSubscriptionArr2[length] = multicastSubscription;
        } while (!C0959k.m1530a(this.f132107c, multicastSubscriptionArr, multicastSubscriptionArr2));
        return true;
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f132108d.compareAndSet(false, true)) {
            this.f132113i = true;
            m138621q();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f132108d.compareAndSet(false, true)) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132114j = th2;
        this.f132113i = true;
        m138621q();
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        if (this.f132108d.get()) {
            return;
        }
        if (this.f132116l == 0) {
            C34394a.m138170g(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            if (!this.f132112h.offer(t11)) {
                SubscriptionHelper.cancel(this.f132106b);
                onError(new MissingBackpressureException());
                return;
            }
        }
        m138621q();
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.setOnce(this.f132106b, subscription)) {
            if (subscription instanceof InterfaceC40188l) {
                InterfaceC40188l interfaceC40188l = (InterfaceC40188l) subscription;
                int iRequestFusion = interfaceC40188l.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.f132116l = iRequestFusion;
                    this.f132112h = interfaceC40188l;
                    this.f132113i = true;
                    m138621q();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.f132116l = iRequestFusion;
                    this.f132112h = interfaceC40188l;
                    subscription.request(this.f132109e);
                    return;
                }
            }
            this.f132112h = new SpscArrayQueue(this.f132109e);
            subscription.request(this.f132109e);
        }
    }

    /* renamed from: q */
    public void m138621q() {
        T tPoll;
        if (this.f132105a.getAndIncrement() != 0) {
            return;
        }
        AtomicReference<MulticastSubscription<T>[]> atomicReference = this.f132107c;
        int i11 = this.f132115k;
        int i12 = this.f132110f;
        int i13 = this.f132116l;
        int iAddAndGet = 1;
        while (true) {
            InterfaceC40191o<T> interfaceC40191o = this.f132112h;
            if (interfaceC40191o != null) {
                MulticastSubscription<T>[] multicastSubscriptionArr = atomicReference.get();
                if (multicastSubscriptionArr.length != 0) {
                    int i14 = 0;
                    long jMin = -1;
                    for (MulticastSubscription<T> multicastSubscription : multicastSubscriptionArr) {
                        long j11 = multicastSubscription.get();
                        if (j11 >= 0) {
                            jMin = jMin == -1 ? j11 - multicastSubscription.emitted : Math.min(jMin, j11 - multicastSubscription.emitted);
                        }
                    }
                    int i15 = i11;
                    while (jMin > 0) {
                        MulticastSubscription<T>[] multicastSubscriptionArr2 = atomicReference.get();
                        if (multicastSubscriptionArr2 == f132104n) {
                            interfaceC40191o.clear();
                            return;
                        }
                        if (multicastSubscriptionArr != multicastSubscriptionArr2) {
                            break;
                        }
                        boolean z11 = this.f132113i;
                        try {
                            tPoll = interfaceC40191o.poll();
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            SubscriptionHelper.cancel(this.f132106b);
                            this.f132114j = th2;
                            this.f132113i = true;
                            tPoll = null;
                            z11 = true;
                        }
                        boolean z12 = tPoll == null;
                        if (z11 && z12) {
                            Throwable th3 = this.f132114j;
                            if (th3 != null) {
                                MulticastSubscription<T>[] andSet = atomicReference.getAndSet(f132104n);
                                int length = andSet.length;
                                while (i14 < length) {
                                    andSet[i14].onError(th3);
                                    i14++;
                                }
                                return;
                            }
                            MulticastSubscription<T>[] andSet2 = atomicReference.getAndSet(f132104n);
                            int length2 = andSet2.length;
                            while (i14 < length2) {
                                andSet2[i14].onComplete();
                                i14++;
                            }
                            return;
                        }
                        if (z12) {
                            break;
                        }
                        for (MulticastSubscription<T> multicastSubscription2 : multicastSubscriptionArr) {
                            multicastSubscription2.onNext(tPoll);
                        }
                        jMin--;
                        if (i13 != 1 && (i15 = i15 + 1) == i12) {
                            this.f132106b.get().request(i12);
                            i15 = 0;
                        }
                    }
                    if (jMin == 0) {
                        MulticastSubscription<T>[] multicastSubscriptionArr3 = atomicReference.get();
                        MulticastSubscription<T>[] multicastSubscriptionArr4 = f132104n;
                        if (multicastSubscriptionArr3 == multicastSubscriptionArr4) {
                            interfaceC40191o.clear();
                            return;
                        }
                        if (multicastSubscriptionArr != multicastSubscriptionArr3) {
                            i11 = i15;
                        } else if (this.f132113i && interfaceC40191o.isEmpty()) {
                            Throwable th4 = this.f132114j;
                            if (th4 != null) {
                                MulticastSubscription<T>[] andSet3 = atomicReference.getAndSet(multicastSubscriptionArr4);
                                int length3 = andSet3.length;
                                while (i14 < length3) {
                                    andSet3[i14].onError(th4);
                                    i14++;
                                }
                                return;
                            }
                            MulticastSubscription<T>[] andSet4 = atomicReference.getAndSet(multicastSubscriptionArr4);
                            int length4 = andSet4.length;
                            while (i14 < length4) {
                                andSet4[i14].onComplete();
                                i14++;
                            }
                            return;
                        }
                    }
                    i11 = i15;
                }
            }
            this.f132115k = i11;
            iAddAndGet = this.f132105a.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    /* renamed from: r */
    public boolean m138622r(T t11) {
        if (this.f132108d.get()) {
            return false;
        }
        C34394a.m138170g(t11, "offer called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132116l != 0 || !this.f132112h.offer(t11)) {
            return false;
        }
        m138621q();
        return true;
    }

    /* renamed from: s */
    public void m138623s(MulticastSubscription<T> multicastSubscription) {
        while (true) {
            MulticastSubscription<T>[] multicastSubscriptionArr = this.f132107c.get();
            int length = multicastSubscriptionArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (multicastSubscriptionArr[i11] == multicastSubscription) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length != 1) {
                MulticastSubscription[] multicastSubscriptionArr2 = new MulticastSubscription[length - 1];
                System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, i11);
                System.arraycopy(multicastSubscriptionArr, i11 + 1, multicastSubscriptionArr2, i11, (length - i11) - 1);
                if (C0959k.m1530a(this.f132107c, multicastSubscriptionArr, multicastSubscriptionArr2)) {
                    return;
                }
            } else if (this.f132111g) {
                if (C0959k.m1530a(this.f132107c, multicastSubscriptionArr, f132104n)) {
                    SubscriptionHelper.cancel(this.f132106b);
                    this.f132108d.set(true);
                    return;
                }
            } else if (C0959k.m1530a(this.f132107c, multicastSubscriptionArr, f132103m)) {
                return;
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        Throwable th2;
        MulticastSubscription<T> multicastSubscription = new MulticastSubscription<>(subscriber, this);
        subscriber.onSubscribe(multicastSubscription);
        if (m138620l(multicastSubscription)) {
            if (multicastSubscription.get() == Long.MIN_VALUE) {
                m138623s(multicastSubscription);
                return;
            } else {
                m138621q();
                return;
            }
        }
        if ((this.f132108d.get() || !this.f132111g) && (th2 = this.f132114j) != null) {
            subscriber.onError(th2);
        } else {
            subscriber.onComplete();
        }
    }

    /* renamed from: t */
    public void m138624t() {
        if (SubscriptionHelper.setOnce(this.f132106b, EmptySubscription.INSTANCE)) {
            this.f132112h = new SpscArrayQueue(this.f132109e);
        }
    }

    /* renamed from: u */
    public void m138625u() {
        if (SubscriptionHelper.setOnce(this.f132106b, EmptySubscription.INSTANCE)) {
            this.f132112h = new C34772a(this.f132109e);
        }
    }

    public MulticastProcessor(int i11, boolean z11) {
        C34394a.m138171h(i11, "bufferSize");
        this.f132109e = i11;
        this.f132110f = i11 - (i11 >> 2);
        this.f132105a = new AtomicInteger();
        this.f132107c = new AtomicReference<>(f132103m);
        this.f132106b = new AtomicReference<>();
        this.f132111g = z11;
        this.f132108d = new AtomicBoolean();
    }
}
