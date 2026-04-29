package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.queue.C34772a;
import java.util.concurrent.atomic.AtomicInteger;
import r40.InterfaceC39429d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableSequenceEqual<T> extends AbstractC34882z<Boolean> {

    /* renamed from: a */
    public final InterfaceC34344e0<? extends T> f131126a;

    /* renamed from: b */
    public final InterfaceC34344e0<? extends T> f131127b;

    /* renamed from: c */
    public final InterfaceC39429d<? super T, ? super T> f131128c;

    /* renamed from: d */
    public final int f131129d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EqualCoordinator<T> extends AtomicInteger implements InterfaceC34340b {
        private static final long serialVersionUID = -6178010334400373240L;
        volatile boolean cancelled;
        final InterfaceC39429d<? super T, ? super T> comparer;
        final InterfaceC34352g0<? super Boolean> downstream;
        final InterfaceC34344e0<? extends T> first;
        final C34639a<T>[] observers;
        final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
        final InterfaceC34344e0<? extends T> second;

        /* renamed from: v1 */
        T f131130v1;

        /* renamed from: v2 */
        T f131131v2;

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
                C34639a<T>[] c34639aArr = this.observers;
                c34639aArr[0].f131133b.clear();
                c34639aArr[1].f131133b.clear();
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
            C34639a<T>[] c34639aArr = this.observers;
            this.first.subscribe(c34639aArr[0]);
            this.second.subscribe(c34639aArr[1]);
        }

        public EqualCoordinator(InterfaceC34352g0<? super Boolean> interfaceC34352g0, int i11, InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC39429d<? super T, ? super T> interfaceC39429d) {
            this.downstream = interfaceC34352g0;
            this.first = interfaceC34344e0;
            this.second = interfaceC34344e02;
            this.comparer = interfaceC39429d;
            this.observers = new C34639a[]{new C34639a<>(this, 0, i11), new C34639a<>(this, 1, i11)};
        }

        public void drain() {
            boolean z11;
            boolean z12;
            Throwable th2;
            Throwable th3;
            if (getAndIncrement() == 0) {
                C34639a<T>[] c34639aArr = this.observers;
                C34639a<T> c34639a = c34639aArr[0];
                C34772a<T> c34772a = c34639a.f131133b;
                C34639a<T> c34639a2 = c34639aArr[1];
                C34772a<T> c34772a2 = c34639a2.f131133b;
                int iAddAndGet = 1;
                while (!this.cancelled) {
                    boolean z13 = c34639a.f131135d;
                    if (z13 && (th3 = c34639a.f131136e) != null) {
                        cancel(c34772a, c34772a2);
                        this.downstream.onError(th3);
                        return;
                    }
                    boolean z14 = c34639a2.f131135d;
                    if (z14 && (th2 = c34639a2.f131136e) != null) {
                        cancel(c34772a, c34772a2);
                        this.downstream.onError(th2);
                        return;
                    }
                    if (this.f131130v1 == null) {
                        this.f131130v1 = c34772a.poll();
                    }
                    if (this.f131130v1 == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (this.f131131v2 == null) {
                        this.f131131v2 = c34772a2.poll();
                    }
                    T t11 = this.f131131v2;
                    if (t11 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z13 && z14 && z11 && z12) {
                        this.downstream.onNext(Boolean.TRUE);
                        this.downstream.onComplete();
                        return;
                    }
                    if (z13 && z14 && z11 != z12) {
                        cancel(c34772a, c34772a2);
                        this.downstream.onNext(Boolean.FALSE);
                        this.downstream.onComplete();
                        return;
                    }
                    if (!z11 && !z12) {
                        try {
                            if (!this.comparer.test(this.f131130v1, t11)) {
                                cancel(c34772a, c34772a2);
                                this.downstream.onNext(Boolean.FALSE);
                                this.downstream.onComplete();
                                return;
                            }
                            this.f131130v1 = null;
                            this.f131131v2 = null;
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
    /* renamed from: io.reactivex.internal.operators.observable.ObservableSequenceEqual$a */
    public static final class C34639a<T> implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final EqualCoordinator<T> f131132a;

        /* renamed from: b */
        public final C34772a<T> f131133b;

        /* renamed from: c */
        public final int f131134c;

        /* renamed from: d */
        public volatile boolean f131135d;

        /* renamed from: e */
        public Throwable f131136e;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131135d = true;
            this.f131132a.drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131136e = th2;
            this.f131135d = true;
            this.f131132a.drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131133b.offer(t11);
            this.f131132a.drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131132a.setDisposable(interfaceC34340b, this.f131134c);
        }

        public C34639a(EqualCoordinator<T> equalCoordinator, int i11, int i12) {
            this.f131132a = equalCoordinator;
            this.f131134c = i11;
            this.f131133b = new C34772a<>(i12);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super Boolean> interfaceC34352g0) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(interfaceC34352g0, this.f131129d, this.f131126a, this.f131127b, this.f131128c);
        interfaceC34352g0.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe();
    }

    public ObservableSequenceEqual(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC39429d<? super T, ? super T> interfaceC39429d, int i11) {
        this.f131126a = interfaceC34344e0;
        this.f131127b = interfaceC34344e02;
        this.f131128c = interfaceC39429d;
        this.f131129d = i11;
    }
}
