package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import t40.InterfaceC40190n;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableConcatMapSingle<T, R> extends AbstractC34882z<R> {

    /* renamed from: a */
    public final AbstractC34882z<T> f130924a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> f130925b;

    /* renamed from: c */
    public final ErrorMode f130926c;

    /* renamed from: d */
    public final int f130927d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatMapSingleMainObserver<T, R> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        static final int STATE_ACTIVE = 1;
        static final int STATE_INACTIVE = 0;
        static final int STATE_RESULT_VALUE = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        volatile boolean cancelled;
        volatile boolean done;
        final InterfaceC34352g0<? super R> downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapSingleObserver<R> inner = new ConcatMapSingleObserver<>(this);
        R item;
        final InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> mapper;
        final InterfaceC40190n<T> queue;
        volatile int state;
        InterfaceC34340b upstream;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class ConcatMapSingleObserver<R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            final ConcatMapSingleMainObserver<?, R> parent;

            @Override // io.reactivex.InterfaceC34826l0
            public void onError(Throwable th2) {
                this.parent.innerError(th2);
            }

            @Override // io.reactivex.InterfaceC34826l0
            public void onSuccess(R r11) {
                this.parent.innerSuccess(r11);
            }

            public ConcatMapSingleObserver(ConcatMapSingleMainObserver<?, R> concatMapSingleMainObserver) {
                this.parent = concatMapSingleMainObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.InterfaceC34826l0
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.replace(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.done = true;
            drain();
        }

        public void innerError(Throwable th2) {
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.errorMode != ErrorMode.END) {
                this.upstream.dispose();
            }
            this.state = 0;
            drain();
        }

        public void innerSuccess(R r11) {
            this.item = r11;
            this.state = 2;
            drain();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.errorMode == ErrorMode.IMMEDIATE) {
                this.inner.dispose();
            }
            this.done = true;
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.queue.offer(t11);
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public ConcatMapSingleMainObserver(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, int i11, ErrorMode errorMode) {
            this.downstream = interfaceC34352g0;
            this.mapper = interfaceC39440o;
            this.errorMode = errorMode;
            this.queue = new C34772a(i11);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
        
            r2.clear();
            r10.item = null;
            r0.onError(r3.terminate());
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drain() {
            if (getAndIncrement() == 0) {
                InterfaceC34352g0<? super R> interfaceC34352g0 = this.downstream;
                ErrorMode errorMode = this.errorMode;
                InterfaceC40190n<T> interfaceC40190n = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                int iAddAndGet = 1;
                while (true) {
                    if (this.cancelled) {
                        interfaceC40190n.clear();
                        this.item = null;
                    } else {
                        int i11 = this.state;
                        if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i11 == 0))) {
                            break;
                        }
                        boolean z11 = false;
                        if (i11 == 0) {
                            boolean z12 = this.done;
                            T tPoll = interfaceC40190n.poll();
                            if (tPoll == null) {
                                z11 = true;
                            }
                            if (z12 && z11) {
                                Throwable thTerminate = atomicThrowable.terminate();
                                if (thTerminate == null) {
                                    interfaceC34352g0.onComplete();
                                    return;
                                } else {
                                    interfaceC34352g0.onError(thTerminate);
                                    return;
                                }
                            }
                            if (!z11) {
                                try {
                                    InterfaceC34832o0 interfaceC34832o0 = (InterfaceC34832o0) C34394a.m138170g(this.mapper.apply(tPoll), "The mapper returned a null SingleSource");
                                    this.state = 1;
                                    interfaceC34832o0.mo138075d(this.inner);
                                } catch (Throwable th2) {
                                    C34348a.m137958b(th2);
                                    this.upstream.dispose();
                                    interfaceC40190n.clear();
                                    atomicThrowable.addThrowable(th2);
                                    interfaceC34352g0.onError(atomicThrowable.terminate());
                                    return;
                                }
                            }
                        } else if (i11 == 2) {
                            R r11 = this.item;
                            this.item = null;
                            interfaceC34352g0.onNext(r11);
                            this.state = 0;
                        }
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        if (C34603b.m138288c(this.f130924a, this.f130925b, interfaceC34352g0)) {
            return;
        }
        this.f130924a.subscribe(new ConcatMapSingleMainObserver(interfaceC34352g0, this.f130925b, this.f130927d, this.f130926c));
    }

    public ObservableConcatMapSingle(AbstractC34882z<T> abstractC34882z, InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, ErrorMode errorMode, int i11) {
        this.f130924a = abstractC34882z;
        this.f130925b = interfaceC39440o;
        this.f130926c = errorMode;
        this.f130927d = i11;
    }
}
