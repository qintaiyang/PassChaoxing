package io.reactivex.internal.operators.mixed;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableSwitchMapSingle<T, R> extends AbstractC34882z<R> {

    /* renamed from: a */
    public final AbstractC34882z<T> f130942a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> f130943b;

    /* renamed from: c */
    public final boolean f130944c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SwitchMapSingleMainObserver<T, R> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        static final SwitchMapSingleObserver<Object> INNER_DISPOSED = new SwitchMapSingleObserver<>(null);
        private static final long serialVersionUID = -5402190102429853762L;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final InterfaceC34352g0<? super R> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicReference<SwitchMapSingleObserver<R>> inner = new AtomicReference<>();
        final InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> mapper;
        InterfaceC34340b upstream;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class SwitchMapSingleObserver<R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<R> {
            private static final long serialVersionUID = 8042919737683345351L;
            volatile R item;
            final SwitchMapSingleMainObserver<?, R> parent;

            @Override // io.reactivex.InterfaceC34826l0
            public void onError(Throwable th2) {
                this.parent.innerError(this, th2);
            }

            @Override // io.reactivex.InterfaceC34826l0
            public void onSuccess(R r11) {
                this.item = r11;
                this.parent.drain();
            }

            public SwitchMapSingleObserver(SwitchMapSingleMainObserver<?, R> switchMapSingleMainObserver) {
                this.parent = switchMapSingleMainObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.InterfaceC34826l0
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            disposeInner();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.done = true;
            drain();
        }

        public void disposeInner() {
            AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.inner;
            SwitchMapSingleObserver<Object> switchMapSingleObserver = INNER_DISPOSED;
            SwitchMapSingleObserver<Object> switchMapSingleObserver2 = (SwitchMapSingleObserver) atomicReference.getAndSet(switchMapSingleObserver);
            if (switchMapSingleObserver2 == null || switchMapSingleObserver2 == switchMapSingleObserver) {
                return;
            }
            switchMapSingleObserver2.dispose();
        }

        public void innerError(SwitchMapSingleObserver<R> switchMapSingleObserver, Throwable th2) {
            if (!C0959k.m1530a(this.inner, switchMapSingleObserver, null) || !this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (!this.delayErrors) {
                this.upstream.dispose();
                disposeInner();
            }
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
            if (!this.delayErrors) {
                disposeInner();
            }
            this.done = true;
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            SwitchMapSingleObserver<R> switchMapSingleObserver;
            SwitchMapSingleObserver<R> switchMapSingleObserver2 = this.inner.get();
            if (switchMapSingleObserver2 != null) {
                switchMapSingleObserver2.dispose();
            }
            try {
                InterfaceC34832o0 interfaceC34832o0 = (InterfaceC34832o0) C34394a.m138170g(this.mapper.apply(t11), "The mapper returned a null SingleSource");
                SwitchMapSingleObserver switchMapSingleObserver3 = new SwitchMapSingleObserver(this);
                do {
                    switchMapSingleObserver = this.inner.get();
                    if (switchMapSingleObserver == INNER_DISPOSED) {
                        return;
                    }
                } while (!C0959k.m1530a(this.inner, switchMapSingleObserver, switchMapSingleObserver3));
                interfaceC34832o0.mo138075d(switchMapSingleObserver3);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.upstream.dispose();
                this.inner.getAndSet(INNER_DISPOSED);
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

        public SwitchMapSingleMainObserver(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, boolean z11) {
            this.downstream = interfaceC34352g0;
            this.mapper = interfaceC39440o;
            this.delayErrors = z11;
        }

        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                InterfaceC34352g0<? super R> interfaceC34352g0 = this.downstream;
                AtomicThrowable atomicThrowable = this.errors;
                AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.inner;
                int iAddAndGet = 1;
                while (!this.cancelled) {
                    if (atomicThrowable.get() != null && !this.delayErrors) {
                        interfaceC34352g0.onError(atomicThrowable.terminate());
                        return;
                    }
                    boolean z12 = this.done;
                    SwitchMapSingleObserver<R> switchMapSingleObserver = atomicReference.get();
                    if (switchMapSingleObserver == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z12 && z11) {
                        Throwable thTerminate = atomicThrowable.terminate();
                        if (thTerminate != null) {
                            interfaceC34352g0.onError(thTerminate);
                            return;
                        } else {
                            interfaceC34352g0.onComplete();
                            return;
                        }
                    }
                    if (!z11 && switchMapSingleObserver.item != null) {
                        C0959k.m1530a(atomicReference, switchMapSingleObserver, null);
                        interfaceC34352g0.onNext(switchMapSingleObserver.item);
                    } else {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        if (C34603b.m138288c(this.f130942a, this.f130943b, interfaceC34352g0)) {
            return;
        }
        this.f130942a.subscribe(new SwitchMapSingleMainObserver(interfaceC34352g0, this.f130943b, this.f130944c));
    }

    public ObservableSwitchMapSingle(AbstractC34882z<T> abstractC34882z, InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, boolean z11) {
        this.f130942a = abstractC34882z;
        this.f130943b = interfaceC39440o;
        this.f130944c = z11;
    }
}
