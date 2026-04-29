package p336rx.internal.operators;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.Notification;
import p336rx.exceptions.C6847a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6961d {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d$a */
    public static class a<T> implements Iterable<T> {

        /* renamed from: a */
        public final /* synthetic */ C6842e f21262a;

        public a(C6842e c6842e) {
            this.f21262a = c6842e;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new b(this.f21262a, new c());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d$b */
    public static final class b<T> implements Iterator<T> {

        /* renamed from: a */
        public final c<T> f21263a;

        /* renamed from: b */
        public final C6842e<? extends T> f21264b;

        /* renamed from: c */
        public T f21265c;

        /* renamed from: d */
        public boolean f21266d = true;

        /* renamed from: e */
        public boolean f21267e = true;

        /* renamed from: f */
        public Throwable f21268f;

        /* renamed from: g */
        public boolean f21269g;

        /* renamed from: a */
        public final boolean m23329a() {
            try {
                if (!this.f21269g) {
                    this.f21269g = true;
                    this.f21263a.m23331K(1);
                    this.f21264b.m22836c3().m22902p5(this.f21263a);
                }
                Notification<? extends T> notificationM23332Q = this.f21263a.m23332Q();
                if (notificationM23332Q.m22422m()) {
                    this.f21267e = false;
                    this.f21265c = notificationM23332Q.m22417h();
                    return true;
                }
                this.f21266d = false;
                if (notificationM23332Q.m22420k()) {
                    return false;
                }
                if (!notificationM23332Q.m22421l()) {
                    throw new IllegalStateException("Should not reach here");
                }
                Throwable thM22416g = notificationM23332Q.m22416g();
                this.f21268f = thM22416g;
                throw C6847a.m22954c(thM22416g);
            } catch (InterruptedException e10) {
                this.f21263a.unsubscribe();
                Thread.currentThread().interrupt();
                this.f21268f = e10;
                throw C6847a.m22954c(e10);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f21268f;
            if (th != null) {
                throw C6847a.m22954c(th);
            }
            if (this.f21266d) {
                return !this.f21267e || m23329a();
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th = this.f21268f;
            if (th != null) {
                throw C6847a.m22954c(th);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.f21267e = true;
            return this.f21265c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }

        public b(C6842e<? extends T> c6842e, c<T> cVar) {
            this.f21264b = c6842e;
            this.f21263a = cVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d$c */
    public static final class c<T> extends AbstractC7140l<Notification<? extends T>> {

        /* renamed from: f */
        public final BlockingQueue<Notification<? extends T>> f21270f = new ArrayBlockingQueue(1);

        /* renamed from: g */
        public final AtomicInteger f21271g = new AtomicInteger();

        /* renamed from: Q */
        public Notification<? extends T> m23332Q() throws InterruptedException {
            m23331K(1);
            return this.f21270f.take();
        }

        @Override // p336rx.InterfaceC6848f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(Notification<? extends T> notification) {
            if (this.f21271g.getAndSet(0) == 1 || !notification.m22422m()) {
                while (!this.f21270f.offer(notification)) {
                    Notification<? extends T> notificationPoll = this.f21270f.poll();
                    if (notificationPoll != null && !notificationPoll.m22422m()) {
                        notification = notificationPoll;
                    }
                }
            }
        }

        /* renamed from: K */
        public void m23331K(int i9) {
            this.f21271g.set(i9);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
        }
    }

    /* renamed from: a */
    public static <T> Iterable<T> m23328a(C6842e<? extends T> c6842e) {
        return new a(c6842e);
    }

    public C6961d() {
        throw new IllegalStateException("No instances!");
    }
}
