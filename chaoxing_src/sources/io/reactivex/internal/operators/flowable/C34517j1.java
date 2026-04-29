package io.reactivex.internal.operators.flowable;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.AbstractC34799h;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.AbstractC34872b;
import io.reactivex.subscribers.C34875e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34517j1<T, B, V> extends AbstractC34488a<T, AbstractC34821j<T>> {

    /* renamed from: b */
    public final Publisher<B> f130491b;

    /* renamed from: c */
    public final InterfaceC39440o<? super B, ? extends Publisher<V>> f130492c;

    /* renamed from: d */
    public final int f130493d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.j1$a */
    public static final class a<T, V> extends AbstractC34872b<V> {

        /* renamed from: b */
        public final c<T, ?, V> f130494b;

        /* renamed from: c */
        public final UnicastProcessor<T> f130495c;

        /* renamed from: d */
        public boolean f130496d;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130496d) {
                return;
            }
            this.f130496d = true;
            this.f130494b.m138263a(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130496d) {
                C41128a.m166350Y(th2);
            } else {
                this.f130496d = true;
                this.f130494b.m138264b(th2);
            }
        }

        public a(c<T, ?, V> cVar, UnicastProcessor<T> unicastProcessor) {
            this.f130494b = cVar;
            this.f130495c = unicastProcessor;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(V v11) {
            m138786a();
            onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.j1$b */
    public static final class b<T, B> extends AbstractC34872b<B> {

        /* renamed from: b */
        public final c<T, B, ?> f130497b;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130497b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130497b.m138264b(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(B b11) {
            this.f130497b.m138265c(b11);
        }

        public b(c<T, B, ?> cVar) {
            this.f130497b = cVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.j1$c */
    public static final class c<T, B, V> extends AbstractC34799h<T, Object, AbstractC34821j<T>> implements Subscription {

        /* renamed from: a */
        public final Publisher<B> f130498a;

        /* renamed from: b */
        public final InterfaceC39440o<? super B, ? extends Publisher<V>> f130499b;

        /* renamed from: c */
        public final int f130500c;

        /* renamed from: d */
        public final C34339a f130501d;

        /* renamed from: e */
        public Subscription f130502e;

        /* renamed from: f */
        public final AtomicReference<InterfaceC34340b> f130503f;

        /* renamed from: g */
        public final List<UnicastProcessor<T>> f130504g;

        /* renamed from: h */
        public final AtomicLong f130505h;

        /* renamed from: i */
        public final AtomicBoolean f130506i;

        @Override // io.reactivex.internal.subscribers.AbstractC34799h, io.reactivex.internal.util.InterfaceC34817m
        public boolean accept(Subscriber<? super AbstractC34821j<T>> subscriber, Object obj) {
            return false;
        }

        public c(Subscriber<? super AbstractC34821j<T>> subscriber, Publisher<B> publisher, InterfaceC39440o<? super B, ? extends Publisher<V>> interfaceC39440o, int i11) {
            super(subscriber, new MpscLinkedQueue());
            this.f130503f = new AtomicReference<>();
            AtomicLong atomicLong = new AtomicLong();
            this.f130505h = atomicLong;
            this.f130506i = new AtomicBoolean();
            this.f130498a = publisher;
            this.f130499b = interfaceC39440o;
            this.f130500c = i11;
            this.f130501d = new C34339a();
            this.f130504g = new ArrayList();
            atomicLong.lazySet(1L);
        }

        /* renamed from: a */
        public void m138263a(a<T, V> aVar) {
            this.f130501d.mo137939b(aVar);
            this.queue.offer(new d(aVar.f130495c, null));
            if (enter()) {
                drainLoop();
            }
        }

        /* renamed from: b */
        public void m138264b(Throwable th2) {
            this.f130502e.cancel();
            this.f130501d.dispose();
            DisposableHelper.dispose(this.f130503f);
            this.downstream.onError(th2);
        }

        /* renamed from: c */
        public void m138265c(B b11) {
            this.queue.offer(new d(null, b11));
            if (enter()) {
                drainLoop();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f130506i.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.f130503f);
                if (this.f130505h.decrementAndGet() == 0) {
                    this.f130502e.cancel();
                }
            }
        }

        public void dispose() {
            this.f130501d.dispose();
            DisposableHelper.dispose(this.f130503f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void drainLoop() {
            InterfaceC40191o interfaceC40191o = this.queue;
            Subscriber<? super V> subscriber = this.downstream;
            List<UnicastProcessor<T>> list = this.f130504g;
            int iLeave = 1;
            while (true) {
                boolean z11 = this.done;
                Object objPoll = interfaceC40191o.poll();
                boolean z12 = objPoll == null;
                if (z11 && z12) {
                    dispose();
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        Iterator<UnicastProcessor<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th2);
                        }
                    } else {
                        Iterator<UnicastProcessor<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    return;
                }
                if (z12) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (objPoll instanceof d) {
                    d dVar = (d) objPoll;
                    UnicastProcessor<T> unicastProcessor = dVar.f130507a;
                    if (unicastProcessor != null) {
                        if (list.remove(unicastProcessor)) {
                            dVar.f130507a.onComplete();
                            if (this.f130505h.decrementAndGet() == 0) {
                                dispose();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f130506i.get()) {
                        UnicastProcessor<T> unicastProcessorM138652n = UnicastProcessor.m138652n(this.f130500c);
                        long jRequested = requested();
                        if (jRequested != 0) {
                            list.add(unicastProcessorM138652n);
                            subscriber.onNext(unicastProcessorM138652n);
                            if (jRequested != Long.MAX_VALUE) {
                                produced(1L);
                            }
                            try {
                                Publisher publisher = (Publisher) C34394a.m138170g(this.f130499b.apply(dVar.f130508b), "The publisher supplied is null");
                                a aVar = new a(this, unicastProcessorM138652n);
                                if (this.f130501d.mo137940c(aVar)) {
                                    this.f130505h.getAndIncrement();
                                    publisher.subscribe(aVar);
                                }
                            } catch (Throwable th3) {
                                cancel();
                                subscriber.onError(th3);
                            }
                        } else {
                            cancel();
                            subscriber.onError(new MissingBackpressureException("Could not deliver new window due to lack of requests"));
                        }
                    }
                } else {
                    Iterator<UnicastProcessor<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(NotificationLite.getValue(objPoll));
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            if (this.f130505h.decrementAndGet() == 0) {
                this.f130501d.dispose();
            }
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            if (this.f130505h.decrementAndGet() == 0) {
                this.f130501d.dispose();
            }
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (fastEnter()) {
                Iterator<UnicastProcessor<T>> it = this.f130504g.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t11);
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.queue.offer(NotificationLite.next(t11));
                if (!enter()) {
                    return;
                }
            }
            drainLoop();
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130502e, subscription)) {
                this.f130502e = subscription;
                this.downstream.onSubscribe(this);
                if (this.f130506i.get()) {
                    return;
                }
                b bVar = new b(this);
                if (C0959k.m1530a(this.f130503f, null, bVar)) {
                    subscription.request(Long.MAX_VALUE);
                    this.f130498a.subscribe(bVar);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            requested(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.j1$d */
    public static final class d<T, B> {

        /* renamed from: a */
        public final UnicastProcessor<T> f130507a;

        /* renamed from: b */
        public final B f130508b;

        public d(UnicastProcessor<T> unicastProcessor, B b11) {
            this.f130507a = unicastProcessor;
            this.f130508b = b11;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super AbstractC34821j<T>> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new c(new C34875e(subscriber), this.f130491b, this.f130492c, this.f130493d));
    }

    public C34517j1(AbstractC34821j<T> abstractC34821j, Publisher<B> publisher, InterfaceC39440o<? super B, ? extends Publisher<V>> interfaceC39440o, int i11) {
        super(abstractC34821j);
        this.f130491b = publisher;
        this.f130492c = interfaceC39440o;
        this.f130493d = i11;
    }
}
