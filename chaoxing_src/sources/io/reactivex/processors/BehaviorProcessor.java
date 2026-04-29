package io.reactivex.processors;

import androidx.camera.view.C0959k;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34805a;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BehaviorProcessor<T> extends AbstractC34858a<T> {

    /* renamed from: h */
    public static final Object[] f132093h = new Object[0];

    /* renamed from: i */
    public static final BehaviorSubscription[] f132094i = new BehaviorSubscription[0];

    /* renamed from: j */
    public static final BehaviorSubscription[] f132095j = new BehaviorSubscription[0];

    /* renamed from: a */
    public final AtomicReference<BehaviorSubscription<T>[]> f132096a;

    /* renamed from: b */
    public final ReadWriteLock f132097b;

    /* renamed from: c */
    public final Lock f132098c;

    /* renamed from: d */
    public final Lock f132099d;

    /* renamed from: e */
    public final AtomicReference<Object> f132100e;

    /* renamed from: f */
    public final AtomicReference<Throwable> f132101f;

    /* renamed from: g */
    public long f132102g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BehaviorSubscription<T> extends AtomicLong implements Subscription, C34805a.a<Object> {
        private static final long serialVersionUID = 3293175281126227086L;
        volatile boolean cancelled;
        final Subscriber<? super T> downstream;
        boolean emitting;
        boolean fastPath;
        long index;
        boolean next;
        C34805a<Object> queue;
        final BehaviorProcessor<T> state;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.state.m138612t(this);
        }

        public void emitFirst() {
            if (this.cancelled) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.cancelled) {
                        return;
                    }
                    if (this.next) {
                        return;
                    }
                    BehaviorProcessor<T> behaviorProcessor = this.state;
                    Lock lock = behaviorProcessor.f132098c;
                    lock.lock();
                    this.index = behaviorProcessor.f132102g;
                    Object obj = behaviorProcessor.f132100e.get();
                    lock.unlock();
                    this.emitting = obj != null;
                    this.next = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    emitLoop();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void emitLoop() {
            C34805a<Object> c34805a;
            while (!this.cancelled) {
                synchronized (this) {
                    try {
                        c34805a = this.queue;
                        if (c34805a == null) {
                            this.emitting = false;
                            return;
                        }
                        this.queue = null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                c34805a.m138451d(this);
            }
        }

        public void emitNext(Object obj, long j11) {
            if (this.cancelled) {
                return;
            }
            if (!this.fastPath) {
                synchronized (this) {
                    try {
                        if (this.cancelled) {
                            return;
                        }
                        if (this.index == j11) {
                            return;
                        }
                        if (this.emitting) {
                            C34805a<Object> c34805a = this.queue;
                            if (c34805a == null) {
                                c34805a = new C34805a<>(4);
                                this.queue = c34805a;
                            }
                            c34805a.m138450c(obj);
                            return;
                        }
                        this.next = true;
                        this.fastPath = true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            test(obj);
        }

        @Override // io.reactivex.internal.util.C34805a.a, r40.InterfaceC39443r
        public boolean test(Object obj) {
            if (this.cancelled) {
                return true;
            }
            if (NotificationLite.isComplete(obj)) {
                this.downstream.onComplete();
                return true;
            }
            if (NotificationLite.isError(obj)) {
                this.downstream.onError(NotificationLite.getError(obj));
                return true;
            }
            long j11 = get();
            if (j11 == 0) {
                cancel();
                this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                return true;
            }
            this.downstream.onNext((Object) NotificationLite.getValue(obj));
            if (j11 == Long.MAX_VALUE) {
                return false;
            }
            decrementAndGet();
            return false;
        }

        public BehaviorSubscription(Subscriber<? super T> subscriber, BehaviorProcessor<T> behaviorProcessor) {
            this.downstream = subscriber;
            this.state = behaviorProcessor;
        }

        public boolean isFull() {
            if (get() == 0) {
                return true;
            }
            return false;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this, j11);
            }
        }
    }

    public BehaviorProcessor() {
        this.f132100e = new AtomicReference<>();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f132097b = reentrantReadWriteLock;
        this.f132098c = reentrantReadWriteLock.readLock();
        this.f132099d = reentrantReadWriteLock.writeLock();
        this.f132096a = new AtomicReference<>(f132094i);
        this.f132101f = new AtomicReference<>();
    }

    /* renamed from: s */
    public boolean m138611s(T t11) {
        if (t11 == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        BehaviorSubscription<T>[] behaviorSubscriptionArr = this.f132096a.get();
        for (BehaviorSubscription<T> behaviorSubscription : behaviorSubscriptionArr) {
            if (behaviorSubscription.isFull()) {
                return false;
            }
        }
        Object next = NotificationLite.next(t11);
        m138613u(next);
        for (BehaviorSubscription<T> behaviorSubscription2 : behaviorSubscriptionArr) {
            behaviorSubscription2.emitNext(next, this.f132102g);
        }
        return true;
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: m */
    public static <T> BehaviorProcessor<T> m138604m() {
        return new BehaviorProcessor<>();
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: n */
    public static <T> BehaviorProcessor<T> m138605n(T t11) {
        C34394a.m138170g(t11, "defaultValue is null");
        return new BehaviorProcessor<>(t11);
    }

    @Override // io.reactivex.processors.AbstractC34858a
    @InterfaceC38910f
    /* renamed from: g */
    public Throwable mo138594g() {
        Object obj = this.f132100e.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: h */
    public boolean mo138595h() {
        return NotificationLite.isComplete(this.f132100e.get());
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: i */
    public boolean mo138596i() {
        return this.f132096a.get().length != 0;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: j */
    public boolean mo138597j() {
        return NotificationLite.isError(this.f132100e.get());
    }

    /* renamed from: l */
    public boolean m138606l(BehaviorSubscription<T> behaviorSubscription) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr;
        BehaviorSubscription[] behaviorSubscriptionArr2;
        do {
            behaviorSubscriptionArr = this.f132096a.get();
            if (behaviorSubscriptionArr == f132095j) {
                return false;
            }
            int length = behaviorSubscriptionArr.length;
            behaviorSubscriptionArr2 = new BehaviorSubscription[length + 1];
            System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr2, 0, length);
            behaviorSubscriptionArr2[length] = behaviorSubscription;
        } while (!C0959k.m1530a(this.f132096a, behaviorSubscriptionArr, behaviorSubscriptionArr2));
        return true;
    }

    @InterfaceC38910f
    /* renamed from: o */
    public T m138607o() {
        Object obj = this.f132100e.get();
        if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            return null;
        }
        return (T) NotificationLite.getValue(obj);
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (C0959k.m1530a(this.f132101f, null, ExceptionHelper.f132029a)) {
            Object objComplete = NotificationLite.complete();
            for (BehaviorSubscription<T> behaviorSubscription : m138615w(objComplete)) {
                behaviorSubscription.emitNext(objComplete, this.f132102g);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!C0959k.m1530a(this.f132101f, null, th2)) {
            C41128a.m166350Y(th2);
            return;
        }
        Object objError = NotificationLite.error(th2);
        for (BehaviorSubscription<T> behaviorSubscription : m138615w(objError)) {
            behaviorSubscription.emitNext(objError, this.f132102g);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        C34394a.m138170g(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132101f.get() != null) {
            return;
        }
        Object next = NotificationLite.next(t11);
        m138613u(next);
        for (BehaviorSubscription<T> behaviorSubscription : this.f132096a.get()) {
            behaviorSubscription.emitNext(next, this.f132102g);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (this.f132101f.get() != null) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* renamed from: p */
    public Object[] m138608p() {
        Object[] objArr = f132093h;
        Object[] objArrM138609q = m138609q(objArr);
        return objArrM138609q == objArr ? new Object[0] : objArrM138609q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* renamed from: q */
    public T[] m138609q(T[] tArr) {
        Object obj = this.f132100e.get();
        if (obj == null || NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            if (tArr.length != 0) {
                tArr[0] = 0;
            }
            return tArr;
        }
        Object value = NotificationLite.getValue(obj);
        if (tArr.length == 0) {
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
            tArr2[0] = value;
            return tArr2;
        }
        tArr[0] = value;
        if (tArr.length != 1) {
            tArr[1] = 0;
        }
        return tArr;
    }

    /* renamed from: r */
    public boolean m138610r() {
        Object obj = this.f132100e.get();
        return (obj == null || NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) ? false : true;
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        BehaviorSubscription<T> behaviorSubscription = new BehaviorSubscription<>(subscriber, this);
        subscriber.onSubscribe(behaviorSubscription);
        if (m138606l(behaviorSubscription)) {
            if (behaviorSubscription.cancelled) {
                m138612t(behaviorSubscription);
                return;
            } else {
                behaviorSubscription.emitFirst();
                return;
            }
        }
        Throwable th2 = this.f132101f.get();
        if (th2 == ExceptionHelper.f132029a) {
            subscriber.onComplete();
        } else {
            subscriber.onError(th2);
        }
    }

    /* renamed from: t */
    public void m138612t(BehaviorSubscription<T> behaviorSubscription) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr;
        BehaviorSubscription[] behaviorSubscriptionArr2;
        do {
            behaviorSubscriptionArr = this.f132096a.get();
            int length = behaviorSubscriptionArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (behaviorSubscriptionArr[i11] == behaviorSubscription) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                behaviorSubscriptionArr2 = f132094i;
            } else {
                BehaviorSubscription[] behaviorSubscriptionArr3 = new BehaviorSubscription[length - 1];
                System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr3, 0, i11);
                System.arraycopy(behaviorSubscriptionArr, i11 + 1, behaviorSubscriptionArr3, i11, (length - i11) - 1);
                behaviorSubscriptionArr2 = behaviorSubscriptionArr3;
            }
        } while (!C0959k.m1530a(this.f132096a, behaviorSubscriptionArr, behaviorSubscriptionArr2));
    }

    /* renamed from: u */
    public void m138613u(Object obj) {
        Lock lock = this.f132099d;
        lock.lock();
        this.f132102g++;
        this.f132100e.lazySet(obj);
        lock.unlock();
    }

    /* renamed from: v */
    public int m138614v() {
        return this.f132096a.get().length;
    }

    /* renamed from: w */
    public BehaviorSubscription<T>[] m138615w(Object obj) {
        BehaviorSubscription<T>[] andSet = this.f132096a.get();
        BehaviorSubscription<T>[] behaviorSubscriptionArr = f132095j;
        if (andSet != behaviorSubscriptionArr && (andSet = this.f132096a.getAndSet(behaviorSubscriptionArr)) != behaviorSubscriptionArr) {
            m138613u(obj);
        }
        return andSet;
    }

    public BehaviorProcessor(T t11) {
        this();
        this.f132100e.lazySet(C34394a.m138170g(t11, "defaultValue is null"));
    }
}
