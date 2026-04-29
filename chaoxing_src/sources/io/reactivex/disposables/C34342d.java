package io.reactivex.disposables;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38910f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.disposables.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34342d implements InterfaceC34340b {

    /* renamed from: a */
    public final AtomicReference<InterfaceC34340b> f129848a;

    public C34342d() {
        this.f129848a = new AtomicReference<>();
    }

    @InterfaceC38910f
    /* renamed from: a */
    public InterfaceC34340b m137952a() {
        InterfaceC34340b interfaceC34340b = this.f129848a.get();
        return interfaceC34340b == DisposableHelper.DISPOSED ? C34341c.m137945a() : interfaceC34340b;
    }

    /* renamed from: b */
    public boolean m137953b(@InterfaceC38910f InterfaceC34340b interfaceC34340b) {
        return DisposableHelper.replace(this.f129848a, interfaceC34340b);
    }

    /* renamed from: c */
    public boolean m137954c(@InterfaceC38910f InterfaceC34340b interfaceC34340b) {
        return DisposableHelper.set(this.f129848a, interfaceC34340b);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        DisposableHelper.dispose(this.f129848a);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f129848a.get());
    }

    public C34342d(@InterfaceC38910f InterfaceC34340b interfaceC34340b) {
        this.f129848a = new AtomicReference<>(interfaceC34340b);
    }
}
