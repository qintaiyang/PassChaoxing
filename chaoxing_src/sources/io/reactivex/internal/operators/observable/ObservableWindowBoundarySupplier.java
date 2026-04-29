package io.reactivex.internal.operators.observable;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.observers.AbstractC34843d;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableWindowBoundarySupplier<T, B> extends AbstractC34652a<T, AbstractC34882z<T>> {

    /* renamed from: b */
    public final Callable<? extends InterfaceC34344e0<B>> f131197b;

    /* renamed from: c */
    public final int f131198c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b, Runnable {
        static final C34648a<Object, Object> BOUNDARY_DISPOSED = new C34648a<>(null);
        static final Object NEXT_WINDOW = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        final int capacityHint;
        volatile boolean done;
        final InterfaceC34352g0<? super AbstractC34882z<T>> downstream;
        final Callable<? extends InterfaceC34344e0<B>> other;
        InterfaceC34340b upstream;
        UnicastSubject<T> window;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicReference<C34648a<T, B>> boundaryObserver = new AtomicReference<>();
        final AtomicInteger windows = new AtomicInteger(1);
        final MpscLinkedQueue<Object> queue = new MpscLinkedQueue<>();
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicBoolean stopWindows = new AtomicBoolean();

        public WindowBoundaryMainObserver(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0, int i11, Callable<? extends InterfaceC34344e0<B>> callable) {
            this.downstream = interfaceC34352g0;
            this.capacityHint = i11;
            this.other = callable;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.stopWindows.compareAndSet(false, true)) {
                disposeBoundary();
                if (this.windows.decrementAndGet() == 0) {
                    this.upstream.dispose();
                }
            }
        }

        public void disposeBoundary() {
            AtomicReference<C34648a<T, B>> atomicReference = this.boundaryObserver;
            C34648a<Object, Object> c34648a = BOUNDARY_DISPOSED;
            InterfaceC34340b interfaceC34340b = (InterfaceC34340b) atomicReference.getAndSet(c34648a);
            if (interfaceC34340b == null || interfaceC34340b == c34648a) {
                return;
            }
            interfaceC34340b.dispose();
        }

        public void innerComplete() {
            this.upstream.dispose();
            this.done = true;
            drain();
        }

        public void innerError(Throwable th2) {
            this.upstream.dispose();
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
            } else {
                this.done = true;
                drain();
            }
        }

        public void innerNext(C34648a<T, B> c34648a) {
            C0959k.m1530a(this.boundaryObserver, c34648a, null);
            this.queue.offer(NEXT_WINDOW);
            drain();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.stopWindows.get();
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
                this.queue.offer(NEXT_WINDOW);
                drain();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0 = this.downstream;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                int iAddAndGet = 1;
                while (this.windows.get() != 0) {
                    UnicastSubject<T> unicastSubject = this.window;
                    boolean z12 = this.done;
                    if (z12 && atomicThrowable.get() != null) {
                        mpscLinkedQueue.clear();
                        Throwable thTerminate = atomicThrowable.terminate();
                        if (unicastSubject != 0) {
                            this.window = null;
                            unicastSubject.onError(thTerminate);
                        }
                        interfaceC34352g0.onError(thTerminate);
                        return;
                    }
                    Object objPoll = mpscLinkedQueue.poll();
                    if (objPoll == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z12 && z11) {
                        Throwable thTerminate2 = atomicThrowable.terminate();
                        if (thTerminate2 == null) {
                            if (unicastSubject != 0) {
                                this.window = null;
                                unicastSubject.onComplete();
                            }
                            interfaceC34352g0.onComplete();
                            return;
                        }
                        if (unicastSubject != 0) {
                            this.window = null;
                            unicastSubject.onError(thTerminate2);
                        }
                        interfaceC34352g0.onError(thTerminate2);
                        return;
                    }
                    if (z11) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else if (objPoll != NEXT_WINDOW) {
                        unicastSubject.onNext(objPoll);
                    } else {
                        if (unicastSubject != 0) {
                            this.window = null;
                            unicastSubject.onComplete();
                        }
                        if (!this.stopWindows.get()) {
                            UnicastSubject<T> unicastSubjectM138743m = UnicastSubject.m138743m(this.capacityHint, this);
                            this.window = unicastSubjectM138743m;
                            this.windows.getAndIncrement();
                            try {
                                InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.other.call(), "The other Callable returned a null ObservableSource");
                                C34648a c34648a = new C34648a(this);
                                if (C0959k.m1530a(this.boundaryObserver, null, c34648a)) {
                                    interfaceC34344e0.subscribe(c34648a);
                                    interfaceC34352g0.onNext(unicastSubjectM138743m);
                                }
                            } catch (Throwable th2) {
                                C34348a.m137958b(th2);
                                atomicThrowable.addThrowable(th2);
                                this.done = true;
                            }
                        }
                    }
                }
                mpscLinkedQueue.clear();
                this.window = null;
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            disposeBoundary();
            this.done = true;
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            disposeBoundary();
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                drain();
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.windows.decrementAndGet() == 0) {
                this.upstream.dispose();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableWindowBoundarySupplier$a */
    public static final class C34648a<T, B> extends AbstractC34843d<B> {

        /* renamed from: b */
        public final WindowBoundaryMainObserver<T, B> f131199b;

        /* renamed from: c */
        public boolean f131200c;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131200c) {
                return;
            }
            this.f131200c = true;
            this.f131199b.innerComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131200c) {
                C41128a.m166350Y(th2);
            } else {
                this.f131200c = true;
                this.f131199b.innerError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(B b11) {
            if (this.f131200c) {
                return;
            }
            this.f131200c = true;
            dispose();
            this.f131199b.innerNext(this);
        }

        public C34648a(WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver) {
            this.f131199b = windowBoundaryMainObserver;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0) {
        this.f131219a.subscribe(new WindowBoundaryMainObserver(interfaceC34352g0, this.f131198c, this.f131197b));
    }

    public ObservableWindowBoundarySupplier(InterfaceC34344e0<T> interfaceC34344e0, Callable<? extends InterfaceC34344e0<B>> callable, int i11) {
        super(interfaceC34344e0);
        this.f131197b = callable;
        this.f131198c = i11;
    }
}
