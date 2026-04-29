package io.reactivex.internal.subscribers;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.subscribers.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34796e<T> extends AbstractC34794c<T> {
    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        this.f132004a = null;
        this.f132005b = th2;
        countDown();
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        this.f132004a = t11;
    }
}
