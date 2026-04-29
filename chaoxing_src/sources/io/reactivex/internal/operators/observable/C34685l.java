package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.AbstractC34405k;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.C34818n;
import io.reactivex.observers.AbstractC34843d;
import io.reactivex.observers.C34851l;
import java.util.Collection;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34685l<T, U extends Collection<? super T>, B> extends AbstractC34652a<T, U> {

    /* renamed from: b */
    public final InterfaceC34344e0<B> f131374b;

    /* renamed from: c */
    public final Callable<U> f131375c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.l$a */
    public static final class a<T, U extends Collection<? super T>, B> extends AbstractC34843d<B> {

        /* renamed from: b */
        public final b<T, U, B> f131376b;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131376b.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131376b.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(B b11) {
            this.f131376b.m138356a();
        }

        public a(b<T, U, B> bVar) {
            this.f131376b = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.l$b */
    public static final class b<T, U extends Collection<? super T>, B> extends AbstractC34405k<T, U, U> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final Callable<U> f131377a;

        /* renamed from: b */
        public final InterfaceC34344e0<B> f131378b;

        /* renamed from: c */
        public InterfaceC34340b f131379c;

        /* renamed from: d */
        public InterfaceC34340b f131380d;

        /* renamed from: e */
        public U f131381e;

        @Override // io.reactivex.internal.observers.AbstractC34405k, io.reactivex.internal.util.InterfaceC34814j
        public /* bridge */ /* synthetic */ void accept(InterfaceC34352g0 interfaceC34352g0, Object obj) {
            accept((InterfaceC34352g0<? super InterfaceC34352g0>) interfaceC34352g0, (InterfaceC34352g0) obj);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            synchronized (this) {
                try {
                    U u11 = this.f131381e;
                    if (u11 == null) {
                        return;
                    }
                    this.f131381e = null;
                    this.queue.offer(u11);
                    this.done = true;
                    if (enter()) {
                        C34818n.m138492d(this.queue, this.downstream, false, this, this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            synchronized (this) {
                try {
                    U u11 = this.f131381e;
                    if (u11 == null) {
                        return;
                    }
                    u11.add(t11);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public b(InterfaceC34352g0<? super U> interfaceC34352g0, Callable<U> callable, InterfaceC34344e0<B> interfaceC34344e0) {
            super(interfaceC34352g0, new MpscLinkedQueue());
            this.f131377a = callable;
            this.f131378b = interfaceC34344e0;
        }

        /* renamed from: a */
        public void m138356a() {
            try {
                U u11 = (U) C34394a.m138170g(this.f131377a.call(), "The buffer supplied is null");
                synchronized (this) {
                    try {
                        U u12 = this.f131381e;
                        if (u12 == null) {
                            return;
                        }
                        this.f131381e = u11;
                        fastPathEmit(u12, false, this);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                dispose();
                this.downstream.onError(th3);
            }
        }

        public void accept(InterfaceC34352g0<? super U> interfaceC34352g0, U u11) {
            this.downstream.onNext(u11);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.f131380d.dispose();
            this.f131379c.dispose();
            if (enter()) {
                this.queue.clear();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131379c, interfaceC34340b)) {
                this.f131379c = interfaceC34340b;
                try {
                    this.f131381e = (U) C34394a.m138170g(this.f131377a.call(), "The buffer supplied is null");
                    a aVar = new a(this);
                    this.f131380d = aVar;
                    this.downstream.onSubscribe(this);
                    if (this.cancelled) {
                        return;
                    }
                    this.f131378b.subscribe(aVar);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.cancelled = true;
                    interfaceC34340b.dispose();
                    EmptyDisposable.error(th2, this.downstream);
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            dispose();
            this.downstream.onError(th2);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super U> interfaceC34352g0) {
        this.f131219a.subscribe(new b(new C34851l(interfaceC34352g0), this.f131375c, this.f131374b));
    }

    public C34685l(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34344e0<B> interfaceC34344e02, Callable<U> callable) {
        super(interfaceC34344e0);
        this.f131374b = interfaceC34344e02;
        this.f131375c = callable;
    }
}
