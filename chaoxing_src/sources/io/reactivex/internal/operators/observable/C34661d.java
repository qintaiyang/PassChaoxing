package io.reactivex.internal.operators.observable;

import io.reactivex.C34881y;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.AbstractC34843d;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34661d<T> implements Iterable<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131265a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.d$a */
    public static final class a<T> implements Iterator<T> {

        /* renamed from: a */
        public final b<T> f131266a;

        /* renamed from: b */
        public final InterfaceC34344e0<T> f131267b;

        /* renamed from: c */
        public T f131268c;

        /* renamed from: d */
        public boolean f131269d = true;

        /* renamed from: e */
        public boolean f131270e = true;

        /* renamed from: f */
        public Throwable f131271f;

        /* renamed from: g */
        public boolean f131272g;

        /* renamed from: a */
        public final boolean m138346a() {
            if (!this.f131272g) {
                this.f131272g = true;
                this.f131266a.m138348c();
                new C34728z0(this.f131267b).subscribe(this.f131266a);
            }
            try {
                C34881y<T> c34881yM138349d = this.f131266a.m138349d();
                if (c34881yM138349d.m138805h()) {
                    this.f131270e = false;
                    this.f131268c = c34881yM138349d.m138802e();
                    return true;
                }
                this.f131269d = false;
                if (c34881yM138349d.m138803f()) {
                    return false;
                }
                Throwable thM138801d = c34881yM138349d.m138801d();
                this.f131271f = thM138801d;
                throw ExceptionHelper.m138447f(thM138801d);
            } catch (InterruptedException e11) {
                this.f131266a.dispose();
                this.f131271f = e11;
                throw ExceptionHelper.m138447f(e11);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th2 = this.f131271f;
            if (th2 != null) {
                throw ExceptionHelper.m138447f(th2);
            }
            if (this.f131269d) {
                return !this.f131270e || m138346a();
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th2 = this.f131271f;
            if (th2 != null) {
                throw ExceptionHelper.m138447f(th2);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.f131270e = true;
            return this.f131268c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }

        public a(InterfaceC34344e0<T> interfaceC34344e0, b<T> bVar) {
            this.f131267b = interfaceC34344e0;
            this.f131266a = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.d$b */
    public static final class b<T> extends AbstractC34843d<C34881y<T>> {

        /* renamed from: b */
        public final BlockingQueue<C34881y<T>> f131273b = new ArrayBlockingQueue(1);

        /* renamed from: c */
        public final AtomicInteger f131274c = new AtomicInteger();

        @Override // io.reactivex.InterfaceC34352g0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(C34881y<T> c34881y) {
            if (this.f131274c.getAndSet(0) == 1 || !c34881y.m138805h()) {
                while (!this.f131273b.offer(c34881y)) {
                    C34881y<T> c34881yPoll = this.f131273b.poll();
                    if (c34881yPoll != null && !c34881yPoll.m138805h()) {
                        c34881y = c34881yPoll;
                    }
                }
            }
        }

        /* renamed from: c */
        public void m138348c() {
            this.f131274c.set(1);
        }

        /* renamed from: d */
        public C34881y<T> m138349d() throws InterruptedException {
            m138348c();
            C34807c.m138461b();
            return this.f131273b.take();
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
        return new a(this.f131265a, new b());
    }

    public C34661d(InterfaceC34344e0<T> interfaceC34344e0) {
        this.f131265a = interfaceC34344e0;
    }
}
