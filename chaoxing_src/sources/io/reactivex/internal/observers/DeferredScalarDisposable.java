package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34352g0;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    static final int DISPOSED = 4;
    static final int FUSED_CONSUMED = 32;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int TERMINATED = 2;
    private static final long serialVersionUID = -5502432239815349361L;
    protected final InterfaceC34352g0<? super T> downstream;
    protected T value;

    public final void complete(T t11) {
        int i11 = get();
        if ((i11 & 54) != 0) {
            return;
        }
        InterfaceC34352g0<? super T> interfaceC34352g0 = this.downstream;
        if (i11 == 8) {
            this.value = t11;
            lazySet(16);
            interfaceC34352g0.onNext(null);
        } else {
            lazySet(2);
            interfaceC34352g0.onNext(t11);
        }
        if (get() != 4) {
            interfaceC34352g0.onComplete();
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        set(4);
        this.value = null;
    }

    @Override // t40.InterfaceC40187k
    public final int requestFusion(int i11) {
        if ((i11 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean tryDispose() {
        return getAndSet(4) != 4;
    }

    @Override // t40.InterfaceC40191o
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    public DeferredScalarDisposable(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.downstream = interfaceC34352g0;
    }

    public final void error(Throwable th2) {
        if ((get() & 54) != 0) {
            C41128a.m166350Y(th2);
        } else {
            lazySet(2);
            this.downstream.onError(th2);
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final boolean isDisposed() {
        if (get() == 4) {
            return true;
        }
        return false;
    }

    @Override // t40.InterfaceC40191o
    public final boolean isEmpty() {
        if (get() != 16) {
            return true;
        }
        return false;
    }

    @Override // t40.InterfaceC40191o
    @InterfaceC38910f
    public final T poll() throws Exception {
        if (get() != 16) {
            return null;
        }
        T t11 = this.value;
        this.value = null;
        lazySet(32);
        return t11;
    }

    public final void complete() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.downstream.onComplete();
    }
}
