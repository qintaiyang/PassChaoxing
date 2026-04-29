package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeFlatMapSingle<T, R> extends AbstractC34356i0<R> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130733a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> f130734b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapMaybeObserver<T, R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T>, InterfaceC34340b {
        private static final long serialVersionUID = 4827726964688405508L;
        final InterfaceC34826l0<? super R> downstream;
        final InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> mapper;

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.downstream.onError(new NoSuchElementException());
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            try {
                InterfaceC34832o0 interfaceC34832o0 = (InterfaceC34832o0) C34394a.m138170g(this.mapper.apply(t11), "The mapper returned a null SingleSource");
                if (isDisposed()) {
                    return;
                }
                interfaceC34832o0.mo138075d(new C34556a(this, this.downstream));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                onError(th2);
            }
        }

        public FlatMapMaybeObserver(InterfaceC34826l0<? super R> interfaceC34826l0, InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
            this.downstream = interfaceC34826l0;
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
    /* renamed from: io.reactivex.internal.operators.maybe.MaybeFlatMapSingle$a */
    public static final class C34556a<R> implements InterfaceC34826l0<R> {

        /* renamed from: a */
        public final AtomicReference<InterfaceC34340b> f130735a;

        /* renamed from: b */
        public final InterfaceC34826l0<? super R> f130736b;

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f130736b.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.replace(this.f130735a, interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(R r11) {
            this.f130736b.onSuccess(r11);
        }

        public C34556a(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34826l0<? super R> interfaceC34826l0) {
            this.f130735a = atomicReference;
            this.f130736b = interfaceC34826l0;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super R> interfaceC34826l0) {
        this.f130733a.subscribe(new FlatMapMaybeObserver(interfaceC34826l0, this.f130734b));
    }

    public MaybeFlatMapSingle(InterfaceC34879w<T> interfaceC34879w, InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        this.f130733a = interfaceC34879w;
        this.f130734b = interfaceC39440o;
    }
}
