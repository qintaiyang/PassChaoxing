package io.reactivex.internal.operators.completable;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableCache extends AbstractC34329a implements InterfaceC34337d {

    /* renamed from: e */
    public static final InnerCompletableCache[] f129935e = new InnerCompletableCache[0];

    /* renamed from: f */
    public static final InnerCompletableCache[] f129936f = new InnerCompletableCache[0];

    /* renamed from: a */
    public final InterfaceC34351g f129937a;

    /* renamed from: b */
    public final AtomicReference<InnerCompletableCache[]> f129938b = new AtomicReference<>(f129935e);

    /* renamed from: c */
    public final AtomicBoolean f129939c = new AtomicBoolean();

    /* renamed from: d */
    public Throwable f129940d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class InnerCompletableCache extends AtomicBoolean implements InterfaceC34340b {
        private static final long serialVersionUID = 8943152917179642732L;
        final InterfaceC34337d downstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (compareAndSet(false, true)) {
                CompletableCache.this.m138185i1(this);
            }
        }

        public InnerCompletableCache(InterfaceC34337d interfaceC34337d) {
            this.downstream = interfaceC34337d;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return get();
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        InnerCompletableCache innerCompletableCache = new InnerCompletableCache(interfaceC34337d);
        interfaceC34337d.onSubscribe(innerCompletableCache);
        if (m138184h1(innerCompletableCache)) {
            if (innerCompletableCache.isDisposed()) {
                m138185i1(innerCompletableCache);
            }
            if (this.f129939c.compareAndSet(false, true)) {
                this.f129937a.mo137903d(this);
                return;
            }
            return;
        }
        Throwable th2 = this.f129940d;
        if (th2 != null) {
            interfaceC34337d.onError(th2);
        } else {
            interfaceC34337d.onComplete();
        }
    }

    /* renamed from: h1 */
    public boolean m138184h1(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        do {
            innerCompletableCacheArr = this.f129938b.get();
            if (innerCompletableCacheArr == f129936f) {
                return false;
            }
            int length = innerCompletableCacheArr.length;
            innerCompletableCacheArr2 = new InnerCompletableCache[length + 1];
            System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr2, 0, length);
            innerCompletableCacheArr2[length] = innerCompletableCache;
        } while (!C0959k.m1530a(this.f129938b, innerCompletableCacheArr, innerCompletableCacheArr2));
        return true;
    }

    /* renamed from: i1 */
    public void m138185i1(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        do {
            innerCompletableCacheArr = this.f129938b.get();
            int length = innerCompletableCacheArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (innerCompletableCacheArr[i11] == innerCompletableCache) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                innerCompletableCacheArr2 = f129935e;
            } else {
                InnerCompletableCache[] innerCompletableCacheArr3 = new InnerCompletableCache[length - 1];
                System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr3, 0, i11);
                System.arraycopy(innerCompletableCacheArr, i11 + 1, innerCompletableCacheArr3, i11, (length - i11) - 1);
                innerCompletableCacheArr2 = innerCompletableCacheArr3;
            }
        } while (!C0959k.m1530a(this.f129938b, innerCompletableCacheArr, innerCompletableCacheArr2));
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onComplete() {
        for (InnerCompletableCache innerCompletableCache : this.f129938b.getAndSet(f129936f)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.downstream.onComplete();
            }
        }
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onError(Throwable th2) {
        this.f129940d = th2;
        for (InnerCompletableCache innerCompletableCache : this.f129938b.getAndSet(f129936f)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.downstream.onError(th2);
            }
        }
    }

    public CompletableCache(InterfaceC34351g interfaceC34351g) {
        this.f129937a = interfaceC34351g;
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
    }
}
