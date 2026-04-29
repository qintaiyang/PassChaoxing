package io.reactivex.subscribers;

import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34810f;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.subscribers.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34872b<T> implements InterfaceC34831o<T>, InterfaceC34340b {

    /* renamed from: a */
    public final AtomicReference<Subscription> f132252a = new AtomicReference<>();

    /* renamed from: b */
    public void m138787b() {
        this.f132252a.get().request(Long.MAX_VALUE);
    }

    /* renamed from: c */
    public final void m138788c(long j11) {
        this.f132252a.get().request(j11);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final void dispose() {
        SubscriptionHelper.cancel(this.f132252a);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final boolean isDisposed() {
        return this.f132252a.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (C34810f.m138467d(this.f132252a, subscription, getClass())) {
            m138787b();
        }
    }

    /* renamed from: a */
    public final void m138786a() {
        dispose();
    }
}
