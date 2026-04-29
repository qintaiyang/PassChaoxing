package io.reactivex.internal.operators.single;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleCache<T> extends AbstractC34356i0<T> implements InterfaceC34826l0<T> {

    /* renamed from: f */
    public static final CacheDisposable[] f131736f = new CacheDisposable[0];

    /* renamed from: g */
    public static final CacheDisposable[] f131737g = new CacheDisposable[0];

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T> f131738a;

    /* renamed from: b */
    public final AtomicInteger f131739b = new AtomicInteger();

    /* renamed from: c */
    public final AtomicReference<CacheDisposable<T>[]> f131740c = new AtomicReference<>(f131736f);

    /* renamed from: d */
    public T f131741d;

    /* renamed from: e */
    public Throwable f131742e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CacheDisposable<T> extends AtomicBoolean implements InterfaceC34340b {
        private static final long serialVersionUID = 7514387411091976596L;
        final InterfaceC34826l0<? super T> downstream;
        final SingleCache<T> parent;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.m138378O1(this);
            }
        }

        public CacheDisposable(InterfaceC34826l0<? super T> interfaceC34826l0, SingleCache<T> singleCache) {
            this.downstream = interfaceC34826l0;
            this.parent = singleCache;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return get();
        }
    }

    /* renamed from: N1 */
    public boolean m138377N1(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f131740c.get();
            if (cacheDisposableArr == f131737g) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!C0959k.m1530a(this.f131740c, cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    /* renamed from: O1 */
    public void m138378O1(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f131740c.get();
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
                cacheDisposableArr2 = f131736f;
            } else {
                CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i11);
                System.arraycopy(cacheDisposableArr, i11 + 1, cacheDisposableArr3, i11, (length - i11) - 1);
                cacheDisposableArr2 = cacheDisposableArr3;
            }
        } while (!C0959k.m1530a(this.f131740c, cacheDisposableArr, cacheDisposableArr2));
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(interfaceC34826l0, this);
        interfaceC34826l0.onSubscribe(cacheDisposable);
        if (m138377N1(cacheDisposable)) {
            if (cacheDisposable.isDisposed()) {
                m138378O1(cacheDisposable);
            }
            if (this.f131739b.getAndIncrement() == 0) {
                this.f131738a.mo138075d(this);
                return;
            }
            return;
        }
        Throwable th2 = this.f131742e;
        if (th2 != null) {
            interfaceC34826l0.onError(th2);
        } else {
            interfaceC34826l0.onSuccess(this.f131741d);
        }
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onError(Throwable th2) {
        this.f131742e = th2;
        for (CacheDisposable<T> cacheDisposable : this.f131740c.getAndSet(f131737g)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onError(th2);
            }
        }
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSuccess(T t11) {
        this.f131741d = t11;
        for (CacheDisposable<T> cacheDisposable : this.f131740c.getAndSet(f131737g)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onSuccess(t11);
            }
        }
    }

    public SingleCache(InterfaceC34832o0<? extends T> interfaceC34832o0) {
        this.f131738a = interfaceC34832o0;
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
    }
}
