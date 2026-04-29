package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39432g;
import s40.InterfaceC39990c;
import u40.AbstractC40440a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableRefCount<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final AbstractC40440a<T> f131086a;

    /* renamed from: b */
    public final int f131087b;

    /* renamed from: c */
    public final long f131088c;

    /* renamed from: d */
    public final TimeUnit f131089d;

    /* renamed from: e */
    public final AbstractC34354h0 f131090e;

    /* renamed from: f */
    public RefConnection f131091f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class RefConnection extends AtomicReference<InterfaceC34340b> implements Runnable, InterfaceC39432g<InterfaceC34340b> {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        boolean disconnectedEarly;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final ObservableRefCount<?> parent;
        long subscriberCount;
        InterfaceC34340b timer;

        public RefConnection(ObservableRefCount<?> observableRefCount) {
            this.parent = observableRefCount;
        }

        @Override // r40.InterfaceC39432g
        public void accept(InterfaceC34340b interfaceC34340b) throws Exception {
            DisposableHelper.replace(this, interfaceC34340b);
            synchronized (this.parent) {
                try {
                    if (this.disconnectedEarly) {
                        ((InterfaceC39990c) this.parent.f131086a).mo138230b(interfaceC34340b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.parent.m138332j(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RefCountObserver<T> extends AtomicBoolean implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -7419642935409022375L;
        final RefConnection connection;
        final InterfaceC34352g0<? super T> downstream;
        final ObservableRefCount<T> parent;
        InterfaceC34340b upstream;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.parent.m138331i(this.connection);
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (!compareAndSet(false, true)) {
                C41128a.m166350Y(th2);
            } else {
                this.parent.m138331i(this.connection);
                this.downstream.onError(th2);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                this.parent.m138328f(this.connection);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public RefCountObserver(InterfaceC34352g0<? super T> interfaceC34352g0, ObservableRefCount<T> observableRefCount, RefConnection refConnection) {
            this.downstream = interfaceC34352g0;
            this.parent = observableRefCount;
            this.connection = refConnection;
        }
    }

    public ObservableRefCount(AbstractC40440a<T> abstractC40440a) {
        this(abstractC40440a, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    /* renamed from: f */
    public void m138328f(RefConnection refConnection) {
        synchronized (this) {
            try {
                RefConnection refConnection2 = this.f131091f;
                if (refConnection2 != null && refConnection2 == refConnection) {
                    long j11 = refConnection.subscriberCount - 1;
                    refConnection.subscriberCount = j11;
                    if (j11 == 0 && refConnection.connected) {
                        if (this.f131088c == 0) {
                            m138332j(refConnection);
                            return;
                        }
                        SequentialDisposable sequentialDisposable = new SequentialDisposable();
                        refConnection.timer = sequentialDisposable;
                        sequentialDisposable.replace(this.f131090e.mo137967g(refConnection, this.f131088c, this.f131089d));
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: i */
    public void m138331i(RefConnection refConnection) {
        synchronized (this) {
            try {
                if (this.f131086a instanceof InterfaceC34663d1) {
                    RefConnection refConnection2 = this.f131091f;
                    if (refConnection2 != null && refConnection2 == refConnection) {
                        this.f131091f = null;
                        m138329g(refConnection);
                    }
                    long j11 = refConnection.subscriberCount - 1;
                    refConnection.subscriberCount = j11;
                    if (j11 == 0) {
                        m138330h(refConnection);
                    }
                } else {
                    RefConnection refConnection3 = this.f131091f;
                    if (refConnection3 != null && refConnection3 == refConnection) {
                        m138329g(refConnection);
                        long j12 = refConnection.subscriberCount - 1;
                        refConnection.subscriberCount = j12;
                        if (j12 == 0) {
                            this.f131091f = null;
                            m138330h(refConnection);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    public void m138332j(RefConnection refConnection) {
        synchronized (this) {
            try {
                if (refConnection.subscriberCount == 0 && refConnection == this.f131091f) {
                    this.f131091f = null;
                    InterfaceC34340b interfaceC34340b = refConnection.get();
                    DisposableHelper.dispose(refConnection);
                    AbstractC40440a<T> abstractC40440a = this.f131086a;
                    if (abstractC40440a instanceof InterfaceC34340b) {
                        ((InterfaceC34340b) abstractC40440a).dispose();
                    } else if (abstractC40440a instanceof InterfaceC39990c) {
                        if (interfaceC34340b == null) {
                            refConnection.disconnectedEarly = true;
                        } else {
                            ((InterfaceC39990c) abstractC40440a).mo138230b(interfaceC34340b);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        RefConnection refConnection;
        boolean z11;
        InterfaceC34340b interfaceC34340b;
        synchronized (this) {
            try {
                refConnection = this.f131091f;
                if (refConnection == null) {
                    refConnection = new RefConnection(this);
                    this.f131091f = refConnection;
                }
                long j11 = refConnection.subscriberCount;
                if (j11 == 0 && (interfaceC34340b = refConnection.timer) != null) {
                    interfaceC34340b.dispose();
                }
                long j12 = j11 + 1;
                refConnection.subscriberCount = j12;
                if (refConnection.connected || j12 != this.f131087b) {
                    z11 = false;
                } else {
                    z11 = true;
                    refConnection.connected = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f131086a.subscribe(new RefCountObserver(interfaceC34352g0, this, refConnection));
        if (z11) {
            this.f131086a.mo138325j(refConnection);
        }
    }

    public ObservableRefCount(AbstractC40440a<T> abstractC40440a, int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        this.f131086a = abstractC40440a;
        this.f131087b = i11;
        this.f131088c = j11;
        this.f131089d = timeUnit;
        this.f131090e = abstractC34354h0;
    }

    /* renamed from: g */
    public void m138329g(RefConnection refConnection) {
        InterfaceC34340b interfaceC34340b = refConnection.timer;
        if (interfaceC34340b != null) {
            interfaceC34340b.dispose();
            refConnection.timer = null;
        }
    }

    /* renamed from: h */
    public void m138330h(RefConnection refConnection) {
        AbstractC40440a<T> abstractC40440a = this.f131086a;
        if (abstractC40440a instanceof InterfaceC34340b) {
            ((InterfaceC34340b) abstractC40440a).dispose();
        } else if (abstractC40440a instanceof InterfaceC39990c) {
            ((InterfaceC39990c) abstractC40440a).mo138230b(refConnection.get());
        }
    }
}
