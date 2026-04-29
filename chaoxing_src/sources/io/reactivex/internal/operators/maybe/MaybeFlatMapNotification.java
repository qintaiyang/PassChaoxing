package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeFlatMapNotification<T, R> extends AbstractC34565a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> f130729b;

    /* renamed from: c */
    public final InterfaceC39440o<? super Throwable, ? extends InterfaceC34879w<? extends R>> f130730c;

    /* renamed from: d */
    public final Callable<? extends InterfaceC34879w<? extends R>> f130731d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapMaybeObserver<T, R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T>, InterfaceC34340b {
        private static final long serialVersionUID = 4375739915521278546L;
        final InterfaceC34876t<? super R> downstream;
        final Callable<? extends InterfaceC34879w<? extends R>> onCompleteSupplier;
        final InterfaceC39440o<? super Throwable, ? extends InterfaceC34879w<? extends R>> onErrorMapper;
        final InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> onSuccessMapper;
        InterfaceC34340b upstream;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.maybe.MaybeFlatMapNotification$FlatMapMaybeObserver$a */
        public final class C34555a implements InterfaceC34876t<R> {
            public C34555a() {
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onComplete() {
                FlatMapMaybeObserver.this.downstream.onComplete();
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onError(Throwable th2) {
                FlatMapMaybeObserver.this.downstream.onError(th2);
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(FlatMapMaybeObserver.this, interfaceC34340b);
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSuccess(R r11) {
                FlatMapMaybeObserver.this.downstream.onSuccess(r11);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            try {
                ((InterfaceC34879w) C34394a.m138170g(this.onCompleteSupplier.call(), "The onCompleteSupplier returned a null MaybeSource")).subscribe(new C34555a());
            } catch (Exception e11) {
                C34348a.m137958b(e11);
                this.downstream.onError(e11);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            try {
                ((InterfaceC34879w) C34394a.m138170g(this.onErrorMapper.apply(th2), "The onErrorMapper returned a null MaybeSource")).subscribe(new C34555a());
            } catch (Exception e11) {
                C34348a.m137958b(e11);
                this.downstream.onError(new CompositeException(th2, e11));
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            try {
                ((InterfaceC34879w) C34394a.m138170g(this.onSuccessMapper.apply(t11), "The onSuccessMapper returned a null MaybeSource")).subscribe(new C34555a());
            } catch (Exception e11) {
                C34348a.m137958b(e11);
                this.downstream.onError(e11);
            }
        }

        public FlatMapMaybeObserver(InterfaceC34876t<? super R> interfaceC34876t, InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, InterfaceC39440o<? super Throwable, ? extends InterfaceC34879w<? extends R>> interfaceC39440o2, Callable<? extends InterfaceC34879w<? extends R>> callable) {
            this.downstream = interfaceC34876t;
            this.onSuccessMapper = interfaceC39440o;
            this.onErrorMapper = interfaceC39440o2;
            this.onCompleteSupplier = callable;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
            this.upstream.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super R> interfaceC34876t) {
        this.f130777a.subscribe(new FlatMapMaybeObserver(interfaceC34876t, this.f130729b, this.f130730c, this.f130731d));
    }

    public MaybeFlatMapNotification(InterfaceC34879w<T> interfaceC34879w, InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, InterfaceC39440o<? super Throwable, ? extends InterfaceC34879w<? extends R>> interfaceC39440o2, Callable<? extends InterfaceC34879w<? extends R>> callable) {
        super(interfaceC34879w);
        this.f130729b = interfaceC39440o;
        this.f130730c = interfaceC39440o2;
        this.f130731d = callable;
    }
}
