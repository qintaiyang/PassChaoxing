package cn.fly.mcl.tcp;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: cn.fly.mcl.tcp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FutureC2814c implements Future<C2816e> {

    /* renamed from: a */
    final CountDownLatch f3338a = new CountDownLatch(1);

    /* renamed from: b */
    final AtomicReference<C2816e> f3339b = new AtomicReference<>();

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C2816e get() throws ExecutionException, InterruptedException {
        this.f3338a.await();
        return this.f3339b.get();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f3338a.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C2816e get(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f3338a.await(j2, timeUnit)) {
            return this.f3339b.get();
        }
        throw new TimeoutException("tcp get msg timeout");
    }

    /* renamed from: a */
    public void m3576a(C2816e c2816e) {
        synchronized (this.f3338a) {
            this.f3339b.set(c2816e);
            this.f3338a.countDown();
        }
    }
}
