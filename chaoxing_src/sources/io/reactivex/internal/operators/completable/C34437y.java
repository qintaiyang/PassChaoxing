package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34351g;
import io.reactivex.internal.observers.C34410p;
import org.reactivestreams.Subscriber;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34437y<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final InterfaceC34351g f130046a;

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130046a.mo137903d(new C34410p(subscriber));
    }

    public C34437y(InterfaceC34351g interfaceC34351g) {
        this.f130046a = interfaceC34351g;
    }
}
