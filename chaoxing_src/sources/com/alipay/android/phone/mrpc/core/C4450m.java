package com.alipay.android.phone.mrpc.core;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4450m extends FutureTask<C4458u> {

    /* renamed from: a */
    public final /* synthetic */ CallableC4454q f9548a;

    /* renamed from: b */
    public final /* synthetic */ C4449l f9549b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4450m(C4449l c4449l, Callable callable, CallableC4454q callableC4454q) {
        super(callable);
        this.f9549b = c4449l;
        this.f9548a = callableC4454q;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        C4452o c4452oM11859a = this.f9548a.m11859a();
        if (c4452oM11859a.m11862f() == null) {
            super.done();
            return;
        }
        try {
            get();
            if (!isCancelled() && !c4452oM11859a.m11864h()) {
                return;
            }
            c4452oM11859a.m11863g();
            if (isCancelled() && isDone()) {
                return;
            }
            cancel(false);
        } catch (InterruptedException e11) {
            e11.toString();
        } catch (CancellationException unused) {
            c4452oM11859a.m11863g();
        } catch (ExecutionException e12) {
            if (e12.getCause() == null || !(e12.getCause() instanceof HttpException)) {
                e12.toString();
                return;
            }
            HttpException httpException = (HttpException) e12.getCause();
            httpException.getCode();
            httpException.getMsg();
        } catch (Throwable th2) {
            throw new RuntimeException("An error occured while executing http request", th2);
        }
    }
}
