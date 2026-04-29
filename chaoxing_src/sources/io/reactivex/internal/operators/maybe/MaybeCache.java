package io.reactivex.internal.operators.maybe;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeCache<T> extends AbstractC34860q<T> implements InterfaceC34876t<T> {

    /* renamed from: e */
    public static final CacheDisposable[] f130691e = new CacheDisposable[0];

    /* renamed from: f */
    public static final CacheDisposable[] f130692f = new CacheDisposable[0];

    /* renamed from: a */
    public final AtomicReference<InterfaceC34879w<T>> f130693a;

    /* renamed from: b */
    public final AtomicReference<CacheDisposable<T>[]> f130694b = new AtomicReference<>(f130691e);

    /* renamed from: c */
    public T f130695c;

    /* renamed from: d */
    public Throwable f130696d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CacheDisposable<T> extends AtomicReference<MaybeCache<T>> implements InterfaceC34340b {
        private static final long serialVersionUID = -5791853038359966195L;
        final InterfaceC34876t<? super T> downstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            MaybeCache<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m138273d(this);
            }
        }

        public CacheDisposable(InterfaceC34876t<? super T> interfaceC34876t, MaybeCache<T> maybeCache) {
            super(maybeCache);
            this.downstream = interfaceC34876t;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == null) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: b */
    public boolean m138272b(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f130694b.get();
            if (cacheDisposableArr == f130692f) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!C0959k.m1530a(this.f130694b, cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    /* renamed from: d */
    public void m138273d(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f130694b.get();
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
                cacheDisposableArr2 = f130691e;
            } else {
                CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i11);
                System.arraycopy(cacheDisposableArr, i11 + 1, cacheDisposableArr3, i11, (length - i11) - 1);
                cacheDisposableArr2 = cacheDisposableArr3;
            }
        } while (!C0959k.m1530a(this.f130694b, cacheDisposableArr, cacheDisposableArr2));
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onComplete() {
        for (CacheDisposable<T> cacheDisposable : this.f130694b.getAndSet(f130692f)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onComplete();
            }
        }
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onError(Throwable th2) {
        this.f130696d = th2;
        for (CacheDisposable<T> cacheDisposable : this.f130694b.getAndSet(f130692f)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onError(th2);
            }
        }
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onSuccess(T t11) {
        this.f130695c = t11;
        for (CacheDisposable<T> cacheDisposable : this.f130694b.getAndSet(f130692f)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onSuccess(t11);
            }
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(interfaceC34876t, this);
        interfaceC34876t.onSubscribe(cacheDisposable);
        if (m138272b(cacheDisposable)) {
            if (cacheDisposable.isDisposed()) {
                m138273d(cacheDisposable);
                return;
            }
            InterfaceC34879w<T> andSet = this.f130693a.getAndSet(null);
            if (andSet != null) {
                andSet.subscribe(this);
                return;
            }
            return;
        }
        if (cacheDisposable.isDisposed()) {
            return;
        }
        Throwable th2 = this.f130696d;
        if (th2 != null) {
            interfaceC34876t.onError(th2);
            return;
        }
        T t11 = this.f130695c;
        if (t11 != null) {
            interfaceC34876t.onSuccess(t11);
        } else {
            interfaceC34876t.onComplete();
        }
    }

    public MaybeCache(InterfaceC34879w<T> interfaceC34879w) {
        this.f130693a = new AtomicReference<>(interfaceC34879w);
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
    }
}
