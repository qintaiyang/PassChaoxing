package io.reactivex.observers;

import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.util.C34810f;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38909e;
import s40.C39989b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.observers.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34847h<T> implements InterfaceC34876t<T>, InterfaceC34340b {

    /* renamed from: a */
    public final AtomicReference<InterfaceC34340b> f132072a = new AtomicReference<>();

    /* renamed from: b */
    public final C39989b f132073b = new C39989b();

    /* renamed from: a */
    public final void m138582a(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        C34394a.m138170g(interfaceC34340b, "resource is null");
        this.f132073b.mo137940c(interfaceC34340b);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final void dispose() {
        if (DisposableHelper.dispose(this.f132072a)) {
            this.f132073b.dispose();
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f132072a.get());
    }

    @Override // io.reactivex.InterfaceC34876t
    public final void onSubscribe(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        if (C34810f.m138466c(this.f132072a, interfaceC34340b, getClass())) {
            m138583b();
        }
    }

    /* renamed from: b */
    public void m138583b() {
    }
}
