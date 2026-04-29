package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34498d0<T, U> extends AbstractC34821j<U> {

    /* renamed from: a */
    public final Publisher<T> f130413a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Publisher<? extends U>> f130414b;

    /* renamed from: c */
    public final boolean f130415c;

    /* renamed from: d */
    public final int f130416d;

    /* renamed from: e */
    public final int f130417e;

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super U> subscriber) {
        if (C34545w0.m138271b(this.f130413a, subscriber, this.f130414b)) {
            return;
        }
        this.f130413a.subscribe(FlowableFlatMap.m138199g(subscriber, this.f130414b, this.f130415c, this.f130416d, this.f130417e));
    }

    public C34498d0(Publisher<T> publisher, InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o, boolean z11, int i11, int i12) {
        this.f130413a = publisher;
        this.f130414b = interfaceC39440o;
        this.f130415c = z11;
        this.f130416d = i11;
        this.f130417e = i12;
    }
}
