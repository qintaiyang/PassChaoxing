package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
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
public final class SingleFlatMapCompletable<T> extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131760a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34351g> f131761b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapCompletableObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<T>, InterfaceC34337d, InterfaceC34340b {
        private static final long serialVersionUID = -2177128922851101253L;
        final InterfaceC34337d downstream;
        final InterfaceC39440o<? super T, ? extends InterfaceC34351g> mapper;

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            try {
                InterfaceC34351g interfaceC34351g = (InterfaceC34351g) C34394a.m138170g(this.mapper.apply(t11), "The mapper returned a null CompletableSource");
                if (isDisposed()) {
                    return;
                }
                interfaceC34351g.mo137903d(this);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                onError(th2);
            }
        }

        public FlatMapCompletableObserver(InterfaceC34337d interfaceC34337d, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
            this.downstream = interfaceC34337d;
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
            DisposableHelper.replace(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        FlatMapCompletableObserver flatMapCompletableObserver = new FlatMapCompletableObserver(interfaceC34337d, this.f131761b);
        interfaceC34337d.onSubscribe(flatMapCompletableObserver);
        this.f131760a.mo138075d(flatMapCompletableObserver);
    }

    public SingleFlatMapCompletable(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        this.f131760a = interfaceC34832o0;
        this.f131761b = interfaceC39440o;
    }
}
