package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.internal.disposables.EmptyDisposable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34419g extends AbstractC34329a {

    /* renamed from: a */
    public final Throwable f129997a;

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        EmptyDisposable.error(this.f129997a, interfaceC34337d);
    }

    public C34419g(Throwable th2) {
        this.f129997a = th2;
    }
}
