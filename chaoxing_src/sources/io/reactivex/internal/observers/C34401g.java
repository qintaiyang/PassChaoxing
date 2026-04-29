package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.observers.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34401g<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

    /* renamed from: a */
    public final InterfaceC34352g0<? super T> f129908a;

    /* renamed from: b */
    public final InterfaceC39432g<? super InterfaceC34340b> f129909b;

    /* renamed from: c */
    public final InterfaceC39426a f129910c;

    /* renamed from: d */
    public InterfaceC34340b f129911d;

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        InterfaceC34340b interfaceC34340b = this.f129911d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (interfaceC34340b != disposableHelper) {
            this.f129911d = disposableHelper;
            try {
                this.f129910c.run();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
            interfaceC34340b.dispose();
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this.f129911d.isDisposed();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        InterfaceC34340b interfaceC34340b = this.f129911d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (interfaceC34340b != disposableHelper) {
            this.f129911d = disposableHelper;
            this.f129908a.onComplete();
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        InterfaceC34340b interfaceC34340b = this.f129911d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (interfaceC34340b == disposableHelper) {
            C41128a.m166350Y(th2);
        } else {
            this.f129911d = disposableHelper;
            this.f129908a.onError(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        this.f129908a.onNext(t11);
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        try {
            this.f129909b.accept(interfaceC34340b);
            if (DisposableHelper.validate(this.f129911d, interfaceC34340b)) {
                this.f129911d = interfaceC34340b;
                this.f129908a.onSubscribe(this);
            }
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            interfaceC34340b.dispose();
            this.f129911d = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th2, this.f129908a);
        }
    }

    public C34401g(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g, InterfaceC39426a interfaceC39426a) {
        this.f129908a = interfaceC34352g0;
        this.f129909b = interfaceC39432g;
        this.f129910c = interfaceC39426a;
    }
}
