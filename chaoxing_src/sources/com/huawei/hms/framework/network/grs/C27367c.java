package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.chaoxing.mobile.office.utils.C20074a;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.p309e.C27369a;
import com.huawei.hms.framework.network.grs.p309e.C27371c;
import com.huawei.hms.framework.network.grs.p310f.C27373b;
import com.huawei.hms.framework.network.grs.p311g.C27383g;
import com.huawei.hms.framework.network.grs.p311g.C27384h;
import com.huawei.hms.framework.network.grs.p311g.p313j.C27388c;
import com.huawei.hms.framework.network.grs.p314h.C27390a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.http.HttpHeaders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27367c {

    /* renamed from: i */
    private static final String f103055i = "c";

    /* renamed from: j */
    private static final ExecutorService f103056j = ExecutorsUtils.newSingleThreadExecutor("GRS_GrsClient-Init");

    /* renamed from: k */
    private static long f103057k = 0;

    /* renamed from: a */
    private GrsBaseInfo f103058a;

    /* renamed from: b */
    private Context f103059b;

    /* renamed from: c */
    private C27383g f103060c;

    /* renamed from: d */
    private C27369a f103061d;

    /* renamed from: e */
    private C27371c f103062e;

    /* renamed from: f */
    private C27371c f103063f;

    /* renamed from: g */
    private C27365a f103064g;

    /* renamed from: h */
    private FutureTask<Boolean> f103065h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.framework.network.grs.c$a */
    public class a implements Callable<Boolean> {

        /* renamed from: a */
        final /* synthetic */ Context f103066a;

        /* renamed from: b */
        final /* synthetic */ GrsBaseInfo f103067b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws NumberFormatException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C27367c.this.f103060c = new C27383g();
            C27367c.this.f103062e = new C27371c(this.f103066a, GrsApp.getInstance().getBrand("_") + "share_pre_grs_conf_");
            C27367c.this.f103063f = new C27371c(this.f103066a, GrsApp.getInstance().getBrand("_") + "share_pre_grs_services_");
            C27367c c27367c = C27367c.this;
            c27367c.f103061d = new C27369a(c27367c.f103062e, C27367c.this.f103063f, C27367c.this.f103060c);
            C27367c c27367c2 = C27367c.this;
            c27367c2.f103064g = new C27365a(c27367c2.f103058a, C27367c.this.f103061d, C27367c.this.f103060c, C27367c.this.f103063f);
            if (C27373b.m109970a(this.f103066a.getPackageName()) == null) {
                new C27373b(this.f103066a, true);
            }
            String strM110053c = new C27388c(this.f103067b, this.f103066a).m110053c();
            Logger.m109880v(C27367c.f103055i, "scan serviceSet is: " + strM110053c);
            String strM109946a = C27367c.this.f103063f.m109946a("services", "");
            String strM110043a = C27384h.m110043a(strM109946a, strM110053c);
            if (!TextUtils.isEmpty(strM110043a)) {
                C27367c.this.f103063f.m109950b("services", strM110043a);
                Logger.m109878i(C27367c.f103055i, "postList is:" + StringUtils.anonymizeMessage(strM110043a));
                Logger.m109873d(C27367c.f103055i, "currentServices:" + StringUtils.anonymizeMessage(strM109946a));
                if (!strM110043a.equals(strM109946a)) {
                    C27367c.this.f103060c.m110042a(C27367c.this.f103058a.getGrsParasKey(true, true, this.f103066a));
                    C27367c.this.f103060c.m110041a(new C27388c(this.f103067b, this.f103066a), null, null, C27367c.this.f103063f, C27367c.this.f103058a.getQueryTimeout());
                }
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - C27367c.f103057k;
            if (C27367c.f103057k == 0 || TimeUnit.MILLISECONDS.toHours(jElapsedRealtime) > 24) {
                Logger.m109878i(C27367c.f103055i, "Try to clear unUsed sp data.");
                long unused = C27367c.f103057k = SystemClock.elapsedRealtime();
                C27367c c27367c3 = C27367c.this;
                c27367c3.m109916a(c27367c3.f103062e.m109947a());
            }
            C27367c.this.f103061d.m109941b(this.f103067b, this.f103066a);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        public a(Context context, GrsBaseInfo grsBaseInfo) {
            this.f103066a = context;
            this.f103067b = grsBaseInfo;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws NumberFormatException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }
    }

    public C27367c(Context context, GrsBaseInfo grsBaseInfo) {
        this.f103065h = null;
        this.f103059b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        m109914a(grsBaseInfo);
        GrsBaseInfo grsBaseInfo2 = this.f103058a;
        FutureTask<Boolean> futureTask = new FutureTask<>(new a(this.f103059b, grsBaseInfo2));
        this.f103065h = futureTask;
        f103056j.execute(futureTask);
        Logger.m109879i(f103055i, "GrsClient Instance is init, GRS SDK version: %s, GrsBaseInfoParam: app_name=%s, reg_country=%s, ser_country=%s, issue_country=%s ,queryTimeout=%d", C27390a.m110061a(), grsBaseInfo2.getAppName(), grsBaseInfo.getRegCountry(), grsBaseInfo.getSerCountry(), grsBaseInfo.getIssueCountry(), Integer.valueOf(grsBaseInfo.getQueryTimeout()));
    }

    public C27367c(GrsBaseInfo grsBaseInfo) {
        this.f103065h = null;
        m109914a(grsBaseInfo);
    }

    /* renamed from: e */
    private boolean m109925e() {
        String str;
        String str2;
        FutureTask<Boolean> futureTask = this.f103065h;
        if (futureTask == null) {
            return false;
        }
        try {
            return futureTask.get(8L, TimeUnit.SECONDS).booleanValue();
        } catch (InterruptedException e11) {
            e = e11;
            str = f103055i;
            str2 = "init compute task interrupted.";
            Logger.m109883w(str, str2, e);
            return false;
        } catch (CancellationException unused) {
            Logger.m109878i(f103055i, "init compute task canceled.");
            return false;
        } catch (ExecutionException e12) {
            e = e12;
            str = f103055i;
            str2 = "init compute task failed.";
            Logger.m109883w(str, str2, e);
            return false;
        } catch (TimeoutException unused2) {
            Logger.m109882w(f103055i, "init compute task timed out");
            return false;
        } catch (Exception e13) {
            e = e13;
            str = f103055i;
            str2 = "init compute task occur unknown Exception";
            Logger.m109883w(str, str2, e);
            return false;
        }
    }

    /* renamed from: b */
    public boolean m109932b() {
        GrsBaseInfo grsBaseInfo;
        Context context;
        if (!m109925e() || (grsBaseInfo = this.f103058a) == null || (context = this.f103059b) == null) {
            return false;
        }
        this.f103061d.m109938a(grsBaseInfo, context);
        return true;
    }

    /* renamed from: b */
    private boolean m109919b(long j11) {
        return System.currentTimeMillis() - j11 <= C20074a.f73703d;
    }

    /* renamed from: a */
    public String m109926a(String str, String str2, int i11) {
        if (this.f103058a == null || str == null || str2 == null) {
            Logger.m109882w(f103055i, "invalid para!");
            return null;
        }
        if (m109925e()) {
            return this.f103064g.m109902a(str, str2, this.f103059b, i11);
        }
        return null;
    }

    /* renamed from: a */
    public Map<String, String> m109927a(String str, int i11) {
        if (this.f103058a != null && str != null) {
            return m109925e() ? this.f103064g.m109903a(str, this.f103059b, i11) : new HashMap();
        }
        Logger.m109882w(f103055i, "invalid para!");
        return new HashMap();
    }

    /* renamed from: a */
    public void m109928a() {
        if (m109925e()) {
            String grsParasKey = this.f103058a.getGrsParasKey(true, true, this.f103059b);
            this.f103062e.m109948a(grsParasKey);
            this.f103062e.m109948a(grsParasKey + "time");
            this.f103062e.m109948a(grsParasKey + HttpHeaders.ETAG);
            this.f103060c.m110042a(grsParasKey);
        }
    }

    /* renamed from: a */
    private void m109914a(GrsBaseInfo grsBaseInfo) {
        try {
            this.f103058a = grsBaseInfo.m170481clone();
        } catch (CloneNotSupportedException e11) {
            Logger.m109883w(f103055i, "GrsClient catch CloneNotSupportedException", e11);
            this.f103058a = grsBaseInfo.copy();
        }
    }

    /* renamed from: a */
    public void m109929a(String str, IQueryUrlsCallBack iQueryUrlsCallBack, int i11) {
        if (iQueryUrlsCallBack == null) {
            Logger.m109882w(f103055i, "IQueryUrlsCallBack is must not null for process continue.");
            return;
        }
        if (this.f103058a == null || str == null) {
            iQueryUrlsCallBack.onCallBackFail(-6);
        } else if (m109925e()) {
            this.f103064g.m109904a(str, iQueryUrlsCallBack, this.f103059b, i11);
        } else {
            Logger.m109878i(f103055i, "grs init task has not completed.");
            iQueryUrlsCallBack.onCallBackFail(-7);
        }
    }

    /* renamed from: a */
    public void m109930a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, int i11) {
        if (iQueryUrlCallBack == null) {
            Logger.m109882w(f103055i, "IQueryUrlCallBack is must not null for process continue.");
            return;
        }
        if (this.f103058a == null || str == null || str2 == null) {
            iQueryUrlCallBack.onCallBackFail(-6);
        } else if (m109925e()) {
            this.f103064g.m109905a(str, str2, iQueryUrlCallBack, this.f103059b, i11);
        } else {
            Logger.m109878i(f103055i, "grs init task has not completed.");
            iQueryUrlCallBack.onCallBackFail(-7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109916a(Map<String, ?> map) throws NumberFormatException {
        if (map == null || map.isEmpty()) {
            Logger.m109880v(f103055i, "sp's content is empty.");
            return;
        }
        Set<String> setKeySet = map.keySet();
        for (String str : setKeySet) {
            if (str.endsWith(this.f103059b.getPackageName() + "time")) {
                String strM109946a = this.f103062e.m109946a(str, "");
                long j11 = 0;
                if (!TextUtils.isEmpty(strM109946a) && strM109946a.matches("\\d+")) {
                    try {
                        j11 = Long.parseLong(strM109946a);
                    } catch (NumberFormatException e11) {
                        Logger.m109883w(f103055i, "convert expire time from String to Long catch NumberFormatException.", e11);
                    }
                }
                String strSubstring = str.substring(0, str.length() - 4);
                String str2 = strSubstring + HttpHeaders.ETAG;
                if (!m109919b(j11) || !setKeySet.contains(strSubstring) || !setKeySet.contains(str2)) {
                    Logger.m109878i(f103055i, "init interface auto clear some invalid sp's data: " + str);
                    this.f103062e.m109948a(strSubstring);
                    this.f103062e.m109948a(str);
                    this.f103062e.m109948a(str2);
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m109931a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C27367c.class == obj.getClass() && (obj instanceof C27367c)) {
            return this.f103058a.compare(((C27367c) obj).f103058a);
        }
        return false;
    }
}
