package io.reactivex.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import p40.InterfaceC38909e;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.observers.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34850k<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

    /* renamed from: a */
    public final InterfaceC34352g0<? super T> f132078a;

    /* renamed from: b */
    public InterfaceC34340b f132079b;

    /* renamed from: c */
    public boolean f132080c;

    /* renamed from: b */
    public void m138589b() {
        this.f132080c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f132078a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f132078a.onError(nullPointerException);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            C41128a.m166350Y(new CompositeException(nullPointerException, th3));
        }
    }

    /* renamed from: a */
    public void m138588a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f132078a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f132078a.onError(nullPointerException);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            C41128a.m166350Y(new CompositeException(nullPointerException, th3));
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        this.f132079b.dispose();
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this.f132079b.isDisposed();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        if (this.f132080c) {
            return;
        }
        this.f132080c = true;
        if (this.f132079b == null) {
            m138588a();
            return;
        }
        try {
            this.f132078a.onComplete();
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(@InterfaceC38909e Throwable th2) {
        if (this.f132080c) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132080c = true;
        if (this.f132079b != null) {
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f132078a.onError(th2);
                return;
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                C41128a.m166350Y(new CompositeException(th2, th3));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f132078a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f132078a.onError(new CompositeException(th2, nullPointerException));
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                C41128a.m166350Y(new CompositeException(th2, nullPointerException, th4));
            }
        } catch (Throwable th5) {
            C34348a.m137958b(th5);
            C41128a.m166350Y(new CompositeException(th2, nullPointerException, th5));
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(@InterfaceC38909e T t11) {
        if (this.f132080c) {
            return;
        }
        if (this.f132079b == null) {
            m138589b();
            return;
        }
        if (t11 == null) {
            NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.f132079b.dispose();
                onError(nullPointerException);
                return;
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                onError(new CompositeException(nullPointerException, th2));
                return;
            }
        }
        try {
            this.f132078a.onNext(t11);
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            try {
                this.f132079b.dispose();
                onError(th3);
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                onError(new CompositeException(th3, th4));
            }
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        if (DisposableHelper.validate(this.f132079b, interfaceC34340b)) {
            this.f132079b = interfaceC34340b;
            try {
                this.f132078a.onSubscribe(this);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f132080c = true;
                try {
                    interfaceC34340b.dispose();
                    C41128a.m166350Y(th2);
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    C41128a.m166350Y(new CompositeException(th2, th3));
                }
            }
        }
    }

    public C34850k(@InterfaceC38909e InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f132078a = interfaceC34352g0;
    }
}
