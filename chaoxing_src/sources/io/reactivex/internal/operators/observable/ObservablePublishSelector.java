package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservablePublishSelector<T, R> extends AbstractC34652a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> f131079b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TargetObserver<T, R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<R>, InterfaceC34340b {
        private static final long serialVersionUID = 854110278590336484L;
        final InterfaceC34352g0<? super R> downstream;
        InterfaceC34340b upstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.upstream.dispose();
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(R r11) {
            this.downstream.onNext(r11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public TargetObserver(InterfaceC34352g0<? super R> interfaceC34352g0) {
            this.downstream = interfaceC34352g0;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            DisposableHelper.dispose(this);
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            DisposableHelper.dispose(this);
            this.downstream.onError(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservablePublishSelector$a */
    public static final class C34627a<T, R> implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final PublishSubject<T> f131080a;

        /* renamed from: b */
        public final AtomicReference<InterfaceC34340b> f131081b;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131080a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131080a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131080a.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.f131081b, interfaceC34340b);
        }

        public C34627a(PublishSubject<T> publishSubject, AtomicReference<InterfaceC34340b> atomicReference) {
            this.f131080a = publishSubject;
            this.f131081b = atomicReference;
        }
    }

    public ObservablePublishSelector(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o) {
        super(interfaceC34344e0);
        this.f131079b = interfaceC39440o;
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        PublishSubject publishSubjectM138713l = PublishSubject.m138713l();
        try {
            InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.f131079b.apply(publishSubjectM138713l), "The selector returned a null ObservableSource");
            TargetObserver targetObserver = new TargetObserver(interfaceC34352g0);
            interfaceC34344e0.subscribe(targetObserver);
            this.f131219a.subscribe(new C34627a(publishSubjectM138713l, targetObserver));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34352g0);
        }
    }
}
