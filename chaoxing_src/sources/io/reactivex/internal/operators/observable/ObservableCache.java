package io.reactivex.internal.operators.observable;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableCache<T> extends AbstractC34652a<T, T> implements InterfaceC34352g0<T> {

    /* renamed from: k */
    public static final CacheDisposable[] f130968k = new CacheDisposable[0];

    /* renamed from: l */
    public static final CacheDisposable[] f130969l = new CacheDisposable[0];

    /* renamed from: b */
    public final AtomicBoolean f130970b;

    /* renamed from: c */
    public final int f130971c;

    /* renamed from: d */
    public final AtomicReference<CacheDisposable<T>[]> f130972d;

    /* renamed from: e */
    public volatile long f130973e;

    /* renamed from: f */
    public final C34606a<T> f130974f;

    /* renamed from: g */
    public C34606a<T> f130975g;

    /* renamed from: h */
    public int f130976h;

    /* renamed from: i */
    public Throwable f130977i;

    /* renamed from: j */
    public volatile boolean f130978j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CacheDisposable<T> extends AtomicInteger implements InterfaceC34340b {
        private static final long serialVersionUID = 6770240836423125754L;
        volatile boolean disposed;
        final InterfaceC34352g0<? super T> downstream;
        long index;
        C34606a<T> node;
        int offset;
        final ObservableCache<T> parent;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.disposed) {
                return;
            }
            this.disposed = true;
            this.parent.m138296j(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.disposed;
        }

        public CacheDisposable(InterfaceC34352g0<? super T> interfaceC34352g0, ObservableCache<T> observableCache) {
            this.downstream = interfaceC34352g0;
            this.parent = observableCache;
            this.node = observableCache.f130974f;
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        this.f130978j = true;
        for (CacheDisposable<T> cacheDisposable : this.f130972d.getAndSet(f130969l)) {
            m138297k(cacheDisposable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableCache$a */
    public static final class C34606a<T> {

        /* renamed from: a */
        public final T[] f130979a;

        /* renamed from: b */
        public volatile C34606a<T> f130980b;

        public C34606a(int i11) {
            this.f130979a = (T[]) new Object[i11];
        }
    }

    /* renamed from: f */
    public void m138292f(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f130972d.get();
            if (cacheDisposableArr == f130969l) {
                return;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!C0959k.m1530a(this.f130972d, cacheDisposableArr, cacheDisposableArr2));
    }

    /* renamed from: g */
    public long m138293g() {
        return this.f130973e;
    }

    /* renamed from: h */
    public boolean m138294h() {
        return this.f130972d.get().length != 0;
    }

    /* renamed from: i */
    public boolean m138295i() {
        return this.f130970b.get();
    }

    /* renamed from: j */
    public void m138296j(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f130972d.get();
            int length = cacheDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (cacheDisposableArr[i11] == cacheDisposable) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                cacheDisposableArr2 = f130968k;
            } else {
                CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i11);
                System.arraycopy(cacheDisposableArr, i11 + 1, cacheDisposableArr3, i11, (length - i11) - 1);
                cacheDisposableArr2 = cacheDisposableArr3;
            }
        } while (!C0959k.m1530a(this.f130972d, cacheDisposableArr, cacheDisposableArr2));
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        this.f130977i = th2;
        this.f130978j = true;
        for (CacheDisposable<T> cacheDisposable : this.f130972d.getAndSet(f130969l)) {
            m138297k(cacheDisposable);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        int i11 = this.f130976h;
        if (i11 == this.f130971c) {
            C34606a<T> c34606a = new C34606a<>(i11);
            c34606a.f130979a[0] = t11;
            this.f130976h = 1;
            this.f130975g.f130980b = c34606a;
            this.f130975g = c34606a;
        } else {
            this.f130975g.f130979a[i11] = t11;
            this.f130976h = i11 + 1;
        }
        this.f130973e++;
        for (CacheDisposable<T> cacheDisposable : this.f130972d.get()) {
            m138297k(cacheDisposable);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(interfaceC34352g0, this);
        interfaceC34352g0.onSubscribe(cacheDisposable);
        m138292f(cacheDisposable);
        if (this.f130970b.get() || !this.f130970b.compareAndSet(false, true)) {
            m138297k(cacheDisposable);
        } else {
            this.f131219a.subscribe(this);
        }
    }

    public ObservableCache(AbstractC34882z<T> abstractC34882z, int i11) {
        super(abstractC34882z);
        this.f130971c = i11;
        this.f130970b = new AtomicBoolean();
        C34606a<T> c34606a = new C34606a<>(i11);
        this.f130974f = c34606a;
        this.f130975g = c34606a;
        this.f130972d = new AtomicReference<>(f130968k);
    }

    /* renamed from: k */
    public void m138297k(CacheDisposable<T> cacheDisposable) {
        boolean z11;
        if (cacheDisposable.getAndIncrement() == 0) {
            long j11 = cacheDisposable.index;
            int i11 = cacheDisposable.offset;
            C34606a<T> c34606a = cacheDisposable.node;
            InterfaceC34352g0<? super T> interfaceC34352g0 = cacheDisposable.downstream;
            int i12 = this.f130971c;
            int iAddAndGet = 1;
            while (!cacheDisposable.disposed) {
                boolean z12 = this.f130978j;
                if (this.f130973e == j11) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z12 && z11) {
                    cacheDisposable.node = null;
                    Throwable th2 = this.f130977i;
                    if (th2 != null) {
                        interfaceC34352g0.onError(th2);
                        return;
                    } else {
                        interfaceC34352g0.onComplete();
                        return;
                    }
                }
                if (!z11) {
                    if (i11 == i12) {
                        c34606a = c34606a.f130980b;
                        i11 = 0;
                    }
                    interfaceC34352g0.onNext(c34606a.f130979a[i11]);
                    i11++;
                    j11++;
                } else {
                    cacheDisposable.index = j11;
                    cacheDisposable.offset = i11;
                    cacheDisposable.node = c34606a;
                    iAddAndGet = cacheDisposable.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cacheDisposable.node = null;
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
    }
}
