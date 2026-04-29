package anetwork.channel.unified;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p754m.InterfaceC37585i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FutureC2772f implements Future<InterfaceC37585i> {

    /* renamed from: a */
    public C2779m f2666a;

    /* renamed from: b */
    public boolean f2667b;

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC37585i get() throws ExecutionException, InterruptedException {
        throw new RuntimeException("NOT SUPPORT!");
    }

    /* renamed from: b */
    public InterfaceC37585i m2836b() throws ExecutionException, InterruptedException, TimeoutException {
        throw new RuntimeException("NOT SUPPORT!");
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        if (!this.f2667b) {
            this.f2666a.m2852c();
            this.f2667b = true;
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public /* synthetic */ InterfaceC37585i get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m2836b();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f2667b;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        throw new RuntimeException("NOT SUPPORT!");
    }

    public FutureC2772f(C2779m c2779m) {
        this.f2666a = c2779m;
    }
}
