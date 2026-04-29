package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.internal.util.ErrorMode;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34526n<T, R> extends AbstractC34821j<R> {

    /* renamed from: a */
    public final Publisher<T> f130567a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Publisher<? extends R>> f130568b;

    /* renamed from: c */
    public final int f130569c;

    /* renamed from: d */
    public final ErrorMode f130570d;

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        if (C34545w0.m138271b(this.f130567a, subscriber, this.f130568b)) {
            return;
        }
        this.f130567a.subscribe(FlowableConcatMap.m138197g(subscriber, this.f130568b, this.f130569c, this.f130570d));
    }

    public C34526n(Publisher<T> publisher, InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11, ErrorMode errorMode) {
        this.f130567a = publisher;
        this.f130568b = interfaceC39440o;
        this.f130569c = i11;
        this.f130570d = errorMode;
    }
}
