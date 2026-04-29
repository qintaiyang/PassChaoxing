package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import t40.InterfaceC40186j;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableConcatMapCompletable<T> extends AbstractC34329a {

    /* renamed from: a */
    public final AbstractC34882z<T> f130916a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34351g> f130917b;

    /* renamed from: c */
    public final ErrorMode f130918c;

    /* renamed from: d */
    public final int f130919d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatMapCompletableObserver<T> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = 3610901111000061034L;
        volatile boolean active;
        volatile boolean disposed;
        volatile boolean done;
        final InterfaceC34337d downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapInnerObserver inner = new ConcatMapInnerObserver(this);
        final InterfaceC39440o<? super T, ? extends InterfaceC34351g> mapper;
        final int prefetch;
        InterfaceC40191o<T> queue;
        InterfaceC34340b upstream;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class ConcatMapInnerObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d {
            private static final long serialVersionUID = 5638352172918776687L;
            final ConcatMapCompletableObserver<?> parent;

            @Override // io.reactivex.InterfaceC34337d
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onError(Throwable th2) {
                this.parent.innerError(th2);
            }

            public ConcatMapInnerObserver(ConcatMapCompletableObserver<?> concatMapCompletableObserver) {
                this.parent = concatMapCompletableObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.replace(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.disposed = true;
            this.upstream.dispose();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void innerComplete() {
            this.active = false;
            drain();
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
            if (this.errorMode != ErrorMode.IMMEDIATE) {
                this.active = false;
                drain();
                return;
            }
            this.disposed = true;
            this.upstream.dispose();
            Throwable thTerminate = this.errors.terminate();
            if (thTerminate != ExceptionHelper.f132029a) {
                this.downstream.onError(thTerminate);
            }
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.errorMode != ErrorMode.IMMEDIATE) {
                this.done = true;
                drain();
                return;
            }
            this.disposed = true;
            this.inner.dispose();
            Throwable thTerminate = this.errors.terminate();
            if (thTerminate != ExceptionHelper.f132029a) {
                this.downstream.onError(thTerminate);
            }
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (t11 != null) {
                this.queue.offer(t11);
            }
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                if (interfaceC34340b instanceof InterfaceC40186j) {
                    InterfaceC40186j interfaceC40186j = (InterfaceC40186j) interfaceC34340b;
                    int iRequestFusion = interfaceC40186j.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.queue = interfaceC40186j;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.queue = interfaceC40186j;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new C34772a(this.prefetch);
                this.downstream.onSubscribe(this);
            }
        }

        public ConcatMapCompletableObserver(InterfaceC34337d interfaceC34337d, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, ErrorMode errorMode, int i11) {
            this.downstream = interfaceC34337d;
            this.mapper = interfaceC39440o;
            this.errorMode = errorMode;
            this.prefetch = i11;
        }

        public void drain() {
            InterfaceC34351g interfaceC34351g;
            boolean z11;
            if (getAndIncrement() == 0) {
                AtomicThrowable atomicThrowable = this.errors;
                ErrorMode errorMode = this.errorMode;
                while (!this.disposed) {
                    if (!this.active) {
                        if (errorMode == ErrorMode.BOUNDARY && atomicThrowable.get() != null) {
                            this.disposed = true;
                            this.queue.clear();
                            this.downstream.onError(atomicThrowable.terminate());
                            return;
                        }
                        boolean z12 = this.done;
                        try {
                            T tPoll = this.queue.poll();
                            if (tPoll != null) {
                                interfaceC34351g = (InterfaceC34351g) C34394a.m138170g(this.mapper.apply(tPoll), "The mapper returned a null CompletableSource");
                                z11 = false;
                            } else {
                                interfaceC34351g = null;
                                z11 = true;
                            }
                            if (z12 && z11) {
                                this.disposed = true;
                                Throwable thTerminate = atomicThrowable.terminate();
                                if (thTerminate != null) {
                                    this.downstream.onError(thTerminate);
                                    return;
                                } else {
                                    this.downstream.onComplete();
                                    return;
                                }
                            }
                            if (!z11) {
                                this.active = true;
                                interfaceC34351g.mo137903d(this.inner);
                            }
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            this.disposed = true;
                            this.queue.clear();
                            this.upstream.dispose();
                            atomicThrowable.addThrowable(th2);
                            this.downstream.onError(atomicThrowable.terminate());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                this.queue.clear();
            }
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        if (C34603b.m138286a(this.f130916a, this.f130917b, interfaceC34337d)) {
            return;
        }
        this.f130916a.subscribe(new ConcatMapCompletableObserver(interfaceC34337d, this.f130917b, this.f130918c, this.f130919d));
    }

    public ObservableConcatMapCompletable(AbstractC34882z<T> abstractC34882z, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, ErrorMode errorMode, int i11) {
        this.f130916a = abstractC34882z;
        this.f130917b = interfaceC39440o;
        this.f130918c = errorMode;
        this.f130919d = i11;
    }
}
