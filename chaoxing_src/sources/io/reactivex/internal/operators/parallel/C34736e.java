package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import r40.InterfaceC39440o;
import v40.AbstractC40645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.parallel.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34736e<T, R> extends AbstractC40645a<R> {

    /* renamed from: a */
    public final AbstractC40645a<T> f131693a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Publisher<? extends R>> f131694b;

    /* renamed from: c */
    public final boolean f131695c;

    /* renamed from: d */
    public final int f131696d;

    /* renamed from: e */
    public final int f131697e;

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131693a.mo138371F();
    }

    public C34736e(AbstractC40645a<T> abstractC40645a, InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, boolean z11, int i11, int i12) {
        this.f131693a = abstractC40645a;
        this.f131694b = interfaceC39440o;
        this.f131695c = z11;
        this.f131696d = i11;
        this.f131697e = i12;
    }

    @Override // v40.AbstractC40645a
    /* renamed from: Q */
    public void mo138372Q(Subscriber<? super R>[] subscriberArr) {
        if (!m165352U(subscriberArr)) {
            return;
        }
        int length = subscriberArr.length;
        Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
        for (int i11 = 0; i11 < length; i11++) {
            subscriberArr2[i11] = FlowableFlatMap.m138199g(subscriberArr[i11], this.f131694b, this.f131695c, this.f131696d, this.f131697e);
        }
        this.f131693a.mo138372Q(subscriberArr2);
    }
}
