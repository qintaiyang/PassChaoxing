package io.reactivex.subscribers;

import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34810f;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;
import s40.C39989b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.subscribers.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34873c<T> implements InterfaceC34831o<T>, InterfaceC34340b {

    /* renamed from: a */
    public final AtomicReference<Subscription> f132253a = new AtomicReference<>();

    /* renamed from: b */
    public final C39989b f132254b = new C39989b();

    /* renamed from: c */
    public final AtomicLong f132255c = new AtomicLong();

    /* renamed from: a */
    public final void m138789a(InterfaceC34340b interfaceC34340b) {
        C34394a.m138170g(interfaceC34340b, "resource is null");
        this.f132254b.mo137940c(interfaceC34340b);
    }

    /* renamed from: c */
    public final void m138791c(long j11) {
        SubscriptionHelper.deferredRequest(this.f132253a, this.f132255c, j11);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final void dispose() {
        if (SubscriptionHelper.cancel(this.f132253a)) {
            this.f132254b.dispose();
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final boolean isDisposed() {
        return this.f132253a.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (C34810f.m138467d(this.f132253a, subscription, getClass())) {
            long andSet = this.f132255c.getAndSet(0L);
            if (andSet != 0) {
                subscription.request(andSet);
            }
            m138790b();
        }
    }

    /* renamed from: b */
    public void m138790b() {
        m138791c(Long.MAX_VALUE);
    }
}
