package p933rx.internal.operators;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.Notification;
import p933rx.exceptions.C39630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39744d {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d$a */
    public static class a<T> implements Iterable<T> {

        /* renamed from: a */
        public final /* synthetic */ C39625e f144486a;

        public a(C39625e c39625e) {
            this.f144486a = c39625e;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new b(this.f144486a, new c());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d$b */
    public static final class b<T> implements Iterator<T> {

        /* renamed from: a */
        public final c<T> f144487a;

        /* renamed from: b */
        public final C39625e<? extends T> f144488b;

        /* renamed from: c */
        public T f144489c;

        /* renamed from: d */
        public boolean f144490d = true;

        /* renamed from: e */
        public boolean f144491e = true;

        /* renamed from: f */
        public Throwable f144492f;

        /* renamed from: g */
        public boolean f144493g;

        /* renamed from: a */
        public final boolean m161775a() {
            try {
                if (!this.f144493g) {
                    this.f144493g = true;
                    this.f144487a.m161777K(1);
                    this.f144488b.m161282c3().m161348p5(this.f144487a);
                }
                Notification<? extends T> notificationM161778Q = this.f144487a.m161778Q();
                if (notificationM161778Q.m160868m()) {
                    this.f144491e = false;
                    this.f144489c = notificationM161778Q.m160863h();
                    return true;
                }
                this.f144490d = false;
                if (notificationM161778Q.m160866k()) {
                    return false;
                }
                if (!notificationM161778Q.m160867l()) {
                    throw new IllegalStateException("Should not reach here");
                }
                Throwable thM160862g = notificationM161778Q.m160862g();
                this.f144492f = thM160862g;
                throw C39630a.m161400c(thM160862g);
            } catch (InterruptedException e11) {
                this.f144487a.unsubscribe();
                Thread.currentThread().interrupt();
                this.f144492f = e11;
                throw C39630a.m161400c(e11);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th2 = this.f144492f;
            if (th2 != null) {
                throw C39630a.m161400c(th2);
            }
            if (this.f144490d) {
                return !this.f144491e || m161775a();
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th2 = this.f144492f;
            if (th2 != null) {
                throw C39630a.m161400c(th2);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.f144491e = true;
            return this.f144489c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }

        public b(C39625e<? extends T> c39625e, c<T> cVar) {
            this.f144488b = c39625e;
            this.f144487a = cVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d$c */
    public static final class c<T> extends AbstractC39923l<Notification<? extends T>> {

        /* renamed from: f */
        public final BlockingQueue<Notification<? extends T>> f144494f = new ArrayBlockingQueue(1);

        /* renamed from: g */
        public final AtomicInteger f144495g = new AtomicInteger();

        /* renamed from: Q */
        public Notification<? extends T> m161778Q() throws InterruptedException {
            m161777K(1);
            return this.f144494f.take();
        }

        @Override // p933rx.InterfaceC39631f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(Notification<? extends T> notification) {
            if (this.f144495g.getAndSet(0) == 1 || !notification.m160868m()) {
                while (!this.f144494f.offer(notification)) {
                    Notification<? extends T> notificationPoll = this.f144494f.poll();
                    if (notificationPoll != null && !notificationPoll.m160868m()) {
                        notification = notificationPoll;
                    }
                }
            }
        }

        /* renamed from: K */
        public void m161777K(int i11) {
            this.f144495g.set(i11);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
        }
    }

    /* renamed from: a */
    public static <T> Iterable<T> m161774a(C39625e<? extends T> c39625e) {
        return new a(c39625e);
    }

    public C39744d() {
        throw new IllegalStateException("No instances!");
    }
}
