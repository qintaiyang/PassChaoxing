package cn.fly.mcl.tcp;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: cn.fly.mcl.tcp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FutureC3413c implements Future<C3415e> {

    /* renamed from: a */
    final CountDownLatch f5287a = new CountDownLatch(1);

    /* renamed from: b */
    final AtomicReference<C3415e> f5288b = new AtomicReference<>();

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3415e get() throws ExecutionException, InterruptedException {
        this.f5287a.await();
        return this.f5288b.get();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f5287a.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3415e get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f5287a.await(j11, timeUnit)) {
            return this.f5288b.get();
        }
        throw new TimeoutException("tcp get msg timeout");
    }

    /* renamed from: a */
    public void m7099a(C3415e c3415e) {
        synchronized (this.f5287a) {
            this.f5288b.set(c3415e);
            this.f5287a.countDown();
        }
    }
}
