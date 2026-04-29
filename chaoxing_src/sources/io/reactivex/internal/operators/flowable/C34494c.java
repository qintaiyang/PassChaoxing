package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.subscribers.AbstractC34871a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34494c<T> implements Iterable<T> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130390a;

    /* renamed from: b */
    public final T f130391b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.c$a */
    public static final class a<T> extends AbstractC34871a<T> {

        /* renamed from: b */
        public volatile Object f130392b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.flowable.c$a$a, reason: collision with other inner class name */
        public final class C42235a implements Iterator<T> {

            /* renamed from: a */
            public Object f130393a;

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.f130393a == null) {
                        this.f130393a = a.this.f130392b;
                    }
                    if (NotificationLite.isComplete(this.f130393a)) {
                        throw new NoSuchElementException();
                    }
                    if (NotificationLite.isError(this.f130393a)) {
                        throw ExceptionHelper.m138447f(NotificationLite.getError(this.f130393a));
                    }
                    T t11 = (T) NotificationLite.getValue(this.f130393a);
                    this.f130393a = null;
                    return t11;
                } catch (Throwable th2) {
                    this.f130393a = null;
                    throw th2;
                }
            }

            public C42235a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f130393a = a.this.f130392b;
                return !NotificationLite.isComplete(r0);
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        /* renamed from: d */
        public a<T>.C42235a m138251d() {
            return new C42235a();
        }

        public a(T t11) {
            this.f130392b = NotificationLite.next(t11);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130392b = NotificationLite.complete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130392b = NotificationLite.error(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.f130392b = NotificationLite.next(t11);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.f130391b);
        this.f130390a.subscribe((InterfaceC34831o) aVar);
        return aVar.m138251d();
    }

    public C34494c(AbstractC34821j<T> abstractC34821j, T t11) {
        this.f130390a = abstractC34821j;
        this.f130391b = t11;
    }
}
