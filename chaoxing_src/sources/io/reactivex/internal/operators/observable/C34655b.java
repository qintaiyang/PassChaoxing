package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.C34881y;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.AbstractC34843d;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34655b<T> implements Iterable<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131232a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.b$a */
    public static final class a<T> extends AbstractC34843d<C34881y<T>> implements Iterator<T> {

        /* renamed from: b */
        public C34881y<T> f131233b;

        /* renamed from: c */
        public final Semaphore f131234c = new Semaphore(0);

        /* renamed from: d */
        public final AtomicReference<C34881y<T>> f131235d = new AtomicReference<>();

        @Override // io.reactivex.InterfaceC34352g0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(C34881y<T> c34881y) {
            if (this.f131235d.getAndSet(c34881y) == null) {
                this.f131234c.release();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws InterruptedException {
            C34881y<T> c34881y = this.f131233b;
            if (c34881y != null && c34881y.m138804g()) {
                throw ExceptionHelper.m138447f(this.f131233b.m138801d());
            }
            if (this.f131233b == null) {
                try {
                    C34807c.m138461b();
                    this.f131234c.acquire();
                    C34881y<T> andSet = this.f131235d.getAndSet(null);
                    this.f131233b = andSet;
                    if (andSet.m138804g()) {
                        throw ExceptionHelper.m138447f(andSet.m138801d());
                    }
                } catch (InterruptedException e11) {
                    dispose();
                    this.f131233b = C34881y.m138799b(e11);
                    throw ExceptionHelper.m138447f(e11);
                }
            }
            return this.f131233b.m138805h();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T tM138802e = this.f131233b.m138802e();
                this.f131233b = null;
                return tM138802e;
            }
            throw new NoSuchElementException();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            C41128a.m166350Y(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a();
        AbstractC34882z.wrap(this.f131232a).materialize().subscribe(aVar);
        return aVar;
    }

    public C34655b(InterfaceC34344e0<T> interfaceC34344e0) {
        this.f131232a = interfaceC34344e0;
    }
}
