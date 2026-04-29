package io.reactivex.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C34810f;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.observers.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34843d<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

    /* renamed from: a */
    public final AtomicReference<InterfaceC34340b> f132068a = new AtomicReference<>();

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final void dispose() {
        DisposableHelper.dispose(this.f132068a);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final boolean isDisposed() {
        return this.f132068a.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.InterfaceC34352g0
    public final void onSubscribe(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        if (C34810f.m138466c(this.f132068a, interfaceC34340b, getClass())) {
            m138578a();
        }
    }

    /* renamed from: a */
    public void m138578a() {
    }
}
