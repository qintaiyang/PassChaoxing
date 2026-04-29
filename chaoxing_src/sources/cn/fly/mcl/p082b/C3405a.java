package cn.fly.mcl.p082b;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.apc.C3290a;
import cn.fly.apc.C3297b;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3386m;
import cn.fly.mcl.BusinessMessageListener;
import cn.fly.mcl.C3402a;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.TcpStatus;
import cn.fly.mcl.p081a.C3403a;
import cn.fly.mcl.p081a.C3404b;
import cn.fly.mcl.p083c.C3408b;
import cn.fly.mcl.tcp.C3412b;
import cn.fly.mcl.tcp.C3418h;
import cn.fly.mgs.OnIdChangeListener;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.HttpResponseCallback;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.network.StringPart;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.UIHandler;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.C36700v0;
import p563f2.C32947a;

/* renamed from: cn.fly.mcl.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3405a {

    /* renamed from: a */
    public static final ExecutorService f5232a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static AtomicBoolean f5233b = new AtomicBoolean(false);

    /* renamed from: c */
    private static NetworkHelper f5234c = new NetworkHelper();

    /* renamed from: d */
    private static CopyOnWriteArraySet<String> f5235d = new CopyOnWriteArraySet<>();

    /* renamed from: cn.fly.mcl.b.a$a */
    public static class a implements C3297b.a {
        private a() {
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0142 -> B:40:0x0151). Please report as a decompilation issue!!! */
        @Override // cn.fly.apc.C3297b.a
        /* renamed from: a */
        public C3290a mo6204a(String str, C3290a c3290a, long j11) {
            C3290a c3290aM7023a = C3403a.m7018a().m7023a(str, c3290a);
            if (c3290aM7023a != null) {
                try {
                    Object obj = c3290aM7023a.f4618d;
                    if (obj != null && (obj instanceof C3404b)) {
                        C3404b c3404b = (C3404b) obj;
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.readTimout = c3404b.f5230f;
                        networkTimeOut.connectionTimeout = c3404b.f5231g;
                        if ("POST".equals(c3404b.f5225a)) {
                            c3290aM7023a.f4618d = null;
                            C3405a.m7047a(true, c3404b.f5226b, C3404b.m7031a(c3404b.f5227c), new StringPart().append(c3404b.f5228d), c3404b.f5229e, C3402a.m7014a(c3404b.f5226b, c3290aM7023a), networkTimeOut);
                        } else if ("GET".equals(c3404b.f5225a)) {
                            C3403a.m7018a().m7027b(C3405a.m7037a(true, c3404b.f5226b, null, C3404b.m7031a(c3404b.f5227c), networkTimeOut), c3290aM7023a);
                        }
                    } else if (c3290aM7023a.f4615a == 9004) {
                        String string = c3290a.f4619e.getString(C3386m.m6881a("004Rfe.fkf"));
                        long j12 = c3290a.f4619e.getLong("uniqueId");
                        if (!TextUtils.isEmpty(string)) {
                            try {
                                HashMap mapFromJson = HashonHelper.fromJson(C3418h.m7130b().m7142a(C3418h.m7130b().m7170h(), string));
                                String str2 = (String) mapFromJson.get("workId");
                                int iM7118a = C3418h.m7118a((HashMap<String, Object>) mapFromJson, "expire", 0);
                                boolean z11 = C3418h.m7118a((HashMap<String, Object>) mapFromJson, "needRepeat", 0) == 1;
                                int iM7118a2 = C3418h.m7118a((HashMap<String, Object>) mapFromJson, C3386m.m6881a("004kDge:lh"), 0);
                                String str3 = (String) mapFromJson.get(C3386m.m6881a("004AfeBfkf"));
                                if (iM7118a2 == 1 || iM7118a2 == 2) {
                                    boolean z12 = z11;
                                    Bundle bundle = new Bundle();
                                    bundle.putString(C3386m.m6881a("004$fe^fkf"), str3);
                                    bundle.putString("workId", str2);
                                    bundle.putLong("uniqueId", c3290a.f4619e.getLong("uniqueId"));
                                    bundle.putInt("expire", iM7118a);
                                    bundle.putInt("msgType", iM7118a2);
                                    int iM7141a = C3418h.m7130b().m7141a(bundle);
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putBoolean("needRepeat", z12);
                                    bundle2.putInt(ConfigurationName.TCP_PING_REPEAT, iM7141a);
                                    c3290aM7023a.f4619e = bundle2;
                                } else {
                                    boolean z13 = z11;
                                    boolean zM7159a = C3418h.m7130b().m7159a(j12, str2, iM7118a, iM7118a2, str3);
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putBoolean("needRepeat", z13);
                                    bundle3.putInt(ConfigurationName.TCP_PING_REPEAT, zM7159a ? 1 : 0);
                                    c3290aM7023a.f4619e = bundle3;
                                }
                            } catch (Throwable th2) {
                                C3408b.m7063a().m7066a(th2);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    C3408b.m7063a().m7066a(th3);
                }
            }
            return c3290aM7023a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m7055d(final int i11) {
        boolean zIsInMainProcess = C3479DH.SyncMtd.isInMainProcess();
        C3408b.m7063a().m7067b("tp rgs, main p: " + zIsInMainProcess);
        final boolean z11 = !zIsInMainProcess && C3403a.m7018a().m7028b();
        m7040a(5000, new AbstractC3519d<Boolean>() { // from class: cn.fly.mcl.b.a.4
            @Override // cn.fly.tools.utils.AbstractC3519d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo6292a(Boolean bool) {
                if (bool.booleanValue()) {
                    C3418h.m7130b().m7171i();
                    C3418h.m7130b().m7162b(TcpStatus.obtain(10));
                } else if (z11 || C3418h.m7130b().m7157a()) {
                    C3418h.m7130b().m7162b(TcpStatus.obtain(22));
                } else {
                    C3405a.m7050b(i11 + 1, 30);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m7050b(final int i11, int i12) {
        C3408b.m7063a().m7067b("sched: count: " + i11 + ", delay: " + i12);
        UIHandler.sendEmptyMessageDelayed(0, (long) (i12 * 1000), new Handler.Callback() { // from class: cn.fly.mcl.b.a.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    if (!C3418h.m7130b().m7165c()) {
                        C3405a.f5232a.execute(C3405a.m7052c(i11));
                        return false;
                    }
                    return false;
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                    return false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static Runnable m7052c(final int i11) {
        return new Runnable() { // from class: cn.fly.mcl.b.a.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C3405a.m7055d(i11);
                } catch (Throwable th2) {
                    C3408b.m7063a().m7066a(th2);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* renamed from: a */
    public static void m7041a(Context context, String str, String str2) {
        Context applicationContext;
        C3408b.m7063a().m7064a("mcl ini");
        if (context == null) {
            applicationContext = FlySDK.getContext();
        } else {
            applicationContext = context.getApplicationContext();
        }
        C3418h.m7130b().m7148a(applicationContext, str, str2);
        C3403a.m7018a().m7025a(applicationContext, new a());
        C3322ae.m6432b().m6445a("use_config", false);
        m7050b(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m7051b(final AbstractC3519d<Void> abstractC3519d) {
        if (!C3403a.m7018a().m7028b()) {
            C3403a.m7018a().m7026a(new AbstractC3519d<Void>() { // from class: cn.fly.mcl.b.a.9
                @Override // cn.fly.tools.utils.AbstractC3519d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo6292a(Void r22) {
                    AbstractC3519d abstractC3519d2 = abstractC3519d;
                    if (abstractC3519d2 != null) {
                        abstractC3519d2.mo6292a(null);
                    }
                }
            });
        } else if (abstractC3519d != null) {
            abstractC3519d.mo6292a(null);
        }
    }

    /* renamed from: d */
    private static void m7054d() {
        try {
            if (!f5233b.getAndSet(true)) {
                boolean zIsInMainProcess = C3479DH.SyncMtd.isInMainProcess();
                C3408b.m7063a().m7067b("rgs tp, main p: " + zIsInMainProcess);
                if (zIsInMainProcess) {
                    if (!C3418h.m7130b().f5307g) {
                        f5233b.set(false);
                    } else if (C3418h.m7130b().m7166d()) {
                        C3418h.m7130b().m7147a(3000, new AbstractC3519d<Boolean>() { // from class: cn.fly.mcl.b.a.7
                            @Override // cn.fly.tools.utils.AbstractC3519d
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo6292a(Boolean bool) {
                                if (!bool.booleanValue()) {
                                    C3408b.m7063a().m7064a("tp reg failed");
                                } else {
                                    C3412b.m7089a();
                                    C3405a.f5233b.set(false);
                                }
                            }
                        });
                    } else {
                        f5232a.execute(new Runnable() { // from class: cn.fly.mcl.b.a.8
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    if (!C3418h.m7130b().m7165c()) {
                                        if (!C3418h.m7130b().m7166d()) {
                                            C3418h.m7130b().m7168f();
                                        }
                                        C3418h.m7130b().m7154a(new AbstractC3519d<Boolean>() { // from class: cn.fly.mcl.b.a.8.1
                                            @Override // cn.fly.tools.utils.AbstractC3519d
                                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                            public void mo6292a(Boolean bool) {
                                                if (C3418h.m7130b().f5309i) {
                                                    return;
                                                }
                                                C3405a.m7051b(new AbstractC3519d<Void>() { // from class: cn.fly.mcl.b.a.8.1.1
                                                    @Override // cn.fly.tools.utils.AbstractC3519d
                                                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                                    public void mo6292a(Void r12) {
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
    public static long m7048b() {
        C3418h.m7130b().m7169g();
        return C3418h.m7130b().f5312l;
    }

    /* renamed from: a */
    private static void m7040a(int i11, final AbstractC3519d<Boolean> abstractC3519d) {
        boolean zIsInMainProcess;
        if (f5233b.getAndSet(true)) {
            return;
        }
        try {
            zIsInMainProcess = C3479DH.SyncMtd.isInMainProcess();
            C3408b.m7063a().m7067b("init tp, main p: " + zIsInMainProcess);
        } finally {
            try {
            } finally {
            }
        }
        if (zIsInMainProcess) {
            C3418h.m7130b().m7168f();
            if (!C3418h.m7130b().f5307g) {
                f5233b.set(false);
                C3418h.m7130b().m7151a(TcpStatus.obtain(21).setDetailedMsg("global: " + C3418h.m7130b().f5307g));
                if (abstractC3519d != null) {
                    abstractC3519d.mo6292a(Boolean.FALSE);
                }
            } else if (C3418h.m7130b().m7166d()) {
                C3418h.m7130b().m7147a(i11, new AbstractC3519d<Boolean>() { // from class: cn.fly.mcl.b.a.5
                    @Override // cn.fly.tools.utils.AbstractC3519d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo6292a(Boolean bool) {
                        if (!bool.booleanValue()) {
                            C3408b.m7063a().m7064a("tp reg failed");
                            C3405a.m7051b(new AbstractC3519d<Void>() { // from class: cn.fly.mcl.b.a.5.2
                                @Override // cn.fly.tools.utils.AbstractC3519d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo6292a(Void r22) {
                                    C3405a.f5233b.set(false);
                                    AbstractC3519d abstractC3519d2 = abstractC3519d;
                                    if (abstractC3519d2 != null) {
                                        abstractC3519d2.mo6292a(Boolean.FALSE);
                                    }
                                }
                            });
                            return;
                        }
                        C3412b.m7089a();
                        if (!C3418h.m7130b().f5309i) {
                            C3405a.m7051b(new AbstractC3519d<Void>() { // from class: cn.fly.mcl.b.a.5.1
                                @Override // cn.fly.tools.utils.AbstractC3519d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo6292a(Void r22) {
                                    C3405a.f5233b.set(false);
                                    AbstractC3519d abstractC3519d2 = abstractC3519d;
                                    if (abstractC3519d2 != null) {
                                        abstractC3519d2.mo6292a(Boolean.TRUE);
                                    }
                                }
                            });
                            return;
                        }
                        C3405a.f5233b.set(false);
                        AbstractC3519d abstractC3519d2 = abstractC3519d;
                        if (abstractC3519d2 != null) {
                            abstractC3519d2.mo6292a(Boolean.TRUE);
                        }
                    }
                });
            } else {
                C3418h.m7130b().m7151a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + C3418h.m7130b().f5307g + ", connect: " + C3418h.m7130b().f5308h + ")"));
                C3408b.m7063a().m7064a("tp reg avail false");
            }
        }
        C3418h.m7130b().m7151a(TcpStatus.obtain(21).setDetailedMsg("sub process"));
        m7051b(new AbstractC3519d<Void>() { // from class: cn.fly.mcl.b.a.6
            @Override // cn.fly.tools.utils.AbstractC3519d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo6292a(Void r22) {
                C3405a.f5233b.set(false);
                AbstractC3519d abstractC3519d2 = abstractC3519d;
                if (abstractC3519d2 != null) {
                    abstractC3519d2.mo6292a(Boolean.FALSE);
                }
            }
        });
    }

    /* renamed from: a */
    public static String m7037a(boolean z11, String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z11 && (copyOnWriteArraySet = f5235d) != null) {
            Iterator<String> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    String strHttpGetNew = f5234c.httpGetNew(str, map, map2, networkTimeOut);
                    C3408b.m7063a().m7064a("mcl htp");
                    return strHttpGetNew;
                }
            }
        }
        if (map != null) {
            String strM7036a = m7036a(map);
            if (strM7036a.length() > 0) {
                str = str + "?" + strM7036a;
            }
            map = null;
        }
        if (C3418h.m7130b().m7167e()) {
            if (!C3418h.m7130b().m7165c()) {
                m7054d();
            }
            if (C3418h.m7130b().m7165c()) {
                HashMap<String, Object> mapM7143a = C3418h.m7130b().m7143a(1004, networkTimeOut.readTimout, m7034a("GET", str, map2, null));
                if (mapM7143a != null) {
                    C3408b.m7063a().m7064a("mcl tp");
                    return HashonHelper.fromHashMap(mapM7143a);
                }
                if (!z11) {
                    String strHttpGetNew2 = f5234c.httpGetNew(str, map, map2, networkTimeOut);
                    C3408b.m7063a().m7064a("mcl htp");
                    return strHttpGetNew2;
                }
            }
        }
        if (z11) {
            return null;
        }
        if (C3418h.m7130b().m7167e()) {
            if (!C3403a.m7018a().m7028b()) {
                m7050b(5, 0);
            }
            return m7035a(str, map2, networkTimeOut);
        }
        return f5234c.httpGetNew(str, null, map2, networkTimeOut);
    }

    /* renamed from: a */
    public static void m7047a(boolean z11, String str, HashMap<String, String> map, StringPart stringPart, int i11, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z11 && (copyOnWriteArraySet = f5235d) != null && !copyOnWriteArraySet.isEmpty()) {
            Iterator<String> it = f5235d.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    f5234c.rawPost(str, map, stringPart, i11, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (C3418h.m7130b().m7167e()) {
            if (!C3418h.m7130b().m7165c()) {
                m7054d();
            }
            if (C3418h.m7130b().m7165c()) {
                HashMap<String, Object> mapM7143a = C3418h.m7130b().m7143a(1004, networkTimeOut.readTimout, m7034a("POST", str, map, stringPart));
                if (mapM7143a != null) {
                    httpResponseCallback.onResponse(C3402a.m7013a(new C3406b(mapM7143a)));
                    return;
                } else if (!z11) {
                    f5234c.rawPost(str, map, stringPart, i11, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (z11) {
            httpResponseCallback.onResponse(null);
        } else {
            if (C3418h.m7130b().m7167e()) {
                if (!C3403a.m7018a().m7028b()) {
                    m7050b(5, 0);
                }
                m7046a(str, map, stringPart, i11, httpResponseCallback, networkTimeOut);
                return;
            }
            f5234c.rawPost(str, map, stringPart, i11, httpResponseCallback, networkTimeOut);
        }
    }

    /* renamed from: a */
    private static String m7034a(String str, String str2, HashMap<String, String> map, StringPart stringPart) {
        HashMap map2 = new HashMap();
        map2.put(C3386m.m6881a("004k>geSlh"), str);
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
    private static String m7035a(String str, HashMap<String, String> map, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        String strM7024a = C3403a.m7018a().m7024a("GET", str, map, null, 0, networkTimeOut);
        if (!TextUtils.isEmpty(strM7024a)) {
            C3408b.m7063a().m7064a("mcl apc");
            return strM7024a;
        }
        String strHttpGetNew = f5234c.httpGetNew(str, null, map, networkTimeOut);
        C3408b.m7063a().m7064a("mcl htp");
        return strHttpGetNew;
    }

    /* renamed from: a */
    private static void m7046a(String str, HashMap<String, String> map, StringPart stringPart, int i11, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        String strM7024a = C3403a.m7018a().m7024a("POST", str, map, stringPart, i11, networkTimeOut);
        if (!TextUtils.isEmpty(strM7024a)) {
            httpResponseCallback.onResponse(C3402a.m7013a(new C3406b(HashonHelper.fromJson(strM7024a), true)));
        } else {
            f5234c.rawPost(str, map, stringPart, i11, httpResponseCallback, networkTimeOut);
        }
    }

    /* renamed from: a */
    private static String m7036a(HashMap<String, Object> map) throws Throwable {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String strUrlEncode = Data.urlEncode(entry.getKey(), "utf-8");
            String strUrlEncode2 = entry.getValue() == null ? "" : Data.urlEncode(String.valueOf(entry.getValue()), "utf-8");
            if (sb2.length() > 0) {
                sb2.append(C36700v0.f136560d);
            }
            sb2.append(strUrlEncode);
            sb2.append(C32947a.f126952h);
            sb2.append(strUrlEncode2);
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static String m7033a() {
        C3418h.m7130b().m7169g();
        return C3418h.m7130b().f5311k;
    }

    /* renamed from: a */
    public static void m7043a(OnIdChangeListener onIdChangeListener) {
        C3418h.m7130b().m7153a(onIdChangeListener);
        C3418h.m7130b().m7169g();
    }

    /* renamed from: a */
    public static void m7045a(String str, long j11, final AbstractC3519d<Boolean> abstractC3519d) {
        C3418h.m7130b().m7156a(str, j11);
        try {
            if (!C3418h.m7130b().m7166d()) {
                if (abstractC3519d != null) {
                    abstractC3519d.mo6292a(Boolean.FALSE);
                }
            } else if (!C3418h.m7130b().m7165c()) {
                m7040a(3000, new AbstractC3519d<Boolean>() { // from class: cn.fly.mcl.b.a.10
                    @Override // cn.fly.tools.utils.AbstractC3519d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo6292a(Boolean bool) {
                        C3418h.m7130b().m7164b(new AbstractC3519d<Boolean>() { // from class: cn.fly.mcl.b.a.10.1
                            @Override // cn.fly.tools.utils.AbstractC3519d
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo6292a(Boolean bool2) {
                                AbstractC3519d abstractC3519d2 = abstractC3519d;
                                if (abstractC3519d2 != null) {
                                    abstractC3519d2.mo6292a(bool2);
                                }
                            }
                        });
                    }
                });
            } else {
                C3418h.m7130b().m7164b(new AbstractC3519d<Boolean>() { // from class: cn.fly.mcl.b.a.2
                    @Override // cn.fly.tools.utils.AbstractC3519d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo6292a(Boolean bool) {
                        AbstractC3519d abstractC3519d2 = abstractC3519d;
                        if (abstractC3519d2 != null) {
                            abstractC3519d2.mo6292a(bool);
                        }
                    }
                });
            }
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
            if (abstractC3519d != null) {
                abstractC3519d.mo6292a(Boolean.FALSE);
            }
        }
    }

    /* renamed from: a */
    public static void m7042a(FlyMCL.ELPMessageListener eLPMessageListener) {
        C3418h.m7130b().m7150a(eLPMessageListener);
    }

    /* renamed from: a */
    public static void m7039a(int i11, BusinessMessageListener businessMessageListener) {
        C3418h.m7130b().m7146a(i11, businessMessageListener);
    }
}
