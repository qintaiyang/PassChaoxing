package com.huawei.hms.framework.network.grs.p311g;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.local.model.C27397a;
import com.huawei.hms.framework.network.grs.p309e.C27369a;
import com.huawei.hms.framework.network.grs.p309e.C27371c;
import com.huawei.hms.framework.network.grs.p310f.C27373b;
import com.huawei.hms.framework.network.grs.p311g.p312i.C27385a;
import com.huawei.hms.framework.network.grs.p311g.p313j.C27388c;
import com.huawei.hms.framework.network.grs.p311g.p313j.C27389d;
import com.huawei.hms.framework.network.grs.p314h.C27393d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.http.HttpHeaders;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.g.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27379c {

    /* renamed from: l */
    private static final String f103102l = "c";

    /* renamed from: a */
    private final GrsBaseInfo f103103a;

    /* renamed from: b */
    private final Context f103104b;

    /* renamed from: c */
    private final C27369a f103105c;

    /* renamed from: d */
    private C27380d f103106d;

    /* renamed from: i */
    private final C27388c f103111i;

    /* renamed from: e */
    private final Map<String, Future<C27380d>> f103107e = new ConcurrentHashMap(16);

    /* renamed from: f */
    private final List<C27380d> f103108f = new CopyOnWriteArrayList();

    /* renamed from: g */
    private final JSONArray f103109g = new JSONArray();

    /* renamed from: h */
    private final List<String> f103110h = new CopyOnWriteArrayList();

    /* renamed from: j */
    private String f103112j = "";

    /* renamed from: k */
    private long f103113k = 1;

    /* renamed from: b */
    private C27380d m109990b(C27380d c27380d) throws ExecutionException, InterruptedException, TimeoutException {
        String str;
        String str2;
        for (Map.Entry<String, Future<C27380d>> entry : this.f103107e.entrySet()) {
            if (c27380d != null && (c27380d.m110031o() || c27380d.m110029m())) {
                break;
            }
            try {
                c27380d = entry.getValue().get(40000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e11) {
                e = e11;
                str = f103102l;
                str2 = "{checkResponse} when check result, find InterruptedException, check others";
                Logger.m109883w(str, str2, e);
            } catch (CancellationException unused) {
                Logger.m109878i(f103102l, "{checkResponse} when check result, find CancellationException, check others");
            } catch (ExecutionException e12) {
                e = e12;
                str = f103102l;
                str2 = "{checkResponse} when check result, find ExecutionException, check others";
                Logger.m109883w(str, str2, e);
            } catch (TimeoutException unused2) {
                Logger.m109882w(f103102l, "{checkResponse} when check result, find TimeoutException, cancel current request task");
                if (!entry.getValue().isCancelled()) {
                    entry.getValue().cancel(true);
                }
            }
        }
        return c27380d;
    }

    /* renamed from: a */
    public C27380d m109994a(ExecutorService executorService, String str, C27371c c27371c) {
        if (this.f103110h.isEmpty()) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C27380d c27380dM109988a = m109988a(executorService, this.f103110h, str, c27371c);
        Logger.m109879i(f103102l, "use 2.0 interface return http's code is：{%d}", Integer.valueOf(c27380dM109988a == null ? 0 : c27380dM109988a.m110016b()));
        C27381e.m110033a(new ArrayList(this.f103108f), SystemClock.elapsedRealtime() - jElapsedRealtime, this.f103109g, this.f103104b);
        this.f103108f.clear();
        return c27380dM109988a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009a A[LOOP:0: B:3:0x0004->B:36:0x009a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C27380d m109988a(ExecutorService executorService, List<String> list, String str, C27371c c27371c) throws ExecutionException, InterruptedException, TimeoutException {
        String str2;
        C27371c c27371c2;
        boolean z11;
        ExecutionException executionException;
        C27380d c27380d;
        C27380d c27380d2 = null;
        int i11 = 0;
        while (true) {
            if (i11 >= list.size()) {
                break;
            }
            String str3 = list.get(i11);
            if (TextUtils.isEmpty(str3)) {
                str2 = str;
                c27371c2 = c27371c;
            } else {
                str2 = str;
                c27371c2 = c27371c;
                Future<C27380d> futureSubmit = executorService.submit(new C27377a(str3, i11, this, this.f103104b, str2, this.f103103a, c27371c2).m109986g());
                this.f103107e.put(str3, futureSubmit);
                z11 = true;
                try {
                    c27380d = futureSubmit.get(this.f103113k, TimeUnit.SECONDS);
                } catch (InterruptedException e11) {
                    e = e11;
                } catch (CancellationException unused) {
                } catch (ExecutionException e12) {
                    executionException = e12;
                } catch (TimeoutException unused2) {
                }
                if (c27380d != null) {
                    try {
                        if (!c27380d.m110031o()) {
                            if (c27380d.m110029m()) {
                            }
                        }
                        Logger.m109878i(f103102l, "grs request return body is not null and is OK.");
                        c27380d2 = c27380d;
                    } catch (InterruptedException e13) {
                        e = e13;
                        c27380d2 = c27380d;
                        Logger.m109883w(f103102l, "the current thread was interrupted while waiting", e);
                        if (!z11) {
                        }
                    } catch (CancellationException unused3) {
                        c27380d2 = c27380d;
                        Logger.m109878i(f103102l, "{requestServer} the computation was cancelled");
                        if (!z11) {
                        }
                    } catch (ExecutionException e14) {
                        executionException = e14;
                        c27380d2 = c27380d;
                        Logger.m109883w(f103102l, "the computation threw an ExecutionException", executionException);
                        z11 = false;
                        if (!z11) {
                        }
                    } catch (TimeoutException unused4) {
                        c27380d2 = c27380d;
                        Logger.m109882w(f103102l, "the wait timed out");
                        z11 = false;
                        if (!z11) {
                        }
                    }
                    if (!z11) {
                        Logger.m109880v(f103102l, "needBreak is true so need break current circulation");
                        break;
                    }
                    i11++;
                    str = str2;
                    c27371c = c27371c2;
                }
                c27380d2 = c27380d;
            }
            z11 = false;
            if (!z11) {
            }
        }
        return m109990b(c27380d2);
    }

    /* renamed from: b */
    private void m109991b() {
        C27389d c27389dM110045a = C27385a.m110045a(this.f103104b);
        if (c27389dM110045a == null) {
            Logger.m109882w(f103102l, "g*s***_se****er_conf*** maybe has a big error");
            return;
        }
        m109997a(c27389dM110045a);
        List<String> listM110055a = c27389dM110045a.m110055a();
        if (listM110055a == null || listM110055a.size() <= 0) {
            Logger.m109880v(f103102l, "maybe grs_base_url config with [],please check.");
            return;
        }
        if (listM110055a.size() > 10) {
            throw new IllegalArgumentException("grs_base_url's count is larger than MAX value 10");
        }
        String strM110059b = c27389dM110045a.m110059b();
        if (listM110055a.size() > 0) {
            for (String str : listM110055a) {
                if (str.startsWith("https://")) {
                    m109989a(strM110059b, str);
                } else {
                    Logger.m109882w(f103102l, "grs server just support https scheme url,please check.");
                }
            }
        }
        Logger.m109881v(f103102l, "request to GRS server url is {%s}", this.f103110h);
    }

    /* renamed from: c */
    private void m109992c() {
        String grsParasKey = this.f103103a.getGrsParasKey(true, true, this.f103104b);
        this.f103112j = this.f103105c.m109936a().m109946a(grsParasKey + HttpHeaders.ETAG, "");
    }

    /* renamed from: d */
    private String m109993d() {
        C27373b c27373bM109970a = C27373b.m109970a(this.f103104b.getPackageName());
        C27397a c27397aM109972a = c27373bM109970a != null ? c27373bM109970a.m109972a() : null;
        if (c27397aM109972a == null) {
            return "";
        }
        String strM110080a = c27397aM109972a.m110080a();
        Logger.m109881v(f103102l, "get appName from local assets is{%s}", strM110080a);
        return strM110080a;
    }

    public C27379c(C27388c c27388c, C27369a c27369a) {
        this.f103111i = c27388c;
        this.f103103a = c27388c.m110052b();
        this.f103104b = c27388c.m110050a();
        this.f103105c = c27369a;
        m109991b();
        m109992c();
    }

    /* renamed from: a */
    public String m109995a() {
        return this.f103112j;
    }

    /* renamed from: a */
    public synchronized void m109996a(C27380d c27380d) {
        try {
            this.f103108f.add(c27380d);
            C27380d c27380d2 = this.f103106d;
            if (c27380d2 == null || (!c27380d2.m110031o() && !this.f103106d.m110029m())) {
                if (c27380d.m110030n()) {
                    Logger.m109878i(f103102l, "GRS server open 503 limiting strategy.");
                    C27393d.m110071a(this.f103103a.getGrsParasKey(true, true, this.f103104b), new C27393d.a(c27380d.m110027k(), SystemClock.elapsedRealtime()));
                    return;
                }
                if (c27380d.m110029m()) {
                    Logger.m109878i(f103102l, "GRS server open 304 Not Modified.");
                }
                if (!c27380d.m110031o() && !c27380d.m110029m()) {
                    Logger.m109880v(f103102l, "grsResponseResult has exception so need return");
                    return;
                }
                this.f103106d = c27380d;
                this.f103105c.m109939a(this.f103103a, c27380d, this.f103104b, this.f103111i);
                for (Map.Entry<String, Future<C27380d>> entry : this.f103107e.entrySet()) {
                    if (!entry.getKey().equals(c27380d.m110028l()) && !entry.getValue().isCancelled()) {
                        Logger.m109878i(f103102l, "future cancel");
                        entry.getValue().cancel(true);
                    }
                }
                return;
            }
            Logger.m109880v(f103102l, "grsResponseResult is ok");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public void m109997a(C27389d c27389d) {
    }

    /* renamed from: a */
    private void m109989a(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append(str);
        String grsReqParamJoint = this.f103103a.getGrsReqParamJoint(false, false, m109993d(), this.f103104b);
        if (!TextUtils.isEmpty(grsReqParamJoint)) {
            sb2.append("?");
            sb2.append(grsReqParamJoint);
        }
        this.f103110h.add(sb2.toString());
    }
}
