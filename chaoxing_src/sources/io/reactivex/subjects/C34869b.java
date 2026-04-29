package io.reactivex.subjects;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.util.C34805a;
import io.reactivex.internal.util.NotificationLite;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.subjects.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34869b<T> extends AbstractC34870c<T> implements C34805a.a<Object> {

    /* renamed from: a */
    public final AbstractC34870c<T> f132242a;

    /* renamed from: b */
    public boolean f132243b;

    /* renamed from: c */
    public C34805a<Object> f132244c;

    /* renamed from: d */
    public volatile boolean f132245d;

    /* renamed from: k */
    public void m138766k() {
        C34805a<Object> c34805a;
        while (true) {
            synchronized (this) {
                try {
                    c34805a = this.f132244c;
                    if (c34805a == null) {
                        this.f132243b = false;
                        return;
                    }
                    this.f132244c = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c34805a.m138451d(this);
        }
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    @InterfaceC38910f
    /* renamed from: f */
    public Throwable mo138685f() {
        return this.f132242a.mo138685f();
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: g */
    public boolean mo138686g() {
        return this.f132242a.mo138686g();
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: h */
    public boolean mo138687h() {
        return this.f132242a.mo138687h();
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: i */
    public boolean mo138688i() {
        return this.f132242a.mo138688i();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        if (this.f132245d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f132245d) {
                    return;
                }
                this.f132245d = true;
                if (!this.f132243b) {
                    this.f132243b = true;
                    this.f132242a.onComplete();
                    return;
                }
                C34805a<Object> c34805a = this.f132244c;
                if (c34805a == null) {
                    c34805a = new C34805a<>(4);
                    this.f132244c = c34805a;
                }
                c34805a.m138450c(NotificationLite.complete());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        if (this.f132245d) {
            C41128a.m166350Y(th2);
            return;
        }
        synchronized (this) {
            try {
                boolean z11 = true;
                if (!this.f132245d) {
                    this.f132245d = true;
                    if (this.f132243b) {
                        C34805a<Object> c34805a = this.f132244c;
                        if (c34805a == null) {
                            c34805a = new C34805a<>(4);
                            this.f132244c = c34805a;
                        }
                        c34805a.m138453f(NotificationLite.error(th2));
                        return;
                    }
                    this.f132243b = true;
                    z11 = false;
                }
                if (z11) {
                    C41128a.m166350Y(th2);
                } else {
                    this.f132242a.onError(th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        if (this.f132245d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f132245d) {
                    return;
                }
                if (!this.f132243b) {
                    this.f132243b = true;
                    this.f132242a.onNext(t11);
                    m138766k();
                } else {
                    C34805a<Object> c34805a = this.f132244c;
                    if (c34805a == null) {
                        c34805a = new C34805a<>(4);
                        this.f132244c = c34805a;
                    }
                    c34805a.m138450c(NotificationLite.next(t11));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        boolean z11 = true;
        if (!this.f132245d) {
            synchronized (this) {
                try {
                    if (!this.f132245d) {
                        if (this.f132243b) {
                            C34805a<Object> c34805a = this.f132244c;
                            if (c34805a == null) {
                                c34805a = new C34805a<>(4);
                                this.f132244c = c34805a;
                            }
                            c34805a.m138450c(NotificationLite.disposable(interfaceC34340b));
                            return;
                        }
                        this.f132243b = true;
                        z11 = false;
                    }
                } finally {
                }
            }
        }
        if (z11) {
            interfaceC34340b.dispose();
        } else {
            this.f132242a.onSubscribe(interfaceC34340b);
            m138766k();
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f132242a.subscribe(interfaceC34352g0);
    }

    @Override // io.reactivex.internal.util.C34805a.a, r40.InterfaceC39443r
    public boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.f132242a);
    }

    public C34869b(AbstractC34870c<T> abstractC34870c) {
        this.f132242a = abstractC34870c;
    }
}
