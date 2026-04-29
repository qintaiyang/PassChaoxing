package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34352g0;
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
public final class LambdaObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T>, InterfaceC34340b, InterfaceC34845f {
    private static final long serialVersionUID = -7251123623727029452L;
    final InterfaceC39426a onComplete;
    final InterfaceC39432g<? super Throwable> onError;
    final InterfaceC39432g<? super T> onNext;
    final InterfaceC39432g<? super InterfaceC34340b> onSubscribe;

    @Override // io.reactivex.observers.InterfaceC34845f
    public boolean hasCustomOnError() {
        return this.onError != Functions.f129860f;
    }

    public LambdaObserver(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g3) {
        this.onNext = interfaceC39432g;
        this.onError = interfaceC39432g2;
        this.onComplete = interfaceC39426a;
        this.onSubscribe = interfaceC39432g3;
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

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onComplete.run();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onError.accept(th2);
                return;
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                C41128a.m166350Y(new CompositeException(th2, th3));
                return;
            }
        }
        C41128a.m166350Y(th2);
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                get().dispose();
                onError(th2);
            }
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (DisposableHelper.setOnce(this, interfaceC34340b)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                interfaceC34340b.dispose();
                onError(th2);
            }
        }
    }
}
