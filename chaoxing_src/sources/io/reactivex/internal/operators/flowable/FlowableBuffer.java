package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.C34818n;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39430e;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableBuffer<T, C extends Collection<? super T>> extends AbstractC34488a<T, C> {

    /* renamed from: b */
    public final int f130059b;

    /* renamed from: c */
    public final int f130060c;

    /* renamed from: d */
    public final Callable<C> f130061d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements InterfaceC34831o<T>, Subscription, InterfaceC39430e {
        private static final long serialVersionUID = -7370244972039324525L;
        final Callable<C> bufferSupplier;
        volatile boolean cancelled;
        boolean done;
        final Subscriber<? super C> downstream;
        int index;
        long produced;
        final int size;
        final int skip;
        Subscription upstream;
        final AtomicBoolean once = new AtomicBoolean();
        final ArrayDeque<C> buffers = new ArrayDeque<>();

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
        }

        @Override // r40.InterfaceC39430e
        public boolean getAsBoolean() {
            return this.cancelled;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            long j11 = this.produced;
            if (j11 != 0) {
                C34806b.m138458e(this, j11);
            }
            C34818n.m138495g(this.downstream, this.buffers, this, this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.done = true;
            this.buffers.clear();
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            ArrayDeque<C> arrayDeque = this.buffers;
            int i11 = this.index;
            int i12 = i11 + 1;
            if (i11 == 0) {
                try {
                    arrayDeque.offer((Collection) C34394a.m138170g(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer"));
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    cancel();
                    onError(th2);
                    return;
                }
            }
            Collection collection = (Collection) arrayDeque.peek();
            if (collection != null && collection.size() + 1 == this.size) {
                arrayDeque.poll();
                collection.add(t11);
                this.produced++;
                this.downstream.onNext(collection);
            }
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((Collection) it.next()).add(t11);
            }
            if (i12 == this.skip) {
                i12 = 0;
            }
            this.index = i12;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
            }
        }

        public PublisherBufferOverlappingSubscriber(Subscriber<? super C> subscriber, int i11, int i12, Callable<C> callable) {
            this.downstream = subscriber;
            this.size = i11;
            this.skip = i12;
            this.bufferSupplier = callable;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11) && !C34818n.m138497i(j11, this.downstream, this.buffers, this, this)) {
                if (!this.once.get() && this.once.compareAndSet(false, true)) {
                    this.upstream.request(C34806b.m138456c(this.size, C34806b.m138457d(this.skip, j11 - 1)));
                } else {
                    this.upstream.request(C34806b.m138457d(this.skip, j11));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PublisherBufferSkipSubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = -5616169793639412593L;
        C buffer;
        final Callable<C> bufferSupplier;
        boolean done;
        final Subscriber<? super C> downstream;
        int index;
        final int size;
        final int skip;
        Subscription upstream;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            C c11 = this.buffer;
            this.buffer = null;
            if (c11 != null) {
                this.downstream.onNext(c11);
            }
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.done = true;
            this.buffer = null;
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            C c11 = this.buffer;
            int i11 = this.index;
            int i12 = i11 + 1;
            if (i11 == 0) {
                try {
                    c11 = (C) C34394a.m138170g(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer");
                    this.buffer = c11;
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    cancel();
                    onError(th2);
                    return;
                }
            }
            if (c11 != null) {
                c11.add(t11);
                if (c11.size() == this.size) {
                    this.buffer = null;
                    this.downstream.onNext(c11);
                }
            }
            if (i12 == this.skip) {
                i12 = 0;
            }
            this.index = i12;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
            }
        }

        public PublisherBufferSkipSubscriber(Subscriber<? super C> subscriber, int i11, int i12, Callable<C> callable) {
            this.downstream = subscriber;
            this.size = i11;
            this.skip = i12;
            this.bufferSupplier = callable;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.upstream.request(C34806b.m138456c(C34806b.m138457d(j11, this.size), C34806b.m138457d(this.skip - this.size, j11 - 1)));
                    return;
                }
                this.upstream.request(C34806b.m138457d(this.skip, j11));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableBuffer$a */
    public static final class C34440a<T, C extends Collection<? super T>> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super C> f130062a;

        /* renamed from: b */
        public final Callable<C> f130063b;

        /* renamed from: c */
        public final int f130064c;

        /* renamed from: d */
        public C f130065d;

        /* renamed from: e */
        public Subscription f130066e;

        /* renamed from: f */
        public boolean f130067f;

        /* renamed from: g */
        public int f130068g;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130066e.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130067f) {
                return;
            }
            this.f130067f = true;
            C c11 = this.f130065d;
            if (c11 != null && !c11.isEmpty()) {
                this.f130062a.onNext(c11);
            }
            this.f130062a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130067f) {
                C41128a.m166350Y(th2);
            } else {
                this.f130067f = true;
                this.f130062a.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130067f) {
                return;
            }
            C c11 = this.f130065d;
            if (c11 == null) {
                try {
                    c11 = (C) C34394a.m138170g(this.f130063b.call(), "The bufferSupplier returned a null buffer");
                    this.f130065d = c11;
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    cancel();
                    onError(th2);
                    return;
                }
            }
            c11.add(t11);
            int i11 = this.f130068g + 1;
            if (i11 != this.f130064c) {
                this.f130068g = i11;
                return;
            }
            this.f130068g = 0;
            this.f130065d = null;
            this.f130062a.onNext(c11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130066e, subscription)) {
                this.f130066e = subscription;
                this.f130062a.onSubscribe(this);
            }
        }

        public C34440a(Subscriber<? super C> subscriber, int i11, Callable<C> callable) {
            this.f130062a = subscriber;
            this.f130064c = i11;
            this.f130063b = callable;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                this.f130066e.request(C34806b.m138457d(j11, this.f130064c));
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super C> subscriber) {
        int i11 = this.f130059b;
        int i12 = this.f130060c;
        if (i11 == i12) {
            this.f130373a.subscribe((InterfaceC34831o) new C34440a(subscriber, i11, this.f130061d));
        } else if (i12 > i11) {
            this.f130373a.subscribe((InterfaceC34831o) new PublisherBufferSkipSubscriber(subscriber, this.f130059b, this.f130060c, this.f130061d));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new PublisherBufferOverlappingSubscriber(subscriber, this.f130059b, this.f130060c, this.f130061d));
        }
    }

    public FlowableBuffer(AbstractC34821j<T> abstractC34821j, int i11, int i12, Callable<C> callable) {
        super(abstractC34821j);
        this.f130059b = i11;
        this.f130060c = i12;
        this.f130061d = callable;
    }
}
