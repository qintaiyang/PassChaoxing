package anetwork.channel.unified;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p050m.InterfaceC2892i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FutureC2576f implements Future<InterfaceC2892i> {

    /* renamed from: a */
    public C2583m f1936a;

    /* renamed from: b */
    public boolean f1937b;

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC2892i get() throws ExecutionException, InterruptedException {
        throw new RuntimeException("NOT SUPPORT!");
    }

    /* renamed from: b */
    public InterfaceC2892i m1900b() throws ExecutionException, InterruptedException, TimeoutException {
        throw new RuntimeException("NOT SUPPORT!");
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        if (!this.f1937b) {
            this.f1936a.m1916c();
            this.f1937b = true;
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public /* synthetic */ InterfaceC2892i get(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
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

    public FutureC2576f(C2583m c2583m) {
        this.f1936a = c2583m;
    }
}
