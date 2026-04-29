package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.observers.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34409o<T> implements InterfaceC34826l0<T> {

    /* renamed from: a */
    public final AtomicReference<InterfaceC34340b> f129927a;

    /* renamed from: b */
    public final InterfaceC34826l0<? super T> f129928b;

    @Override // io.reactivex.InterfaceC34826l0
    public void onError(Throwable th2) {
        this.f129928b.onError(th2);
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        DisposableHelper.replace(this.f129927a, interfaceC34340b);
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSuccess(T t11) {
        this.f129928b.onSuccess(t11);
    }

    public C34409o(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f129927a = atomicReference;
        this.f129928b = interfaceC34826l0;
    }
}
