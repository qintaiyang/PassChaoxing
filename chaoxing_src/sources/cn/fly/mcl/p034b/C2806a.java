package cn.fly.mcl.p034b;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import anet.channel.request.Request;
import cn.fly.FlySDK;
import cn.fly.apc.C2691a;
import cn.fly.apc.C2698b;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2787m;
import cn.fly.mcl.BusinessMessageListener;
import cn.fly.mcl.C2803a;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.TcpStatus;
import cn.fly.mcl.p033a.C2804a;
import cn.fly.mcl.p033a.C2805b;
import cn.fly.mcl.p035c.C2809b;
import cn.fly.mcl.tcp.C2813b;
import cn.fly.mcl.tcp.C2819h;
import cn.fly.mgs.OnIdChangeListener;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.HttpConnection;
import cn.fly.tools.network.HttpResponseCallback;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.network.StringPart;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.UIHandler;
import cn.fly.tools.utils.d;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.mcl.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2806a {

    /* renamed from: a */
    public static final ExecutorService f3283a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static AtomicBoolean f3284b = new AtomicBoolean(false);

    /* renamed from: c */
    private static NetworkHelper f3285c = new NetworkHelper();

    /* renamed from: d */
    private static CopyOnWriteArraySet<String> f3286d = new CopyOnWriteArraySet<>();

    /* renamed from: cn.fly.mcl.b.a$a */
    public static class a implements C2698b.a {
        private a() {
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0142 -> B:40:0x0151). Please report as a decompilation issue!!! */
        @Override // cn.fly.apc.C2698b.a
        /* renamed from: a */
        public C2691a mo2608a(String str, C2691a c2691a, long j2) {
            C2691a c2691aM3467a = C2804a.m3462a().m3467a(str, c2691a);
            if (c2691aM3467a != null) {
                try {
                    Object obj = c2691aM3467a.f2669d;
                    if (obj != null && (obj instanceof C2805b)) {
                        C2805b c2805b = (C2805b) obj;
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.readTimout = c2805b.f3281f;
                        networkTimeOut.connectionTimeout = c2805b.f3282g;
                        if (Request.Method.POST.equals(c2805b.f3276a)) {
                            c2691aM3467a.f2669d = null;
                            C2806a.m3493a(true, c2805b.f3277b, C2805b.m3477a(c2805b.f3278c), new StringPart().append(c2805b.f3279d), c2805b.f3280e, C2803a.m3458a(c2805b.f3277b, c2691aM3467a), networkTimeOut);
                        } else if (Request.Method.GET.equals(c2805b.f3276a)) {
                            C2804a.m3462a().m3471b(C2806a.m3483a(true, c2805b.f3277b, null, C2805b.m3477a(c2805b.f3278c), networkTimeOut), c2691aM3467a);
                        }
                    } else if (c2691aM3467a.f2666a == 9004) {
                        String string = c2691a.f2670e.getString(C2787m.m3318a("004Rfe.fkf"));
                        long j3 = c2691a.f2670e.getLong("uniqueId");
                        if (!TextUtils.isEmpty(string)) {
                            try {
                                HashMap mapFromJson = HashonHelper.fromJson(C2819h.m3607b().m3619a(C2819h.m3607b().m3647h(), string));
                                String str2 = (String) mapFromJson.get("workId");
                                int iM3595a = C2819h.m3595a((HashMap<String, Object>) mapFromJson, "expire", 0);
                                boolean z = C2819h.m3595a((HashMap<String, Object>) mapFromJson, "needRepeat", 0) == 1;
                                int iM3595a2 = C2819h.m3595a((HashMap<String, Object>) mapFromJson, C2787m.m3318a("004kDge:lh"), 0);
                                String str3 = (String) mapFromJson.get(C2787m.m3318a("004AfeBfkf"));
                                if (iM3595a2 == 1 || iM3595a2 == 2) {
                                    boolean z2 = z;
                                    Bundle bundle = new Bundle();
                                    bundle.putString(C2787m.m3318a("004$fe^fkf"), str3);
                                    bundle.putString("workId", str2);
                                    bundle.putLong("uniqueId", c2691a.f2670e.getLong("uniqueId"));
                                    bundle.putInt("expire", iM3595a);
                                    bundle.putInt("msgType", iM3595a2);
                                    int iM3618a = C2819h.m3607b().m3618a(bundle);
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putBoolean("needRepeat", z2);
                                    bundle2.putInt("repeat", iM3618a);
                                    c2691aM3467a.f2670e = bundle2;
                                } else {
                                    boolean z3 = z;
                                    boolean zM3636a = C2819h.m3607b().m3636a(j3, str2, iM3595a, iM3595a2, str3);
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putBoolean("needRepeat", z3);
                                    bundle3.putInt("repeat", zM3636a ? 1 : 0);
                                    c2691aM3467a.f2670e = bundle3;
                                }
                            } catch (Throwable th) {
                                C2809b.m3533a().m3536a(th);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    C2809b.m3533a().m3536a(th2);
                }
            }
            return c2691aM3467a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m3501d(final int i2) {
        boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
        C2809b.m3533a().m3537b("tp rgs, main p: " + zIsInMainProcess);
        final boolean z = !zIsInMainProcess && C2804a.m3462a().m3472b();
        m3486a(5000, new d<Boolean>() { // from class: cn.fly.mcl.b.a.4
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void m3509a(Boolean bool) {
                if (bool.booleanValue()) {
                    C2819h.m3607b().m3648i();
                    C2819h.m3607b().m3639b(TcpStatus.obtain(10));
                } else if (z || C2819h.m3607b().m3634a()) {
                    C2819h.m3607b().m3639b(TcpStatus.obtain(22));
                } else {
                    C2806a.m3496b(i2 + 1, 30);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3496b(final int i2, int i3) {
        C2809b.m3533a().m3537b("sched: count: " + i2 + ", delay: " + i3);
        UIHandler.sendEmptyMessageDelayed(0, (long) (i3 * 1000), new Handler.Callback() { // from class: cn.fly.mcl.b.a.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    if (!C2819h.m3607b().m3642c()) {
                        C2806a.f3283a.execute(C2806a.m3498c(i2));
                        return false;
                    }
                    return false;
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                    return false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static Runnable m3498c(final int i2) {
        return new Runnable() { // from class: cn.fly.mcl.b.a.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C2806a.m3501d(i2);
                } catch (Throwable th) {
                    C2809b.m3533a().m3536a(th);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* renamed from: a */
    public static void m3487a(Context context, String str, String str2) {
        Context applicationContext;
        C2809b.m3533a().m3534a("mcl ini");
        if (context == null) {
            applicationContext = FlySDK.getContext();
        } else {
            applicationContext = context.getApplicationContext();
        }
        C2819h.m3607b().m3625a(applicationContext, str, str2);
        C2804a.m3462a().m3469a(applicationContext, new a());
        C2723ae.m2847b().m2860a("use_config", false);
        m3496b(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3497b(final d<Void> dVar) {
        if (!C2804a.m3462a().m3472b()) {
            C2804a.m3462a().m3470a(new d<Void>() { // from class: cn.fly.mcl.b.a.9
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void m3524a(Void r2) {
                    d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.a((Object) null);
                    }
                }
            });
        } else if (dVar != null) {
            dVar.a((Object) null);
        }
    }

    /* renamed from: d */
    private static void m3500d() {
        try {
            if (!f3284b.getAndSet(true)) {
                boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
                C2809b.m3533a().m3537b("rgs tp, main p: " + zIsInMainProcess);
                if (zIsInMainProcess) {
                    if (!C2819h.m3607b().f3358g) {
                        f3284b.set(false);
                    } else if (C2819h.m3607b().m3643d()) {
                        C2819h.m3607b().m3624a(3000, new d<Boolean>() { // from class: cn.fly.mcl.b.a.7
                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                            public void m3519a(Boolean bool) {
                                if (!bool.booleanValue()) {
                                    C2809b.m3533a().m3534a("tp reg failed");
                                } else {
                                    C2813b.m3560a();
                                    C2806a.f3284b.set(false);
                                }
                            }
                        });
                    } else {
                        f3283a.execute(new Runnable() { // from class: cn.fly.mcl.b.a.8
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    if (!C2819h.m3607b().m3642c()) {
                                        if (!C2819h.m3607b().m3643d()) {
                                            C2819h.m3607b().m3645f();
                                        }
                                        C2819h.m3607b().m3631a(new d<Boolean>() { // from class: cn.fly.mcl.b.a.8.1
                                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                            public void m3521a(Boolean bool) {
                                                if (C2819h.m3607b().f3360i) {
                                                    return;
                                                }
                                                C2806a.m3497b(new d<Void>() { // from class: cn.fly.mcl.b.a.8.1.1
                                                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                                    public void m3522a(Void r1) {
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
    public static long m3494b() {
        C2819h.m3607b().m3646g();
        return C2819h.m3607b().f3363l;
    }

    /* renamed from: a */
    private static void m3486a(int i2, final d<Boolean> dVar) {
        boolean zIsInMainProcess;
        if (f3284b.getAndSet(true)) {
            return;
        }
        try {
            zIsInMainProcess = DH.SyncMtd.isInMainProcess();
            C2809b.m3533a().m3537b("init tp, main p: " + zIsInMainProcess);
        } finally {
            try {
            } finally {
            }
        }
        if (zIsInMainProcess) {
            C2819h.m3607b().m3645f();
            if (!C2819h.m3607b().f3358g) {
                f3284b.set(false);
                C2819h.m3607b().m3628a(TcpStatus.obtain(21).setDetailedMsg("global: " + C2819h.m3607b().f3358g));
                if (dVar != null) {
                    dVar.a(Boolean.FALSE);
                }
            } else if (C2819h.m3607b().m3643d()) {
                C2819h.m3607b().m3624a(i2, new d<Boolean>() { // from class: cn.fly.mcl.b.a.5
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void m3511a(Boolean bool) {
                        if (!bool.booleanValue()) {
                            C2809b.m3533a().m3534a("tp reg failed");
                            C2806a.m3497b(new d<Void>() { // from class: cn.fly.mcl.b.a.5.2
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void m3514a(Void r2) {
                                    C2806a.f3284b.set(false);
                                    d dVar2 = dVar;
                                    if (dVar2 != null) {
                                        dVar2.a(Boolean.FALSE);
                                    }
                                }
                            });
                            return;
                        }
                        C2813b.m3560a();
                        if (!C2819h.m3607b().f3360i) {
                            C2806a.m3497b(new d<Void>() { // from class: cn.fly.mcl.b.a.5.1
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void m3512a(Void r2) {
                                    C2806a.f3284b.set(false);
                                    d dVar2 = dVar;
                                    if (dVar2 != null) {
                                        dVar2.a(Boolean.TRUE);
                                    }
                                }
                            });
                            return;
                        }
                        C2806a.f3284b.set(false);
                        d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.a(Boolean.TRUE);
                        }
                    }
                });
            } else {
                C2819h.m3607b().m3628a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + C2819h.m3607b().f3358g + ", connect: " + C2819h.m3607b().f3359h + ")"));
                C2809b.m3533a().m3534a("tp reg avail false");
            }
        }
        C2819h.m3607b().m3628a(TcpStatus.obtain(21).setDetailedMsg("sub process"));
        m3497b(new d<Void>() { // from class: cn.fly.mcl.b.a.6
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void m3516a(Void r2) {
                C2806a.f3284b.set(false);
                d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.a(Boolean.FALSE);
                }
            }
        });
    }

    /* renamed from: a */
    public static String m3483a(boolean z, String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z && (copyOnWriteArraySet = f3286d) != null) {
            Iterator<String> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    String strHttpGetNew = f3285c.httpGetNew(str, map, map2, networkTimeOut);
                    C2809b.m3533a().m3534a("mcl htp");
                    return strHttpGetNew;
                }
            }
        }
        if (map != null) {
            String strM3482a = m3482a(map);
            if (strM3482a.length() > 0) {
                str = str + "?" + strM3482a;
            }
            map = null;
        }
        if (C2819h.m3607b().m3644e()) {
            if (!C2819h.m3607b().m3642c()) {
                m3500d();
            }
            if (C2819h.m3607b().m3642c()) {
                HashMap<String, Object> mapM3620a = C2819h.m3607b().m3620a(PointerIconCompat.TYPE_WAIT, networkTimeOut.readTimout, m3480a(Request.Method.GET, str, map2, null));
                if (mapM3620a != null) {
                    C2809b.m3533a().m3534a("mcl tp");
                    return HashonHelper.fromHashMap(mapM3620a);
                }
                if (!z) {
                    String strHttpGetNew2 = f3285c.httpGetNew(str, map, map2, networkTimeOut);
                    C2809b.m3533a().m3534a("mcl htp");
                    return strHttpGetNew2;
                }
            }
        }
        if (z) {
            return null;
        }
        if (C2819h.m3607b().m3644e()) {
            if (!C2804a.m3462a().m3472b()) {
                m3496b(5, 0);
            }
            return m3481a(str, map2, networkTimeOut);
        }
        return f3285c.httpGetNew(str, (HashMap) null, map2, networkTimeOut);
    }

    /* renamed from: a */
    public static void m3493a(boolean z, String str, HashMap<String, String> map, StringPart stringPart, int i2, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z && (copyOnWriteArraySet = f3286d) != null && !copyOnWriteArraySet.isEmpty()) {
            Iterator<String> it = f3286d.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    f3285c.rawPost(str, map, stringPart, i2, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (C2819h.m3607b().m3644e()) {
            if (!C2819h.m3607b().m3642c()) {
                m3500d();
            }
            if (C2819h.m3607b().m3642c()) {
                HashMap<String, Object> mapM3620a = C2819h.m3607b().m3620a(PointerIconCompat.TYPE_WAIT, networkTimeOut.readTimout, m3480a(Request.Method.POST, str, map, stringPart));
                if (mapM3620a != null) {
                    httpResponseCallback.onResponse(C2803a.m3457a(new C2807b(mapM3620a)));
                    return;
                } else if (!z) {
                    f3285c.rawPost(str, map, stringPart, i2, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (z) {
            httpResponseCallback.onResponse((HttpConnection) null);
        } else {
            if (C2819h.m3607b().m3644e()) {
                if (!C2804a.m3462a().m3472b()) {
                    m3496b(5, 0);
                }
                m3492a(str, map, stringPart, i2, httpResponseCallback, networkTimeOut);
                return;
            }
            f3285c.rawPost(str, map, stringPart, i2, httpResponseCallback, networkTimeOut);
        }
    }

    /* renamed from: a */
    private static String m3480a(String str, String str2, HashMap<String, String> map, StringPart stringPart) {
        HashMap map2 = new HashMap();
        map2.put(C2787m.m3318a("004k>geSlh"), str);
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
    private static String m3481a(String str, HashMap<String, String> map, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        String strM3468a = C2804a.m3462a().m3468a(Request.Method.GET, str, map, null, 0, networkTimeOut);
        if (!TextUtils.isEmpty(strM3468a)) {
            C2809b.m3533a().m3534a("mcl apc");
            return strM3468a;
        }
        String strHttpGetNew = f3285c.httpGetNew(str, (HashMap) null, map, networkTimeOut);
        C2809b.m3533a().m3534a("mcl htp");
        return strHttpGetNew;
    }

    /* renamed from: a */
    private static void m3492a(String str, HashMap<String, String> map, StringPart stringPart, int i2, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        String strM3468a = C2804a.m3462a().m3468a(Request.Method.POST, str, map, stringPart, i2, networkTimeOut);
        if (!TextUtils.isEmpty(strM3468a)) {
            httpResponseCallback.onResponse(C2803a.m3457a(new C2807b(HashonHelper.fromJson(strM3468a), true)));
        } else {
            f3285c.rawPost(str, map, stringPart, i2, httpResponseCallback, networkTimeOut);
        }
    }

    /* renamed from: a */
    private static String m3482a(HashMap<String, Object> map) throws Throwable {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String strUrlEncode = Data.urlEncode(entry.getKey(), "utf-8");
            String strUrlEncode2 = entry.getValue() == null ? "" : Data.urlEncode(String.valueOf(entry.getValue()), "utf-8");
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(strUrlEncode);
            sb.append('=');
            sb.append(strUrlEncode2);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m3479a() {
        C2819h.m3607b().m3646g();
        return C2819h.m3607b().f3362k;
    }

    /* renamed from: a */
    public static void m3489a(OnIdChangeListener onIdChangeListener) {
        C2819h.m3607b().m3630a(onIdChangeListener);
        C2819h.m3607b().m3646g();
    }

    /* renamed from: a */
    public static void m3491a(String str, long j2, final d<Boolean> dVar) {
        C2819h.m3607b().m3633a(str, j2);
        try {
            if (!C2819h.m3607b().m3643d()) {
                if (dVar != null) {
                    dVar.a(Boolean.FALSE);
                }
            } else if (!C2819h.m3607b().m3642c()) {
                m3486a(3000, new d<Boolean>() { // from class: cn.fly.mcl.b.a.10
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void m3503a(Boolean bool) {
                        C2819h.m3607b().m3641b(new d<Boolean>() { // from class: cn.fly.mcl.b.a.10.1
                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                            public void m3505a(Boolean bool2) {
                                d dVar2 = dVar;
                                if (dVar2 != null) {
                                    dVar2.a(bool2);
                                }
                            }
                        });
                    }
                });
            } else {
                C2819h.m3607b().m3641b(new d<Boolean>() { // from class: cn.fly.mcl.b.a.2
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void m3507a(Boolean bool) {
                        d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.a(bool);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
            if (dVar != null) {
                dVar.a(Boolean.FALSE);
            }
        }
    }

    /* renamed from: a */
    public static void m3488a(FlyMCL.ELPMessageListener eLPMessageListener) {
        C2819h.m3607b().m3627a(eLPMessageListener);
    }

    /* renamed from: a */
    public static void m3485a(int i2, BusinessMessageListener businessMessageListener) {
        C2819h.m3607b().m3623a(i2, businessMessageListener);
    }
}
