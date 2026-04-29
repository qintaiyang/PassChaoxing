package p336rx.internal.operators;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.Notification;
import p336rx.exceptions.C6847a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6951b {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b$a */
    public static class a<T> implements Iterable<T> {

        /* renamed from: a */
        public final /* synthetic */ C6842e f21188a;

        public a(C6842e c6842e) {
            this.f21188a = c6842e;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            b bVar = new b();
            this.f21188a.m22836c3().m22902p5(bVar);
            return bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b$b */
    public static final class b<T> extends AbstractC7140l<Notification<? extends T>> implements Iterator<T> {

        /* renamed from: f */
        public final Semaphore f21189f = new Semaphore(0);

        /* renamed from: g */
        public final AtomicReference<Notification<? extends T>> f21190g = new AtomicReference<>();

        /* renamed from: h */
        public Notification<? extends T> f21191h;

        @Override // p336rx.InterfaceC6848f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(Notification<? extends T> notification) {
            if (this.f21190g.getAndSet(notification) == null) {
                this.f21189f.release();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws InterruptedException {
            Notification<? extends T> notification = this.f21191h;
            if (notification != null && notification.m22421l()) {
                throw C6847a.m22954c(this.f21191h.m22416g());
            }
            Notification<? extends T> notification2 = this.f21191h;
            if ((notification2 == null || !notification2.m22420k()) && this.f21191h == null) {
                try {
                    this.f21189f.acquire();
                    Notification<? extends T> andSet = this.f21190g.getAndSet(null);
                    this.f21191h = andSet;
                    if (andSet.m22421l()) {
                        throw C6847a.m22954c(this.f21191h.m22416g());
                    }
                } catch (InterruptedException e10) {
                    unsubscribe();
                    Thread.currentThread().interrupt();
                    this.f21191h = Notification.m22412d(e10);
                    throw C6847a.m22954c(e10);
                }
            }
            return !this.f21191h.m22420k();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext() && this.f21191h.m22422m()) {
                T tM22417h = this.f21191h.m22417h();
                this.f21191h = null;
                return tM22417h;
            }
            throw new NoSuchElementException();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
        }
    }

    /* renamed from: a */
    public static <T> Iterable<T> m23307a(C6842e<? extends T> c6842e) {
        return new a(c6842e);
    }

    public C6951b() {
        throw new IllegalStateException("No instances!");
    }
}
