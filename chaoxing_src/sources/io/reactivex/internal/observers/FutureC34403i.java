package io.reactivex.internal.observers;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.observers.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FutureC34403i<T> extends CountDownLatch implements InterfaceC34826l0<T>, Future<T>, InterfaceC34340b {

    /* renamed from: a */
    public T f129915a;

    /* renamed from: b */
    public Throwable f129916b;

    /* renamed from: c */
    public final AtomicReference<InterfaceC34340b> f129917c;

    public FutureC34403i() {
        super(1);
        this.f129917c = new AtomicReference<>();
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
        Throwable th2 = this.f129916b;
        if (th2 == null) {
            return this.f129915a;
        }
        throw new ExecutionException(th2);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        InterfaceC34340b interfaceC34340b;
        DisposableHelper disposableHelper;
        do {
            interfaceC34340b = this.f129917c.get();
            if (interfaceC34340b == this || interfaceC34340b == (disposableHelper = DisposableHelper.DISPOSED)) {
                return false;
            }
        } while (!C0959k.m1530a(this.f129917c, interfaceC34340b, disposableHelper));
        if (interfaceC34340b != null) {
            interfaceC34340b.dispose();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return DisposableHelper.isDisposed(this.f129917c.get());
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onError(Throwable th2) {
        InterfaceC34340b interfaceC34340b;
        do {
            interfaceC34340b = this.f129917c.get();
            if (interfaceC34340b == DisposableHelper.DISPOSED) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f129916b = th2;
        } while (!C0959k.m1530a(this.f129917c, interfaceC34340b, this));
        countDown();
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        DisposableHelper.setOnce(this.f129917c, interfaceC34340b);
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSuccess(T t11) {
        InterfaceC34340b interfaceC34340b = this.f129917c.get();
        if (interfaceC34340b == DisposableHelper.DISPOSED) {
            return;
        }
        this.f129915a = t11;
        C0959k.m1530a(this.f129917c, interfaceC34340b, this);
        countDown();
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
            Throwable th2 = this.f129916b;
            if (th2 == null) {
                return this.f129915a;
            }
            throw new ExecutionException(th2);
        }
        throw new CancellationException();
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
    }
}
