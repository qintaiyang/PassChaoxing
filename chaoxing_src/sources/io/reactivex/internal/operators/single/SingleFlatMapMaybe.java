package io.reactivex.internal.operators.single;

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
public final class SingleFlatMapMaybe<T, R> extends AbstractC34860q<R> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T> f131768a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> f131769b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapSingleObserver<T, R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -5843758257109742742L;
        final InterfaceC34876t<? super R> downstream;
        final InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> mapper;

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            try {
                InterfaceC34879w interfaceC34879w = (InterfaceC34879w) C34394a.m138170g(this.mapper.apply(t11), "The mapper returned a null MaybeSource");
                if (isDisposed()) {
                    return;
                }
                interfaceC34879w.subscribe(new C34742a(this, this.downstream));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                onError(th2);
            }
        }

        public FlatMapSingleObserver(InterfaceC34876t<? super R> interfaceC34876t, InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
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

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.SingleFlatMapMaybe$a */
    public static final class C34742a<R> implements InterfaceC34876t<R> {

        /* renamed from: a */
        public final AtomicReference<InterfaceC34340b> f131770a;

        /* renamed from: b */
        public final InterfaceC34876t<? super R> f131771b;

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f131771b.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f131771b.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.replace(this.f131770a, interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(R r11) {
            this.f131771b.onSuccess(r11);
        }

        public C34742a(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34876t<? super R> interfaceC34876t) {
            this.f131770a = atomicReference;
            this.f131771b = interfaceC34876t;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super R> interfaceC34876t) {
        this.f131768a.mo138075d(new FlatMapSingleObserver(interfaceC34876t, this.f131769b));
    }

    public SingleFlatMapMaybe(InterfaceC34832o0<? extends T> interfaceC34832o0, InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        this.f131769b = interfaceC39440o;
        this.f131768a = interfaceC34832o0;
    }
}
