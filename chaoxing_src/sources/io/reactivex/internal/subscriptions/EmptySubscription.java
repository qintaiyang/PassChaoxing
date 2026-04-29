package io.reactivex.internal.subscriptions;

import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import t40.InterfaceC40188l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum EmptySubscription implements InterfaceC40188l<Object> {
    INSTANCE;

    @Override // t40.InterfaceC40191o
    public boolean isEmpty() {
        return true;
    }

    @Override // t40.InterfaceC40191o
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // t40.InterfaceC40191o
    @InterfaceC38910f
    public Object poll() {
        return null;
    }

    public static void complete(Subscriber<?> subscriber) {
        subscriber.onSubscribe(INSTANCE);
        subscriber.onComplete();
    }

    public static void error(Throwable th2, Subscriber<?> subscriber) {
        subscriber.onSubscribe(INSTANCE);
        subscriber.onError(th2);
    }

    @Override // t40.InterfaceC40191o
    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // t40.InterfaceC40187k
    public int requestFusion(int i11) {
        return i11 & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j11) {
        SubscriptionHelper.validate(j11);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override // t40.InterfaceC40191o
    public void clear() {
    }
}
