package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.internal.operators.flowable.C34531p0;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34533q0<T, U> extends AbstractC34821j<U> {

    /* renamed from: a */
    public final Publisher<T> f130598a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends U> f130599b;

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super U> subscriber) {
        this.f130598a.subscribe(new C34531p0.b(subscriber, this.f130599b));
    }

    public C34533q0(Publisher<T> publisher, InterfaceC39440o<? super T, ? extends U> interfaceC39440o) {
        this.f130598a = publisher;
        this.f130599b = interfaceC39440o;
    }
}
