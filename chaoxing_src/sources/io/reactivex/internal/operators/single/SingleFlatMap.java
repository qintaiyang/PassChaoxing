package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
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
public final class SingleFlatMap<T, R> extends AbstractC34356i0<R> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T> f131756a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> f131757b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SingleFlatMapCallback<T, R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<T>, InterfaceC34340b {
        private static final long serialVersionUID = 3258103020495908596L;
        final InterfaceC34826l0<? super R> downstream;
        final InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> mapper;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.single.SingleFlatMap$SingleFlatMapCallback$a */
        public static final class C34741a<R> implements InterfaceC34826l0<R> {

            /* renamed from: a */
            public final AtomicReference<InterfaceC34340b> f131758a;

            /* renamed from: b */
            public final InterfaceC34826l0<? super R> f131759b;

            @Override // io.reactivex.InterfaceC34826l0
            public void onError(Throwable th2) {
                this.f131759b.onError(th2);
            }

            @Override // io.reactivex.InterfaceC34826l0
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.replace(this.f131758a, interfaceC34340b);
            }

            @Override // io.reactivex.InterfaceC34826l0
            public void onSuccess(R r11) {
                this.f131759b.onSuccess(r11);
            }

            public C34741a(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34826l0<? super R> interfaceC34826l0) {
                this.f131758a = atomicReference;
                this.f131759b = interfaceC34826l0;
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            try {
                InterfaceC34832o0 interfaceC34832o0 = (InterfaceC34832o0) C34394a.m138170g(this.mapper.apply(t11), "The single returned by the mapper is null");
                if (isDisposed()) {
                    return;
                }
                interfaceC34832o0.mo138075d(new C34741a(this, this.downstream));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.downstream.onError(th2);
            }
        }

        public SingleFlatMapCallback(InterfaceC34826l0<? super R> interfaceC34826l0, InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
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

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super R> interfaceC34826l0) {
        this.f131756a.mo138075d(new SingleFlatMapCallback(interfaceC34826l0, this.f131757b));
    }

    public SingleFlatMap(InterfaceC34832o0<? extends T> interfaceC34832o0, InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        this.f131757b = interfaceC39440o;
        this.f131756a = interfaceC34832o0;
    }
}
