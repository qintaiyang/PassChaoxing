package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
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
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34515j<T, U extends Collection<? super T>, B> extends AbstractC34488a<T, U> {

    /* renamed from: b */
    public final Publisher<B> f130481b;

    /* renamed from: c */
    public final Callable<U> f130482c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.j$a */
    public static final class a<T, U extends Collection<? super T>, B> extends AbstractC34872b<B> {

        /* renamed from: b */
        public final b<T, U, B> f130483b;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130483b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130483b.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(B b11) {
            this.f130483b.m138262a();
        }

        public a(b<T, U, B> bVar) {
            this.f130483b = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.j$b */
    public static final class b<T, U extends Collection<? super T>, B> extends AbstractC34799h<T, U, U> implements InterfaceC34831o<T>, Subscription, InterfaceC34340b {

        /* renamed from: a */
        public final Callable<U> f130484a;

        /* renamed from: b */
        public final Publisher<B> f130485b;

        /* renamed from: c */
        public Subscription f130486c;

        /* renamed from: d */
        public InterfaceC34340b f130487d;

        /* renamed from: e */
        public U f130488e;

        @Override // io.reactivex.internal.subscribers.AbstractC34799h, io.reactivex.internal.util.InterfaceC34817m
        public /* bridge */ /* synthetic */ boolean accept(Subscriber subscriber, Object obj) {
            return accept((Subscriber<? super Subscriber>) subscriber, (Subscriber) obj);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            synchronized (this) {
                try {
                    U u11 = this.f130488e;
                    if (u11 == null) {
                        return;
                    }
                    this.f130488e = null;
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
                    U u11 = this.f130488e;
                    if (u11 == null) {
                        return;
                    }
                    u11.add(t11);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public b(Subscriber<? super U> subscriber, Callable<U> callable, Publisher<B> publisher) {
            super(subscriber, new MpscLinkedQueue());
            this.f130484a = callable;
            this.f130485b = publisher;
        }

        /* renamed from: a */
        public void m138262a() {
            try {
                U u11 = (U) C34394a.m138170g(this.f130484a.call(), "The buffer supplied is null");
                synchronized (this) {
                    try {
                        U u12 = this.f130488e;
                        if (u12 == null) {
                            return;
                        }
                        this.f130488e = u11;
                        fastPathEmitMax(u12, false, this);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                cancel();
                this.downstream.onError(th3);
            }
        }

        public boolean accept(Subscriber<? super U> subscriber, U u11) {
            this.downstream.onNext(u11);
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.f130487d.dispose();
            this.f130486c.cancel();
            if (enter()) {
                this.queue.clear();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130486c, subscription)) {
                this.f130486c = subscription;
                try {
                    this.f130488e = (U) C34394a.m138170g(this.f130484a.call(), "The buffer supplied is null");
                    a aVar = new a(this);
                    this.f130487d = aVar;
                    this.downstream.onSubscribe(this);
                    if (this.cancelled) {
                        return;
                    }
                    subscription.request(Long.MAX_VALUE);
                    this.f130485b.subscribe(aVar);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.cancelled = true;
                    subscription.cancel();
                    EmptySubscription.error(th2, this.downstream);
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            cancel();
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
        this.f130373a.subscribe((InterfaceC34831o) new b(new C34875e(subscriber), this.f130482c, this.f130481b));
    }

    public C34515j(AbstractC34821j<T> abstractC34821j, Publisher<B> publisher, Callable<U> callable) {
        super(abstractC34821j);
        this.f130481b = publisher;
        this.f130482c = callable;
    }
}
