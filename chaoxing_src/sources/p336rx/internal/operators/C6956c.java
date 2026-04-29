package p336rx.internal.operators;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6956c {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c$a */
    public static class a<T> implements Iterable<T> {

        /* renamed from: a */
        public final /* synthetic */ Object f21226a;

        /* renamed from: b */
        public final /* synthetic */ C6842e f21227b;

        public a(Object obj, C6842e c6842e) {
            this.f21226a = obj;
            this.f21227b = c6842e;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            b bVar = new b(this.f21226a);
            this.f21227b.m22902p5(bVar);
            return bVar.m23319J();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c$b */
    public static final class b<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public volatile Object f21228f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.c$b$a */
        public class a implements Iterator<T> {

            /* renamed from: a */
            public Object f21229a;

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.f21229a == null) {
                        this.f21229a = b.this.f21228f;
                    }
                    if (NotificationLite.m23146f(this.f21229a)) {
                        throw new NoSuchElementException();
                    }
                    if (NotificationLite.m23147g(this.f21229a)) {
                        throw C6847a.m22954c(NotificationLite.m23144d(this.f21229a));
                    }
                    T t9 = (T) NotificationLite.m23145e(this.f21229a);
                    this.f21229a = null;
                    return t9;
                } catch (Throwable th) {
                    this.f21229a = null;
                    throw th;
                }
            }

            public a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f21229a = b.this.f21228f;
                return !NotificationLite.m23146f(r0);
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        /* renamed from: J */
        public Iterator<T> m23319J() {
            return new a();
        }

        public b(T t9) {
            this.f21228f = NotificationLite.m23150j(t9);
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21228f = NotificationLite.m23142b();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21228f = NotificationLite.m23143c(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21228f = NotificationLite.m23150j(t9);
        }
    }

    /* renamed from: a */
    public static <T> Iterable<T> m23318a(C6842e<? extends T> c6842e, T t9) {
        return new a(t9, c6842e);
    }

    public C6956c() {
        throw new IllegalStateException("No instances!");
    }
}
