package anetwork.channel.unified;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p271m.InterfaceC6204i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FutureC2577f implements Future<InterfaceC6204i> {

    /* renamed from: a */
    public C2584m f1936a;

    /* renamed from: b */
    public boolean f1937b;

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC6204i get() throws ExecutionException, InterruptedException {
        throw new RuntimeException("NOT SUPPORT!");
    }

    /* renamed from: b */
    public InterfaceC6204i m1900b() throws ExecutionException, InterruptedException, TimeoutException {
        throw new RuntimeException("NOT SUPPORT!");
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z9) {
        if (!this.f1937b) {
            this.f1936a.m1916c();
            this.f1937b = true;
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public /* synthetic */ InterfaceC6204i get(long j9, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m1900b();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f1937b;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        throw new RuntimeException("NOT SUPPORT!");
    }

    public FutureC2577f(C2584m c2584m) {
        this.f1936a = c2584m;
    }
}
