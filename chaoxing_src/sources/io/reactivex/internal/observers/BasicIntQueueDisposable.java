package io.reactivex.internal.observers;

import java.util.concurrent.atomic.AtomicInteger;
import t40.InterfaceC40186j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements InterfaceC40186j<T> {
    private static final long serialVersionUID = -1001730202384742097L;

    @Override // t40.InterfaceC40191o
    public final boolean offer(T t11) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // t40.InterfaceC40191o
    public final boolean offer(T t11, T t12) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
