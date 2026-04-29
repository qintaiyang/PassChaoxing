package io.reactivex.internal.subscribers;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.subscribers.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FutureC34797f<T> extends CountDownLatch implements InterfaceC34831o<T>, Future<T>, Subscription {

    /* renamed from: a */
    public T f132008a;

    /* renamed from: b */
    public Throwable f132009b;

    /* renamed from: c */
    public final AtomicReference<Subscription> f132010c;

    public FutureC34797f() {
        super(1);
        this.f132010c = new AtomicReference<>();
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            C34807c.m138461b();
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th2 = this.f132009b;
        if (th2 == null) {
            return this.f132008a;
        }
        throw new ExecutionException(th2);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        Subscription subscription;
        SubscriptionHelper subscriptionHelper;
        do {
            subscription = this.f132010c.get();
            if (subscription == this || subscription == (subscriptionHelper = SubscriptionHelper.CANCELLED)) {
                return false;
            }
        } while (!C0959k.m1530a(this.f132010c, subscription, subscriptionHelper));
        if (subscription != null) {
            subscription.cancel();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f132010c.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        Subscription subscription;
        if (this.f132008a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            subscription = this.f132010c.get();
            if (subscription == this || subscription == SubscriptionHelper.CANCELLED) {
                return;
            }
        } while (!C0959k.m1530a(this.f132010c, subscription, this));
        countDown();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        Subscription subscription;
        do {
            subscription = this.f132010c.get();
            if (subscription == this || subscription == SubscriptionHelper.CANCELLED) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f132009b = th2;
        } while (!C0959k.m1530a(this.f132010c, subscription, this));
        countDown();
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        if (this.f132008a == null) {
            this.f132008a = t11;
        } else {
            this.f132010c.get().cancel();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        SubscriptionHelper.setOnce(this.f132010c, subscription, Long.MAX_VALUE);
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        if (getCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public T get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (getCount() != 0) {
            C34807c.m138461b();
            if (!await(j11, timeUnit)) {
                throw new TimeoutException(ExceptionHelper.m138446e(j11, timeUnit));
            }
        }
        if (!isCancelled()) {
            Throwable th2 = this.f132009b;
            if (th2 == null) {
                return this.f132008a;
            }
            throw new ExecutionException(th2);
        }
        throw new CancellationException();
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j11) {
    }
}
