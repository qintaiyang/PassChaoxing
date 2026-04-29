package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34337d;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.InterfaceC34845f;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CallbackCompletableObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d, InterfaceC34340b, InterfaceC39432g<Throwable>, InterfaceC34845f {
    private static final long serialVersionUID = -4361286194466301354L;
    final InterfaceC39426a onComplete;
    final InterfaceC39432g<? super Throwable> onError;

    public CallbackCompletableObserver(InterfaceC39426a interfaceC39426a) {
        this.onError = this;
        this.onComplete = interfaceC39426a;
    }

    @Override // r40.InterfaceC39432g
    public void accept(Throwable th2) {
        C41128a.m166350Y(new OnErrorNotImplementedException(th2));
    }

    @Override // io.reactivex.observers.InterfaceC34845f
    public boolean hasCustomOnError() {
        return this.onError != this;
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onComplete() {
        try {
            this.onComplete.run();
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onError(Throwable th2) {
        try {
            this.onError.accept(th2);
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            C41128a.m166350Y(th3);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        if (get() == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        DisposableHelper.setOnce(this, interfaceC34340b);
    }

    public CallbackCompletableObserver(InterfaceC39432g<? super Throwable> interfaceC39432g, InterfaceC39426a interfaceC39426a) {
        this.onError = interfaceC39432g;
        this.onComplete = interfaceC39426a;
    }
}
