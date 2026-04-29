package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AsyncSubscription extends AtomicLong implements Subscription, InterfaceC34340b {
    private static final long serialVersionUID = 7028635084060361255L;
    final AtomicReference<Subscription> actual;
    final AtomicReference<InterfaceC34340b> resource;

    public AsyncSubscription() {
        this.resource = new AtomicReference<>();
        this.actual = new AtomicReference<>();
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        SubscriptionHelper.cancel(this.actual);
        DisposableHelper.dispose(this.resource);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this.actual.get() == SubscriptionHelper.CANCELLED;
    }

    public boolean replaceResource(InterfaceC34340b interfaceC34340b) {
        return DisposableHelper.replace(this.resource, interfaceC34340b);
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j11) {
        SubscriptionHelper.deferredRequest(this.actual, this, j11);
    }

    public boolean setResource(InterfaceC34340b interfaceC34340b) {
        return DisposableHelper.set(this.resource, interfaceC34340b);
    }

    public void setSubscription(Subscription subscription) {
        SubscriptionHelper.deferredSetOnce(this.actual, this, subscription);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        dispose();
    }

    public AsyncSubscription(InterfaceC34340b interfaceC34340b) {
        this();
        this.resource.lazySet(interfaceC34340b);
    }
}
