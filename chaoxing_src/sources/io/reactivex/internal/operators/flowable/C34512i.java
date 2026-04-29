package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.AbstractC34799h;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34818n;
import io.reactivex.subscribers.AbstractC34872b;
import io.reactivex.subscribers.C34875e;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34512i<T, U extends Collection<? super T>, B> extends AbstractC34488a<T, U> {

    /* renamed from: b */
    public final Callable<? extends Publisher<B>> f130465b;

    /* renamed from: c */
    public final Callable<U> f130466c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.i$a */
    public static final class a<T, U extends Collection<? super T>, B> extends AbstractC34872b<B> {

        /* renamed from: b */
        public final b<T, U, B> f130467b;

        /* renamed from: c */
        public boolean f130468c;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130468c) {
                return;
            }
            this.f130468c = true;
            this.f130467b.m138261b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130468c) {
                C41128a.m166350Y(th2);
            } else {
                this.f130468c = true;
                this.f130467b.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(B b11) {
            if (this.f130468c) {
                return;
            }
            this.f130468c = true;
            m138786a();
            this.f130467b.m138261b();
        }

        public a(b<T, U, B> bVar) {
            this.f130467b = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.i$b */
    public static final class b<T, U extends Collection<? super T>, B> extends AbstractC34799h<T, U, U> implements InterfaceC34831o<T>, Subscription, InterfaceC34340b {

        /* renamed from: a */
        public final Callable<U> f130469a;

        /* renamed from: b */
        public final Callable<? extends Publisher<B>> f130470b;

        /* renamed from: c */
        public Subscription f130471c;

        /* renamed from: d */
        public final AtomicReference<InterfaceC34340b> f130472d;

        /* renamed from: e */
        public U f130473e;

        @Override // io.reactivex.internal.subscribers.AbstractC34799h, io.reactivex.internal.util.InterfaceC34817m
        public /* bridge */ /* synthetic */ boolean accept(Subscriber subscriber, Object obj) {
            return accept((Subscriber<? super Subscriber>) subscriber, (Subscriber) obj);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            synchronized (this) {
                try {
                    U u11 = this.f130473e;
                    if (u11 == null) {
                        return;
                    }
                    this.f130473e = null;
                    this.queue.offer(u11);
                    this.done = true;
                    if (enter()) {
                        C34818n.m138493e(this.queue, this.downstream, false, this, this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            synchronized (this) {
                try {
                    U u11 = this.f130473e;
                    if (u11 == null) {
                        return;
                    }
                    u11.add(t11);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public b(Subscriber<? super U> subscriber, Callable<U> callable, Callable<? extends Publisher<B>> callable2) {
            super(subscriber, new MpscLinkedQueue());
            this.f130472d = new AtomicReference<>();
            this.f130469a = callable;
            this.f130470b = callable2;
        }

        /* renamed from: a */
        public void m138260a() {
            DisposableHelper.dispose(this.f130472d);
        }

        public boolean accept(Subscriber<? super U> subscriber, U u11) {
            this.downstream.onNext(u11);
            return true;
        }

        /* renamed from: b */
        public void m138261b() {
            try {
                U u11 = (U) C34394a.m138170g(this.f130469a.call(), "The buffer supplied is null");
                try {
                    Publisher publisher = (Publisher) C34394a.m138170g(this.f130470b.call(), "The boundary publisher supplied is null");
                    a aVar = new a(this);
                    if (DisposableHelper.replace(this.f130472d, aVar)) {
                        synchronized (this) {
                            try {
                                U u12 = this.f130473e;
                                if (u12 == null) {
                                    return;
                                }
                                this.f130473e = u11;
                                publisher.subscribe(aVar);
                                fastPathEmitMax(u12, false, this);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    this.cancelled = true;
                    this.f130471c.cancel();
                    this.downstream.onError(th3);
                }
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                cancel();
                this.downstream.onError(th4);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.f130471c.cancel();
            m138260a();
            if (enter()) {
                this.queue.clear();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130471c.cancel();
            m138260a();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130472d.get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130471c, subscription)) {
                this.f130471c = subscription;
                Subscriber<? super V> subscriber = this.downstream;
                try {
                    this.f130473e = (U) C34394a.m138170g(this.f130469a.call(), "The buffer supplied is null");
                    try {
                        Publisher publisher = (Publisher) C34394a.m138170g(this.f130470b.call(), "The boundary publisher supplied is null");
                        a aVar = new a(this);
                        this.f130472d.set(aVar);
                        subscriber.onSubscribe(this);
                        if (this.cancelled) {
                            return;
                        }
                        subscription.request(Long.MAX_VALUE);
                        publisher.subscribe(aVar);
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        this.cancelled = true;
                        subscription.cancel();
                        EmptySubscription.error(th2, subscriber);
                    }
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    this.cancelled = true;
                    subscription.cancel();
                    EmptySubscription.error(th3, subscriber);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            cancel();
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            requested(j11);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super U> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new b(new C34875e(subscriber), this.f130466c, this.f130465b));
    }

    public C34512i(AbstractC34821j<T> abstractC34821j, Callable<? extends Publisher<B>> callable, Callable<U> callable2) {
        super(abstractC34821j);
        this.f130465b = callable;
        this.f130466c = callable2;
    }
}
