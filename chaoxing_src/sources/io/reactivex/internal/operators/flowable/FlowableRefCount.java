package io.reactivex.internal.operators.flowable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import q40.AbstractC39196a;
import r40.InterfaceC39432g;
import s40.InterfaceC39990c;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableRefCount<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final AbstractC39196a<T> f130248a;

    /* renamed from: b */
    public final int f130249b;

    /* renamed from: c */
    public final long f130250c;

    /* renamed from: d */
    public final TimeUnit f130251d;

    /* renamed from: e */
    public final AbstractC34354h0 f130252e;

    /* renamed from: f */
    public RefConnection f130253f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class RefConnection extends AtomicReference<InterfaceC34340b> implements Runnable, InterfaceC39432g<InterfaceC34340b> {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        boolean disconnectedEarly;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final FlowableRefCount<?> parent;
        long subscriberCount;
        InterfaceC34340b timer;

        public RefConnection(FlowableRefCount<?> flowableRefCount) {
            this.parent = flowableRefCount;
        }

        @Override // r40.InterfaceC39432g
        public void accept(InterfaceC34340b interfaceC34340b) throws Exception {
            DisposableHelper.replace(this, interfaceC34340b);
            synchronized (this.parent) {
                try {
                    if (this.disconnectedEarly) {
                        ((InterfaceC39990c) this.parent.f130248a).mo138230b(interfaceC34340b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.parent.m138241k(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RefCountSubscriber<T> extends AtomicBoolean implements InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = -7419642935409022375L;
        final RefConnection connection;
        final Subscriber<? super T> downstream;
        final FlowableRefCount<T> parent;
        Subscription upstream;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.parent.m138240j(this.connection);
                this.downstream.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (!compareAndSet(false, true)) {
                C41128a.m166350Y(th2);
            } else {
                this.parent.m138240j(this.connection);
                this.downstream.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
            if (compareAndSet(false, true)) {
                this.parent.m138237g(this.connection);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.upstream.request(j11);
        }

        public RefCountSubscriber(Subscriber<? super T> subscriber, FlowableRefCount<T> flowableRefCount, RefConnection refConnection) {
            this.downstream = subscriber;
            this.parent = flowableRefCount;
            this.connection = refConnection;
        }
    }

    public FlowableRefCount(AbstractC39196a<T> abstractC39196a) {
        this(abstractC39196a, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    /* renamed from: g */
    public void m138237g(RefConnection refConnection) {
        synchronized (this) {
            try {
                RefConnection refConnection2 = this.f130253f;
                if (refConnection2 != null && refConnection2 == refConnection) {
                    long j11 = refConnection.subscriberCount - 1;
                    refConnection.subscriberCount = j11;
                    if (j11 == 0 && refConnection.connected) {
                        if (this.f130250c == 0) {
                            m138241k(refConnection);
                            return;
                        }
                        SequentialDisposable sequentialDisposable = new SequentialDisposable();
                        refConnection.timer = sequentialDisposable;
                        sequentialDisposable.replace(this.f130252e.mo137967g(refConnection, this.f130250c, this.f130251d));
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: j */
    public void m138240j(RefConnection refConnection) {
        synchronized (this) {
            try {
                if (this.f130248a instanceof InterfaceC34537s0) {
                    RefConnection refConnection2 = this.f130253f;
                    if (refConnection2 != null && refConnection2 == refConnection) {
                        this.f130253f = null;
                        m138238h(refConnection);
                    }
                    long j11 = refConnection.subscriberCount - 1;
                    refConnection.subscriberCount = j11;
                    if (j11 == 0) {
                        m138239i(refConnection);
                    }
                } else {
                    RefConnection refConnection3 = this.f130253f;
                    if (refConnection3 != null && refConnection3 == refConnection) {
                        m138238h(refConnection);
                        long j12 = refConnection.subscriberCount - 1;
                        refConnection.subscriberCount = j12;
                        if (j12 == 0) {
                            this.f130253f = null;
                            m138239i(refConnection);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public void m138241k(RefConnection refConnection) {
        synchronized (this) {
            try {
                if (refConnection.subscriberCount == 0 && refConnection == this.f130253f) {
                    this.f130253f = null;
                    InterfaceC34340b interfaceC34340b = refConnection.get();
                    DisposableHelper.dispose(refConnection);
                    AbstractC39196a<T> abstractC39196a = this.f130248a;
                    if (abstractC39196a instanceof InterfaceC34340b) {
                        ((InterfaceC34340b) abstractC39196a).dispose();
                    } else if (abstractC39196a instanceof InterfaceC39990c) {
                        if (interfaceC34340b == null) {
                            refConnection.disconnectedEarly = true;
                        } else {
                            ((InterfaceC39990c) abstractC39196a).mo138230b(interfaceC34340b);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        RefConnection refConnection;
        boolean z11;
        InterfaceC34340b interfaceC34340b;
        synchronized (this) {
            try {
                refConnection = this.f130253f;
                if (refConnection == null) {
                    refConnection = new RefConnection(this);
                    this.f130253f = refConnection;
                }
                long j11 = refConnection.subscriberCount;
                if (j11 == 0 && (interfaceC34340b = refConnection.timer) != null) {
                    interfaceC34340b.dispose();
                }
                long j12 = j11 + 1;
                refConnection.subscriberCount = j12;
                if (refConnection.connected || j12 != this.f130249b) {
                    z11 = false;
                } else {
                    z11 = true;
                    refConnection.connected = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f130248a.subscribe((InterfaceC34831o) new RefCountSubscriber(subscriber, this, refConnection));
        if (z11) {
            this.f130248a.mo138229k(refConnection);
        }
    }

    public FlowableRefCount(AbstractC39196a<T> abstractC39196a, int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        this.f130248a = abstractC39196a;
        this.f130249b = i11;
        this.f130250c = j11;
        this.f130251d = timeUnit;
        this.f130252e = abstractC34354h0;
    }

    /* renamed from: h */
    public void m138238h(RefConnection refConnection) {
        InterfaceC34340b interfaceC34340b = refConnection.timer;
        if (interfaceC34340b != null) {
            interfaceC34340b.dispose();
            refConnection.timer = null;
        }
    }

    /* renamed from: i */
    public void m138239i(RefConnection refConnection) {
        AbstractC39196a<T> abstractC39196a = this.f130248a;
        if (abstractC39196a instanceof InterfaceC34340b) {
            ((InterfaceC34340b) abstractC39196a).dispose();
        } else if (abstractC39196a instanceof InterfaceC39990c) {
            ((InterfaceC39990c) abstractC39196a).mo138230b(refConnection.get());
        }
    }
}
