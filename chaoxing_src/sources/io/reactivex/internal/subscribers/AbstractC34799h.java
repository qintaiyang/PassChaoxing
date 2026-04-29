package io.reactivex.internal.subscribers;

import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.C34818n;
import io.reactivex.internal.util.InterfaceC34817m;
import org.reactivestreams.Subscriber;
import t40.InterfaceC40190n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.subscribers.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34799h<T, U, V> extends C34803l implements InterfaceC34831o<T>, InterfaceC34817m<U, V> {
    protected volatile boolean cancelled;
    protected volatile boolean done;
    protected final Subscriber<? super V> downstream;
    protected Throwable error;
    protected final InterfaceC40190n<U> queue;

    public boolean accept(Subscriber<? super V> subscriber, U u11) {
        return false;
    }

    @Override // io.reactivex.internal.util.InterfaceC34817m
    public final long requested() {
        return this.requested.get();
    }

    @Override // io.reactivex.internal.util.InterfaceC34817m
    public final boolean cancelled() {
        return this.cancelled;
    }

    @Override // io.reactivex.internal.util.InterfaceC34817m
    public final boolean done() {
        return this.done;
    }

    @Override // io.reactivex.internal.util.InterfaceC34817m
    public final boolean enter() {
        return this.wip.getAndIncrement() == 0;
    }

    @Override // io.reactivex.internal.util.InterfaceC34817m
    public final Throwable error() {
        return this.error;
    }

    public final boolean fastEnter() {
        return this.wip.get() == 0 && this.wip.compareAndSet(0, 1);
    }

    public final void fastPathEmitMax(U u11, boolean z11, InterfaceC34340b interfaceC34340b) {
        Subscriber<? super V> subscriber = this.downstream;
        InterfaceC40190n<U> interfaceC40190n = this.queue;
        if (fastEnter()) {
            long j11 = this.requested.get();
            if (j11 == 0) {
                interfaceC34340b.dispose();
                subscriber.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            } else {
                if (accept(subscriber, u11) && j11 != Long.MAX_VALUE) {
                    produced(1L);
                }
                if (leave(-1) == 0) {
                    return;
                }
            }
        } else {
            interfaceC40190n.offer(u11);
            if (!enter()) {
                return;
            }
        }
        C34818n.m138493e(interfaceC40190n, subscriber, z11, interfaceC34340b, this);
    }

    public final void fastPathOrderedEmitMax(U u11, boolean z11, InterfaceC34340b interfaceC34340b) {
        Subscriber<? super V> subscriber = this.downstream;
        InterfaceC40190n<U> interfaceC40190n = this.queue;
        if (fastEnter()) {
            long j11 = this.requested.get();
            if (j11 == 0) {
                this.cancelled = true;
                interfaceC34340b.dispose();
                subscriber.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            } else if (interfaceC40190n.isEmpty()) {
                if (accept(subscriber, u11) && j11 != Long.MAX_VALUE) {
                    produced(1L);
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                interfaceC40190n.offer(u11);
            }
        } else {
            interfaceC40190n.offer(u11);
            if (!enter()) {
                return;
            }
        }
        C34818n.m138493e(interfaceC40190n, subscriber, z11, interfaceC34340b, this);
    }

    @Override // io.reactivex.internal.util.InterfaceC34817m
    public final int leave(int i11) {
        return this.wip.addAndGet(i11);
    }

    @Override // io.reactivex.internal.util.InterfaceC34817m
    public final long produced(long j11) {
        return this.requested.addAndGet(-j11);
    }

    public final void requested(long j11) {
        if (SubscriptionHelper.validate(j11)) {
            C34806b.m138454a(this.requested, j11);
        }
    }

    public AbstractC34799h(Subscriber<? super V> subscriber, InterfaceC40190n<U> interfaceC40190n) {
        this.downstream = subscriber;
        this.queue = interfaceC40190n;
    }
}
