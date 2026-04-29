package cn.fly.mcl.tcp;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: cn.fly.mcl.tcp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FutureC2897c implements Future<C2899e> {

    /* renamed from: a */
    final CountDownLatch f3580a = new CountDownLatch(1);

    /* renamed from: b */
    final AtomicReference<C2899e> f3581b = new AtomicReference<>();

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C2899e get() throws ExecutionException, InterruptedException {
        this.f3580a.await();
        return this.f3581b.get();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z9) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f3580a.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C2899e get(long j9, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f3580a.await(j9, timeUnit)) {
            return this.f3581b.get();
        }
        throw new TimeoutException("tcp get msg timeout");
    }

    /* renamed from: a */
    public void m3808a(C2899e c2899e) {
        synchronized (this.f3580a) {
            this.f3581b.set(c2899e);
            this.f3580a.countDown();
        }
    }
}
