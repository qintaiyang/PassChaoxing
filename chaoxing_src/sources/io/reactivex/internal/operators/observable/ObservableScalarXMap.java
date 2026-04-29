package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import p001a0.AbstractC0000a;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;
import t40.InterfaceC40186j;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableScalarXMap {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class ScalarDisposable<T> extends AtomicInteger implements InterfaceC40186j<T>, Runnable {
        static final int FUSED = 1;
        static final int ON_COMPLETE = 3;
        static final int ON_NEXT = 2;
        static final int START = 0;
        private static final long serialVersionUID = 3880992722410194083L;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final InterfaceC34352g0<? super T> observer;
        final T value;

        @Override // t40.InterfaceC40191o
        public void clear() {
            lazySet(3);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            set(3);
        }

        @Override // t40.InterfaceC40191o
        public boolean offer(T t11) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        public ScalarDisposable(InterfaceC34352g0<? super T> interfaceC34352g0, T t11) {
            this.observer = interfaceC34352g0;
            this.value = t11;
        }

        @Override // t40.InterfaceC40191o
        public boolean offer(T t11, T t12) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == 3) {
                return true;
            }
            return false;
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            if (get() != 1) {
                return true;
            }
            return false;
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            if (get() == 1) {
                lazySet(3);
                return this.value;
            }
            return null;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (get() == 0 && compareAndSet(0, 2)) {
                this.observer.onNext(this.value);
                if (get() == 2) {
                    lazySet(3);
                    this.observer.onComplete();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableScalarXMap$a */
    public static final class C34638a<T, R> extends AbstractC34882z<R> {

        /* renamed from: a */
        public final T f131124a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> f131125b;

        @Override // io.reactivex.AbstractC34882z
        public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
            try {
                InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.f131125b.apply(this.f131124a), "The mapper returned a null ObservableSource");
                if (!(interfaceC34344e0 instanceof Callable)) {
                    interfaceC34344e0.subscribe(interfaceC34352g0);
                    return;
                }
                try {
                    Object objCall = ((Callable) interfaceC34344e0).call();
                    if (objCall == null) {
                        EmptyDisposable.complete(interfaceC34352g0);
                        return;
                    }
                    ScalarDisposable scalarDisposable = new ScalarDisposable(interfaceC34352g0, objCall);
                    interfaceC34352g0.onSubscribe(scalarDisposable);
                    scalarDisposable.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    EmptyDisposable.error(th2, interfaceC34352g0);
                }
            } catch (Throwable th3) {
                EmptyDisposable.error(th3, interfaceC34352g0);
            }
        }

        public C34638a(T t11, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o) {
            this.f131124a = t11;
            this.f131125b = interfaceC39440o;
        }
    }

    /* renamed from: a */
    public static <T, U> AbstractC34882z<U> m138341a(T t11, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o) {
        return C41128a.m166343R(new C34638a(t11, interfaceC39440o));
    }

    /* renamed from: b */
    public static <T, R> boolean m138342b(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o) {
        if (!(interfaceC34344e0 instanceof Callable)) {
            return false;
        }
        try {
            AbstractC0000a.a aVar = (Object) ((Callable) interfaceC34344e0).call();
            if (aVar == null) {
                EmptyDisposable.complete(interfaceC34352g0);
                return true;
            }
            try {
                InterfaceC34344e0 interfaceC34344e02 = (InterfaceC34344e0) C34394a.m138170g(interfaceC39440o.apply(aVar), "The mapper returned a null ObservableSource");
                if (interfaceC34344e02 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) interfaceC34344e02).call();
                        if (objCall == null) {
                            EmptyDisposable.complete(interfaceC34352g0);
                            return true;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(interfaceC34352g0, objCall);
                        interfaceC34352g0.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        EmptyDisposable.error(th2, interfaceC34352g0);
                        return true;
                    }
                } else {
                    interfaceC34344e02.subscribe(interfaceC34352g0);
                }
                return true;
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                EmptyDisposable.error(th3, interfaceC34352g0);
                return true;
            }
        } catch (Throwable th4) {
            C34348a.m137958b(th4);
            EmptyDisposable.error(th4, interfaceC34352g0);
            return true;
        }
    }

    public ObservableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }
}
