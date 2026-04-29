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
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34682k<T, U extends Collection<? super T>, B> extends AbstractC34652a<T, U> {

    /* renamed from: b */
    public final Callable<? extends InterfaceC34344e0<B>> f131360b;

    /* renamed from: c */
    public final Callable<U> f131361c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.k$a */
    public static final class a<T, U extends Collection<? super T>, B> extends AbstractC34843d<B> {

        /* renamed from: b */
        public final b<T, U, B> f131362b;

        /* renamed from: c */
        public boolean f131363c;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131363c) {
                return;
            }
            this.f131363c = true;
            this.f131362b.m138355b();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131363c) {
                C41128a.m166350Y(th2);
            } else {
                this.f131363c = true;
                this.f131362b.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(B b11) {
            if (this.f131363c) {
                return;
            }
            this.f131363c = true;
            dispose();
            this.f131362b.m138355b();
        }

        public a(b<T, U, B> bVar) {
            this.f131362b = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.k$b */
    public static final class b<T, U extends Collection<? super T>, B> extends AbstractC34405k<T, U, U> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final Callable<U> f131364a;

        /* renamed from: b */
        public final Callable<? extends InterfaceC34344e0<B>> f131365b;

        /* renamed from: c */
        public InterfaceC34340b f131366c;

        /* renamed from: d */
        public final AtomicReference<InterfaceC34340b> f131367d;

        /* renamed from: e */
        public U f131368e;

        @Override // io.reactivex.internal.observers.AbstractC34405k, io.reactivex.internal.util.InterfaceC34814j
        public /* bridge */ /* synthetic */ void accept(InterfaceC34352g0 interfaceC34352g0, Object obj) {
            accept((InterfaceC34352g0<? super InterfaceC34352g0>) interfaceC34352g0, (InterfaceC34352g0) obj);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            synchronized (this) {
                try {
                    U u11 = this.f131368e;
                    if (u11 == null) {
                        return;
                    }
                    this.f131368e = null;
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
                    U u11 = this.f131368e;
                    if (u11 == null) {
                        return;
                    }
                    u11.add(t11);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public b(InterfaceC34352g0<? super U> interfaceC34352g0, Callable<U> callable, Callable<? extends InterfaceC34344e0<B>> callable2) {
            super(interfaceC34352g0, new MpscLinkedQueue());
            this.f131367d = new AtomicReference<>();
            this.f131364a = callable;
            this.f131365b = callable2;
        }

        /* renamed from: a */
        public void m138354a() {
            DisposableHelper.dispose(this.f131367d);
        }

        public void accept(InterfaceC34352g0<? super U> interfaceC34352g0, U u11) {
            this.downstream.onNext(u11);
        }

        /* renamed from: b */
        public void m138355b() {
            try {
                U u11 = (U) C34394a.m138170g(this.f131364a.call(), "The buffer supplied is null");
                try {
                    InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.f131365b.call(), "The boundary ObservableSource supplied is null");
                    a aVar = new a(this);
                    if (DisposableHelper.replace(this.f131367d, aVar)) {
                        synchronized (this) {
                            try {
                                U u12 = this.f131368e;
                                if (u12 == null) {
                                    return;
                                }
                                this.f131368e = u11;
                                interfaceC34344e0.subscribe(aVar);
                                fastPathEmit(u12, false, this);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    this.cancelled = true;
                    this.f131366c.dispose();
                    this.downstream.onError(th3);
                }
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                dispose();
                this.downstream.onError(th4);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.f131366c.dispose();
            m138354a();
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
            if (DisposableHelper.validate(this.f131366c, interfaceC34340b)) {
                this.f131366c = interfaceC34340b;
                InterfaceC34352g0<? super V> interfaceC34352g0 = this.downstream;
                try {
                    this.f131368e = (U) C34394a.m138170g(this.f131364a.call(), "The buffer supplied is null");
                    try {
                        InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.f131365b.call(), "The boundary ObservableSource supplied is null");
                        a aVar = new a(this);
                        this.f131367d.set(aVar);
                        interfaceC34352g0.onSubscribe(this);
                        if (this.cancelled) {
                            return;
                        }
                        interfaceC34344e0.subscribe(aVar);
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        this.cancelled = true;
                        interfaceC34340b.dispose();
                        EmptyDisposable.error(th2, interfaceC34352g0);
                    }
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    this.cancelled = true;
                    interfaceC34340b.dispose();
                    EmptyDisposable.error(th3, interfaceC34352g0);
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
        this.f131219a.subscribe(new b(new C34851l(interfaceC34352g0), this.f131361c, this.f131360b));
    }

    public C34682k(InterfaceC34344e0<T> interfaceC34344e0, Callable<? extends InterfaceC34344e0<B>> callable, Callable<U> callable2) {
        super(interfaceC34344e0);
        this.f131360b = callable;
        this.f131361c = callable2;
    }
}
