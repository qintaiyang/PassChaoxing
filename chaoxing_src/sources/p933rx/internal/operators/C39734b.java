package p933rx.internal.operators;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.Notification;
import p933rx.exceptions.C39630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39734b {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b$a */
    public static class a<T> implements Iterable<T> {

        /* renamed from: a */
        public final /* synthetic */ C39625e f144412a;

        public a(C39625e c39625e) {
            this.f144412a = c39625e;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            b bVar = new b();
            this.f144412a.m161282c3().m161348p5(bVar);
            return bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b$b */
    public static final class b<T> extends AbstractC39923l<Notification<? extends T>> implements Iterator<T> {

        /* renamed from: f */
        public final Semaphore f144413f = new Semaphore(0);

        /* renamed from: g */
        public final AtomicReference<Notification<? extends T>> f144414g = new AtomicReference<>();

        /* renamed from: h */
        public Notification<? extends T> f144415h;

        @Override // p933rx.InterfaceC39631f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(Notification<? extends T> notification) {
            if (this.f144414g.getAndSet(notification) == null) {
                this.f144413f.release();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws InterruptedException {
            Notification<? extends T> notification = this.f144415h;
            if (notification != null && notification.m160867l()) {
                throw C39630a.m161400c(this.f144415h.m160862g());
            }
            Notification<? extends T> notification2 = this.f144415h;
            if ((notification2 == null || !notification2.m160866k()) && this.f144415h == null) {
                try {
                    this.f144413f.acquire();
                    Notification<? extends T> andSet = this.f144414g.getAndSet(null);
                    this.f144415h = andSet;
                    if (andSet.m160867l()) {
                        throw C39630a.m161400c(this.f144415h.m160862g());
                    }
                } catch (InterruptedException e11) {
                    unsubscribe();
                    Thread.currentThread().interrupt();
                    this.f144415h = Notification.m160858d(e11);
                    throw C39630a.m161400c(e11);
                }
            }
            return !this.f144415h.m160866k();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext() && this.f144415h.m160868m()) {
                T tM160863h = this.f144415h.m160863h();
                this.f144415h = null;
                return tM160863h;
            }
            throw new NoSuchElementException();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
        }
    }

    /* renamed from: a */
    public static <T> Iterable<T> m161753a(C39625e<? extends T> c39625e) {
        return new a(c39625e);
    }

    public C39734b() {
        throw new IllegalStateException("No instances!");
    }
}
