package p933rx.internal.operators;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39739c {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c$a */
    public static class a<T> implements Iterable<T> {

        /* renamed from: a */
        public final /* synthetic */ Object f144450a;

        /* renamed from: b */
        public final /* synthetic */ C39625e f144451b;

        public a(Object obj, C39625e c39625e) {
            this.f144450a = obj;
            this.f144451b = c39625e;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            b bVar = new b(this.f144450a);
            this.f144451b.m161348p5(bVar);
            return bVar.m161765J();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c$b */
    public static final class b<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public volatile Object f144452f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.c$b$a */
        public class a implements Iterator<T> {

            /* renamed from: a */
            public Object f144453a;

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.f144453a == null) {
                        this.f144453a = b.this.f144452f;
                    }
                    if (NotificationLite.m161592f(this.f144453a)) {
                        throw new NoSuchElementException();
                    }
                    if (NotificationLite.m161593g(this.f144453a)) {
                        throw C39630a.m161400c(NotificationLite.m161590d(this.f144453a));
                    }
                    T t11 = (T) NotificationLite.m161591e(this.f144453a);
                    this.f144453a = null;
                    return t11;
                } catch (Throwable th2) {
                    this.f144453a = null;
                    throw th2;
                }
            }

            public a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f144453a = b.this.f144452f;
                return !NotificationLite.m161592f(r0);
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        /* renamed from: J */
        public Iterator<T> m161765J() {
            return new a();
        }

        public b(T t11) {
            this.f144452f = NotificationLite.m161596j(t11);
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144452f = NotificationLite.m161588b();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144452f = NotificationLite.m161589c(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144452f = NotificationLite.m161596j(t11);
        }
    }

    /* renamed from: a */
    public static <T> Iterable<T> m161764a(C39625e<? extends T> c39625e, T t11) {
        return new a(t11, c39625e);
    }

    public C39739c() {
        throw new IllegalStateException("No instances!");
    }
}
