package io.reactivex.internal.operators.observable;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import t40.InterfaceC40186j;
import t40.InterfaceC40190n;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableFlatMap<T, U> extends AbstractC34652a<T, U> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> f131010b;

    /* renamed from: c */
    public final boolean f131011c;

    /* renamed from: d */
    public final int f131012d;

    /* renamed from: e */
    public final int f131013e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerObserver<T, U> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<U> {
        private static final long serialVersionUID = -4606175640614850599L;
        volatile boolean done;
        int fusionMode;

        /* renamed from: id */
        final long f131014id;
        final MergeObserver<T, U> parent;
        volatile InterfaceC40191o<U> queue;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (!this.parent.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            MergeObserver<T, U> mergeObserver = this.parent;
            if (!mergeObserver.delayErrors) {
                mergeObserver.disposeAll();
            }
            this.done = true;
            this.parent.drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(U u11) {
            if (this.fusionMode == 0) {
                this.parent.tryEmit(u11, this);
            } else {
                this.parent.drain();
            }
        }

        public InnerObserver(MergeObserver<T, U> mergeObserver, long j11) {
            this.f131014id = j11;
            this.parent = mergeObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b) && (interfaceC34340b instanceof InterfaceC40186j)) {
                InterfaceC40186j interfaceC40186j = (InterfaceC40186j) interfaceC34340b;
                int iRequestFusion = interfaceC40186j.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = interfaceC40186j;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = interfaceC40186j;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MergeObserver<T, U> extends AtomicInteger implements InterfaceC34340b, InterfaceC34352g0<T> {
        private static final long serialVersionUID = -2117620485640801370L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final InterfaceC34352g0<? super U> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        long lastId;
        int lastIndex;
        final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> mapper;
        final int maxConcurrency;
        final AtomicReference<InnerObserver<?, ?>[]> observers;
        volatile InterfaceC40190n<U> queue;
        Queue<InterfaceC34344e0<? extends U>> sources;
        long uniqueId;
        InterfaceC34340b upstream;
        int wip;
        static final InnerObserver<?, ?>[] EMPTY = new InnerObserver[0];
        static final InnerObserver<?, ?>[] CANCELLED = new InnerObserver[0];

        public boolean tryEmitScalar(Callable<? extends U> callable) {
            try {
                U uCall = callable.call();
                if (uCall == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.downstream.onNext(uCall);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    InterfaceC40190n<U> c34772a = this.queue;
                    if (c34772a == null) {
                        c34772a = this.maxConcurrency == Integer.MAX_VALUE ? new C34772a<>(this.bufferSize) : new SpscArrayQueue<>(this.maxConcurrency);
                        this.queue = c34772a;
                    }
                    if (!c34772a.offer(uCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    }
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                drainLoop();
                return true;
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.errors.addThrowable(th2);
                drain();
                return true;
            }
        }

        public boolean addInner(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver[] innerObserverArr2;
            do {
                innerObserverArr = this.observers.get();
                if (innerObserverArr == CANCELLED) {
                    innerObserver.dispose();
                    return false;
                }
                int length = innerObserverArr.length;
                innerObserverArr2 = new InnerObserver[length + 1];
                System.arraycopy(innerObserverArr, 0, innerObserverArr2, 0, length);
                innerObserverArr2[length] = innerObserver;
            } while (!C0959k.m1530a(this.observers, innerObserverArr, innerObserverArr2));
            return true;
        }

        public boolean checkTerminate() {
            if (this.cancelled) {
                return true;
            }
            Throwable th2 = this.errors.get();
            if (this.delayErrors || th2 == null) {
                return false;
            }
            disposeAll();
            Throwable thTerminate = this.errors.terminate();
            if (thTerminate != ExceptionHelper.f132029a) {
                this.downstream.onError(thTerminate);
            }
            return true;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            Throwable thTerminate;
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            if (!disposeAll() || (thTerminate = this.errors.terminate()) == null || thTerminate == ExceptionHelper.f132029a) {
                return;
            }
            C41128a.m166350Y(thTerminate);
        }

        public boolean disposeAll() {
            InnerObserver<?, ?>[] andSet;
            this.upstream.dispose();
            InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
            InnerObserver<?, ?>[] innerObserverArr2 = CANCELLED;
            if (innerObserverArr == innerObserverArr2 || (andSet = this.observers.getAndSet(innerObserverArr2)) == innerObserverArr2) {
                return false;
            }
            for (InnerObserver<?, ?> innerObserver : andSet) {
                innerObserver.dispose();
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:112:0x011f A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:127:0x0102 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0101 A[PHI: r4
  0x0101: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:76:0x00e0, B:88:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drainLoop() {
            int size;
            U uPoll;
            boolean z11;
            InterfaceC34352g0<? super U> interfaceC34352g0 = this.downstream;
            int iAddAndGet = 1;
            while (!checkTerminate()) {
                InterfaceC40190n<U> interfaceC40190n = this.queue;
                int i11 = 0;
                if (interfaceC40190n != null) {
                    while (!checkTerminate()) {
                        U uPoll2 = interfaceC40190n.poll();
                        if (uPoll2 != null) {
                            interfaceC34352g0.onNext(uPoll2);
                            i11++;
                        }
                    }
                    return;
                }
                if (i11 == 0) {
                    boolean z12 = this.done;
                    InterfaceC40190n<U> interfaceC40190n2 = this.queue;
                    InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
                    int length = innerObserverArr.length;
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        synchronized (this) {
                            size = this.sources.size();
                        }
                    } else {
                        size = 0;
                    }
                    if (z12 && ((interfaceC40190n2 == null || interfaceC40190n2.isEmpty()) && length == 0 && size == 0)) {
                        Throwable thTerminate = this.errors.terminate();
                        if (thTerminate != ExceptionHelper.f132029a) {
                            if (thTerminate == null) {
                                interfaceC34352g0.onComplete();
                                return;
                            } else {
                                interfaceC34352g0.onError(thTerminate);
                                return;
                            }
                        }
                        return;
                    }
                    if (length != 0) {
                        long j11 = this.lastId;
                        int i12 = this.lastIndex;
                        if (length <= i12 || innerObserverArr[i12].f131014id != j11) {
                            if (length <= i12) {
                                i12 = 0;
                            }
                            for (int i13 = 0; i13 < length && innerObserverArr[i12].f131014id != j11; i13++) {
                                i12++;
                                if (i12 == length) {
                                    i12 = 0;
                                }
                            }
                            this.lastIndex = i12;
                            this.lastId = innerObserverArr[i12].f131014id;
                        }
                        for (int i14 = 0; i14 < length; i14++) {
                            if (checkTerminate()) {
                                return;
                            }
                            InnerObserver<T, U> innerObserver = innerObserverArr[i12];
                            InterfaceC40191o<U> interfaceC40191o = innerObserver.queue;
                            if (interfaceC40191o != null) {
                                do {
                                    try {
                                        uPoll = interfaceC40191o.poll();
                                    } catch (Throwable th2) {
                                        C34348a.m137958b(th2);
                                        innerObserver.dispose();
                                        this.errors.addThrowable(th2);
                                        if (checkTerminate()) {
                                            return;
                                        }
                                        removeInner(innerObserver);
                                        i11++;
                                        i12++;
                                        if (i12 == length) {
                                        }
                                    }
                                    if (uPoll == null) {
                                        z11 = innerObserver.done;
                                        InterfaceC40191o<U> interfaceC40191o2 = innerObserver.queue;
                                        if (z11 && (interfaceC40191o2 == null || interfaceC40191o2.isEmpty())) {
                                            removeInner(innerObserver);
                                            if (!checkTerminate()) {
                                                return;
                                            } else {
                                                i11++;
                                            }
                                        }
                                        i12++;
                                        if (i12 != length) {
                                            i12 = 0;
                                        }
                                    } else {
                                        interfaceC34352g0.onNext(uPoll);
                                    }
                                } while (!checkTerminate());
                                return;
                            }
                            z11 = innerObserver.done;
                            InterfaceC40191o<U> interfaceC40191o22 = innerObserver.queue;
                            if (z11) {
                                removeInner(innerObserver);
                                if (!checkTerminate()) {
                                }
                            }
                            i12++;
                            if (i12 != length) {
                            }
                        }
                        this.lastIndex = i12;
                        this.lastId = innerObserverArr[i12].f131014id;
                    }
                    if (i11 == 0) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                        subscribeMore(i11);
                    }
                } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    subscribeMore(i11);
                }
            }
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
            if (this.done) {
                C41128a.m166350Y(th2);
            } else if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
            } else {
                this.done = true;
                drain();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            try {
                InterfaceC34344e0<? extends U> interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.mapper.apply(t11), "The mapper returned a null ObservableSource");
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i11 = this.wip;
                            if (i11 == this.maxConcurrency) {
                                this.sources.offer(interfaceC34344e0);
                                return;
                            }
                            this.wip = i11 + 1;
                        } finally {
                        }
                    }
                }
                subscribeInner(interfaceC34344e0);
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

        /* JADX WARN: Multi-variable type inference failed */
        public void removeInner(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver<?, ?>[] innerObserverArr2;
            do {
                innerObserverArr = this.observers.get();
                int length = innerObserverArr.length;
                if (length == 0) {
                    return;
                }
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    } else if (innerObserverArr[i11] == innerObserver) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 < 0) {
                    return;
                }
                if (length == 1) {
                    innerObserverArr2 = EMPTY;
                } else {
                    InnerObserver<?, ?>[] innerObserverArr3 = new InnerObserver[length - 1];
                    System.arraycopy(innerObserverArr, 0, innerObserverArr3, 0, i11);
                    System.arraycopy(innerObserverArr, i11 + 1, innerObserverArr3, i11, (length - i11) - 1);
                    innerObserverArr2 = innerObserverArr3;
                }
            } while (!C0959k.m1530a(this.observers, innerObserverArr, innerObserverArr2));
        }

        public void subscribeInner(InterfaceC34344e0<? extends U> interfaceC34344e0) {
            boolean z11;
            while (interfaceC34344e0 instanceof Callable) {
                if (!tryEmitScalar((Callable) interfaceC34344e0) || this.maxConcurrency == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    try {
                        interfaceC34344e0 = this.sources.poll();
                        if (interfaceC34344e0 == null) {
                            z11 = true;
                            this.wip--;
                        } else {
                            z11 = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z11) {
                    drain();
                    return;
                }
            }
            long j11 = this.uniqueId;
            this.uniqueId = 1 + j11;
            InnerObserver<T, U> innerObserver = new InnerObserver<>(this, j11);
            if (addInner(innerObserver)) {
                interfaceC34344e0.subscribe(innerObserver);
            }
        }

        public void subscribeMore(int i11) {
            while (true) {
                int i12 = i11 - 1;
                if (i11 == 0) {
                    return;
                }
                synchronized (this) {
                    try {
                        InterfaceC34344e0<? extends U> interfaceC34344e0Poll = this.sources.poll();
                        if (interfaceC34344e0Poll == null) {
                            this.wip--;
                        } else {
                            subscribeInner(interfaceC34344e0Poll);
                        }
                    } finally {
                    }
                }
                i11 = i12;
            }
        }

        public MergeObserver(InterfaceC34352g0<? super U> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o, boolean z11, int i11, int i12) {
            this.downstream = interfaceC34352g0;
            this.mapper = interfaceC39440o;
            this.delayErrors = z11;
            this.maxConcurrency = i11;
            this.bufferSize = i12;
            if (i11 != Integer.MAX_VALUE) {
                this.sources = new ArrayDeque(i11);
            }
            this.observers = new AtomicReference<>(EMPTY);
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void tryEmit(U u11, InnerObserver<T, U> innerObserver) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.downstream.onNext(u11);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                InterfaceC40191o c34772a = innerObserver.queue;
                if (c34772a == null) {
                    c34772a = new C34772a(this.bufferSize);
                    innerObserver.queue = c34772a;
                }
                c34772a.offer(u11);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super U> interfaceC34352g0) {
        if (ObservableScalarXMap.m138342b(this.f131219a, interfaceC34352g0, this.f131010b)) {
            return;
        }
        this.f131219a.subscribe(new MergeObserver(interfaceC34352g0, this.f131010b, this.f131011c, this.f131012d, this.f131013e));
    }

    public ObservableFlatMap(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o, boolean z11, int i11, int i12) {
        super(interfaceC34344e0);
        this.f131010b = interfaceC39440o;
        this.f131011c = z11;
        this.f131012d = i11;
        this.f131013e = i12;
    }
}
