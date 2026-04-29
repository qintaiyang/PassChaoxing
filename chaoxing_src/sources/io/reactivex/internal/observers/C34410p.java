package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34337d;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.observers.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34410p<T> implements InterfaceC34337d, Subscription {

    /* renamed from: a */
    public final Subscriber<? super T> f129929a;

    /* renamed from: b */
    public InterfaceC34340b f129930b;

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f129930b.dispose();
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onComplete() {
        this.f129929a.onComplete();
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onError(Throwable th2) {
        this.f129929a.onError(th2);
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (DisposableHelper.validate(this.f129930b, interfaceC34340b)) {
            this.f129930b = interfaceC34340b;
            this.f129929a.onSubscribe(this);
        }
    }

    public C34410p(Subscriber<? super T> subscriber) {
        this.f129929a = subscriber;
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j11) {
    }
}
