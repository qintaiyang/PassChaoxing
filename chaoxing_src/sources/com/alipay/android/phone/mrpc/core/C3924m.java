package com.alipay.android.phone.mrpc.core;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3924m extends FutureTask<C3932u> {

    /* renamed from: a */
    public final /* synthetic */ CallableC3928q f7821a;

    /* renamed from: b */
    public final /* synthetic */ C3923l f7822b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3924m(C3923l c3923l, Callable callable, CallableC3928q callableC3928q) {
        super(callable);
        this.f7822b = c3923l;
        this.f7821a = callableC3928q;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        C3926o c3926oM8577a = this.f7821a.m8577a();
        if (c3926oM8577a.m8580f() == null) {
            super.done();
            return;
        }
        try {
            get();
            if (!isCancelled() && !c3926oM8577a.m8582h()) {
                return;
            }
            c3926oM8577a.m8581g();
            if (isCancelled() && isDone()) {
                return;
            }
            cancel(false);
        } catch (InterruptedException e10) {
            e10.toString();
        } catch (CancellationException unused) {
            c3926oM8577a.m8581g();
        } catch (ExecutionException e11) {
            if (e11.getCause() == null || !(e11.getCause() instanceof HttpException)) {
                e11.toString();
                return;
            }
            HttpException httpException = (HttpException) e11.getCause();
            httpException.getCode();
            httpException.getMsg();
        } catch (Throwable th) {
            throw new RuntimeException("An error occured while executing http request", th);
        }
    }
}
