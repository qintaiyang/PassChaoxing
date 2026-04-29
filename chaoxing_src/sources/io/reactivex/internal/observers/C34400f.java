package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.observers.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34400f<T> extends CountDownLatch implements InterfaceC34826l0<T>, InterfaceC34337d, InterfaceC34876t<T> {

    /* renamed from: a */
    public T f129904a;

    /* renamed from: b */
    public Throwable f129905b;

    /* renamed from: c */
    public InterfaceC34340b f129906c;

    /* renamed from: d */
    public volatile boolean f129907d;

    public C34400f() {
        super(1);
    }

    /* renamed from: f */
    public void m138183f() {
        this.f129907d = true;
        InterfaceC34340b interfaceC34340b = this.f129906c;
        if (interfaceC34340b != null) {
            interfaceC34340b.dispose();
        }
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onError(Throwable th2) {
        this.f129905b = th2;
        countDown();
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        this.f129906c = interfaceC34340b;
        if (this.f129907d) {
            interfaceC34340b.dispose();
        }
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSuccess(T t11) {
        this.f129904a = t11;
        countDown();
    }

    /* renamed from: a */
    public boolean m138178a(long j11, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                C34807c.m138461b();
                if (!await(j11, timeUnit)) {
                    m138183f();
                    return false;
                }
            } catch (InterruptedException e11) {
                m138183f();
                throw ExceptionHelper.m138447f(e11);
            }
        }
        Throwable th2 = this.f129905b;
        if (th2 == null) {
            return true;
        }
        throw ExceptionHelper.m138447f(th2);
    }

    /* renamed from: b */
    public T m138179b() throws InterruptedException {
        if (getCount() != 0) {
            try {
                C34807c.m138461b();
                await();
            } catch (InterruptedException e11) {
                m138183f();
                throw ExceptionHelper.m138447f(e11);
            }
        }
        Throwable th2 = this.f129905b;
        if (th2 == null) {
            return this.f129904a;
        }
        throw ExceptionHelper.m138447f(th2);
    }

    /* renamed from: c */
    public T m138180c(T t11) throws InterruptedException {
        if (getCount() != 0) {
            try {
                C34807c.m138461b();
                await();
            } catch (InterruptedException e11) {
                m138183f();
                throw ExceptionHelper.m138447f(e11);
            }
        }
        Throwable th2 = this.f129905b;
        if (th2 == null) {
            T t12 = this.f129904a;
            if (t12 != null) {
                return t12;
            }
            return t11;
        }
        throw ExceptionHelper.m138447f(th2);
    }

    /* renamed from: d */
    public Throwable m138181d() throws InterruptedException {
        if (getCount() != 0) {
            try {
                C34807c.m138461b();
                await();
            } catch (InterruptedException e11) {
                m138183f();
                return e11;
            }
        }
        return this.f129905b;
    }

    /* renamed from: e */
    public Throwable m138182e(long j11, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                C34807c.m138461b();
                if (!await(j11, timeUnit)) {
                    m138183f();
                    throw ExceptionHelper.m138447f(new TimeoutException(ExceptionHelper.m138446e(j11, timeUnit)));
                }
            } catch (InterruptedException e11) {
                m138183f();
                throw ExceptionHelper.m138447f(e11);
            }
        }
        return this.f129905b;
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onComplete() {
        countDown();
    }
}
