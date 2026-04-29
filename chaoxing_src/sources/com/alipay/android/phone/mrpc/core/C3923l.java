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
public final class C3923l implements InterfaceC3910ab {

    /* renamed from: b */
    public static C3923l f7812b;

    /* renamed from: i */
    public static final ThreadFactory f7813i = new ThreadFactoryC3925n();

    /* renamed from: a */
    public Context f7814a;

    /* renamed from: c */
    public ThreadPoolExecutor f7815c;

    /* renamed from: d */
    public C3913b f7816d = C3913b.m8518a("android");

    /* renamed from: e */
    public long f7817e;

    /* renamed from: f */
    public long f7818f;

    /* renamed from: g */
    public long f7819g;

    /* renamed from: h */
    public int f7820h;

    /* renamed from: b */
    public static final synchronized C3923l m8543b(Context context) {
        C3923l c3923l = f7812b;
        if (c3923l != null) {
            return c3923l;
        }
        C3923l c3923l2 = new C3923l(context);
        f7812b = c3923l2;
        return c3923l2;
    }

    /* renamed from: a */
    public final C3913b m8544a() {
        return this.f7816d;
    }

    /* renamed from: a */
    public static final C3923l m8542a(Context context) {
        C3923l c3923l = f7812b;
        return c3923l != null ? c3923l : m8543b(context);
    }

    /* renamed from: b */
    public final void m8546b(long j9) {
        this.f7818f += j9;
        this.f7820h++;
    }

    /* renamed from: c */
    public final void m8547c(long j9) {
        this.f7819g += j9;
    }

    public C3923l(Context context) {
        this.f7814a = context;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10, 11, 3L, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f7813i, new ThreadPoolExecutor.CallerRunsPolicy());
        this.f7815c = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f7814a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    @Override // com.alipay.android.phone.mrpc.core.InterfaceC3910ab
    /* renamed from: a */
    public final Future<C3932u> mo8516a(AbstractC3931t abstractC3931t) {
        if (C3930s.m8579a(this.f7814a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Integer numValueOf = Integer.valueOf(this.f7815c.getActiveCount());
            Long lValueOf = Long.valueOf(this.f7815c.getCompletedTaskCount());
            Long lValueOf2 = Long.valueOf(this.f7815c.getTaskCount());
            long j9 = this.f7819g;
            Long lValueOf3 = Long.valueOf(j9 == 0 ? 0L : ((this.f7817e * 1000) / j9) >> 10);
            int i9 = this.f7820h;
            String.format(str, numValueOf, lValueOf, lValueOf2, lValueOf3, Long.valueOf(i9 != 0 ? this.f7818f / i9 : 0L), Long.valueOf(this.f7817e), Long.valueOf(this.f7818f), Long.valueOf(this.f7819g), Integer.valueOf(this.f7820h));
        }
        CallableC3928q callableC3928q = new CallableC3928q(this, (C3926o) abstractC3931t);
        C3924m c3924m = new C3924m(this, callableC3928q, callableC3928q);
        this.f7815c.execute(c3924m);
        return c3924m;
    }

    /* renamed from: a */
    public final void m8545a(long j9) {
        this.f7817e += j9;
    }
}
