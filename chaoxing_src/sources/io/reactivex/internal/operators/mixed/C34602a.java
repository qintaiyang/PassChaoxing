package io.reactivex.internal.operators.mixed;

import io.reactivex.C34881y;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import p40.InterfaceC38908d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38908d
/* renamed from: io.reactivex.internal.operators.mixed.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34602a<T> implements InterfaceC34826l0<T>, InterfaceC34876t<T>, InterfaceC34337d, InterfaceC34340b {

    /* renamed from: a */
    public final InterfaceC34826l0<? super C34881y<T>> f130947a;

    /* renamed from: b */
    public InterfaceC34340b f130948b;

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        this.f130948b.dispose();
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this.f130948b.isDisposed();
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onComplete() {
        this.f130947a.onSuccess(C34881y.m138798a());
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onError(Throwable th2) {
        this.f130947a.onSuccess(C34881y.m138799b(th2));
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (DisposableHelper.validate(this.f130948b, interfaceC34340b)) {
            this.f130948b = interfaceC34340b;
            this.f130947a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSuccess(T t11) {
        this.f130947a.onSuccess(C34881y.m138800c(t11));
    }

    public C34602a(InterfaceC34826l0<? super C34881y<T>> interfaceC34826l0) {
        this.f130947a = interfaceC34826l0;
    }
}
