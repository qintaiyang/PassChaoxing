package io.reactivex.internal.observers;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.observers.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34398d<T> extends AbstractC34397c<T> {
    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        if (this.f129900a == null) {
            this.f129901b = th2;
        }
        countDown();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        if (this.f129900a == null) {
            this.f129900a = t11;
            this.f129902c.dispose();
            countDown();
        }
    }
}
