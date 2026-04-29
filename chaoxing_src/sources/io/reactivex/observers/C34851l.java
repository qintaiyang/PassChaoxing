package io.reactivex.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C34805a;
import io.reactivex.internal.util.NotificationLite;
import p40.InterfaceC38909e;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.observers.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34851l<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

    /* renamed from: g */
    public static final int f132081g = 4;

    /* renamed from: a */
    public final InterfaceC34352g0<? super T> f132082a;

    /* renamed from: b */
    public final boolean f132083b;

    /* renamed from: c */
    public InterfaceC34340b f132084c;

    /* renamed from: d */
    public boolean f132085d;

    /* renamed from: e */
    public C34805a<Object> f132086e;

    /* renamed from: f */
    public volatile boolean f132087f;

    public C34851l(@InterfaceC38909e InterfaceC34352g0<? super T> interfaceC34352g0) {
        this(interfaceC34352g0, false);
    }

    /* renamed from: a */
    public void m138590a() {
        C34805a<Object> c34805a;
        do {
            synchronized (this) {
                try {
                    c34805a = this.f132086e;
                    if (c34805a == null) {
                        this.f132085d = false;
                        return;
                    }
                    this.f132086e = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (!c34805a.m138448a(this.f132082a));
    }

    public C34851l(@InterfaceC38909e InterfaceC34352g0<? super T> interfaceC34352g0, boolean z11) {
        this.f132082a = interfaceC34352g0;
        this.f132083b = z11;
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        this.f132084c.dispose();
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this.f132084c.isDisposed();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        if (this.f132087f) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f132087f) {
                    return;
                }
                if (!this.f132085d) {
                    this.f132087f = true;
                    this.f132085d = true;
                    this.f132082a.onComplete();
                } else {
                    C34805a<Object> c34805a = this.f132086e;
                    if (c34805a == null) {
                        c34805a = new C34805a<>(4);
                        this.f132086e = c34805a;
                    }
                    c34805a.m138450c(NotificationLite.complete());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(@InterfaceC38909e Throwable th2) {
        if (this.f132087f) {
            C41128a.m166350Y(th2);
            return;
        }
        synchronized (this) {
            try {
                boolean z11 = true;
                if (!this.f132087f) {
                    if (this.f132085d) {
                        this.f132087f = true;
                        C34805a<Object> c34805a = this.f132086e;
                        if (c34805a == null) {
                            c34805a = new C34805a<>(4);
                            this.f132086e = c34805a;
                        }
                        Object objError = NotificationLite.error(th2);
                        if (this.f132083b) {
                            c34805a.m138450c(objError);
                        } else {
                            c34805a.m138453f(objError);
                        }
                        return;
                    }
                    this.f132087f = true;
                    this.f132085d = true;
                    z11 = false;
                }
                if (z11) {
                    C41128a.m166350Y(th2);
                } else {
                    this.f132082a.onError(th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(@InterfaceC38909e T t11) {
        if (this.f132087f) {
            return;
        }
        if (t11 == null) {
            this.f132084c.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f132087f) {
                    return;
                }
                if (!this.f132085d) {
                    this.f132085d = true;
                    this.f132082a.onNext(t11);
                    m138590a();
                } else {
                    C34805a<Object> c34805a = this.f132086e;
                    if (c34805a == null) {
                        c34805a = new C34805a<>(4);
                        this.f132086e = c34805a;
                    }
                    c34805a.m138450c(NotificationLite.next(t11));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        if (DisposableHelper.validate(this.f132084c, interfaceC34340b)) {
            this.f132084c = interfaceC34340b;
            this.f132082a.onSubscribe(this);
        }
    }
}
