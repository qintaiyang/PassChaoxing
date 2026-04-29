package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.C34851l;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableDebounceTimed<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final long f130997b;

    /* renamed from: c */
    public final TimeUnit f130998c;

    /* renamed from: d */
    public final AbstractC34354h0 f130999d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class DebounceEmitter<T> extends AtomicReference<InterfaceC34340b> implements Runnable, InterfaceC34340b {
        private static final long serialVersionUID = 6812032969491025141L;
        final long idx;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicBoolean once = new AtomicBoolean();
        final C34607a<T> parent;
        final T value;

        public DebounceEmitter(T t11, long j11, C34607a<T> c34607a) {
            this.value = t11;
            this.idx = j11;
            this.parent = c34607a;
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

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.once.compareAndSet(false, true)) {
                this.parent.m138298a(this.idx, this.value, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void setResource(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.replace(this, interfaceC34340b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableDebounceTimed$a */
    public static final class C34607a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131000a;

        /* renamed from: b */
        public final long f131001b;

        /* renamed from: c */
        public final TimeUnit f131002c;

        /* renamed from: d */
        public final AbstractC34354h0.c f131003d;

        /* renamed from: e */
        public InterfaceC34340b f131004e;

        /* renamed from: f */
        public InterfaceC34340b f131005f;

        /* renamed from: g */
        public volatile long f131006g;

        /* renamed from: h */
        public boolean f131007h;

        /* renamed from: a */
        public void m138298a(long j11, T t11, DebounceEmitter<T> debounceEmitter) {
            if (j11 == this.f131006g) {
                this.f131000a.onNext(t11);
                debounceEmitter.dispose();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131004e.dispose();
            this.f131003d.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131003d.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131007h) {
                return;
            }
            this.f131007h = true;
            InterfaceC34340b interfaceC34340b = this.f131005f;
            if (interfaceC34340b != null) {
                interfaceC34340b.dispose();
            }
            DebounceEmitter debounceEmitter = (DebounceEmitter) interfaceC34340b;
            if (debounceEmitter != null) {
                debounceEmitter.run();
            }
            this.f131000a.onComplete();
            this.f131003d.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131007h) {
                C41128a.m166350Y(th2);
                return;
            }
            InterfaceC34340b interfaceC34340b = this.f131005f;
            if (interfaceC34340b != null) {
                interfaceC34340b.dispose();
            }
            this.f131007h = true;
            this.f131000a.onError(th2);
            this.f131003d.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131007h) {
                return;
            }
            long j11 = this.f131006g + 1;
            this.f131006g = j11;
            InterfaceC34340b interfaceC34340b = this.f131005f;
            if (interfaceC34340b != null) {
                interfaceC34340b.dispose();
            }
            DebounceEmitter debounceEmitter = new DebounceEmitter(t11, j11, this);
            this.f131005f = debounceEmitter;
            debounceEmitter.setResource(this.f131003d.schedule(debounceEmitter, this.f131001b, this.f131002c));
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131004e, interfaceC34340b)) {
                this.f131004e = interfaceC34340b;
                this.f131000a.onSubscribe(this);
            }
        }

        public C34607a(InterfaceC34352g0<? super T> interfaceC34352g0, long j11, TimeUnit timeUnit, AbstractC34354h0.c cVar) {
            this.f131000a = interfaceC34352g0;
            this.f131001b = j11;
            this.f131002c = timeUnit;
            this.f131003d = cVar;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new C34607a(new C34851l(interfaceC34352g0), this.f130997b, this.f130998c, this.f130999d.mo137964d()));
    }

    public ObservableDebounceTimed(InterfaceC34344e0<T> interfaceC34344e0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        super(interfaceC34344e0);
        this.f130997b = j11;
        this.f130998c = timeUnit;
        this.f130999d = abstractC34354h0;
    }
}
