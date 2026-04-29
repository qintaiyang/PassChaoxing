package p933rx.internal.operators;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.Notification;
import p933rx.exceptions.C39630a;
import p933rx.internal.util.C39917j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39754f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f$a */
    public static final class a<T> extends AbstractC39923l<Notification<? extends T>> implements Iterator<T> {

        /* renamed from: i */
        public static final int f144588i = (C39917j.f145561d * 3) / 4;

        /* renamed from: f */
        public final BlockingQueue<Notification<? extends T>> f144589f = new LinkedBlockingQueue();

        /* renamed from: g */
        public Notification<? extends T> f144590g;

        /* renamed from: h */
        public int f144591h;

        @Override // p933rx.InterfaceC39631f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(Notification<? extends T> notification) {
            this.f144589f.offer(notification);
        }

        /* renamed from: K */
        public final Notification<? extends T> m161813K() {
            try {
                Notification<? extends T> notificationPoll = this.f144589f.poll();
                return notificationPoll != null ? notificationPoll : this.f144589f.take();
            } catch (InterruptedException e11) {
                unsubscribe();
                throw C39630a.m161400c(e11);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f144590g == null) {
                this.f144590g = m161813K();
                int i11 = this.f144591h + 1;
                this.f144591h = i11;
                if (i11 >= f144588i) {
                    m162244E(i11);
                    this.f144591h = 0;
                }
            }
            if (this.f144590g.m160867l()) {
                throw C39630a.m161400c(this.f144590g.m160862g());
            }
            return !this.f144590g.m160866k();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144589f.offer(Notification.m160858d(th2));
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(C39917j.f145561d);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator");
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T tM160863h = this.f144590g.m160863h();
                this.f144590g = null;
                return tM160863h;
            }
            throw new NoSuchElementException();
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
        }
    }

    /* renamed from: a */
    public static <T> Iterator<T> m161811a(C39625e<? extends T> c39625e) {
        a aVar = new a();
        c39625e.m161282c3().m161348p5(aVar);
        return aVar;
    }

    public C39754f() {
        throw new IllegalStateException("No instances!");
    }
}
