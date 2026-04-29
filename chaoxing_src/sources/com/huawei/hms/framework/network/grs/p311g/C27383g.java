package com.huawei.hms.framework.network.grs.p311g;

import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.network.grs.InterfaceC27366b;
import com.huawei.hms.framework.network.grs.p309e.C27369a;
import com.huawei.hms.framework.network.grs.p309e.C27371c;
import com.huawei.hms.framework.network.grs.p311g.p312i.C27385a;
import com.huawei.hms.framework.network.grs.p311g.p313j.C27387b;
import com.huawei.hms.framework.network.grs.p311g.p313j.C27388c;
import com.huawei.hms.framework.network.grs.p311g.p313j.C27389d;
import com.huawei.hms.framework.network.grs.p314h.C27393d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.g.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27383g {

    /* renamed from: b */
    private static final ExecutorService f103133b = ExecutorsUtils.newCachedThreadPool("GRS_RequestController-Task");

    /* renamed from: c */
    private static final Map<String, C27387b> f103134c = new ConcurrentHashMap(16);

    /* renamed from: d */
    private static final Object f103135d = new Object();

    /* renamed from: a */
    private C27369a f103136a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.framework.network.grs.g.g$a */
    public class a implements Callable<C27380d> {

        /* renamed from: a */
        final /* synthetic */ C27388c f103137a;

        /* renamed from: b */
        final /* synthetic */ String f103138b;

        /* renamed from: c */
        final /* synthetic */ C27371c f103139c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public C27380d call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C27380d c27380dM109994a = new C27379c(this.f103137a, C27383g.this.f103136a).m109994a(C27383g.f103133b, this.f103138b, this.f103139c);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c27380dM109994a;
        }

        public a(C27388c c27388c, String str, C27371c c27371c) {
            this.f103137a = c27388c;
            this.f103138b = str;
            this.f103139c = c27371c;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ C27380d call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C27380d c27380dCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c27380dCall;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.framework.network.grs.g.g$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C27388c f103141a;

        /* renamed from: b */
        final /* synthetic */ String f103142b;

        /* renamed from: c */
        final /* synthetic */ C27371c f103143c;

        /* renamed from: d */
        final /* synthetic */ int f103144d;

        /* renamed from: e */
        final /* synthetic */ InterfaceC27366b f103145e;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(C27388c c27388c, String str, C27371c c27371c, int i11, InterfaceC27366b interfaceC27366b) {
            this.f103141a = c27388c;
            this.f103142b = str;
            this.f103143c = c27371c;
            this.f103144d = i11;
            this.f103145e = interfaceC27366b;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C27383g c27383g = C27383g.this;
            c27383g.m110037a(c27383g.m110039a(this.f103141a, this.f103142b, this.f103143c, this.f103144d), this.f103145e);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public C27380d m110039a(C27388c c27388c, String str, C27371c c27371c, int i11) {
        Future<C27380d> futureSubmit;
        String str2;
        String str3;
        Logger.m109873d("RequestController", "request to server with service name is: " + str);
        String grsParasKey = c27388c.m110052b().getGrsParasKey(true, true, c27388c.m110050a());
        Logger.m109880v("RequestController", "request spUrlKey: " + grsParasKey);
        synchronized (f103135d) {
            try {
                if (NetworkUtil.isNetworkAvailable(c27388c.m110050a())) {
                    C27393d.a aVarM110070a = C27393d.m110070a(grsParasKey);
                    Map<String, C27387b> map = f103134c;
                    C27387b c27387b = map.get(grsParasKey);
                    if (c27387b != null && c27387b.m110047b()) {
                        futureSubmit = c27387b.m110046a();
                    } else if (aVarM110070a == null || !aVarM110070a.m110072a()) {
                        Logger.m109873d("RequestController", "hitGrsRequestBean == null or request block is released.");
                        futureSubmit = f103133b.submit(new a(c27388c, str, c27371c));
                        map.put(grsParasKey, new C27387b(futureSubmit));
                    }
                    if (i11 == -1) {
                        C27389d c27389dM110045a = C27385a.m110045a(c27388c.m110050a());
                        i11 = c27389dM110045a != null ? c27389dM110045a.m110060c() : 10;
                    }
                    Logger.m109879i("RequestController", "use grsQueryTimeout %d", Integer.valueOf(i11));
                    try {
                        return futureSubmit.get(i11, TimeUnit.SECONDS);
                    } catch (InterruptedException e11) {
                        e = e11;
                        str2 = "RequestController";
                        str3 = "when check result, find InterruptedException, check others";
                        Logger.m109883w(str2, str3, e);
                        return null;
                    } catch (CancellationException e12) {
                        e = e12;
                        str2 = "RequestController";
                        str3 = "when check result, find CancellationException, check others";
                        Logger.m109883w(str2, str3, e);
                        return null;
                    } catch (ExecutionException e13) {
                        e = e13;
                        str2 = "RequestController";
                        str3 = "when check result, find ExecutionException, check others";
                        Logger.m109883w(str2, str3, e);
                        return null;
                    } catch (TimeoutException e14) {
                        e = e14;
                        str2 = "RequestController";
                        str3 = "when check result, find TimeoutException, check others";
                        Logger.m109883w(str2, str3, e);
                        return null;
                    } catch (Exception e15) {
                        e = e15;
                        str2 = "RequestController";
                        str3 = "when check result, find Other Exception, check others";
                        Logger.m109883w(str2, str3, e);
                        return null;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m110040a(C27369a c27369a) {
        this.f103136a = c27369a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m110037a(C27380d c27380d, InterfaceC27366b interfaceC27366b) {
        if (interfaceC27366b != null) {
            if (c27380d == null) {
                Logger.m109880v("RequestController", "GrsResponse is null");
                interfaceC27366b.mo109906a();
            } else {
                Logger.m109880v("RequestController", "GrsResponse is not null");
                interfaceC27366b.mo109907a(c27380d);
            }
        }
    }

    /* renamed from: a */
    public void m110041a(C27388c c27388c, InterfaceC27366b interfaceC27366b, String str, C27371c c27371c, int i11) {
        f103133b.execute(new b(c27388c, str, c27371c, i11, interfaceC27366b));
    }

    /* renamed from: a */
    public void m110042a(String str) {
        synchronized (f103135d) {
            f103134c.remove(str);
        }
    }
}
