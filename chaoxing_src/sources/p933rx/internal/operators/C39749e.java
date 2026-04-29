package p933rx.internal.operators;

import androidx.camera.view.C0959k;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39924m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39749e {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e$a */
    public static class a<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ CountDownLatch f144527f;

        /* renamed from: g */
        public final /* synthetic */ AtomicReference f144528g;

        /* renamed from: h */
        public final /* synthetic */ AtomicReference f144529h;

        public a(CountDownLatch countDownLatch, AtomicReference atomicReference, AtomicReference atomicReference2) {
            this.f144527f = countDownLatch;
            this.f144528g = atomicReference;
            this.f144529h = atomicReference2;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144527f.countDown();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            C0959k.m1530a(this.f144528g, null, th2);
            this.f144527f.countDown();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144529h.set(t11);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e$b */
    public static class b<T> implements Future<T> {

        /* renamed from: a */
        public volatile boolean f144530a;

        /* renamed from: b */
        public final /* synthetic */ CountDownLatch f144531b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39924m f144532c;

        /* renamed from: d */
        public final /* synthetic */ AtomicReference f144533d;

        /* renamed from: e */
        public final /* synthetic */ AtomicReference f144534e;

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            this.f144531b.await();
            return m161784a();
        }

        public b(CountDownLatch countDownLatch, InterfaceC39924m interfaceC39924m, AtomicReference atomicReference, AtomicReference atomicReference2) {
            this.f144531b = countDownLatch;
            this.f144532c = interfaceC39924m;
            this.f144533d = atomicReference;
            this.f144534e = atomicReference2;
        }

        /* renamed from: a */
        public final T m161784a() throws ExecutionException {
            Throwable th2 = (Throwable) this.f144533d.get();
            if (th2 != null) {
                throw new ExecutionException("Observable onError", th2);
            }
            if (this.f144530a) {
                throw new CancellationException("Subscription unsubscribed");
            }
            return (T) this.f144534e.get();
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z11) {
            if (this.f144531b.getCount() <= 0) {
                return false;
            }
            this.f144530a = true;
            this.f144532c.unsubscribe();
            this.f144531b.countDown();
            return true;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f144530a;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f144531b.getCount() == 0;
        }

        @Override // java.util.concurrent.Future
        public T get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            if (this.f144531b.await(j11, timeUnit)) {
                return m161784a();
            }
            throw new TimeoutException("Timed out after " + timeUnit.toMillis(j11) + "ms waiting for underlying Observable.");
        }
    }

    /* renamed from: a */
    public static <T> Future<T> m161783a(C39625e<? extends T> c39625e) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        return new b(countDownLatch, c39625e.m161190O4().m161348p5(new a(countDownLatch, atomicReference2, atomicReference)), atomicReference2, atomicReference);
    }

    public C39749e() {
        throw new IllegalStateException("No instances!");
    }
}
