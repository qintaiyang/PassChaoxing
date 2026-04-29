package io.reactivex.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.util.C34810f;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38909e;
import s40.C39989b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.observers.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34848i<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

    /* renamed from: a */
    public final AtomicReference<InterfaceC34340b> f132074a = new AtomicReference<>();

    /* renamed from: b */
    public final C39989b f132075b = new C39989b();

    /* renamed from: a */
    public final void m138584a(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        C34394a.m138170g(interfaceC34340b, "resource is null");
        this.f132075b.mo137940c(interfaceC34340b);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final void dispose() {
        if (DisposableHelper.dispose(this.f132074a)) {
            this.f132075b.dispose();
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f132074a.get());
    }

    @Override // io.reactivex.InterfaceC34352g0
    public final void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (C34810f.m138466c(this.f132074a, interfaceC34340b, getClass())) {
            m138585b();
        }
    }

    /* renamed from: b */
    public void m138585b() {
    }
}
