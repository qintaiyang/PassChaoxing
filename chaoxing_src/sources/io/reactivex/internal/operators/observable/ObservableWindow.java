package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableWindow<T> extends AbstractC34652a<T, AbstractC34882z<T>> {

    /* renamed from: b */
    public final long f131190b;

    /* renamed from: c */
    public final long f131191c;

    /* renamed from: d */
    public final int f131192d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowExactObserver<T> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b, Runnable {
        private static final long serialVersionUID = -7481782523886138128L;
        volatile boolean cancelled;
        final int capacityHint;
        final long count;
        final InterfaceC34352g0<? super AbstractC34882z<T>> downstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        long size;
        InterfaceC34340b upstream;
        UnicastSubject<T> window;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.cancelled = true;
        }

        public WindowExactObserver(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0, long j11, int i11) {
            this.downstream = interfaceC34352g0;
            this.count = j11;
            this.capacityHint = i11;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            UnicastSubject<T> unicastSubject = this.window;
            if (unicastSubject != null) {
                this.window = null;
                unicastSubject.onComplete();
            }
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            UnicastSubject<T> unicastSubject = this.window;
            if (unicastSubject != null) {
                this.window = null;
                unicastSubject.onError(th2);
            }
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            UnicastSubject<T> unicastSubjectM138743m = this.window;
            if (unicastSubjectM138743m == null && !this.cancelled) {
                unicastSubjectM138743m = UnicastSubject.m138743m(this.capacityHint, this);
                this.window = unicastSubjectM138743m;
                this.downstream.onNext(unicastSubjectM138743m);
            }
            if (unicastSubjectM138743m != null) {
                unicastSubjectM138743m.onNext(t11);
                long j11 = this.size + 1;
                this.size = j11;
                if (j11 >= this.count) {
                    this.size = 0L;
                    this.window = null;
                    unicastSubjectM138743m.onComplete();
                    if (this.cancelled) {
                        this.upstream.dispose();
                    }
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.cancelled) {
                this.upstream.dispose();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowSkipObserver<T> extends AtomicBoolean implements InterfaceC34352g0<T>, InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 3366976432059579510L;
        volatile boolean cancelled;
        final int capacityHint;
        final long count;
        final InterfaceC34352g0<? super AbstractC34882z<T>> downstream;
        long firstEmission;
        long index;
        final long skip;
        InterfaceC34340b upstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicInteger wip = new AtomicInteger();
        final ArrayDeque<UnicastSubject<T>> windows = new ArrayDeque<>();

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.cancelled = true;
        }

        public WindowSkipObserver(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0, long j11, long j12, int i11) {
            this.downstream = interfaceC34352g0;
            this.count = j11;
            this.skip = j12;
            this.capacityHint = i11;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.windows;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onComplete();
            }
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.windows;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onError(th2);
            }
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.windows;
            long j11 = this.index;
            long j12 = this.skip;
            if (j11 % j12 == 0 && !this.cancelled) {
                this.wip.getAndIncrement();
                UnicastSubject<T> unicastSubjectM138743m = UnicastSubject.m138743m(this.capacityHint, this);
                arrayDeque.offer(unicastSubjectM138743m);
                this.downstream.onNext(unicastSubjectM138743m);
            }
            long j13 = this.firstEmission + 1;
            Iterator<UnicastSubject<T>> it = arrayDeque.iterator();
            while (it.hasNext()) {
                it.next().onNext(t11);
            }
            if (j13 >= this.count) {
                arrayDeque.poll().onComplete();
                if (arrayDeque.isEmpty() && this.cancelled) {
                    this.upstream.dispose();
                    return;
                }
                this.firstEmission = j13 - j12;
            } else {
                this.firstEmission = j13;
            }
            this.index = j11 + 1;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.wip.decrementAndGet() == 0 && this.cancelled) {
                this.upstream.dispose();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0) {
        if (this.f131190b == this.f131191c) {
            this.f131219a.subscribe(new WindowExactObserver(interfaceC34352g0, this.f131190b, this.f131192d));
        } else {
            this.f131219a.subscribe(new WindowSkipObserver(interfaceC34352g0, this.f131190b, this.f131191c, this.f131192d));
        }
    }

    public ObservableWindow(InterfaceC34344e0<T> interfaceC34344e0, long j11, long j12, int i11) {
        super(interfaceC34344e0);
        this.f131190b = j11;
        this.f131191c = j12;
        this.f131192d = i11;
    }
}
