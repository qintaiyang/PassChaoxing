package io.reactivex.internal.observers;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.observers.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FutureC34402h<T> extends CountDownLatch implements InterfaceC34352g0<T>, Future<T>, InterfaceC34340b {

    /* renamed from: a */
    public T f129912a;

    /* renamed from: b */
    public Throwable f129913b;

    /* renamed from: c */
    public final AtomicReference<InterfaceC34340b> f129914c;

    public FutureC34402h() {
        super(1);
        this.f129914c = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            C34807c.m138461b();
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th2 = this.f129913b;
        if (th2 == null) {
            return this.f129912a;
        }
        throw new ExecutionException(th2);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        InterfaceC34340b interfaceC34340b;
        DisposableHelper disposableHelper;
        do {
            interfaceC34340b = this.f129914c.get();
            if (interfaceC34340b == this || interfaceC34340b == (disposableHelper = DisposableHelper.DISPOSED)) {
                return false;
            }
        } while (!C0959k.m1530a(this.f129914c, interfaceC34340b, disposableHelper));
        if (interfaceC34340b != null) {
            interfaceC34340b.dispose();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return DisposableHelper.isDisposed(this.f129914c.get());
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        InterfaceC34340b interfaceC34340b;
        if (this.f129912a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            interfaceC34340b = this.f129914c.get();
            if (interfaceC34340b == this || interfaceC34340b == DisposableHelper.DISPOSED) {
                return;
            }
        } while (!C0959k.m1530a(this.f129914c, interfaceC34340b, this));
        countDown();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        InterfaceC34340b interfaceC34340b;
        if (this.f129913b != null) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f129913b = th2;
        do {
            interfaceC34340b = this.f129914c.get();
            if (interfaceC34340b == this || interfaceC34340b == DisposableHelper.DISPOSED) {
                C41128a.m166350Y(th2);
                return;
            }
        } while (!C0959k.m1530a(this.f129914c, interfaceC34340b, this));
        countDown();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        if (this.f129912a == null) {
            this.f129912a = t11;
        } else {
            this.f129914c.get().dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        DisposableHelper.setOnce(this.f129914c, interfaceC34340b);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return isDone();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        if (getCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public T get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (getCount() != 0) {
            C34807c.m138461b();
            if (!await(j11, timeUnit)) {
                throw new TimeoutException(ExceptionHelper.m138446e(j11, timeUnit));
            }
        }
        if (!isCancelled()) {
            Throwable th2 = this.f129913b;
            if (th2 == null) {
                return this.f129912a;
            }
            throw new ExecutionException(th2);
        }
        throw new CancellationException();
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
    }
}
