package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import r40.InterfaceC39443r;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ForEachWhileObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T>, InterfaceC34340b {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final InterfaceC39426a onComplete;
    final InterfaceC39432g<? super Throwable> onError;
    final InterfaceC39443r<? super T> onNext;

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        try {
            this.onComplete.run();
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        if (this.done) {
            C41128a.m166350Y(th2);
            return;
        }
        this.done = true;
        try {
            this.onError.accept(th2);
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            C41128a.m166350Y(new CompositeException(th2, th3));
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        if (this.done) {
            return;
        }
        try {
            if (this.onNext.test(t11)) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            dispose();
            onError(th2);
        }
    }

    public ForEachWhileObserver(InterfaceC39443r<? super T> interfaceC39443r, InterfaceC39432g<? super Throwable> interfaceC39432g, InterfaceC39426a interfaceC39426a) {
        this.onNext = interfaceC39443r;
        this.onError = interfaceC39432g;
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

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        DisposableHelper.setOnce(this, interfaceC34340b);
    }
}
