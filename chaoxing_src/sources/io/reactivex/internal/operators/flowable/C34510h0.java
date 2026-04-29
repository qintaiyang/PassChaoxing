package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34510h0<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final Publisher<? extends T> f130457a;

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130457a.subscribe(subscriber);
    }

    public C34510h0(Publisher<? extends T> publisher) {
        this.f130457a = publisher;
    }
}
