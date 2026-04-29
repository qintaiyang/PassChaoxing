package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.util.C34818n;
import io.reactivex.internal.util.InterfaceC34814j;
import t40.InterfaceC40190n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.observers.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34405k<T, U, V> extends C34407m implements InterfaceC34352g0<T>, InterfaceC34814j<U, V> {
    protected volatile boolean cancelled;
    protected volatile boolean done;
    protected final InterfaceC34352g0<? super V> downstream;
    protected Throwable error;
    protected final InterfaceC40190n<U> queue;

    @Override // io.reactivex.internal.util.InterfaceC34814j
    public final boolean cancelled() {
        return this.cancelled;
    }

    @Override // io.reactivex.internal.util.InterfaceC34814j
    public final boolean done() {
        return this.done;
    }

    @Override // io.reactivex.internal.util.InterfaceC34814j
    public final boolean enter() {
        return this.wip.getAndIncrement() == 0;
    }

    @Override // io.reactivex.internal.util.InterfaceC34814j
    public final Throwable error() {
        return this.error;
    }

    public final boolean fastEnter() {
        return this.wip.get() == 0 && this.wip.compareAndSet(0, 1);
    }

    public final void fastPathEmit(U u11, boolean z11, InterfaceC34340b interfaceC34340b) {
        InterfaceC34352g0<? super V> interfaceC34352g0 = this.downstream;
        InterfaceC40190n<U> interfaceC40190n = this.queue;
        if (this.wip.get() == 0 && this.wip.compareAndSet(0, 1)) {
            accept(interfaceC34352g0, u11);
            if (leave(-1) == 0) {
                return;
            }
        } else {
            interfaceC40190n.offer(u11);
            if (!enter()) {
                return;
            }
        }
        C34818n.m138492d(interfaceC40190n, interfaceC34352g0, z11, interfaceC34340b, this);
    }

    public final void fastPathOrderedEmit(U u11, boolean z11, InterfaceC34340b interfaceC34340b) {
        InterfaceC34352g0<? super V> interfaceC34352g0 = this.downstream;
        InterfaceC40190n<U> interfaceC40190n = this.queue;
        if (this.wip.get() != 0 || !this.wip.compareAndSet(0, 1)) {
            interfaceC40190n.offer(u11);
            if (!enter()) {
                return;
            }
        } else if (interfaceC40190n.isEmpty()) {
            accept(interfaceC34352g0, u11);
            if (leave(-1) == 0) {
                return;
            }
        } else {
            interfaceC40190n.offer(u11);
        }
        C34818n.m138492d(interfaceC40190n, interfaceC34352g0, z11, interfaceC34340b, this);
    }

    @Override // io.reactivex.internal.util.InterfaceC34814j
    public final int leave(int i11) {
        return this.wip.addAndGet(i11);
    }

    public AbstractC34405k(InterfaceC34352g0<? super V> interfaceC34352g0, InterfaceC40190n<U> interfaceC40190n) {
        this.downstream = interfaceC34352g0;
        this.queue = interfaceC40190n;
    }

    @Override // io.reactivex.internal.util.InterfaceC34814j
    public void accept(InterfaceC34352g0<? super V> interfaceC34352g0, U u11) {
    }
}
