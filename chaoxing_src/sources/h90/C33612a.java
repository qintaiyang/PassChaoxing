package h90;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.internal.operators.C39749e;
import p933rx.internal.util.C39911d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C33612a<T> {

    /* renamed from: a */
    public final C39673i<? extends T> f128403a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h90.a$a */
    public class a extends AbstractC39922k<T> {

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f128404b;

        /* renamed from: c */
        public final /* synthetic */ CountDownLatch f128405c;

        /* renamed from: d */
        public final /* synthetic */ AtomicReference f128406d;

        public a(AtomicReference atomicReference, CountDownLatch countDownLatch, AtomicReference atomicReference2) {
            this.f128404b = atomicReference;
            this.f128405c = countDownLatch;
            this.f128406d = atomicReference2;
        }

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            this.f128404b.set(t11);
            this.f128405c.countDown();
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            this.f128406d.set(th2);
            this.f128405c.countDown();
        }
    }

    /* renamed from: a */
    public static <T> C33612a<T> m135902a(C39673i<? extends T> c39673i) {
        return new C33612a<>(c39673i);
    }

    /* renamed from: b */
    public Future<T> m135903b() {
        return C39749e.m161783a(this.f128403a.m161558z0());
    }

    /* renamed from: c */
    public T m135904c() throws InterruptedException {
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        C39911d.m162176a(countDownLatch, this.f128403a.m161531j0(new a(atomicReference, countDownLatch, atomicReference2)));
        Throwable th2 = (Throwable) atomicReference2.get();
        if (th2 == null) {
            return (T) atomicReference.get();
        }
        throw C39630a.m161400c(th2);
    }

    public C33612a(C39673i<? extends T> c39673i) {
        this.f128403a = c39673i;
    }
}
