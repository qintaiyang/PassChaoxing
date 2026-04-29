package io.reactivex.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C34810f;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.observers.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34840a<T> implements InterfaceC34352g0<T> {

    /* renamed from: a */
    public InterfaceC34340b f132065a;

    /* renamed from: a */
    public final void m138574a() {
        InterfaceC34340b interfaceC34340b = this.f132065a;
        this.f132065a = DisposableHelper.DISPOSED;
        interfaceC34340b.dispose();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public final void onSubscribe(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        if (C34810f.m138468e(this.f132065a, interfaceC34340b, getClass())) {
            this.f132065a = interfaceC34340b;
            m138575b();
        }
    }

    /* renamed from: b */
    public void m138575b() {
    }
}
