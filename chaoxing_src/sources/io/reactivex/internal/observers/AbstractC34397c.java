package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.observers.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34397c<T> extends CountDownLatch implements InterfaceC34352g0<T>, InterfaceC34340b {

    /* renamed from: a */
    public T f129900a;

    /* renamed from: b */
    public Throwable f129901b;

    /* renamed from: c */
    public InterfaceC34340b f129902c;

    /* renamed from: d */
    public volatile boolean f129903d;

    public AbstractC34397c() {
        super(1);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final void dispose() {
        this.f129903d = true;
        InterfaceC34340b interfaceC34340b = this.f129902c;
        if (interfaceC34340b != null) {
            interfaceC34340b.dispose();
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final boolean isDisposed() {
        return this.f129903d;
    }

    @Override // io.reactivex.InterfaceC34352g0
    public final void onSubscribe(InterfaceC34340b interfaceC34340b) {
        this.f129902c = interfaceC34340b;
        if (this.f129903d) {
            interfaceC34340b.dispose();
        }
    }

    /* renamed from: a */
    public final T m138177a() throws InterruptedException {
        if (getCount() != 0) {
            try {
                C34807c.m138461b();
                await();
            } catch (InterruptedException e11) {
                dispose();
                throw ExceptionHelper.m138447f(e11);
            }
        }
        Throwable th2 = this.f129901b;
        if (th2 == null) {
            return this.f129900a;
        }
        throw ExceptionHelper.m138447f(th2);
    }

    @Override // io.reactivex.InterfaceC34352g0
    public final void onComplete() {
        countDown();
    }
}
