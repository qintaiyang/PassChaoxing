package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39429d;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeEqualSingle<T> extends AbstractC34356i0<Boolean> {

    /* renamed from: a */
    public final InterfaceC34879w<? extends T> f130717a;

    /* renamed from: b */
    public final InterfaceC34879w<? extends T> f130718b;

    /* renamed from: c */
    public final InterfaceC39429d<? super T, ? super T> f130719c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EqualCoordinator<T> extends AtomicInteger implements InterfaceC34340b {
        final InterfaceC34826l0<? super Boolean> downstream;
        final InterfaceC39429d<? super T, ? super T> isEqual;
        final EqualObserver<T> observer1;
        final EqualObserver<T> observer2;

        public EqualCoordinator(InterfaceC34826l0<? super Boolean> interfaceC34826l0, InterfaceC39429d<? super T, ? super T> interfaceC39429d) {
            super(2);
            this.downstream = interfaceC34826l0;
            this.isEqual = interfaceC39429d;
            this.observer1 = new EqualObserver<>(this);
            this.observer2 = new EqualObserver<>(this);
        }

        public void error(EqualObserver<T> equalObserver, Throwable th2) {
            if (getAndSet(0) <= 0) {
                C41128a.m166350Y(th2);
                return;
            }
            EqualObserver<T> equalObserver2 = this.observer1;
            if (equalObserver == equalObserver2) {
                this.observer2.dispose();
            } else {
                equalObserver2.dispose();
            }
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.observer1.dispose();
            this.observer2.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.observer1.get());
        }

        public void subscribe(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2) {
            interfaceC34879w.subscribe(this.observer1);
            interfaceC34879w2.subscribe(this.observer2);
        }

        public void done() {
            boolean z11;
            if (decrementAndGet() == 0) {
                Object obj = this.observer1.value;
                Object obj2 = this.observer2.value;
                if (obj != null && obj2 != null) {
                    try {
                        this.downstream.onSuccess(Boolean.valueOf(this.isEqual.test(obj, obj2)));
                        return;
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        this.downstream.onError(th2);
                        return;
                    }
                }
                InterfaceC34826l0<? super Boolean> interfaceC34826l0 = this.downstream;
                if (obj == null && obj2 == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                interfaceC34826l0.onSuccess(Boolean.valueOf(z11));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EqualObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T> {
        private static final long serialVersionUID = -3031974433025990931L;
        final EqualCoordinator<T> parent;
        Object value;

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.parent.done();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.parent.error(this, th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.value = t11;
            this.parent.done();
        }

        public EqualObserver(EqualCoordinator<T> equalCoordinator) {
            this.parent = equalCoordinator;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(interfaceC34826l0, this.f130719c);
        interfaceC34826l0.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe(this.f130717a, this.f130718b);
    }

    public MaybeEqualSingle(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2, InterfaceC39429d<? super T, ? super T> interfaceC39429d) {
        this.f130717a = interfaceC34879w;
        this.f130718b = interfaceC34879w2;
        this.f130719c = interfaceC39429d;
    }
}
