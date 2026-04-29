package cn.fly.commons.p028a;

import android.os.Handler;
import android.os.Message;
import cn.fly.FlySDK;
import cn.fly.commons.C2721ac;
import cn.fly.commons.C2722ad;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2774d;
import cn.fly.commons.C2780f;
import cn.fly.commons.C2781g;
import cn.fly.commons.C2783i;
import cn.fly.commons.C2785k;
import cn.fly.commons.C2791q;
import cn.fly.commons.C2792r;
import cn.fly.commons.C2798x;
import cn.fly.commons.FlyProduct;
import cn.fly.tools.FlyLog;
import cn.fly.tools.MDP;
import cn.fly.tools.b.c;
import cn.fly.tools.b.h;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.utils.UIHandler;
import cn.fly.tools.utils.d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;

@NBSInstrumented
/* renamed from: cn.fly.commons.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractRunnableC2705c implements Runnable {

    /* renamed from: k */
    private static final WeakHashMap<String, Object> f2736k = new WeakHashMap<>();

    /* renamed from: a */
    protected int f2737a;

    /* renamed from: b */
    protected Object f2738b;

    /* renamed from: c */
    private final String f2739c;

    /* renamed from: d */
    private final String f2740d;

    /* renamed from: e */
    private final long f2741e;

    /* renamed from: f */
    private final long f2742f;

    /* renamed from: g */
    private volatile long f2743g;

    /* renamed from: h */
    private final int f2744h;

    /* renamed from: i */
    private int f2745i;

    /* renamed from: j */
    private boolean f2746j;

    /* renamed from: l */
    private long f2747l;
    public transient NBSRunnableInspect nbsHandler;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractRunnableC2705c(String str, String str2, long j2) {
        this(str, 0L, str2, 0L, j2);
        this.nbsHandler = new NBSRunnableInspect();
    }

    /* renamed from: a */
    public AbstractRunnableC2705c m2673a(boolean z) {
        this.f2746j = z;
        if (z) {
            this.f2747l = 0L;
        }
        return this;
    }

    /* renamed from: a */
    public abstract void mo2652a() throws Throwable;

    /* renamed from: b */
    public void mo2653b() {
        long jMo2695m = mo2695m();
        if (jMo2695m > 0) {
            m2671a(jMo2695m);
        } else {
            this.f2746j = true;
        }
    }

    public AbstractRunnableC2705c(String str, long j2, String str2, long j3, long j4) {
        this.nbsHandler = new NBSRunnableInspect();
        this.f2737a = 0;
        this.f2745i = 0;
        this.f2746j = false;
        this.f2739c = str;
        this.f2740d = str2;
        this.f2741e = j2;
        this.f2742f = j3;
        this.f2744h = getClass().hashCode();
        this.f2747l = j4;
        this.f2743g = System.currentTimeMillis();
    }

    /* renamed from: c */
    public boolean m2685c() {
        return this.f2746j;
    }

    /* renamed from: e */
    public String m2687e() {
        return this.f2739c;
    }

    /* renamed from: f */
    public boolean mo2688f() {
        return ((Long) C2728c.m2953a(this.f2739c, Long.valueOf(this.f2741e))).longValue() != 0 && m2689g();
    }

    /* renamed from: g */
    public final boolean m2689g() {
        if ("bs,l,ol,wi,wl,ext,aa,".contains(this.f2739c + ",")) {
            return C2785k.m3296a().m3313b();
        }
        return true;
    }

    /* renamed from: h */
    public boolean m2690h() {
        return this.f2737a == 0;
    }

    /* renamed from: k */
    public long m2693k() {
        return this.f2743g;
    }

    /* renamed from: l */
    public int m2694l() {
        return this.f2744h;
    }

    /* renamed from: m */
    public long mo2695m() {
        try {
            String str = this.f2740d;
            if (str != null) {
                return Long.parseLong(String.valueOf(C2728c.m2953a(str, Long.valueOf(this.f2742f))));
            }
            return 0L;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return 0L;
        }
    }

    /* renamed from: a */
    public AbstractRunnableC2705c m2672a(Object obj) {
        this.f2738b = obj;
        return this;
    }

    /* renamed from: i */
    public boolean m2691i() {
        if (mo2688f()) {
            C2721ac.f2838a.execute(this);
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public boolean m2692j() {
        boolean zM2974b = C2728c.m2974b();
        boolean zM2980c = C2728c.m2980c();
        if (zM2974b && zM2980c) {
            boolean zMo2688f = mo2688f();
            FlyLog.getInstance().d("slt : " + getClass().getSimpleName() + ", to: " + zM2974b + ", conn: " + zM2980c + ", " + this.f2739c + ": " + zMo2688f + ", key: " + m2674a(this.f2739c, (String) 0) + ", gp: " + mo2695m() + " , oce " + this.f2746j + " , tt " + this.f2737a, new Object[0]);
            return zMo2688f;
        }
        FlyLog.getInstance().d("slt: " + m2687e() + ", to: " + zM2974b + ", conn: " + zM2980c, new Object[0]);
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f2747l > 0) {
            C2714l.m2749a().m2756a(this.f2747l, (long) this, this.f2745i);
            this.f2747l = 0L;
        } else {
            try {
                if (m2690h()) {
                    mo2686d();
                }
                if (m2692j()) {
                    mo2652a();
                }
            } catch (Throwable th) {
                try {
                    FlyLog.getInstance().d(th);
                    mo2653b();
                    int i2 = this.f2737a;
                    if (i2 >= 0) {
                    }
                } finally {
                    mo2653b();
                    int i3 = this.f2737a;
                    if (i3 >= 0) {
                        this.f2737a = i3 + 1;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }
    }

    /* renamed from: a */
    public void m2676a(int i2) {
        this.f2745i = i2;
    }

    /* renamed from: b */
    public TreeMap<String, Object> m2684b(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            TreeMap<String, Object> treeMap = new TreeMap<>();
            h.a aVar = new h.a(obj);
            treeMap.put("ltdmt", Double.valueOf(aVar.b()));
            treeMap.put("lndmt", Double.valueOf(aVar.c()));
            return treeMap;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public <T> T m2674a(String str, T t2) {
        return (T) C2728c.m2953a(str, t2);
    }

    /* renamed from: a */
    public AbstractRunnableC2705c m2671a(long j2) {
        if (j2 > 0) {
            this.f2743g = System.currentTimeMillis() + (j2 * 1000);
            return this;
        }
        this.f2743g = -1L;
        return this;
    }

    /* renamed from: a */
    public void m2680a(final d<HashMap<String, Object>> dVar) {
        if (((Integer) m2674a(C2798x.m3412b("002DcjEf"), (String) 0)).intValue() == 1) {
            DH.requester(FlySDK.getContext()).getPosCommForce(0, 0, true, false).request(new DH.DHResponder() { // from class: cn.fly.commons.a.c.1
                public void onResponse(DH.DHResponse dHResponse) {
                    List<HashMap<String, Object>> listM2675a = AbstractRunnableC2705c.this.m2675a(dHResponse.getPosCommForce(new int[0]));
                    if (listM2675a == null || listM2675a.isEmpty()) {
                        dVar.a((Object) null);
                    } else {
                        dVar.a(listM2675a.get(listM2675a.size() - 1));
                    }
                }
            });
        } else {
            dVar.a((Object) null);
        }
    }

    /* renamed from: a */
    public void m2677a(long j2, String str, Object obj) {
        m2679a(j2, str, obj, false);
    }

    /* renamed from: a */
    public void m2679a(long j2, String str, Object obj, boolean z) {
        m2678a(j2, str, obj, null, z);
    }

    /* renamed from: a */
    public void m2678a(long j2, String str, Object obj, HashMap<String, Object> map, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        final long j3 = j2 > 0 ? (j2 * 1000) + jCurrentTimeMillis : jCurrentTimeMillis;
        final HashMap<String, Object> map2 = new HashMap<>();
        map2.put(C2798x.m3412b("004hNdb^ie"), str);
        map2.put(C2798x.m3412b("004f$cheh8h"), obj);
        map2.put(C2798x.m3412b("008Kcb%cheh]chceKe"), Long.valueOf(jCurrentTimeMillis));
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        if (z) {
            m2680a(new d<HashMap<String, Object>>() { // from class: cn.fly.commons.a.c.2
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void m2696a(HashMap<String, Object> map3) {
                    map2.put(C2798x.m3412b("002bf"), map3);
                    AbstractRunnableC2705c.this.m2683a(map3, map2);
                    C2774d.m3197a().m3207a(j3, map2);
                }
            });
        } else {
            C2774d.m3197a().m3207a(j3, map2);
        }
    }

    /* renamed from: d */
    public void mo2686d() {
    }

    /* renamed from: a */
    public void m2683a(HashMap<String, Object> map, final HashMap<String, Object> map2) {
        if (map == null || C2792r.m3362a(((Long) ResHelper.forceCast(map.get(C2781g.f3104a), Long.valueOf(System.currentTimeMillis()))).longValue(), System.currentTimeMillis())) {
            return;
        }
        DH.requester(FlySDK.getContext()).getPosCommForce(0, 15, false, true).request(new DH.DHResponder() { // from class: cn.fly.commons.a.c.3
            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty()) {
                    return;
                }
                HashMap<String, Object> map3 = AbstractRunnableC2705c.this.m2675a(dHResponse.getPosCommForce(new int[0])).get(r3.size() - 1);
                map3.put("pt", 2);
                map2.put("nl", map3);
            }
        });
    }

    /* renamed from: a */
    public void m2681a(String str, HashMap<String, Object> map) {
        m2682a(str, map, false);
    }

    /* renamed from: a */
    public void m2682a(String str, HashMap<String, Object> map, boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final HashMap<String, Object> map2 = new HashMap<>();
        map2.put(C2798x.m3412b("004h dbMie"), str);
        if (map != null) {
            map2.put(C2798x.m3412b("004Gcb'chc"), map);
        }
        map2.put(C2798x.m3412b("008Icb:cheh=chce5e"), Long.valueOf(jCurrentTimeMillis));
        if (z) {
            m2680a(new d<HashMap<String, Object>>() { // from class: cn.fly.commons.a.c.4
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void m2698a(HashMap<String, Object> map3) {
                    map2.put(C2798x.m3412b("002bf"), map3);
                    AbstractRunnableC2705c.this.m2683a(map3, map2);
                    C2774d.m3197a().m3207a(jCurrentTimeMillis, map2);
                }
            });
        } else {
            C2774d.m3197a().m3207a(jCurrentTimeMillis, map2);
        }
    }

    /* renamed from: a */
    public List<HashMap<String, Object>> m2675a(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h.a aVar = new h.a(it.next());
            try {
                HashMap map = new HashMap();
                map.put("accmt", Float.valueOf(aVar.a()));
                if (aVar.i()) {
                    map.put("vacmt", Float.valueOf(aVar.j()));
                }
                map.put("ltdmt", Double.valueOf(aVar.b()));
                map.put("lndmt", Double.valueOf(aVar.c()));
                map.put(C2781g.f3104a, Long.valueOf(aVar.k()));
                map.put("prvmt", aVar.e());
                map.put("atdmt", Double.valueOf(aVar.f()));
                map.put("brmt", Float.valueOf(aVar.g()));
                map.put("spmt", Float.valueOf(aVar.h()));
                arrayList.add(map);
            } catch (Throwable th) {
                FlyLog.getInstance().d("[cl] glfe " + th, new Object[0]);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m2670a(String str, File file, String str2, String str3) throws Throwable {
        Object objNewInstance;
        Object objInvokeInstanceMethod = ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C2798x.m3412b("014DdiYehSdc_fcRehehedcjUcTcb[e,ci"), new Object[0]);
        ReflectHelper.importClass(C2798x.m3412b("028Ncb%cfQccchdgckehdbehLheGceckekIeZdhdc)fc8ehehedcjVc,cb1e9ci"), C2798x.m3412b("028Ncb%cfQccchdgckehdbehLheGceckekIeZdhdc)fc8ehehedcjVc,cb1e9ci"));
        file.setReadOnly();
        File parentFile = file.getParentFile();
        WeakHashMap<String, Object> weakHashMap = f2736k;
        synchronized (weakHashMap) {
            try {
                objNewInstance = weakHashMap.get(str);
                if (objNewInstance == null) {
                    objNewInstance = ReflectHelper.newInstance(C2798x.m3412b("028(cbOcf=ccchdgckehdbehLheSceckekQe+dhdcJfcMehehedcjEc0cb5eJci"), new Object[]{file.getAbsolutePath(), parentFile.getAbsolutePath(), parentFile.getAbsolutePath(), objInvokeInstanceMethod});
                    weakHashMap.put(str, objNewInstance);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ResHelper.deleteFileAndFolder(parentFile);
        String strM3241a = C2780f.m3241a((FlyProduct) null);
        final Object objInvokeInstanceMethod2 = ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeInstanceMethod(objNewInstance, C2798x.m3412b("009f1cj!cWcbdcHfcAeheh"), new Object[]{str2}), C2798x.m3412b("009_diLehRgbMehg%cjcb"), new Object[]{str3, String.class});
        HashMap map = new HashMap();
        map.put(C2798x.m3412b("004Fcbcfchcb"), strM3241a);
        map.put(C2798x.m3412b("004?cecjchcb"), c.a(FlySDK.getContext()).d().ao());
        map.put(C2798x.m3412b("010=ehcbdgfj*e8ciehchcj9d"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
        map.put(C2798x.m3412b("006ciiMhbVe?db"), C2791q.m3341a());
        map.put(C2798x.m3412b("009ciiMdkDeb9ci5eh"), FlySDK.getAppSecret());
        map.put(C2798x.m3412b("006ZcbcjceGcIch_d"), FlySDK.getDmn().getDomain());
        map.put(C2798x.m3412b("0108decjci:be6ejNhhi@eh"), Boolean.valueOf(FlySDK.checkForceHttps()));
        map.put(C2798x.m3412b("009KdecjciDbe$ddTiKccgg"), Boolean.valueOf(FlySDK.checkV6()));
        Long l2 = (Long) C2728c.m2953a(C2798x.m3412b("004ebeMdh"), 5L);
        l2.longValue();
        map.put(C2798x.m3412b("004ebeRdh"), l2);
        map.put(C2798x.m3412b("002bAcb"), (String) C2728c.m2953a(C2798x.m3412b("002b:cb"), C2798x.m3412b("0066gdgdgegegege")));
        map.put("usridt", C2722ad.m2839f());
        map.put("mdp", MDP.class.getName());
        final String strFromHashMap = HashonHelper.fromHashMap(map);
        ReflectHelper.invokeInstanceMethod(objInvokeInstanceMethod2, C2798x.m3412b("013!ehGeh=ec]bbeOehehcheeUfe"), new Object[]{Boolean.TRUE});
        C2783i.m3267a().m3280a(15);
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.commons.a.c.5
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    C2783i.m3267a().m3280a(16);
                    ReflectHelper.invokeInstanceMethod(objInvokeInstanceMethod2, C2798x.m3412b("006Kch+dIcccjdg-e"), new Object[]{null, new Object[]{strFromHashMap}});
                    C2783i.m3267a().m3280a(17);
                } catch (Throwable th2) {
                    C2783i.m3267a().m3281a(7, th2);
                }
                return false;
            }
        });
    }

    /* renamed from: a */
    public static long m2669a(String str, Long l2) {
        Map map = (Map) C2728c.m2953a(C2798x.m3412b("005.eh1f'chIhReh"), (Object) null);
        if (map == null) {
            return 0L;
        }
        return ((Long) ResHelper.forceCast(map.get(str), l2)).longValue();
    }
}
