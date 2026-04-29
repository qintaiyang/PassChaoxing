package io.reactivex.internal.operators.observable;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p001a0.AbstractC0000a;
import r40.InterfaceC39440o;
import t40.InterfaceC40186j;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableSwitchMap<T, R> extends AbstractC34652a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> f131155b;

    /* renamed from: c */
    public final int f131156c;

    /* renamed from: d */
    public final boolean f131157d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SwitchMapInnerObserver<T, R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<R> {
        private static final long serialVersionUID = 3837284832786408377L;
        final int bufferSize;
        volatile boolean done;
        final long index;
        final SwitchMapObserver<T, R> parent;
        volatile InterfaceC40191o<R> queue;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.index == this.parent.unique) {
                this.done = true;
                this.parent.drain();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.parent.innerError(this, th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(R r11) {
            if (this.index == this.parent.unique) {
                if (r11 != null) {
                    this.queue.offer(r11);
                }
                this.parent.drain();
            }
        }

        public SwitchMapInnerObserver(SwitchMapObserver<T, R> switchMapObserver, long j11, int i11) {
            this.parent = switchMapObserver;
            this.index = j11;
            this.bufferSize = i11;
        }

        public void cancel() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                if (interfaceC34340b instanceof InterfaceC40186j) {
                    InterfaceC40186j interfaceC40186j = (InterfaceC40186j) interfaceC34340b;
                    int iRequestFusion = interfaceC40186j.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.queue = interfaceC40186j;
                        this.done = true;
                        this.parent.drain();
                        return;
                    } else if (iRequestFusion == 2) {
                        this.queue = interfaceC40186j;
                        return;
                    }
                }
                this.queue = new C34772a(this.bufferSize);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SwitchMapObserver<T, R> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        static final SwitchMapInnerObserver<Object, Object> CANCELLED;
        private static final long serialVersionUID = -3491074160481096299L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final InterfaceC34352g0<? super R> downstream;
        final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> mapper;
        volatile long unique;
        InterfaceC34340b upstream;
        final AtomicReference<SwitchMapInnerObserver<T, R>> active = new AtomicReference<>();
        final AtomicThrowable errors = new AtomicThrowable();

        static {
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver = new SwitchMapInnerObserver<>(null, -1L, 1);
            CANCELLED = switchMapInnerObserver;
            switchMapInnerObserver.cancel();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
            disposeInner();
        }

        public void disposeInner() {
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver;
            SwitchMapInnerObserver<T, R> switchMapInnerObserver2 = this.active.get();
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver3 = CANCELLED;
            if (switchMapInnerObserver2 == switchMapInnerObserver3 || (switchMapInnerObserver = (SwitchMapInnerObserver) this.active.getAndSet(switchMapInnerObserver3)) == switchMapInnerObserver3 || switchMapInnerObserver == null) {
                return;
            }
            switchMapInnerObserver.cancel();
        }

        public void innerError(SwitchMapInnerObserver<T, R> switchMapInnerObserver, Throwable th2) {
            if (switchMapInnerObserver.index != this.unique || !this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (!this.delayErrors) {
                this.upstream.dispose();
                this.done = true;
            }
            switchMapInnerObserver.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.done || !this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (!this.delayErrors) {
                disposeInner();
            }
            this.done = true;
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            SwitchMapInnerObserver<T, R> switchMapInnerObserver;
            long j11 = this.unique + 1;
            this.unique = j11;
            SwitchMapInnerObserver<T, R> switchMapInnerObserver2 = this.active.get();
            if (switchMapInnerObserver2 != null) {
                switchMapInnerObserver2.cancel();
            }
            try {
                InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.mapper.apply(t11), "The ObservableSource returned is null");
                SwitchMapInnerObserver switchMapInnerObserver3 = new SwitchMapInnerObserver(this, j11, this.bufferSize);
                do {
                    switchMapInnerObserver = this.active.get();
                    if (switchMapInnerObserver == CANCELLED) {
                        return;
                    }
                } while (!C0959k.m1530a(this.active, switchMapInnerObserver, switchMapInnerObserver3));
                interfaceC34344e0.subscribe(switchMapInnerObserver3);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.upstream.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public SwitchMapObserver(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, int i11, boolean z11) {
            this.downstream = interfaceC34352g0;
            this.mapper = interfaceC39440o;
            this.bufferSize = i11;
            this.delayErrors = z11;
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0010 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:94:0x00ed A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drain() {
            InterfaceC40191o<R> interfaceC40191o;
            AbstractC0000a.b bVarPoll;
            boolean z11;
            boolean z12;
            if (getAndIncrement() == 0) {
                InterfaceC34352g0<? super R> interfaceC34352g0 = this.downstream;
                AtomicReference<SwitchMapInnerObserver<T, R>> atomicReference = this.active;
                boolean z13 = this.delayErrors;
                int iAddAndGet = 1;
                while (!this.cancelled) {
                    if (this.done) {
                        if (atomicReference.get() == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z13) {
                            if (z12) {
                                Throwable th2 = this.errors.get();
                                if (th2 != null) {
                                    interfaceC34352g0.onError(th2);
                                    return;
                                } else {
                                    interfaceC34352g0.onComplete();
                                    return;
                                }
                            }
                        } else if (this.errors.get() != null) {
                            interfaceC34352g0.onError(this.errors.terminate());
                            return;
                        } else if (z12) {
                            interfaceC34352g0.onComplete();
                            return;
                        }
                    }
                    SwitchMapInnerObserver<T, R> switchMapInnerObserver = atomicReference.get();
                    if (switchMapInnerObserver != null && (interfaceC40191o = switchMapInnerObserver.queue) != null) {
                        if (switchMapInnerObserver.done) {
                            boolean zIsEmpty = interfaceC40191o.isEmpty();
                            if (z13) {
                                if (zIsEmpty) {
                                    C0959k.m1530a(atomicReference, switchMapInnerObserver, null);
                                }
                            } else if (this.errors.get() != null) {
                                interfaceC34352g0.onError(this.errors.terminate());
                                return;
                            } else if (zIsEmpty) {
                                C0959k.m1530a(atomicReference, switchMapInnerObserver, null);
                            }
                        }
                        boolean z14 = false;
                        while (!this.cancelled) {
                            if (switchMapInnerObserver == atomicReference.get()) {
                                if (!z13 && this.errors.get() != null) {
                                    interfaceC34352g0.onError(this.errors.terminate());
                                    return;
                                }
                                boolean z15 = switchMapInnerObserver.done;
                                try {
                                    bVarPoll = interfaceC40191o.poll();
                                } catch (Throwable th3) {
                                    C34348a.m137958b(th3);
                                    this.errors.addThrowable(th3);
                                    C0959k.m1530a(atomicReference, switchMapInnerObserver, null);
                                    if (!z13) {
                                        disposeInner();
                                        this.upstream.dispose();
                                        this.done = true;
                                    } else {
                                        switchMapInnerObserver.cancel();
                                    }
                                    bVarPoll = null;
                                    z14 = true;
                                }
                                if (bVarPoll == null) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z15 && z11) {
                                    C0959k.m1530a(atomicReference, switchMapInnerObserver, null);
                                } else if (z11) {
                                    if (!z14) {
                                        continue;
                                    }
                                } else {
                                    interfaceC34352g0.onNext(bVarPoll);
                                }
                            }
                            z14 = true;
                            if (!z14) {
                            }
                        }
                        return;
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
        if (ObservableScalarXMap.m138342b(this.f131219a, interfaceC34352g0, this.f131155b)) {
            return;
        }
        this.f131219a.subscribe(new SwitchMapObserver(interfaceC34352g0, this.f131155b, this.f131156c, this.f131157d));
    }

    public ObservableSwitchMap(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, int i11, boolean z11) {
        super(interfaceC34344e0);
        this.f131155b = interfaceC39440o;
        this.f131156c = i11;
        this.f131157d = z11;
    }
}
