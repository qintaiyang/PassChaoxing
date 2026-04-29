package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;
import q40.AbstractC39196a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34506g<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final AbstractC39196a<? extends T> f130445a;

    /* renamed from: b */
    public final int f130446b;

    /* renamed from: c */
    public final InterfaceC39432g<? super InterfaceC34340b> f130447c;

    /* renamed from: d */
    public final AtomicInteger f130448d = new AtomicInteger();

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130445a.subscribe((Subscriber<? super Object>) subscriber);
        if (this.f130448d.incrementAndGet() == this.f130446b) {
            this.f130445a.mo138229k(this.f130447c);
        }
    }

    public C34506g(AbstractC39196a<? extends T> abstractC39196a, int i11, InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        this.f130445a = abstractC39196a;
        this.f130446b = i11;
        this.f130447c = interfaceC39432g;
    }
}
