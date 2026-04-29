package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import t40.InterfaceC40186j;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.observers.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34395a<T, R> implements InterfaceC34352g0<T>, InterfaceC40186j<R> {

    /* renamed from: a */
    public final InterfaceC34352g0<? super R> f129895a;

    /* renamed from: b */
    public InterfaceC34340b f129896b;

    /* renamed from: c */
    public InterfaceC40186j<T> f129897c;

    /* renamed from: d */
    public boolean f129898d;

    /* renamed from: e */
    public int f129899e;

    /* renamed from: b */
    public boolean m138174b() {
        return true;
    }

    @Override // t40.InterfaceC40191o
    public final boolean offer(R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // t40.InterfaceC40191o
    public void clear() {
        this.f129897c.clear();
    }

    /* renamed from: d */
    public final int m138176d(int i11) {
        InterfaceC40186j<T> interfaceC40186j = this.f129897c;
        if (interfaceC40186j == null || (i11 & 4) != 0) {
            return 0;
        }
        int iRequestFusion = interfaceC40186j.requestFusion(i11);
        if (iRequestFusion != 0) {
            this.f129899e = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        this.f129896b.dispose();
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this.f129896b.isDisposed();
    }

    @Override // t40.InterfaceC40191o
    public boolean isEmpty() {
        return this.f129897c.isEmpty();
    }

    @Override // t40.InterfaceC40191o
    public final boolean offer(R r11, R r12) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        if (this.f129898d) {
            return;
        }
        this.f129898d = true;
        this.f129895a.onComplete();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        if (this.f129898d) {
            C41128a.m166350Y(th2);
        } else {
            this.f129898d = true;
            this.f129895a.onError(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public final void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (DisposableHelper.validate(this.f129896b, interfaceC34340b)) {
            this.f129896b = interfaceC34340b;
            if (interfaceC34340b instanceof InterfaceC40186j) {
                this.f129897c = (InterfaceC40186j) interfaceC34340b;
            }
            if (m138174b()) {
                this.f129895a.onSubscribe(this);
                m138173a();
            }
        }
    }

    public AbstractC34395a(InterfaceC34352g0<? super R> interfaceC34352g0) {
        this.f129895a = interfaceC34352g0;
    }

    /* renamed from: c */
    public final void m138175c(Throwable th2) {
        C34348a.m137958b(th2);
        this.f129896b.dispose();
        onError(th2);
    }

    /* renamed from: a */
    public void m138173a() {
    }
}
