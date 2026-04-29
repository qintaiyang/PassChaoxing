package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C34818n;
import java.util.concurrent.atomic.AtomicReference;
import t40.InterfaceC40186j;
import t40.InterfaceC40191o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class InnerQueuedObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T>, InterfaceC34340b {
    private static final long serialVersionUID = -5417183359794346637L;
    volatile boolean done;
    int fusionMode;
    final InterfaceC34404j<T> parent;
    final int prefetch;
    InterfaceC40191o<T> queue;

    public void setDone() {
        this.done = true;
    }

    public int fusionMode() {
        return this.fusionMode;
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        this.parent.innerError(this, th2);
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t11);
        } else {
            this.parent.drain();
        }
    }

    public InterfaceC40191o<T> queue() {
        return this.queue;
    }

    public InnerQueuedObserver(InterfaceC34404j<T> interfaceC34404j, int i11) {
        this.parent = interfaceC34404j;
        this.prefetch = i11;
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
        if (DisposableHelper.setOnce(this, interfaceC34340b)) {
            if (interfaceC34340b instanceof InterfaceC40186j) {
                InterfaceC40186j interfaceC40186j = (InterfaceC40186j) interfaceC34340b;
                int iRequestFusion = interfaceC40186j.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = interfaceC40186j;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = interfaceC40186j;
                    return;
                }
            }
            this.queue = C34818n.m138491c(-this.prefetch);
        }
    }
}
