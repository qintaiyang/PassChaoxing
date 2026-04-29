package io.reactivex.observers;

import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C34810f;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.observers.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34844e<T> implements InterfaceC34826l0<T>, InterfaceC34340b {

    /* renamed from: a */
    public final AtomicReference<InterfaceC34340b> f132069a = new AtomicReference<>();

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final void dispose() {
        DisposableHelper.dispose(this.f132069a);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final boolean isDisposed() {
        return this.f132069a.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.InterfaceC34826l0
    public final void onSubscribe(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        if (C34810f.m138466c(this.f132069a, interfaceC34340b, getClass())) {
            m138579a();
        }
    }

    /* renamed from: a */
    public void m138579a() {
    }
}
