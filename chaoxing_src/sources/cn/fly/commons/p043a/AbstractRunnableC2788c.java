package cn.fly.commons.p043a;

import android.os.Handler;
import android.os.Message;
import cn.fly.FlySDK;
import cn.fly.commons.C2804ac;
import cn.fly.commons.C2805ad;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2857d;
import cn.fly.commons.C2863f;
import cn.fly.commons.C2864g;
import cn.fly.commons.C2866i;
import cn.fly.commons.C2868k;
import cn.fly.commons.C2874q;
import cn.fly.commons.C2875r;
import cn.fly.commons.C2881x;
import cn.fly.commons.FlyProduct;
import cn.fly.tools.FlyLog;
import cn.fly.tools.MDP;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.p053b.C2938h;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.utils.UIHandler;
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
public abstract class AbstractRunnableC2788c implements Runnable {

    /* renamed from: k */
    private static final WeakHashMap<String, Object> f2978k = new WeakHashMap<>();

    /* renamed from: a */
    protected int f2979a;

    /* renamed from: b */
    protected Object f2980b;

    /* renamed from: c */
    private final String f2981c;

    /* renamed from: d */
    private final String f2982d;

    /* renamed from: e */
    private final long f2983e;

    /* renamed from: f */
    private final long f2984f;

    /* renamed from: g */
    private volatile long f2985g;

    /* renamed from: h */
    private final int f2986h;

    /* renamed from: i */
    private int f2987i;

    /* renamed from: j */
    private boolean f2988j;

    /* renamed from: l */
    private long f2989l;
    public transient NBSRunnableInspect nbsHandler;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractRunnableC2788c(String str, String str2, long j9) {
        this(str, 0L, str2, 0L, j9);
        this.nbsHandler = new NBSRunnableInspect();
    }

    /* renamed from: a */
    public AbstractRunnableC2788c m2978a(boolean z9) {
        this.f2988j = z9;
        if (z9) {
            this.f2989l = 0L;
        }
        return this;
    }

    /* renamed from: a */
    public abstract void mo2957a() throws Throwable;

    /* renamed from: b */
    public void mo2958b() {
        long jMo3000m = mo3000m();
        if (jMo3000m > 0) {
            m2976a(jMo3000m);
        } else {
            this.f2988j = true;
        }
    }

    public AbstractRunnableC2788c(String str, long j9, String str2, long j10, long j11) {
        this.nbsHandler = new NBSRunnableInspect();
        this.f2979a = 0;
        this.f2987i = 0;
        this.f2988j = false;
        this.f2981c = str;
        this.f2982d = str2;
        this.f2983e = j9;
        this.f2984f = j10;
        this.f2986h = getClass().hashCode();
        this.f2989l = j11;
        this.f2985g = System.currentTimeMillis();
    }

    /* renamed from: c */
    public boolean m2990c() {
        return this.f2988j;
    }

    /* renamed from: e */
    public String m2992e() {
        return this.f2981c;
    }

    /* renamed from: f */
    public boolean mo2993f() {
        return ((Long) C2811c.m3241a(this.f2981c, Long.valueOf(this.f2983e))).longValue() != 0 && m2994g();
    }

    /* renamed from: g */
    public final boolean m2994g() {
        if ("bs,l,ol,wi,wl,ext,aa,".contains(this.f2981c + ",")) {
            return C2868k.m3568a().m3585b();
        }
        return true;
    }

    /* renamed from: h */
    public boolean m2995h() {
        return this.f2979a == 0;
    }

    /* renamed from: k */
    public long m2998k() {
        return this.f2985g;
    }

    /* renamed from: l */
    public int m2999l() {
        return this.f2986h;
    }

    /* renamed from: m */
    public long mo3000m() {
        try {
            String str = this.f2982d;
            if (str != null) {
                return Long.parseLong(String.valueOf(C2811c.m3241a(str, Long.valueOf(this.f2984f))));
            }
            return 0L;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return 0L;
        }
    }

    /* renamed from: a */
    public AbstractRunnableC2788c m2977a(Object obj) {
        this.f2980b = obj;
        return this;
    }

    /* renamed from: i */
    public boolean m2996i() {
        if (mo2993f()) {
            C2804ac.f3080a.execute(this);
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public boolean m2997j() {
        boolean zM3262b = C2811c.m3262b();
        boolean zM3268c = C2811c.m3268c();
        if (zM3262b && zM3268c) {
            boolean zMo2993f = mo2993f();
            FlyLog.getInstance().m4628d("slt : " + getClass().getSimpleName() + ", to: " + zM3262b + ", conn: " + zM3268c + ", " + this.f2981c + ": " + zMo2993f + ", key: " + m2979a(this.f2981c, (String) 0) + ", gp: " + mo3000m() + " , oce " + this.f2988j + " , tt " + this.f2979a, new Object[0]);
            return zMo2993f;
        }
        FlyLog.getInstance().m4628d("slt: " + m2992e() + ", to: " + zM3262b + ", conn: " + zM3268c, new Object[0]);
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f2989l > 0) {
            C2797l.m3049a().m3056a(this.f2989l, (long) this, this.f2987i);
            this.f2989l = 0L;
        } else {
            try {
                if (m2995h()) {
                    mo2991d();
                }
                if (m2997j()) {
                    mo2957a();
                }
            } catch (Throwable th) {
                try {
                    FlyLog.getInstance().m4629d(th);
                    mo2958b();
                    int i9 = this.f2979a;
                    if (i9 >= 0) {
                    }
                } finally {
                    mo2958b();
                    int i10 = this.f2979a;
                    if (i10 >= 0) {
                        this.f2979a = i10 + 1;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }
    }

    /* renamed from: a */
    public void m2981a(int i9) {
        this.f2987i = i9;
    }

    /* renamed from: b */
    public TreeMap<String, Object> m2989b(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            TreeMap<String, Object> treeMap = new TreeMap<>();
            C2938h.a aVar = new C2938h.a(obj);
            treeMap.put("ltdmt", Double.valueOf(aVar.m4477b()));
            treeMap.put("lndmt", Double.valueOf(aVar.m4478c()));
            return treeMap;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public <T> T m2979a(String str, T t9) {
        return (T) C2811c.m3241a(str, t9);
    }

    /* renamed from: a */
    public AbstractRunnableC2788c m2976a(long j9) {
        if (j9 > 0) {
            this.f2985g = System.currentTimeMillis() + (j9 * 1000);
            return this;
        }
        this.f2985g = -1L;
        return this;
    }

    /* renamed from: a */
    public void m2985a(final AbstractC3003d<HashMap<String, Object>> abstractC3003d) {
        if (((Integer) m2979a(C2881x.m3681b("002DcjEf"), (String) 0)).intValue() == 1) {
            C2963DH.requester(FlySDK.getContext()).getPosCommForce(0, 0, true, false).request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.c.1
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) {
                    List<HashMap<String, Object>> listM2980a = AbstractRunnableC2788c.this.m2980a(dHResponse.getPosCommForce(new int[0]));
                    if (listM2980a == null || listM2980a.isEmpty()) {
                        abstractC3003d.mo3001a(null);
                    } else {
                        abstractC3003d.mo3001a(listM2980a.get(listM2980a.size() - 1));
                    }
                }
            });
        } else {
            abstractC3003d.mo3001a(null);
        }
    }

    /* renamed from: a */
    public void m2982a(long j9, String str, Object obj) {
        m2984a(j9, str, obj, false);
    }

    /* renamed from: a */
    public void m2984a(long j9, String str, Object obj, boolean z9) {
        m2983a(j9, str, obj, null, z9);
    }

    /* renamed from: a */
    public void m2983a(long j9, String str, Object obj, HashMap<String, Object> map, boolean z9) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        final long j10 = j9 > 0 ? (j9 * 1000) + jCurrentTimeMillis : jCurrentTimeMillis;
        final HashMap<String, Object> map2 = new HashMap<>();
        map2.put(C2881x.m3681b("004hNdb^ie"), str);
        map2.put(C2881x.m3681b("004f$cheh8h"), obj);
        map2.put(C2881x.m3681b("008Kcb%cheh]chceKe"), Long.valueOf(jCurrentTimeMillis));
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        if (z9) {
            m2985a(new AbstractC3003d<HashMap<String, Object>>() { // from class: cn.fly.commons.a.c.2
                @Override // cn.fly.tools.utils.AbstractC3003d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo3001a(HashMap<String, Object> map3) {
                    map2.put(C2881x.m3681b("002bf"), map3);
                    AbstractRunnableC2788c.this.m2988a(map3, map2);
                    C2857d.m3476a().m3486a(j10, map2);
                }
            });
        } else {
            C2857d.m3476a().m3486a(j10, map2);
        }
    }

    /* renamed from: d */
    public void mo2991d() {
    }

    /* renamed from: a */
    public void m2988a(HashMap<String, Object> map, final HashMap<String, Object> map2) {
        if (map == null || C2875r.m3634a(((Long) ResHelper.forceCast(map.get(C2864g.f3346a), Long.valueOf(System.currentTimeMillis()))).longValue(), System.currentTimeMillis())) {
            return;
        }
        C2963DH.requester(FlySDK.getContext()).getPosCommForce(0, 15, false, true).request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.c.3
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) throws Throwable {
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty()) {
                    return;
                }
                HashMap<String, Object> map3 = AbstractRunnableC2788c.this.m2980a(dHResponse.getPosCommForce(new int[0])).get(r3.size() - 1);
                map3.put("pt", 2);
                map2.put("nl", map3);
            }
        });
    }

    /* renamed from: a */
    public void m2986a(String str, HashMap<String, Object> map) {
        m2987a(str, map, false);
    }

    /* renamed from: a */
    public void m2987a(String str, HashMap<String, Object> map, boolean z9) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final HashMap<String, Object> map2 = new HashMap<>();
        map2.put(C2881x.m3681b("004h dbMie"), str);
        if (map != null) {
            map2.put(C2881x.m3681b("004Gcb'chc"), map);
        }
        map2.put(C2881x.m3681b("008Icb:cheh=chce5e"), Long.valueOf(jCurrentTimeMillis));
        if (z9) {
            m2985a(new AbstractC3003d<HashMap<String, Object>>() { // from class: cn.fly.commons.a.c.4
                @Override // cn.fly.tools.utils.AbstractC3003d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo3001a(HashMap<String, Object> map3) {
                    map2.put(C2881x.m3681b("002bf"), map3);
                    AbstractRunnableC2788c.this.m2988a(map3, map2);
                    C2857d.m3476a().m3486a(jCurrentTimeMillis, map2);
                }
            });
        } else {
            C2857d.m3476a().m3486a(jCurrentTimeMillis, map2);
        }
    }

    /* renamed from: a */
    public List<HashMap<String, Object>> m2980a(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2938h.a aVar = new C2938h.a(it.next());
            try {
                HashMap map = new HashMap();
                map.put("accmt", Float.valueOf(aVar.m4475a()));
                if (aVar.m4484i()) {
                    map.put("vacmt", Float.valueOf(aVar.m4485j()));
                }
                map.put("ltdmt", Double.valueOf(aVar.m4477b()));
                map.put("lndmt", Double.valueOf(aVar.m4478c()));
                map.put(C2864g.f3346a, Long.valueOf(aVar.m4486k()));
                map.put("prvmt", aVar.m4480e());
                map.put("atdmt", Double.valueOf(aVar.m4481f()));
                map.put("brmt", Float.valueOf(aVar.m4482g()));
                map.put("spmt", Float.valueOf(aVar.m4483h()));
                arrayList.add(map);
            } catch (Throwable th) {
                FlyLog.getInstance().m4628d("[cl] glfe " + th, new Object[0]);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m2975a(String str, File file, String str2, String str3) throws Throwable {
        Object objNewInstance;
        Object objInvokeInstanceMethod = ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C2881x.m3681b("014DdiYehSdc_fcRehehedcjUcTcb[e,ci"), new Object[0]);
        ReflectHelper.importClass(C2881x.m3681b("028Ncb%cfQccchdgckehdbehLheGceckekIeZdhdc)fc8ehehedcjVc,cb1e9ci"), C2881x.m3681b("028Ncb%cfQccchdgckehdbehLheGceckekIeZdhdc)fc8ehehedcjVc,cb1e9ci"));
        file.setReadOnly();
        File parentFile = file.getParentFile();
        WeakHashMap<String, Object> weakHashMap = f2978k;
        synchronized (weakHashMap) {
            try {
                objNewInstance = weakHashMap.get(str);
                if (objNewInstance == null) {
                    objNewInstance = ReflectHelper.newInstance(C2881x.m3681b("028(cbOcf=ccchdgckehdbehLheSceckekQe+dhdcJfcMehehedcjEc0cb5eJci"), file.getAbsolutePath(), parentFile.getAbsolutePath(), parentFile.getAbsolutePath(), objInvokeInstanceMethod);
                    weakHashMap.put(str, objNewInstance);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ResHelper.deleteFileAndFolder(parentFile);
        String strM3520a = C2863f.m3520a((FlyProduct) null);
        final Object objInvokeInstanceMethod2 = ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeInstanceMethod(objNewInstance, C2881x.m3681b("009f1cj!cWcbdcHfcAeheh"), str2), C2881x.m3681b("009_diLehRgbMehg%cjcb"), str3, String.class);
        HashMap map = new HashMap();
        map.put(C2881x.m3681b("004Fcbcfchcb"), strM3520a);
        map.put(C2881x.m3681b("004?cecjchcb"), C2933c.m4413a(FlySDK.getContext()).m4418d().mo4250ao());
        map.put(C2881x.m3681b("010=ehcbdgfj*e8ciehchcj9d"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
        map.put(C2881x.m3681b("006ciiMhbVe?db"), C2874q.m3613a());
        map.put(C2881x.m3681b("009ciiMdkDeb9ci5eh"), FlySDK.getAppSecret());
        map.put(C2881x.m3681b("006ZcbcjceGcIch_d"), FlySDK.getDmn().getDomain());
        map.put(C2881x.m3681b("0108decjci:be6ejNhhi@eh"), Boolean.valueOf(FlySDK.checkForceHttps()));
        map.put(C2881x.m3681b("009KdecjciDbe$ddTiKccgg"), Boolean.valueOf(FlySDK.checkV6()));
        Long l9 = (Long) C2811c.m3241a(C2881x.m3681b("004ebeMdh"), 5L);
        l9.longValue();
        map.put(C2881x.m3681b("004ebeRdh"), l9);
        map.put(C2881x.m3681b("002bAcb"), (String) C2811c.m3241a(C2881x.m3681b("002b:cb"), C2881x.m3681b("0066gdgdgegegege")));
        map.put("usridt", C2805ad.m3134f());
        map.put("mdp", MDP.class.getName());
        final String strFromHashMap = HashonHelper.fromHashMap(map);
        ReflectHelper.invokeInstanceMethod(objInvokeInstanceMethod2, C2881x.m3681b("013!ehGeh=ec]bbeOehehcheeUfe"), Boolean.TRUE);
        C2866i.m3541a().m3554a(15);
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.commons.a.c.5
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    C2866i.m3541a().m3554a(16);
                    ReflectHelper.invokeInstanceMethod(objInvokeInstanceMethod2, C2881x.m3681b("006Kch+dIcccjdg-e"), null, new Object[]{strFromHashMap});
                    C2866i.m3541a().m3554a(17);
                } catch (Throwable th2) {
                    C2866i.m3541a().m3555a(7, th2);
                }
                return false;
            }
        });
    }

    /* renamed from: a */
    public static long m2974a(String str, Long l9) {
        Map map = (Map) C2811c.m3241a(C2881x.m3681b("005.eh1f'chIhReh"), (Object) null);
        if (map == null) {
            return 0L;
        }
        return ((Long) ResHelper.forceCast(map.get(str), l9)).longValue();
    }
}
