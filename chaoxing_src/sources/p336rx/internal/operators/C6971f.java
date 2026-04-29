package p336rx.internal.operators;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.Notification;
import p336rx.exceptions.C6847a;
import p336rx.internal.util.C7134j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6971f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f$a */
    public static final class a<T> extends AbstractC7140l<Notification<? extends T>> implements Iterator<T> {

        /* renamed from: i */
        public static final int f21364i = (C7134j.f22337d * 3) / 4;

        /* renamed from: f */
        public final BlockingQueue<Notification<? extends T>> f21365f = new LinkedBlockingQueue();

        /* renamed from: g */
        public Notification<? extends T> f21366g;

        /* renamed from: h */
        public int f21367h;

        @Override // p336rx.InterfaceC6848f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(Notification<? extends T> notification) {
            this.f21365f.offer(notification);
        }

        /* renamed from: K */
        public final Notification<? extends T> m23367K() {
            try {
                Notification<? extends T> notificationPoll = this.f21365f.poll();
                return notificationPoll != null ? notificationPoll : this.f21365f.take();
            } catch (InterruptedException e10) {
                unsubscribe();
                throw C6847a.m22954c(e10);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f21366g == null) {
                this.f21366g = m23367K();
                int i9 = this.f21367h + 1;
                this.f21367h = i9;
                if (i9 >= f21364i) {
                    m23798E(i9);
                    this.f21367h = 0;
                }
            }
            if (this.f21366g.m22421l()) {
                throw C6847a.m22954c(this.f21366g.m22416g());
            }
            return !this.f21366g.m22420k();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21365f.offer(Notification.m22412d(th));
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(C7134j.f22337d);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator");
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T tM22417h = this.f21366g.m22417h();
                this.f21366g = null;
                return tM22417h;
            }
            throw new NoSuchElementException();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
        }
    }

    /* renamed from: a */
    public static <T> Iterator<T> m23365a(C6842e<? extends T> c6842e) {
        a aVar = new a();
        c6842e.m22836c3().m22902p5(aVar);
        return aVar;
    }

    public C6971f() {
        throw new IllegalStateException("No instances!");
    }
}
