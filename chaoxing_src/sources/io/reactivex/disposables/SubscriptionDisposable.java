package io.reactivex.disposables;

import org.reactivestreams.Subscription;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class SubscriptionDisposable extends ReferenceDisposable<Subscription> {
    private static final long serialVersionUID = -707001650852963139L;

    @Override // io.reactivex.disposables.ReferenceDisposable
    public void onDisposed(@InterfaceC38909e Subscription subscription) {
        subscription.cancel();
    }

    public SubscriptionDisposable(Subscription subscription) {
        super(subscription);
    }
}
