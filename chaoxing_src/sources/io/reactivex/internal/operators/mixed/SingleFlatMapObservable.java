package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleFlatMapObservable<T, R> extends AbstractC34882z<R> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f130945a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> f130946b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapObserver<T, R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<R>, InterfaceC34826l0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -8948264376121066672L;
        final InterfaceC34352g0<? super R> downstream;
        final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> mapper;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(R r11) {
            this.downstream.onNext(r11);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            try {
                ((InterfaceC34344e0) C34394a.m138170g(this.mapper.apply(t11), "The mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.downstream.onError(th2);
            }
        }

        public FlatMapObserver(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o) {
            this.downstream = interfaceC34352g0;
            this.mapper = interfaceC39440o;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.replace(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        FlatMapObserver flatMapObserver = new FlatMapObserver(interfaceC34352g0, this.f130946b);
        interfaceC34352g0.onSubscribe(flatMapObserver);
        this.f130945a.mo138075d(flatMapObserver);
    }

    public SingleFlatMapObservable(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o) {
        this.f130945a = interfaceC34832o0;
        this.f130946b = interfaceC39440o;
    }
}
