package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.C34881y;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.subscribers.AbstractC34872b;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34491b<T> implements Iterable<T> {

    /* renamed from: a */
    public final Publisher<? extends T> f130381a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.b$a */
    public static final class a<T> extends AbstractC34872b<C34881y<T>> implements Iterator<T> {

        /* renamed from: b */
        public final Semaphore f130382b = new Semaphore(0);

        /* renamed from: c */
        public final AtomicReference<C34881y<T>> f130383c = new AtomicReference<>();

        /* renamed from: d */
        public C34881y<T> f130384d;

        @Override // org.reactivestreams.Subscriber
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onNext(C34881y<T> c34881y) {
            if (this.f130383c.getAndSet(c34881y) == null) {
                this.f130382b.release();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws InterruptedException {
            C34881y<T> c34881y = this.f130384d;
            if (c34881y != null && c34881y.m138804g()) {
                throw ExceptionHelper.m138447f(this.f130384d.m138801d());
            }
            C34881y<T> c34881y2 = this.f130384d;
            if ((c34881y2 == null || c34881y2.m138805h()) && this.f130384d == null) {
                try {
                    C34807c.m138461b();
                    this.f130382b.acquire();
                    C34881y<T> andSet = this.f130383c.getAndSet(null);
                    this.f130384d = andSet;
                    if (andSet.m138804g()) {
                        throw ExceptionHelper.m138447f(andSet.m138801d());
                    }
                } catch (InterruptedException e11) {
                    dispose();
                    this.f130384d = C34881y.m138799b(e11);
                    throw ExceptionHelper.m138447f(e11);
                }
            }
            return this.f130384d.m138805h();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext() && this.f130384d.m138805h()) {
                T tM138802e = this.f130384d.m138802e();
                this.f130384d = null;
                return tM138802e;
            }
            throw new NoSuchElementException();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            C41128a.m166350Y(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a();
        AbstractC34821j.fromPublisher(this.f130381a).materialize().subscribe((InterfaceC34831o<? super C34881y<T>>) aVar);
        return aVar;
    }

    public C34491b(Publisher<? extends T> publisher) {
        this.f130381a = publisher;
    }
}
