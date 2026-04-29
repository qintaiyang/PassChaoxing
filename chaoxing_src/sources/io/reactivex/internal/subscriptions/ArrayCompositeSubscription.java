package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ArrayCompositeSubscription extends AtomicReferenceArray<Subscription> implements InterfaceC34340b {
    private static final long serialVersionUID = 2746389416410565408L;

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        Subscription andSet;
        if (get(0) != SubscriptionHelper.CANCELLED) {
            int length = length();
            for (int i11 = 0; i11 < length; i11++) {
                Subscription subscription = get(i11);
                SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
                if (subscription != subscriptionHelper && (andSet = getAndSet(i11, subscriptionHelper)) != subscriptionHelper && andSet != null) {
                    andSet.cancel();
                }
            }
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return get(0) == SubscriptionHelper.CANCELLED;
    }

    public ArrayCompositeSubscription(int i11) {
        super(i11);
    }

    public Subscription replaceResource(int i11, Subscription subscription) {
        Subscription subscription2;
        do {
            subscription2 = get(i11);
            if (subscription2 == SubscriptionHelper.CANCELLED) {
                if (subscription != null) {
                    subscription.cancel();
                    return null;
                }
                return null;
            }
        } while (!compareAndSet(i11, subscription2, subscription));
        return subscription2;
    }

    public boolean setResource(int i11, Subscription subscription) {
        Subscription subscription2;
        do {
            subscription2 = get(i11);
            if (subscription2 == SubscriptionHelper.CANCELLED) {
                if (subscription != null) {
                    subscription.cancel();
                    return false;
                }
                return false;
            }
        } while (!compareAndSet(i11, subscription2, subscription));
        if (subscription2 != null) {
            subscription2.cancel();
            return true;
        }
        return true;
    }
}
