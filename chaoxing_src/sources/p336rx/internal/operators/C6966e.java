package p336rx.internal.operators;

import androidx.camera.view.C0764k;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC7141m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6966e {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e$a */
    public static class a<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ CountDownLatch f21303f;

        /* renamed from: g */
        public final /* synthetic */ AtomicReference f21304g;

        /* renamed from: h */
        public final /* synthetic */ AtomicReference f21305h;

        public a(CountDownLatch countDownLatch, AtomicReference atomicReference, AtomicReference atomicReference2) {
            this.f21303f = countDownLatch;
            this.f21304g = atomicReference;
            this.f21305h = atomicReference2;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21303f.countDown();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            C0764k.m594a(this.f21304g, null, th);
            this.f21303f.countDown();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21305h.set(t9);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e$b */
    public static class b<T> implements Future<T> {

        /* renamed from: a */
        public volatile boolean f21306a;

        /* renamed from: b */
        public final /* synthetic */ CountDownLatch f21307b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC7141m f21308c;

        /* renamed from: d */
        public final /* synthetic */ AtomicReference f21309d;

        /* renamed from: e */
        public final /* synthetic */ AtomicReference f21310e;

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            this.f21307b.await();
            return m23338a();
        }

        public b(CountDownLatch countDownLatch, InterfaceC7141m interfaceC7141m, AtomicReference atomicReference, AtomicReference atomicReference2) {
            this.f21307b = countDownLatch;
            this.f21308c = interfaceC7141m;
            this.f21309d = atomicReference;
            this.f21310e = atomicReference2;
        }

        /* renamed from: a */
        public final T m23338a() throws ExecutionException {
            Throwable th = (Throwable) this.f21309d.get();
            if (th != null) {
                throw new ExecutionException("Observable onError", th);
            }
            if (this.f21306a) {
                throw new CancellationException("Subscription unsubscribed");
            }
            return (T) this.f21310e.get();
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z9) {
            if (this.f21307b.getCount() <= 0) {
                return false;
            }
            this.f21306a = true;
            this.f21308c.unsubscribe();
            this.f21307b.countDown();
            return true;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f21306a;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f21307b.getCount() == 0;
        }

        @Override // java.util.concurrent.Future
        public T get(long j9, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            if (this.f21307b.await(j9, timeUnit)) {
                return m23338a();
            }
            throw new TimeoutException("Timed out after " + timeUnit.toMillis(j9) + "ms waiting for underlying Observable.");
        }
    }

    /* renamed from: a */
    public static <T> Future<T> m23337a(C6842e<? extends T> c6842e) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        return new b(countDownLatch, c6842e.m22744O4().m22902p5(new a(countDownLatch, atomicReference2, atomicReference)), atomicReference2, atomicReference);
    }

    public C6966e() {
        throw new IllegalStateException("No instances!");
    }
}
