package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.internal.operators.flowable.FlowableTake;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34502e1<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final Publisher<T> f130429a;

    /* renamed from: b */
    public final long f130430b;

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130429a.subscribe(new FlowableTake.TakeSubscriber(subscriber, this.f130430b));
    }

    public C34502e1(Publisher<T> publisher, long j11) {
        this.f130429a = publisher;
        this.f130430b = j11;
    }
}
