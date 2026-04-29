package io.reactivex.internal.operators.flowable;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.C34818n;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;
import t40.InterfaceC40188l;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowablePublishMulticast<T, R> extends AbstractC34488a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<? extends R>> f130224b;

    /* renamed from: c */
    public final int f130225c;

    /* renamed from: d */
    public final boolean f130226d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MulticastSubscription<T> extends AtomicLong implements Subscription {
        private static final long serialVersionUID = 8664815189257569791L;
        final Subscriber<? super T> downstream;
        long emitted;
        final C34467a<T> parent;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.m138236k(this);
                this.parent.m138234i();
            }
        }

        public MulticastSubscription(Subscriber<? super T> subscriber, C34467a<T> c34467a) {
            this.downstream = subscriber;
            this.parent = c34467a;
        }

        public boolean isCancelled() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138455b(this, j11);
                this.parent.m138234i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowablePublishMulticast$a */
    public static final class C34467a<T> extends AbstractC34821j<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: l */
        public static final MulticastSubscription[] f130227l = new MulticastSubscription[0];

        /* renamed from: m */
        public static final MulticastSubscription[] f130228m = new MulticastSubscription[0];

        /* renamed from: c */
        public final int f130231c;

        /* renamed from: d */
        public final int f130232d;

        /* renamed from: e */
        public final boolean f130233e;

        /* renamed from: g */
        public volatile InterfaceC40191o<T> f130235g;

        /* renamed from: h */
        public int f130236h;

        /* renamed from: i */
        public volatile boolean f130237i;

        /* renamed from: j */
        public Throwable f130238j;

        /* renamed from: k */
        public int f130239k;

        /* renamed from: a */
        public final AtomicInteger f130229a = new AtomicInteger();

        /* renamed from: f */
        public final AtomicReference<Subscription> f130234f = new AtomicReference<>();

        /* renamed from: b */
        public final AtomicReference<MulticastSubscription<T>[]> f130230b = new AtomicReference<>(f130227l);

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            InterfaceC40191o<T> interfaceC40191o;
            SubscriptionHelper.cancel(this.f130234f);
            if (this.f130229a.getAndIncrement() != 0 || (interfaceC40191o = this.f130235g) == null) {
                return;
            }
            interfaceC40191o.clear();
        }

        /* renamed from: g */
        public boolean m138232g(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription<T>[] multicastSubscriptionArr;
            MulticastSubscription[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = this.f130230b.get();
                if (multicastSubscriptionArr == f130228m) {
                    return false;
                }
                int length = multicastSubscriptionArr.length;
                multicastSubscriptionArr2 = new MulticastSubscription[length + 1];
                System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
                multicastSubscriptionArr2[length] = multicastSubscription;
            } while (!C0959k.m1530a(this.f130230b, multicastSubscriptionArr, multicastSubscriptionArr2));
            return true;
        }

        /* renamed from: h */
        public void m138233h() {
            for (MulticastSubscription<T> multicastSubscription : this.f130230b.getAndSet(f130228m)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.downstream.onComplete();
                }
            }
        }

        /* renamed from: i */
        public void m138234i() {
            AtomicReference<MulticastSubscription<T>[]> atomicReference;
            Throwable th2;
            Throwable th3;
            if (this.f130229a.getAndIncrement() != 0) {
                return;
            }
            InterfaceC40191o<T> interfaceC40191o = this.f130235g;
            int i11 = this.f130239k;
            int i12 = this.f130232d;
            boolean z11 = this.f130236h != 1;
            AtomicReference<MulticastSubscription<T>[]> atomicReference2 = this.f130230b;
            MulticastSubscription<T>[] multicastSubscriptionArr = atomicReference2.get();
            int iAddAndGet = 1;
            while (true) {
                int length = multicastSubscriptionArr.length;
                if (interfaceC40191o == null || length == 0) {
                    atomicReference = atomicReference2;
                } else {
                    int length2 = multicastSubscriptionArr.length;
                    long j11 = Long.MAX_VALUE;
                    long j12 = Long.MAX_VALUE;
                    int i13 = 0;
                    while (i13 < length2) {
                        MulticastSubscription<T> multicastSubscription = multicastSubscriptionArr[i13];
                        AtomicReference<MulticastSubscription<T>[]> atomicReference3 = atomicReference2;
                        long j13 = multicastSubscription.get() - multicastSubscription.emitted;
                        if (j13 == Long.MIN_VALUE) {
                            length--;
                        } else if (j12 > j13) {
                            j12 = j13;
                        }
                        i13++;
                        atomicReference2 = atomicReference3;
                    }
                    atomicReference = atomicReference2;
                    long j14 = 0;
                    if (length == 0) {
                        j12 = 0;
                    }
                    while (j12 != j14) {
                        if (isDisposed()) {
                            interfaceC40191o.clear();
                            return;
                        }
                        boolean z12 = this.f130237i;
                        if (z12 && !this.f130233e && (th3 = this.f130238j) != null) {
                            m138235j(th3);
                            return;
                        }
                        try {
                            T tPoll = interfaceC40191o.poll();
                            boolean z13 = tPoll == null;
                            if (z12 && z13) {
                                Throwable th4 = this.f130238j;
                                if (th4 != null) {
                                    m138235j(th4);
                                    return;
                                } else {
                                    m138233h();
                                    return;
                                }
                            }
                            if (z13) {
                                break;
                            }
                            int length3 = multicastSubscriptionArr.length;
                            int i14 = 0;
                            boolean z14 = false;
                            while (i14 < length3) {
                                MulticastSubscription<T> multicastSubscription2 = multicastSubscriptionArr[i14];
                                long j15 = multicastSubscription2.get();
                                if (j15 != Long.MIN_VALUE) {
                                    if (j15 != j11) {
                                        multicastSubscription2.emitted++;
                                    }
                                    multicastSubscription2.downstream.onNext(tPoll);
                                } else {
                                    z14 = true;
                                }
                                i14++;
                                j11 = Long.MAX_VALUE;
                            }
                            j12--;
                            if (z11 && (i11 = i11 + 1) == i12) {
                                this.f130234f.get().request(i12);
                                i11 = 0;
                            }
                            MulticastSubscription<T>[] multicastSubscriptionArr2 = atomicReference.get();
                            if (z14 || multicastSubscriptionArr2 != multicastSubscriptionArr) {
                                multicastSubscriptionArr = multicastSubscriptionArr2;
                                break;
                            } else {
                                j14 = 0;
                                j11 = Long.MAX_VALUE;
                            }
                        } catch (Throwable th5) {
                            C34348a.m137958b(th5);
                            SubscriptionHelper.cancel(this.f130234f);
                            m138235j(th5);
                            return;
                        }
                    }
                    if (j12 == j14) {
                        if (isDisposed()) {
                            interfaceC40191o.clear();
                            return;
                        }
                        boolean z15 = this.f130237i;
                        if (z15 && !this.f130233e && (th2 = this.f130238j) != null) {
                            m138235j(th2);
                            return;
                        }
                        if (z15 && interfaceC40191o.isEmpty()) {
                            Throwable th6 = this.f130238j;
                            if (th6 != null) {
                                m138235j(th6);
                                return;
                            } else {
                                m138233h();
                                return;
                            }
                        }
                    }
                }
                this.f130239k = i11;
                iAddAndGet = this.f130229a.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (interfaceC40191o == null) {
                    interfaceC40191o = this.f130235g;
                }
                multicastSubscriptionArr = atomicReference.get();
                atomicReference2 = atomicReference;
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130234f.get() == SubscriptionHelper.CANCELLED;
        }

        /* renamed from: j */
        public void m138235j(Throwable th2) {
            for (MulticastSubscription<T> multicastSubscription : this.f130230b.getAndSet(f130228m)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.downstream.onError(th2);
                }
            }
        }

        /* renamed from: k */
        public void m138236k(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription<T>[] multicastSubscriptionArr;
            MulticastSubscription[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = this.f130230b.get();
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
                if (length == 1) {
                    multicastSubscriptionArr2 = f130227l;
                } else {
                    MulticastSubscription[] multicastSubscriptionArr3 = new MulticastSubscription[length - 1];
                    System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr3, 0, i11);
                    System.arraycopy(multicastSubscriptionArr, i11 + 1, multicastSubscriptionArr3, i11, (length - i11) - 1);
                    multicastSubscriptionArr2 = multicastSubscriptionArr3;
                }
            } while (!C0959k.m1530a(this.f130230b, multicastSubscriptionArr, multicastSubscriptionArr2));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130237i) {
                return;
            }
            this.f130237i = true;
            m138234i();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130237i) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f130238j = th2;
            this.f130237i = true;
            m138234i();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130237i) {
                return;
            }
            if (this.f130236h != 0 || this.f130235g.offer(t11)) {
                m138234i();
            } else {
                this.f130234f.get().cancel();
                onError(new MissingBackpressureException());
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this.f130234f, subscription)) {
                if (subscription instanceof InterfaceC40188l) {
                    InterfaceC40188l interfaceC40188l = (InterfaceC40188l) subscription;
                    int iRequestFusion = interfaceC40188l.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.f130236h = iRequestFusion;
                        this.f130235g = interfaceC40188l;
                        this.f130237i = true;
                        m138234i();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f130236h = iRequestFusion;
                        this.f130235g = interfaceC40188l;
                        C34818n.m138498j(subscription, this.f130231c);
                        return;
                    }
                }
                this.f130235g = C34818n.m138491c(this.f130231c);
                C34818n.m138498j(subscription, this.f130231c);
            }
        }

        @Override // io.reactivex.AbstractC34821j
        public void subscribeActual(Subscriber<? super T> subscriber) {
            MulticastSubscription<T> multicastSubscription = new MulticastSubscription<>(subscriber, this);
            subscriber.onSubscribe(multicastSubscription);
            if (m138232g(multicastSubscription)) {
                if (multicastSubscription.isCancelled()) {
                    m138236k(multicastSubscription);
                    return;
                } else {
                    m138234i();
                    return;
                }
            }
            Throwable th2 = this.f130238j;
            if (th2 != null) {
                subscriber.onError(th2);
            } else {
                subscriber.onComplete();
            }
        }

        public C34467a(int i11, boolean z11) {
            this.f130231c = i11;
            this.f130232d = i11 - (i11 >> 2);
            this.f130233e = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowablePublishMulticast$b */
    public static final class C34468b<R> implements InterfaceC34831o<R>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f130240a;

        /* renamed from: b */
        public final C34467a<?> f130241b;

        /* renamed from: c */
        public Subscription f130242c;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130242c.cancel();
            this.f130241b.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130240a.onComplete();
            this.f130241b.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130240a.onError(th2);
            this.f130241b.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(R r11) {
            this.f130240a.onNext(r11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130242c, subscription)) {
                this.f130242c = subscription;
                this.f130240a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f130242c.request(j11);
        }

        public C34468b(Subscriber<? super R> subscriber, C34467a<?> c34467a) {
            this.f130240a = subscriber;
            this.f130241b = c34467a;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        C34467a c34467a = new C34467a(this.f130225c, this.f130226d);
        try {
            ((Publisher) C34394a.m138170g(this.f130224b.apply(c34467a), "selector returned a null Publisher")).subscribe(new C34468b(subscriber, c34467a));
            this.f130373a.subscribe((InterfaceC34831o) c34467a);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptySubscription.error(th2, subscriber);
        }
    }

    public FlowablePublishMulticast(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<? extends R>> interfaceC39440o, int i11, boolean z11) {
        super(abstractC34821j);
        this.f130224b = interfaceC39440o;
        this.f130225c = i11;
        this.f130226d = z11;
    }
}
