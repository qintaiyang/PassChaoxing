package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeFlatMapSingleElement<T, R> extends AbstractC34860q<R> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130737a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> f130738b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapMaybeObserver<T, R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T>, InterfaceC34340b {
        private static final long serialVersionUID = 4827726964688405508L;
        final InterfaceC34876t<? super R> downstream;
        final InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> mapper;

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            try {
                ((InterfaceC34832o0) C34394a.m138170g(this.mapper.apply(t11), "The mapper returned a null SingleSource")).mo138075d(new C34557a(this, this.downstream));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                onError(th2);
            }
        }

        public FlatMapMaybeObserver(InterfaceC34876t<? super R> interfaceC34876t, InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
            this.downstream = interfaceC34876t;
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

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.MaybeFlatMapSingleElement$a */
    public static final class C34557a<R> implements InterfaceC34826l0<R> {

        /* renamed from: a */
        public final AtomicReference<InterfaceC34340b> f130739a;

        /* renamed from: b */
        public final InterfaceC34876t<? super R> f130740b;

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f130740b.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.replace(this.f130739a, interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(R r11) {
            this.f130740b.onSuccess(r11);
        }

        public C34557a(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34876t<? super R> interfaceC34876t) {
            this.f130739a = atomicReference;
            this.f130740b = interfaceC34876t;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super R> interfaceC34876t) {
        this.f130737a.subscribe(new FlatMapMaybeObserver(interfaceC34876t, this.f130738b));
    }

    public MaybeFlatMapSingleElement(InterfaceC34879w<T> interfaceC34879w, InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        this.f130737a = interfaceC34879w;
        this.f130738b = interfaceC39440o;
    }
}
