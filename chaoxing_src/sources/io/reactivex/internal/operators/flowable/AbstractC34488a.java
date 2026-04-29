package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.internal.functions.C34394a;
import org.reactivestreams.Publisher;
import t40.InterfaceC40184h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34488a<T, R> extends AbstractC34821j<R> implements InterfaceC40184h<T> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130373a;

    @Override // t40.InterfaceC40184h
    public final Publisher<T> source() {
        return this.f130373a;
    }

    public AbstractC34488a(AbstractC34821j<T> abstractC34821j) {
        this.f130373a = (AbstractC34821j) C34394a.m138170g(abstractC34821j, "source is null");
    }
}
