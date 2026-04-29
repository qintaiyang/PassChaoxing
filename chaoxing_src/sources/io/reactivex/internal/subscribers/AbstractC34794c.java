package io.reactivex.internal.subscribers;

import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.subscribers.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34794c<T> extends CountDownLatch implements InterfaceC34831o<T> {

    /* renamed from: a */
    public T f132004a;

    /* renamed from: b */
    public Throwable f132005b;

    /* renamed from: c */
    public Subscription f132006c;

    /* renamed from: d */
    public volatile boolean f132007d;

    public AbstractC34794c() {
        super(1);
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.f132006c, subscription)) {
            this.f132006c = subscription;
            if (this.f132007d) {
                return;
            }
            subscription.request(Long.MAX_VALUE);
            if (this.f132007d) {
                this.f132006c = SubscriptionHelper.CANCELLED;
                subscription.cancel();
            }
        }
    }

    /* renamed from: a */
    public final T m138441a() throws InterruptedException {
        if (getCount() != 0) {
            try {
                C34807c.m138461b();
                await();
            } catch (InterruptedException e11) {
                Subscription subscription = this.f132006c;
                this.f132006c = SubscriptionHelper.CANCELLED;
                if (subscription != null) {
                    subscription.cancel();
                }
                throw ExceptionHelper.m138447f(e11);
            }
        }
        Throwable th2 = this.f132005b;
        if (th2 == null) {
            return this.f132004a;
        }
        throw ExceptionHelper.m138447f(th2);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        countDown();
    }
}
