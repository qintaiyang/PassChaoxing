package h90;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.internal.operators.C6966e;
import p336rx.internal.util.C7128d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C5995a<T> {

    /* renamed from: a */
    public final C6890i<? extends T> f18694a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h90.a$a */
    public class a extends AbstractC7139k<T> {

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f18695b;

        /* renamed from: c */
        public final /* synthetic */ CountDownLatch f18696c;

        /* renamed from: d */
        public final /* synthetic */ AtomicReference f18697d;

        public a(AtomicReference atomicReference, CountDownLatch countDownLatch, AtomicReference atomicReference2) {
            this.f18695b = atomicReference;
            this.f18696c = countDownLatch;
            this.f18697d = atomicReference2;
        }

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            this.f18695b.set(t9);
            this.f18696c.countDown();
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            this.f18697d.set(th);
            this.f18696c.countDown();
        }
    }

    /* renamed from: a */
    public static <T> C5995a<T> m20177a(C6890i<? extends T> c6890i) {
        return new C5995a<>(c6890i);
    }

    /* renamed from: b */
    public Future<T> m20178b() {
        return C6966e.m23337a(this.f18694a.m23112z0());
    }

    /* renamed from: c */
    public T m20179c() throws InterruptedException {
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        C7128d.m23730a(countDownLatch, this.f18694a.m23085j0(new a(atomicReference, countDownLatch, atomicReference2)));
        Throwable th = (Throwable) atomicReference2.get();
        if (th == null) {
            return (T) atomicReference.get();
        }
        throw C6847a.m22954c(th);
    }

    public C5995a(C6890i<? extends T> c6890i) {
        this.f18694a = c6890i;
    }
}
