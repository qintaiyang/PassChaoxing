package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4449l implements InterfaceC4436ab {

    /* renamed from: b */
    public static C4449l f9539b;

    /* renamed from: i */
    public static final ThreadFactory f9540i = new ThreadFactoryC4451n();

    /* renamed from: a */
    public Context f9541a;

    /* renamed from: c */
    public ThreadPoolExecutor f9542c;

    /* renamed from: d */
    public C4439b f9543d = C4439b.m11800a("android");

    /* renamed from: e */
    public long f9544e;

    /* renamed from: f */
    public long f9545f;

    /* renamed from: g */
    public long f9546g;

    /* renamed from: h */
    public int f9547h;

    /* renamed from: b */
    public static final synchronized C4449l m11825b(Context context) {
        C4449l c4449l = f9539b;
        if (c4449l != null) {
            return c4449l;
        }
        C4449l c4449l2 = new C4449l(context);
        f9539b = c4449l2;
        return c4449l2;
    }

    /* renamed from: a */
    public final C4439b m11826a() {
        return this.f9543d;
    }

    /* renamed from: a */
    public static final C4449l m11824a(Context context) {
        C4449l c4449l = f9539b;
        return c4449l != null ? c4449l : m11825b(context);
    }

    /* renamed from: b */
    public final void m11828b(long j11) {
        this.f9545f += j11;
        this.f9547h++;
    }

    /* renamed from: c */
    public final void m11829c(long j11) {
        this.f9546g += j11;
    }

    public C4449l(Context context) {
        this.f9541a = context;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10, 11, 3L, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f9540i, new ThreadPoolExecutor.CallerRunsPolicy());
        this.f9542c = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f9541a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    @Override // com.alipay.android.phone.mrpc.core.InterfaceC4436ab
    /* renamed from: a */
    public final Future<C4458u> mo11798a(AbstractC4457t abstractC4457t) {
        if (C4456s.m11861a(this.f9541a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Integer numValueOf = Integer.valueOf(this.f9542c.getActiveCount());
            Long lValueOf = Long.valueOf(this.f9542c.getCompletedTaskCount());
            Long lValueOf2 = Long.valueOf(this.f9542c.getTaskCount());
            long j11 = this.f9546g;
            Long lValueOf3 = Long.valueOf(j11 == 0 ? 0L : ((this.f9544e * 1000) / j11) >> 10);
            int i11 = this.f9547h;
            String.format(str, numValueOf, lValueOf, lValueOf2, lValueOf3, Long.valueOf(i11 != 0 ? this.f9545f / i11 : 0L), Long.valueOf(this.f9544e), Long.valueOf(this.f9545f), Long.valueOf(this.f9546g), Integer.valueOf(this.f9547h));
        }
        CallableC4454q callableC4454q = new CallableC4454q(this, (C4452o) abstractC4457t);
        C4450m c4450m = new C4450m(this, callableC4454q, callableC4454q);
        this.f9542c.execute(c4450m);
        return c4450m;
    }

    /* renamed from: a */
    public final void m11827a(long j11) {
        this.f9544e += j11;
    }
}
