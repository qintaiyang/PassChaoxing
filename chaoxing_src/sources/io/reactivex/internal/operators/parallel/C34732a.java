package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.util.ErrorMode;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import r40.InterfaceC39440o;
import v40.AbstractC40645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.parallel.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34732a<T, R> extends AbstractC40645a<R> {

    /* renamed from: a */
    public final AbstractC40645a<T> f131658a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Publisher<? extends R>> f131659b;

    /* renamed from: c */
    public final int f131660c;

    /* renamed from: d */
    public final ErrorMode f131661d;

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131658a.mo138371F();
    }

    public C34732a(AbstractC40645a<T> abstractC40645a, InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11, ErrorMode errorMode) {
        this.f131658a = abstractC40645a;
        this.f131659b = (InterfaceC39440o) C34394a.m138170g(interfaceC39440o, "mapper");
        this.f131660c = i11;
        this.f131661d = (ErrorMode) C34394a.m138170g(errorMode, "errorMode");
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
            subscriberArr2[i11] = FlowableConcatMap.m138197g(subscriberArr[i11], this.f131659b, this.f131660c, this.f131661d);
        }
        this.f131658a.mo138372Q(subscriberArr2);
    }
}
