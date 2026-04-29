package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.C34881y;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.subscribers.AbstractC34872b;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34497d<T> implements Iterable<T> {

    /* renamed from: a */
    public final Publisher<? extends T> f130403a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.d$a */
    public static final class a<T> implements Iterator<T> {

        /* renamed from: a */
        public final b<T> f130404a;

        /* renamed from: b */
        public final Publisher<? extends T> f130405b;

        /* renamed from: c */
        public T f130406c;

        /* renamed from: d */
        public boolean f130407d = true;

        /* renamed from: e */
        public boolean f130408e = true;

        /* renamed from: f */
        public Throwable f130409f;

        /* renamed from: g */
        public boolean f130410g;

        /* renamed from: a */
        public final boolean m138252a() {
            try {
                if (!this.f130410g) {
                    this.f130410g = true;
                    this.f130404a.m138254e();
                    AbstractC34821j.fromPublisher(this.f130405b).materialize().subscribe((InterfaceC34831o<? super C34881y<T>>) this.f130404a);
                }
                C34881y<T> c34881yM138255f = this.f130404a.m138255f();
                if (c34881yM138255f.m138805h()) {
                    this.f130408e = false;
                    this.f130406c = c34881yM138255f.m138802e();
                    return true;
                }
                this.f130407d = false;
                if (c34881yM138255f.m138803f()) {
                    return false;
                }
                if (!c34881yM138255f.m138804g()) {
                    throw new IllegalStateException("Should not reach here");
                }
                Throwable thM138801d = c34881yM138255f.m138801d();
                this.f130409f = thM138801d;
                throw ExceptionHelper.m138447f(thM138801d);
            } catch (InterruptedException e11) {
                this.f130404a.dispose();
                this.f130409f = e11;
                throw ExceptionHelper.m138447f(e11);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th2 = this.f130409f;
            if (th2 != null) {
                throw ExceptionHelper.m138447f(th2);
            }
            if (this.f130407d) {
                return !this.f130408e || m138252a();
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th2 = this.f130409f;
            if (th2 != null) {
                throw ExceptionHelper.m138447f(th2);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.f130408e = true;
            return this.f130406c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }

        public a(Publisher<? extends T> publisher, b<T> bVar) {
            this.f130405b = publisher;
            this.f130404a = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.d$b */
    public static final class b<T> extends AbstractC34872b<C34881y<T>> {

        /* renamed from: b */
        public final BlockingQueue<C34881y<T>> f130411b = new ArrayBlockingQueue(1);

        /* renamed from: c */
        public final AtomicInteger f130412c = new AtomicInteger();

        @Override // org.reactivestreams.Subscriber
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onNext(C34881y<T> c34881y) {
            if (this.f130412c.getAndSet(0) == 1 || !c34881y.m138805h()) {
                while (!this.f130411b.offer(c34881y)) {
                    C34881y<T> c34881yPoll = this.f130411b.poll();
                    if (c34881yPoll != null && !c34881yPoll.m138805h()) {
                        c34881y = c34881yPoll;
                    }
                }
            }
        }

        /* renamed from: e */
        public void m138254e() {
            this.f130412c.set(1);
        }

        /* renamed from: f */
        public C34881y<T> m138255f() throws InterruptedException {
            m138254e();
            C34807c.m138461b();
            return this.f130411b.take();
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
        return new a(this.f130403a, new b());
    }

    public C34497d(Publisher<? extends T> publisher) {
        this.f130403a = publisher;
    }
}
