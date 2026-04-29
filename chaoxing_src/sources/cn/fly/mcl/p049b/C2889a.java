package cn.fly.mcl.p049b;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import anet.channel.request.Request;
import cn.fly.FlySDK;
import cn.fly.apc.C2774a;
import cn.fly.apc.C2781b;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2870m;
import cn.fly.mcl.BusinessMessageListener;
import cn.fly.mcl.C2886a;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.TcpStatus;
import cn.fly.mcl.p048a.C2887a;
import cn.fly.mcl.p048a.C2888b;
import cn.fly.mcl.p050c.C2892b;
import cn.fly.mcl.tcp.C2896b;
import cn.fly.mcl.tcp.C2902h;
import cn.fly.mgs.OnIdChangeListener;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.HttpResponseCallback;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.network.StringPart;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.UIHandler;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import p203f2.C5833a;

/* renamed from: cn.fly.mcl.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2889a {

    /* renamed from: a */
    public static final ExecutorService f3525a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static AtomicBoolean f3526b = new AtomicBoolean(false);

    /* renamed from: c */
    private static NetworkHelper f3527c = new NetworkHelper();

    /* renamed from: d */
    private static CopyOnWriteArraySet<String> f3528d = new CopyOnWriteArraySet<>();

    /* renamed from: cn.fly.mcl.b.a$a */
    public static class a implements C2781b.a {
        private a() {
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0142 -> B:40:0x0151). Please report as a decompilation issue!!! */
        @Override // cn.fly.apc.C2781b.a
        /* renamed from: a */
        public C2774a mo2913a(String str, C2774a c2774a, long j9) {
            C2774a c2774aM3732a = C2887a.m3727a().m3732a(str, c2774a);
            if (c2774aM3732a != null) {
                try {
                    Object obj = c2774aM3732a.f2911d;
                    if (obj != null && (obj instanceof C2888b)) {
                        C2888b c2888b = (C2888b) obj;
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.readTimout = c2888b.f3523f;
                        networkTimeOut.connectionTimeout = c2888b.f3524g;
                        if (Request.Method.POST.equals(c2888b.f3518a)) {
                            c2774aM3732a.f2911d = null;
                            C2889a.m3756a(true, c2888b.f3519b, C2888b.m3740a(c2888b.f3520c), new StringPart().append(c2888b.f3521d), c2888b.f3522e, C2886a.m3723a(c2888b.f3519b, c2774aM3732a), networkTimeOut);
                        } else if (Request.Method.GET.equals(c2888b.f3518a)) {
                            C2887a.m3727a().m3736b(C2889a.m3746a(true, c2888b.f3519b, null, C2888b.m3740a(c2888b.f3520c), networkTimeOut), c2774aM3732a);
                        }
                    } else if (c2774aM3732a.f2908a == 9004) {
                        String string = c2774a.f2912e.getString(C2870m.m3590a("004Rfe.fkf"));
                        long j10 = c2774a.f2912e.getLong("uniqueId");
                        if (!TextUtils.isEmpty(string)) {
                            try {
                                HashMap mapFromJson = HashonHelper.fromJson(C2902h.m3839b().m3851a(C2902h.m3839b().m3879h(), string));
                                String str2 = (String) mapFromJson.get("workId");
                                int iM3827a = C2902h.m3827a((HashMap<String, Object>) mapFromJson, "expire", 0);
                                boolean z9 = C2902h.m3827a((HashMap<String, Object>) mapFromJson, "needRepeat", 0) == 1;
                                int iM3827a2 = C2902h.m3827a((HashMap<String, Object>) mapFromJson, C2870m.m3590a("004kDge:lh"), 0);
                                String str3 = (String) mapFromJson.get(C2870m.m3590a("004AfeBfkf"));
                                if (iM3827a2 == 1 || iM3827a2 == 2) {
                                    boolean z10 = z9;
                                    Bundle bundle = new Bundle();
                                    bundle.putString(C2870m.m3590a("004$fe^fkf"), str3);
                                    bundle.putString("workId", str2);
                                    bundle.putLong("uniqueId", c2774a.f2912e.getLong("uniqueId"));
                                    bundle.putInt("expire", iM3827a);
                                    bundle.putInt("msgType", iM3827a2);
                                    int iM3850a = C2902h.m3839b().m3850a(bundle);
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putBoolean("needRepeat", z10);
                                    bundle2.putInt("repeat", iM3850a);
                                    c2774aM3732a.f2912e = bundle2;
                                } else {
                                    boolean z11 = z9;
                                    boolean zM3868a = C2902h.m3839b().m3868a(j10, str2, iM3827a, iM3827a2, str3);
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putBoolean("needRepeat", z11);
                                    bundle3.putInt("repeat", zM3868a ? 1 : 0);
                                    c2774aM3732a.f2912e = bundle3;
                                }
                            } catch (Throwable th) {
                                C2892b.m3772a().m3775a(th);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    C2892b.m3772a().m3775a(th2);
                }
            }
            return c2774aM3732a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m3764d(final int i9) {
        boolean zIsInMainProcess = C2963DH.SyncMtd.isInMainProcess();
        C2892b.m3772a().m3776b("tp rgs, main p: " + zIsInMainProcess);
        final boolean z9 = !zIsInMainProcess && C2887a.m3727a().m3737b();
        m3749a(5000, new AbstractC3003d<Boolean>() { // from class: cn.fly.mcl.b.a.4
            @Override // cn.fly.tools.utils.AbstractC3003d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo3001a(Boolean bool) {
                if (bool.booleanValue()) {
                    C2902h.m3839b().m3880i();
                    C2902h.m3839b().m3871b(TcpStatus.obtain(10));
                } else if (z9 || C2902h.m3839b().m3866a()) {
                    C2902h.m3839b().m3871b(TcpStatus.obtain(22));
                } else {
                    C2889a.m3759b(i9 + 1, 30);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3759b(final int i9, int i10) {
        C2892b.m3772a().m3776b("sched: count: " + i9 + ", delay: " + i10);
        UIHandler.sendEmptyMessageDelayed(0, (long) (i10 * 1000), new Handler.Callback() { // from class: cn.fly.mcl.b.a.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    if (!C2902h.m3839b().m3874c()) {
                        C2889a.f3525a.execute(C2889a.m3761c(i9));
                        return false;
                    }
                    return false;
                } catch (Throwable th) {
                    FlyLog.getInstance().m4629d(th);
                    return false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static Runnable m3761c(final int i9) {
        return new Runnable() { // from class: cn.fly.mcl.b.a.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C2889a.m3764d(i9);
                } catch (Throwable th) {
                    C2892b.m3772a().m3775a(th);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* renamed from: a */
    public static void m3750a(Context context, String str, String str2) {
        Context applicationContext;
        C2892b.m3772a().m3773a("mcl ini");
        if (context == null) {
            applicationContext = FlySDK.getContext();
        } else {
            applicationContext = context.getApplicationContext();
        }
        C2902h.m3839b().m3857a(applicationContext, str, str2);
        C2887a.m3727a().m3734a(applicationContext, new a());
        C2806ae.m3141b().m3154a("use_config", false);
        m3759b(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3760b(final AbstractC3003d<Void> abstractC3003d) {
        if (!C2887a.m3727a().m3737b()) {
            C2887a.m3727a().m3735a(new AbstractC3003d<Void>() { // from class: cn.fly.mcl.b.a.9
                @Override // cn.fly.tools.utils.AbstractC3003d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo3001a(Void r22) {
                    AbstractC3003d abstractC3003d2 = abstractC3003d;
                    if (abstractC3003d2 != null) {
                        abstractC3003d2.mo3001a(null);
                    }
                }
            });
        } else if (abstractC3003d != null) {
            abstractC3003d.mo3001a(null);
        }
    }

    /* renamed from: d */
    private static void m3763d() {
        try {
            if (!f3526b.getAndSet(true)) {
                boolean zIsInMainProcess = C2963DH.SyncMtd.isInMainProcess();
                C2892b.m3772a().m3776b("rgs tp, main p: " + zIsInMainProcess);
                if (zIsInMainProcess) {
                    if (!C2902h.m3839b().f3600g) {
                        f3526b.set(false);
                    } else if (C2902h.m3839b().m3875d()) {
                        C2902h.m3839b().m3856a(3000, new AbstractC3003d<Boolean>() { // from class: cn.fly.mcl.b.a.7
                            @Override // cn.fly.tools.utils.AbstractC3003d
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo3001a(Boolean bool) {
                                if (!bool.booleanValue()) {
                                    C2892b.m3772a().m3773a("tp reg failed");
                                } else {
                                    C2896b.m3798a();
                                    C2889a.f3526b.set(false);
                                }
                            }
                        });
                    } else {
                        f3525a.execute(new Runnable() { // from class: cn.fly.mcl.b.a.8
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    if (!C2902h.m3839b().m3874c()) {
                                        if (!C2902h.m3839b().m3875d()) {
                                            C2902h.m3839b().m3877f();
                                        }
                                        C2902h.m3839b().m3863a(new AbstractC3003d<Boolean>() { // from class: cn.fly.mcl.b.a.8.1
                                            @Override // cn.fly.tools.utils.AbstractC3003d
                                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                            public void mo3001a(Boolean bool) {
                                                if (C2902h.m3839b().f3602i) {
                                                    return;
                                                }
                                                C2889a.m3760b(new AbstractC3003d<Void>() { // from class: cn.fly.mcl.b.a.8.1.1
                                                    @Override // cn.fly.tools.utils.AbstractC3003d
                                                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                                    public void mo3001a(Void r12) {
                                                    }
                                                });
                                            }
                                        });
                                    }
                                } catch (Throwable unused) {
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    }
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: b */
    public static long m3757b() {
        C2902h.m3839b().m3878g();
        return C2902h.m3839b().f3605l;
    }

    /* renamed from: a */
    private static void m3749a(int i9, final AbstractC3003d<Boolean> abstractC3003d) {
        boolean zIsInMainProcess;
        if (f3526b.getAndSet(true)) {
            return;
        }
        try {
            zIsInMainProcess = C2963DH.SyncMtd.isInMainProcess();
            C2892b.m3772a().m3776b("init tp, main p: " + zIsInMainProcess);
        } finally {
            try {
            } finally {
            }
        }
        if (zIsInMainProcess) {
            C2902h.m3839b().m3877f();
            if (!C2902h.m3839b().f3600g) {
                f3526b.set(false);
                C2902h.m3839b().m3860a(TcpStatus.obtain(21).setDetailedMsg("global: " + C2902h.m3839b().f3600g));
                if (abstractC3003d != null) {
                    abstractC3003d.mo3001a(Boolean.FALSE);
                }
            } else if (C2902h.m3839b().m3875d()) {
                C2902h.m3839b().m3856a(i9, new AbstractC3003d<Boolean>() { // from class: cn.fly.mcl.b.a.5
                    @Override // cn.fly.tools.utils.AbstractC3003d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo3001a(Boolean bool) {
                        if (!bool.booleanValue()) {
                            C2892b.m3772a().m3773a("tp reg failed");
                            C2889a.m3760b(new AbstractC3003d<Void>() { // from class: cn.fly.mcl.b.a.5.2
                                @Override // cn.fly.tools.utils.AbstractC3003d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo3001a(Void r22) {
                                    C2889a.f3526b.set(false);
                                    AbstractC3003d abstractC3003d2 = abstractC3003d;
                                    if (abstractC3003d2 != null) {
                                        abstractC3003d2.mo3001a(Boolean.FALSE);
                                    }
                                }
                            });
                            return;
                        }
                        C2896b.m3798a();
                        if (!C2902h.m3839b().f3602i) {
                            C2889a.m3760b(new AbstractC3003d<Void>() { // from class: cn.fly.mcl.b.a.5.1
                                @Override // cn.fly.tools.utils.AbstractC3003d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo3001a(Void r22) {
                                    C2889a.f3526b.set(false);
                                    AbstractC3003d abstractC3003d2 = abstractC3003d;
                                    if (abstractC3003d2 != null) {
                                        abstractC3003d2.mo3001a(Boolean.TRUE);
                                    }
                                }
                            });
                            return;
                        }
                        C2889a.f3526b.set(false);
                        AbstractC3003d abstractC3003d2 = abstractC3003d;
                        if (abstractC3003d2 != null) {
                            abstractC3003d2.mo3001a(Boolean.TRUE);
                        }
                    }
                });
            } else {
                C2902h.m3839b().m3860a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + C2902h.m3839b().f3600g + ", connect: " + C2902h.m3839b().f3601h + ")"));
                C2892b.m3772a().m3773a("tp reg avail false");
            }
        }
        C2902h.m3839b().m3860a(TcpStatus.obtain(21).setDetailedMsg("sub process"));
        m3760b(new AbstractC3003d<Void>() { // from class: cn.fly.mcl.b.a.6
            @Override // cn.fly.tools.utils.AbstractC3003d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo3001a(Void r22) {
                C2889a.f3526b.set(false);
                AbstractC3003d abstractC3003d2 = abstractC3003d;
                if (abstractC3003d2 != null) {
                    abstractC3003d2.mo3001a(Boolean.FALSE);
                }
            }
        });
    }

    /* renamed from: a */
    public static String m3746a(boolean z9, String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z9 && (copyOnWriteArraySet = f3528d) != null) {
            Iterator<String> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    String strHttpGetNew = f3527c.httpGetNew(str, map, map2, networkTimeOut);
                    C2892b.m3772a().m3773a("mcl htp");
                    return strHttpGetNew;
                }
            }
        }
        if (map != null) {
            String strM3745a = m3745a(map);
            if (strM3745a.length() > 0) {
                str = str + "?" + strM3745a;
            }
            map = null;
        }
        if (C2902h.m3839b().m3876e()) {
            if (!C2902h.m3839b().m3874c()) {
                m3763d();
            }
            if (C2902h.m3839b().m3874c()) {
                HashMap<String, Object> mapM3852a = C2902h.m3839b().m3852a(1004, networkTimeOut.readTimout, m3743a(Request.Method.GET, str, map2, null));
                if (mapM3852a != null) {
                    C2892b.m3772a().m3773a("mcl tp");
                    return HashonHelper.fromHashMap(mapM3852a);
                }
                if (!z9) {
                    String strHttpGetNew2 = f3527c.httpGetNew(str, map, map2, networkTimeOut);
                    C2892b.m3772a().m3773a("mcl htp");
                    return strHttpGetNew2;
                }
            }
        }
        if (z9) {
            return null;
        }
        if (C2902h.m3839b().m3876e()) {
            if (!C2887a.m3727a().m3737b()) {
                m3759b(5, 0);
            }
            return m3744a(str, map2, networkTimeOut);
        }
        return f3527c.httpGetNew(str, null, map2, networkTimeOut);
    }

    /* renamed from: a */
    public static void m3756a(boolean z9, String str, HashMap<String, String> map, StringPart stringPart, int i9, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z9 && (copyOnWriteArraySet = f3528d) != null && !copyOnWriteArraySet.isEmpty()) {
            Iterator<String> it = f3528d.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    f3527c.rawPost(str, map, stringPart, i9, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (C2902h.m3839b().m3876e()) {
            if (!C2902h.m3839b().m3874c()) {
                m3763d();
            }
            if (C2902h.m3839b().m3874c()) {
                HashMap<String, Object> mapM3852a = C2902h.m3839b().m3852a(1004, networkTimeOut.readTimout, m3743a(Request.Method.POST, str, map, stringPart));
                if (mapM3852a != null) {
                    httpResponseCallback.onResponse(C2886a.m3722a(new C2890b(mapM3852a)));
                    return;
                } else if (!z9) {
                    f3527c.rawPost(str, map, stringPart, i9, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (z9) {
            httpResponseCallback.onResponse(null);
        } else {
            if (C2902h.m3839b().m3876e()) {
                if (!C2887a.m3727a().m3737b()) {
                    m3759b(5, 0);
                }
                m3755a(str, map, stringPart, i9, httpResponseCallback, networkTimeOut);
                return;
            }
            f3527c.rawPost(str, map, stringPart, i9, httpResponseCallback, networkTimeOut);
        }
    }

    /* renamed from: a */
    private static String m3743a(String str, String str2, HashMap<String, String> map, StringPart stringPart) {
        HashMap map2 = new HashMap();
        map2.put(C2870m.m3590a("004k>geSlh"), str);
        map2.put("url", str2);
        HashMap map3 = new HashMap();
        if (map != null) {
            map3.putAll(map);
        }
        map2.put("headers", map3);
        if (stringPart != null) {
            map2.put("body", stringPart.toString());
        }
        return HashonHelper.fromHashMap(map2);
    }

    /* renamed from: a */
    private static String m3744a(String str, HashMap<String, String> map, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        String strM3733a = C2887a.m3727a().m3733a(Request.Method.GET, str, map, null, 0, networkTimeOut);
        if (!TextUtils.isEmpty(strM3733a)) {
            C2892b.m3772a().m3773a("mcl apc");
            return strM3733a;
        }
        String strHttpGetNew = f3527c.httpGetNew(str, null, map, networkTimeOut);
        C2892b.m3772a().m3773a("mcl htp");
        return strHttpGetNew;
    }

    /* renamed from: a */
    private static void m3755a(String str, HashMap<String, String> map, StringPart stringPart, int i9, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        String strM3733a = C2887a.m3727a().m3733a(Request.Method.POST, str, map, stringPart, i9, networkTimeOut);
        if (!TextUtils.isEmpty(strM3733a)) {
            httpResponseCallback.onResponse(C2886a.m3722a(new C2890b(HashonHelper.fromJson(strM3733a), true)));
        } else {
            f3527c.rawPost(str, map, stringPart, i9, httpResponseCallback, networkTimeOut);
        }
    }

    /* renamed from: a */
    private static String m3745a(HashMap<String, Object> map) throws Throwable {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String strUrlEncode = Data.urlEncode(entry.getKey(), "utf-8");
            String strUrlEncode2 = entry.getValue() == null ? "" : Data.urlEncode(String.valueOf(entry.getValue()), "utf-8");
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(strUrlEncode);
            sb.append(C5833a.f18328h);
            sb.append(strUrlEncode2);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m3742a() {
        C2902h.m3839b().m3878g();
        return C2902h.m3839b().f3604k;
    }

    /* renamed from: a */
    public static void m3752a(OnIdChangeListener onIdChangeListener) {
        C2902h.m3839b().m3862a(onIdChangeListener);
        C2902h.m3839b().m3878g();
    }

    /* renamed from: a */
    public static void m3754a(String str, long j9, final AbstractC3003d<Boolean> abstractC3003d) {
        C2902h.m3839b().m3865a(str, j9);
        try {
            if (!C2902h.m3839b().m3875d()) {
                if (abstractC3003d != null) {
                    abstractC3003d.mo3001a(Boolean.FALSE);
                }
            } else if (!C2902h.m3839b().m3874c()) {
                m3749a(3000, new AbstractC3003d<Boolean>() { // from class: cn.fly.mcl.b.a.10
                    @Override // cn.fly.tools.utils.AbstractC3003d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo3001a(Boolean bool) {
                        C2902h.m3839b().m3873b(new AbstractC3003d<Boolean>() { // from class: cn.fly.mcl.b.a.10.1
                            @Override // cn.fly.tools.utils.AbstractC3003d
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo3001a(Boolean bool2) {
                                AbstractC3003d abstractC3003d2 = abstractC3003d;
                                if (abstractC3003d2 != null) {
                                    abstractC3003d2.mo3001a(bool2);
                                }
                            }
                        });
                    }
                });
            } else {
                C2902h.m3839b().m3873b(new AbstractC3003d<Boolean>() { // from class: cn.fly.mcl.b.a.2
                    @Override // cn.fly.tools.utils.AbstractC3003d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo3001a(Boolean bool) {
                        AbstractC3003d abstractC3003d2 = abstractC3003d;
                        if (abstractC3003d2 != null) {
                            abstractC3003d2.mo3001a(bool);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
            if (abstractC3003d != null) {
                abstractC3003d.mo3001a(Boolean.FALSE);
            }
        }
    }

    /* renamed from: a */
    public static void m3751a(FlyMCL.ELPMessageListener eLPMessageListener) {
        C2902h.m3839b().m3859a(eLPMessageListener);
    }

    /* renamed from: a */
    public static void m3748a(int i9, BusinessMessageListener businessMessageListener) {
        C2902h.m3839b().m3855a(i9, businessMessageListener);
    }
}
