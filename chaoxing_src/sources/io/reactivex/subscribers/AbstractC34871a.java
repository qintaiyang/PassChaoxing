package io.reactivex.subscribers;

import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34810f;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.subscribers.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34871a<T> implements InterfaceC34831o<T> {

    /* renamed from: a */
    public Subscription f132251a;

    /* renamed from: a */
    public final void m138783a() {
        Subscription subscription = this.f132251a;
        this.f132251a = SubscriptionHelper.CANCELLED;
        subscription.cancel();
    }

    /* renamed from: c */
    public final void m138785c(long j11) {
        Subscription subscription = this.f132251a;
        if (subscription != null) {
            subscription.request(j11);
        }
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (C34810f.m138469f(this.f132251a, subscription, getClass())) {
            this.f132251a = subscription;
            m138784b();
        }
    }

    /* renamed from: b */
    public void m138784b() {
        m138785c(Long.MAX_VALUE);
    }
}
