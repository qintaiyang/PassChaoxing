package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import u40.AbstractC40441b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableGroupBy<T, K, V> extends AbstractC34652a<T, AbstractC40441b<K, V>> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends K> f131024b;

    /* renamed from: c */
    public final InterfaceC39440o<? super T, ? extends V> f131025c;

    /* renamed from: d */
    public final int f131026d;

    /* renamed from: e */
    public final boolean f131027e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class GroupByObserver<T, K, V> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        static final Object NULL_KEY = new Object();
        private static final long serialVersionUID = -3688291656102519502L;
        final int bufferSize;
        final boolean delayError;
        final InterfaceC34352g0<? super AbstractC40441b<K, V>> downstream;
        final InterfaceC39440o<? super T, ? extends K> keySelector;
        InterfaceC34340b upstream;
        final InterfaceC39440o<? super T, ? extends V> valueSelector;
        final AtomicBoolean cancelled = new AtomicBoolean();
        final Map<Object, C34608a<K, V>> groups = new ConcurrentHashMap();

        public void cancel(K k11) {
            if (k11 == null) {
                k11 = (K) NULL_KEY;
            }
            this.groups.remove(k11);
            if (decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled.get();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            ArrayList arrayList = new ArrayList(this.groups.values());
            this.groups.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C34608a) it.next()).onComplete();
            }
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            ArrayList arrayList = new ArrayList(this.groups.values());
            this.groups.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C34608a) it.next()).onError(th2);
            }
            this.downstream.onError(th2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [java.util.Map, java.util.Map<java.lang.Object, io.reactivex.internal.operators.observable.ObservableGroupBy$a<K, V>>] */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v3, types: [io.reactivex.internal.operators.observable.ObservableGroupBy$a] */
        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            try {
                K kApply = this.keySelector.apply(t11);
                Object obj = kApply != null ? kApply : NULL_KEY;
                C34608a<K, V> c34608a = this.groups.get(obj);
                ?? r22 = c34608a;
                if (c34608a == false) {
                    if (this.cancelled.get()) {
                        return;
                    }
                    Object objM138300g = C34608a.m138300g(kApply, this.bufferSize, this, this.delayError);
                    this.groups.put(obj, objM138300g);
                    getAndIncrement();
                    this.downstream.onNext(objM138300g);
                    r22 = objM138300g;
                }
                try {
                    r22.onNext(C34394a.m138170g(this.valueSelector.apply(t11), "The value supplied is null"));
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.upstream.dispose();
                    onError(th2);
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.upstream.dispose();
                onError(th3);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public GroupByObserver(InterfaceC34352g0<? super AbstractC40441b<K, V>> interfaceC34352g0, InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, int i11, boolean z11) {
            this.downstream = interfaceC34352g0;
            this.keySelector = interfaceC39440o;
            this.valueSelector = interfaceC39440o2;
            this.bufferSize = i11;
            this.delayError = z11;
            lazySet(1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class State<T, K> extends AtomicInteger implements InterfaceC34340b, InterfaceC34344e0<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final K key;
        final GroupByObserver<?, K, T> parent;
        final C34772a<T> queue;
        final AtomicBoolean cancelled = new AtomicBoolean();
        final AtomicBoolean once = new AtomicBoolean();
        final AtomicReference<InterfaceC34352g0<? super T>> actual = new AtomicReference<>();

        public void onComplete() {
            this.done = true;
            drain();
        }

        public boolean checkTerminated(boolean z11, boolean z12, InterfaceC34352g0<? super T> interfaceC34352g0, boolean z13) {
            if (this.cancelled.get()) {
                this.queue.clear();
                this.parent.cancel(this.key);
                this.actual.lazySet(null);
                return true;
            }
            if (!z11) {
                return false;
            }
            if (z13) {
                if (!z12) {
                    return false;
                }
                Throwable th2 = this.error;
                this.actual.lazySet(null);
                if (th2 != null) {
                    interfaceC34352g0.onError(th2);
                } else {
                    interfaceC34352g0.onComplete();
                }
                return true;
            }
            Throwable th3 = this.error;
            if (th3 != null) {
                this.queue.clear();
                this.actual.lazySet(null);
                interfaceC34352g0.onError(th3);
                return true;
            }
            if (!z12) {
                return false;
            }
            this.actual.lazySet(null);
            interfaceC34352g0.onComplete();
            return true;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.actual.lazySet(null);
                this.parent.cancel(this.key);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled.get();
        }

        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            drain();
        }

        public void onNext(T t11) {
            this.queue.offer(t11);
            drain();
        }

        @Override // io.reactivex.InterfaceC34344e0
        public void subscribe(InterfaceC34352g0<? super T> interfaceC34352g0) {
            if (!this.once.compareAndSet(false, true)) {
                EmptyDisposable.error(new IllegalStateException("Only one Observer allowed!"), interfaceC34352g0);
                return;
            }
            interfaceC34352g0.onSubscribe(this);
            this.actual.lazySet(interfaceC34352g0);
            if (this.cancelled.get()) {
                this.actual.lazySet(null);
            } else {
                drain();
            }
        }

        public State(int i11, GroupByObserver<?, K, T> groupByObserver, K k11, boolean z11) {
            this.queue = new C34772a<>(i11);
            this.parent = groupByObserver;
            this.key = k11;
            this.delayError = z11;
        }

        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                C34772a<T> c34772a = this.queue;
                boolean z12 = this.delayError;
                InterfaceC34352g0<? super T> interfaceC34352g0 = this.actual.get();
                int iAddAndGet = 1;
                while (true) {
                    if (interfaceC34352g0 != null) {
                        while (true) {
                            boolean z13 = this.done;
                            T tPoll = c34772a.poll();
                            if (tPoll == null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (!checkTerminated(z13, z11, interfaceC34352g0, z12)) {
                                if (z11) {
                                    break;
                                } else {
                                    interfaceC34352g0.onNext(tPoll);
                                }
                            } else {
                                return;
                            }
                        }
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                    if (interfaceC34352g0 == null) {
                        interfaceC34352g0 = this.actual.get();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableGroupBy$a */
    public static final class C34608a<K, T> extends AbstractC40441b<K, T> {

        /* renamed from: b */
        public final State<T, K> f131028b;

        /* renamed from: g */
        public static <T, K> C34608a<K, T> m138300g(K k11, int i11, GroupByObserver<?, K, T> groupByObserver, boolean z11) {
            return new C34608a<>(k11, new State(i11, groupByObserver, k11, z11));
        }

        public void onComplete() {
            this.f131028b.onComplete();
        }

        public void onError(Throwable th2) {
            this.f131028b.onError(th2);
        }

        public void onNext(T t11) {
            this.f131028b.onNext(t11);
        }

        @Override // io.reactivex.AbstractC34882z
        public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.f131028b.subscribe(interfaceC34352g0);
        }

        public C34608a(K k11, State<T, K> state) {
            super(k11);
            this.f131028b = state;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super AbstractC40441b<K, V>> interfaceC34352g0) {
        this.f131219a.subscribe(new GroupByObserver(interfaceC34352g0, this.f131024b, this.f131025c, this.f131026d, this.f131027e));
    }

    public ObservableGroupBy(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, int i11, boolean z11) {
        super(interfaceC34344e0);
        this.f131024b = interfaceC39440o;
        this.f131025c = interfaceC39440o2;
        this.f131026d = i11;
        this.f131027e = z11;
    }
}
