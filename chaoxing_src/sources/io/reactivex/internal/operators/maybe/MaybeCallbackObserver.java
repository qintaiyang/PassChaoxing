package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.Functions;
import io.reactivex.observers.InterfaceC34845f;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeCallbackObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T>, InterfaceC34340b, InterfaceC34845f {
    private static final long serialVersionUID = -6076952298809384986L;
    final InterfaceC39426a onComplete;
    final InterfaceC39432g<? super Throwable> onError;
    final InterfaceC39432g<? super T> onSuccess;

    @Override // io.reactivex.observers.InterfaceC34845f
    public boolean hasCustomOnError() {
        return this.onError != Functions.f129860f;
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onComplete() {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onComplete.run();
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onError(Throwable th2) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th2);
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            C41128a.m166350Y(new CompositeException(th2, th3));
        }
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onSuccess(T t11) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(t11);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
        }
    }

    public MaybeCallbackObserver(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a) {
        this.onSuccess = interfaceC39432g;
        this.onError = interfaceC39432g2;
        this.onComplete = interfaceC39426a;
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        DisposableHelper.setOnce(this, interfaceC34340b);
    }
}
