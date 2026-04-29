package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.util.ErrorMode;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34524m<T, R> extends AbstractC34821j<R> {

    /* renamed from: a */
    public final Publisher<T> f130558a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Publisher<? extends R>> f130559b;

    /* renamed from: c */
    public final int f130560c;

    /* renamed from: d */
    public final int f130561d;

    /* renamed from: e */
    public final ErrorMode f130562e;

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        this.f130558a.subscribe(new FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber(subscriber, this.f130559b, this.f130560c, this.f130561d, this.f130562e));
    }

    public C34524m(Publisher<T> publisher, InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11, int i12, ErrorMode errorMode) {
        this.f130558a = publisher;
        this.f130559b = interfaceC39440o;
        this.f130560c = i11;
        this.f130561d = i12;
        this.f130562e = errorMode;
    }
}
