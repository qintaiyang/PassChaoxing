package io.reactivex.internal.operators.parallel;

import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import v40.AbstractC40645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.parallel.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34737f<T> extends AbstractC40645a<T> {

    /* renamed from: a */
    public final Publisher<T>[] f131698a;

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131698a.length;
    }

    public C34737f(Publisher<T>[] publisherArr) {
        this.f131698a = publisherArr;
    }

    @Override // v40.AbstractC40645a
    /* renamed from: Q */
    public void mo138372Q(Subscriber<? super T>[] subscriberArr) {
        if (m165352U(subscriberArr)) {
            int length = subscriberArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                this.f131698a[i11].subscribe(subscriberArr[i11]);
            }
        }
    }
}
