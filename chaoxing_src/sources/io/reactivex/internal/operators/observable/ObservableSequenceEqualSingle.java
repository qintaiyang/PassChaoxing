package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.queue.C34772a;
import java.util.concurrent.atomic.AtomicInteger;
import r40.InterfaceC39429d;
import t40.InterfaceC40180d;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableSequenceEqualSingle<T> extends AbstractC34356i0<Boolean> implements InterfaceC40180d<Boolean> {

    /* renamed from: a */
    public final InterfaceC34344e0<? extends T> f131137a;

    /* renamed from: b */
    public final InterfaceC34344e0<? extends T> f131138b;

    /* renamed from: c */
    public final InterfaceC39429d<? super T, ? super T> f131139c;

    /* renamed from: d */
    public final int f131140d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EqualCoordinator<T> extends AtomicInteger implements InterfaceC34340b {
        private static final long serialVersionUID = -6178010334400373240L;
        volatile boolean cancelled;
        final InterfaceC39429d<? super T, ? super T> comparer;
        final InterfaceC34826l0<? super Boolean> downstream;
        final InterfaceC34344e0<? extends T> first;
        final C34640a<T>[] observers;
        final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
        final InterfaceC34344e0<? extends T> second;

        /* renamed from: v1 */
        T f131141v1;

        /* renamed from: v2 */
        T f131142v2;

        public void cancel(C34772a<T> c34772a, C34772a<T> c34772a2) {
            this.cancelled = true;
            c34772a.clear();
            c34772a2.clear();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.resources.dispose();
            if (getAndIncrement() == 0) {
                C34640a<T>[] c34640aArr = this.observers;
                c34640aArr[0].f131144b.clear();
                c34640aArr[1].f131144b.clear();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public boolean setDisposable(InterfaceC34340b interfaceC34340b, int i11) {
            return this.resources.setResource(i11, interfaceC34340b);
        }

        public void subscribe() {
            C34640a<T>[] c34640aArr = this.observers;
            this.first.subscribe(c34640aArr[0]);
            this.second.subscribe(c34640aArr[1]);
        }

        public EqualCoordinator(InterfaceC34826l0<? super Boolean> interfaceC34826l0, int i11, InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC39429d<? super T, ? super T> interfaceC39429d) {
            this.downstream = interfaceC34826l0;
            this.first = interfaceC34344e0;
            this.second = interfaceC34344e02;
            this.comparer = interfaceC39429d;
            this.observers = new C34640a[]{new C34640a<>(this, 0, i11), new C34640a<>(this, 1, i11)};
        }

        public void drain() {
            boolean z11;
            boolean z12;
            Throwable th2;
            Throwable th3;
            if (getAndIncrement() == 0) {
                C34640a<T>[] c34640aArr = this.observers;
                C34640a<T> c34640a = c34640aArr[0];
                C34772a<T> c34772a = c34640a.f131144b;
                C34640a<T> c34640a2 = c34640aArr[1];
                C34772a<T> c34772a2 = c34640a2.f131144b;
                int iAddAndGet = 1;
                while (!this.cancelled) {
                    boolean z13 = c34640a.f131146d;
                    if (z13 && (th3 = c34640a.f131147e) != null) {
                        cancel(c34772a, c34772a2);
                        this.downstream.onError(th3);
                        return;
                    }
                    boolean z14 = c34640a2.f131146d;
                    if (z14 && (th2 = c34640a2.f131147e) != null) {
                        cancel(c34772a, c34772a2);
                        this.downstream.onError(th2);
                        return;
                    }
                    if (this.f131141v1 == null) {
                        this.f131141v1 = c34772a.poll();
                    }
                    if (this.f131141v1 == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (this.f131142v2 == null) {
                        this.f131142v2 = c34772a2.poll();
                    }
                    T t11 = this.f131142v2;
                    if (t11 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z13 && z14 && z11 && z12) {
                        this.downstream.onSuccess(Boolean.TRUE);
                        return;
                    }
                    if (z13 && z14 && z11 != z12) {
                        cancel(c34772a, c34772a2);
                        this.downstream.onSuccess(Boolean.FALSE);
                        return;
                    }
                    if (!z11 && !z12) {
                        try {
                            if (!this.comparer.test(this.f131141v1, t11)) {
                                cancel(c34772a, c34772a2);
                                this.downstream.onSuccess(Boolean.FALSE);
                                return;
                            } else {
                                this.f131141v1 = null;
                                this.f131142v2 = null;
                            }
                        } catch (Throwable th4) {
                            C34348a.m137958b(th4);
                            cancel(c34772a, c34772a2);
                            this.downstream.onError(th4);
                            return;
                        }
                    }
                    if (z11 || z12) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                }
                c34772a.clear();
                c34772a2.clear();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$a */
    public static final class C34640a<T> implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final EqualCoordinator<T> f131143a;

        /* renamed from: b */
        public final C34772a<T> f131144b;

        /* renamed from: c */
        public final int f131145c;

        /* renamed from: d */
        public volatile boolean f131146d;

        /* renamed from: e */
        public Throwable f131147e;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131146d = true;
            this.f131143a.drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131147e = th2;
            this.f131146d = true;
            this.f131143a.drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131144b.offer(t11);
            this.f131143a.drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131143a.setDisposable(interfaceC34340b, this.f131145c);
        }

        public C34640a(EqualCoordinator<T> equalCoordinator, int i11, int i12) {
            this.f131143a = equalCoordinator;
            this.f131145c = i11;
            this.f131144b = new C34772a<>(i12);
        }
    }

    @Override // t40.InterfaceC40180d
    /* renamed from: a */
    public AbstractC34882z<Boolean> mo138299a() {
        return C41128a.m166343R(new ObservableSequenceEqual(this.f131137a, this.f131138b, this.f131139c, this.f131140d));
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(interfaceC34826l0, this.f131140d, this.f131137a, this.f131138b, this.f131139c);
        interfaceC34826l0.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe();
    }

    public ObservableSequenceEqualSingle(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC39429d<? super T, ? super T> interfaceC39429d, int i11) {
        this.f131137a = interfaceC34344e0;
        this.f131138b = interfaceC34344e02;
        this.f131139c = interfaceC39429d;
        this.f131140d = i11;
    }
}
