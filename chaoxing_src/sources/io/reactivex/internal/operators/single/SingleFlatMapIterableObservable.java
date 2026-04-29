package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import java.util.Iterator;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleFlatMapIterableObservable<T, R> extends AbstractC34882z<R> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131765a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Iterable<? extends R>> f131766b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapIterableObserver<T, R> extends BasicIntQueueDisposable<R> implements InterfaceC34826l0<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        volatile boolean cancelled;
        final InterfaceC34352g0<? super R> downstream;

        /* renamed from: it */
        volatile Iterator<? extends R> f131767it;
        final InterfaceC39440o<? super T, ? extends Iterable<? extends R>> mapper;
        boolean outputFused;
        InterfaceC34340b upstream;

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.f131767it = null;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.f131767it == null;
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            InterfaceC34352g0<? super R> interfaceC34352g0 = this.downstream;
            try {
                Iterator<? extends R> it = this.mapper.apply(t11).iterator();
                if (!it.hasNext()) {
                    interfaceC34352g0.onComplete();
                    return;
                }
                if (this.outputFused) {
                    this.f131767it = it;
                    interfaceC34352g0.onNext(null);
                    interfaceC34352g0.onComplete();
                    return;
                }
                while (!this.cancelled) {
                    try {
                        interfaceC34352g0.onNext(it.next());
                        if (this.cancelled) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                interfaceC34352g0.onComplete();
                                return;
                            }
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            interfaceC34352g0.onError(th2);
                            return;
                        }
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        interfaceC34352g0.onError(th3);
                        return;
                    }
                }
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                this.downstream.onError(th4);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f131767it;
            if (it == null) {
                return null;
            }
            R r11 = (R) C34394a.m138170g(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f131767it = null;
            }
            return r11;
        }

        public FlatMapIterableObserver(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super T, ? extends Iterable<? extends R>> interfaceC39440o) {
            this.downstream = interfaceC34352g0;
            this.mapper = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        this.f131765a.mo138075d(new FlatMapIterableObserver(interfaceC34352g0, this.f131766b));
    }

    public SingleFlatMapIterableObservable(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39440o<? super T, ? extends Iterable<? extends R>> interfaceC39440o) {
        this.f131765a = interfaceC34832o0;
        this.f131766b = interfaceC39440o;
    }
}
