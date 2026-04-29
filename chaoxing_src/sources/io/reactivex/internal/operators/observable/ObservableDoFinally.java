package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import p40.InterfaceC38910f;
import r40.InterfaceC39426a;
import t40.InterfaceC40186j;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableDoFinally<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39426a f131008b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements InterfaceC34352g0<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final InterfaceC34352g0<? super T> downstream;
        final InterfaceC39426a onFinally;

        /* renamed from: qd */
        InterfaceC40186j<T> f131009qd;
        boolean syncFused;
        InterfaceC34340b upstream;

        public void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
            }
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.f131009qd.clear();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.upstream.dispose();
            runFinally();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.f131009qd.isEmpty();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.downstream.onComplete();
            runFinally();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            runFinally();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                if (interfaceC34340b instanceof InterfaceC40186j) {
                    this.f131009qd = (InterfaceC40186j) interfaceC34340b;
                }
                this.downstream.onSubscribe(this);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            T tPoll = this.f131009qd.poll();
            if (tPoll == null && this.syncFused) {
                runFinally();
            }
            return tPoll;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            InterfaceC40186j<T> interfaceC40186j = this.f131009qd;
            if (interfaceC40186j == null || (i11 & 4) != 0) {
                return 0;
            }
            int iRequestFusion = interfaceC40186j.requestFusion(i11);
            if (iRequestFusion != 0) {
                this.syncFused = iRequestFusion == 1;
            }
            return iRequestFusion;
        }

        public DoFinallyObserver(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39426a interfaceC39426a) {
            this.downstream = interfaceC34352g0;
            this.onFinally = interfaceC39426a;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new DoFinallyObserver(interfaceC34352g0, this.f131008b));
    }

    public ObservableDoFinally(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39426a interfaceC39426a) {
        super(interfaceC34344e0);
        this.f131008b = interfaceC39426a;
    }
}
