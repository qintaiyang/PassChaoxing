package cn.fly.commons.p076a;

import android.os.Handler;
import android.os.Message;
import cn.fly.FlySDK;
import cn.fly.commons.C3320ac;
import cn.fly.commons.C3321ad;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3373d;
import cn.fly.commons.C3379f;
import cn.fly.commons.C3380g;
import cn.fly.commons.C3382i;
import cn.fly.commons.C3384k;
import cn.fly.commons.C3390q;
import cn.fly.commons.C3391r;
import cn.fly.commons.C3397x;
import cn.fly.commons.FlyProduct;
import cn.fly.tools.FlyLog;
import cn.fly.tools.MDP;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.p086b.C3454h;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.utils.UIHandler;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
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
public abstract class AbstractRunnableC3304c implements Runnable {

    /* renamed from: k */
    private static final WeakHashMap<String, Object> f4685k = new WeakHashMap<>();

    /* renamed from: a */
    protected int f4686a;

    /* renamed from: b */
    protected Object f4687b;

    /* renamed from: c */
    private final String f4688c;

    /* renamed from: d */
    private final String f4689d;

    /* renamed from: e */
    private final long f4690e;

    /* renamed from: f */
    private final long f4691f;

    /* renamed from: g */
    private volatile long f4692g;

    /* renamed from: h */
    private final int f4693h;

    /* renamed from: i */
    private int f4694i;

    /* renamed from: j */
    private boolean f4695j;

    /* renamed from: l */
    private long f4696l;
    public transient NBSRunnableInspect nbsHandler;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractRunnableC3304c(String str, String str2, long j11) {
        this(str, 0L, str2, 0L, j11);
        this.nbsHandler = new NBSRunnableInspect();
    }

    /* renamed from: a */
    public AbstractRunnableC3304c m6269a(boolean z11) {
        this.f4695j = z11;
        if (z11) {
            this.f4696l = 0L;
        }
        return this;
    }

    /* renamed from: a */
    public abstract void mo6248a() throws Throwable;

    /* renamed from: b */
    public void mo6249b() {
        long jMo6291m = mo6291m();
        if (jMo6291m > 0) {
            m6267a(jMo6291m);
        } else {
            this.f4695j = true;
        }
    }

    public AbstractRunnableC3304c(String str, long j11, String str2, long j12, long j13) {
        this.nbsHandler = new NBSRunnableInspect();
        this.f4686a = 0;
        this.f4694i = 0;
        this.f4695j = false;
        this.f4688c = str;
        this.f4689d = str2;
        this.f4690e = j11;
        this.f4691f = j12;
        this.f4693h = getClass().hashCode();
        this.f4696l = j13;
        this.f4692g = System.currentTimeMillis();
    }

    /* renamed from: c */
    public boolean m6281c() {
        return this.f4695j;
    }

    /* renamed from: e */
    public String m6283e() {
        return this.f4688c;
    }

    /* renamed from: f */
    public boolean mo6284f() {
        return ((Long) C3327c.m6532a(this.f4688c, Long.valueOf(this.f4690e))).longValue() != 0 && m6285g();
    }

    /* renamed from: g */
    public final boolean m6285g() {
        if ("bs,l,ol,wi,wl,ext,aa,".contains(this.f4688c + ",")) {
            return C3384k.m6859a().m6876b();
        }
        return true;
    }

    /* renamed from: h */
    public boolean m6286h() {
        return this.f4686a == 0;
    }

    /* renamed from: k */
    public long m6289k() {
        return this.f4692g;
    }

    /* renamed from: l */
    public int m6290l() {
        return this.f4693h;
    }

    /* renamed from: m */
    public long mo6291m() {
        try {
            String str = this.f4689d;
            if (str != null) {
                return Long.parseLong(String.valueOf(C3327c.m6532a(str, Long.valueOf(this.f4691f))));
            }
            return 0L;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return 0L;
        }
    }

    /* renamed from: a */
    public AbstractRunnableC3304c m6268a(Object obj) {
        this.f4687b = obj;
        return this;
    }

    /* renamed from: i */
    public boolean m6287i() {
        if (mo6284f()) {
            C3320ac.f4787a.execute(this);
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public boolean m6288j() {
        boolean zM6553b = C3327c.m6553b();
        boolean zM6559c = C3327c.m6559c();
        if (zM6553b && zM6559c) {
            boolean zMo6284f = mo6284f();
            FlyLog.getInstance().m7919d("slt : " + getClass().getSimpleName() + ", to: " + zM6553b + ", conn: " + zM6559c + ", " + this.f4688c + ": " + zMo6284f + ", key: " + m6270a(this.f4688c, (String) 0) + ", gp: " + mo6291m() + " , oce " + this.f4695j + " , tt " + this.f4686a, new Object[0]);
            return zMo6284f;
        }
        FlyLog.getInstance().m7919d("slt: " + m6283e() + ", to: " + zM6553b + ", conn: " + zM6559c, new Object[0]);
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f4696l > 0) {
            C3313l.m6340a().m6347a(this.f4696l, (long) this, this.f4694i);
            this.f4696l = 0L;
        } else {
            try {
                if (m6286h()) {
                    mo6282d();
                }
                if (m6288j()) {
                    mo6248a();
                }
            } catch (Throwable th2) {
                try {
                    FlyLog.getInstance().m7920d(th2);
                    mo6249b();
                    int i11 = this.f4686a;
                    if (i11 >= 0) {
                    }
                } finally {
                    mo6249b();
                    int i12 = this.f4686a;
                    if (i12 >= 0) {
                        this.f4686a = i12 + 1;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }
    }

    /* renamed from: a */
    public void m6272a(int i11) {
        this.f4694i = i11;
    }

    /* renamed from: b */
    public TreeMap<String, Object> m6280b(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            TreeMap<String, Object> treeMap = new TreeMap<>();
            C3454h.a aVar = new C3454h.a(obj);
            treeMap.put("ltdmt", Double.valueOf(aVar.m7768b()));
            treeMap.put("lndmt", Double.valueOf(aVar.m7769c()));
            return treeMap;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public <T> T m6270a(String str, T t11) {
        return (T) C3327c.m6532a(str, t11);
    }

    /* renamed from: a */
    public AbstractRunnableC3304c m6267a(long j11) {
        if (j11 > 0) {
            this.f4692g = System.currentTimeMillis() + (j11 * 1000);
            return this;
        }
        this.f4692g = -1L;
        return this;
    }

    /* renamed from: a */
    public void m6276a(final AbstractC3519d<HashMap<String, Object>> abstractC3519d) {
        if (((Integer) m6270a(C3397x.m6972b("002DcjEf"), (String) 0)).intValue() == 1) {
            C3479DH.requester(FlySDK.getContext()).getPosCommForce(0, 0, true, false).request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.c.1
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) {
                    List<HashMap<String, Object>> listM6271a = AbstractRunnableC3304c.this.m6271a(dHResponse.getPosCommForce(new int[0]));
                    if (listM6271a == null || listM6271a.isEmpty()) {
                        abstractC3519d.mo6292a(null);
                    } else {
                        abstractC3519d.mo6292a(listM6271a.get(listM6271a.size() - 1));
                    }
                }
            });
        } else {
            abstractC3519d.mo6292a(null);
        }
    }

    /* renamed from: a */
    public void m6273a(long j11, String str, Object obj) {
        m6275a(j11, str, obj, false);
    }

    /* renamed from: a */
    public void m6275a(long j11, String str, Object obj, boolean z11) {
        m6274a(j11, str, obj, null, z11);
    }

    /* renamed from: a */
    public void m6274a(long j11, String str, Object obj, HashMap<String, Object> map, boolean z11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        final long j12 = j11 > 0 ? (j11 * 1000) + jCurrentTimeMillis : jCurrentTimeMillis;
        final HashMap<String, Object> map2 = new HashMap<>();
        map2.put(C3397x.m6972b("004hNdb^ie"), str);
        map2.put(C3397x.m6972b("004f$cheh8h"), obj);
        map2.put(C3397x.m6972b("008Kcb%cheh]chceKe"), Long.valueOf(jCurrentTimeMillis));
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        if (z11) {
            m6276a(new AbstractC3519d<HashMap<String, Object>>() { // from class: cn.fly.commons.a.c.2
                @Override // cn.fly.tools.utils.AbstractC3519d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo6292a(HashMap<String, Object> map3) {
                    map2.put(C3397x.m6972b("002bf"), map3);
                    AbstractRunnableC3304c.this.m6279a(map3, map2);
                    C3373d.m6767a().m6777a(j12, map2);
                }
            });
        } else {
            C3373d.m6767a().m6777a(j12, map2);
        }
    }

    /* renamed from: d */
    public void mo6282d() {
    }

    /* renamed from: a */
    public void m6279a(HashMap<String, Object> map, final HashMap<String, Object> map2) {
        if (map == null || C3391r.m6925a(((Long) ResHelper.forceCast(map.get(C3380g.f5053a), Long.valueOf(System.currentTimeMillis()))).longValue(), System.currentTimeMillis())) {
            return;
        }
        C3479DH.requester(FlySDK.getContext()).getPosCommForce(0, 15, false, true).request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.c.3
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) throws Throwable {
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty()) {
                    return;
                }
                HashMap<String, Object> map3 = AbstractRunnableC3304c.this.m6271a(dHResponse.getPosCommForce(new int[0])).get(r3.size() - 1);
                map3.put(AdvertisementOption.PRIORITY_VALID_TIME, 2);
                map2.put("nl", map3);
            }
        });
    }

    /* renamed from: a */
    public void m6277a(String str, HashMap<String, Object> map) {
        m6278a(str, map, false);
    }

    /* renamed from: a */
    public void m6278a(String str, HashMap<String, Object> map, boolean z11) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final HashMap<String, Object> map2 = new HashMap<>();
        map2.put(C3397x.m6972b("004h dbMie"), str);
        if (map != null) {
            map2.put(C3397x.m6972b("004Gcb'chc"), map);
        }
        map2.put(C3397x.m6972b("008Icb:cheh=chce5e"), Long.valueOf(jCurrentTimeMillis));
        if (z11) {
            m6276a(new AbstractC3519d<HashMap<String, Object>>() { // from class: cn.fly.commons.a.c.4
                @Override // cn.fly.tools.utils.AbstractC3519d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo6292a(HashMap<String, Object> map3) {
                    map2.put(C3397x.m6972b("002bf"), map3);
                    AbstractRunnableC3304c.this.m6279a(map3, map2);
                    C3373d.m6767a().m6777a(jCurrentTimeMillis, map2);
                }
            });
        } else {
            C3373d.m6767a().m6777a(jCurrentTimeMillis, map2);
        }
    }

    /* renamed from: a */
    public List<HashMap<String, Object>> m6271a(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3454h.a aVar = new C3454h.a(it.next());
            try {
                HashMap map = new HashMap();
                map.put("accmt", Float.valueOf(aVar.m7766a()));
                if (aVar.m7775i()) {
                    map.put("vacmt", Float.valueOf(aVar.m7776j()));
                }
                map.put("ltdmt", Double.valueOf(aVar.m7768b()));
                map.put("lndmt", Double.valueOf(aVar.m7769c()));
                map.put(C3380g.f5053a, Long.valueOf(aVar.m7777k()));
                map.put("prvmt", aVar.m7771e());
                map.put("atdmt", Double.valueOf(aVar.m7772f()));
                map.put("brmt", Float.valueOf(aVar.m7773g()));
                map.put("spmt", Float.valueOf(aVar.m7774h()));
                arrayList.add(map);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7919d("[cl] glfe " + th2, new Object[0]);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m6266a(String str, File file, String str2, String str3) throws Throwable {
        Object objNewInstance;
        Object objInvokeInstanceMethod = ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C3397x.m6972b("014DdiYehSdc_fcRehehedcjUcTcb[e,ci"), new Object[0]);
        ReflectHelper.importClass(C3397x.m6972b("028Ncb%cfQccchdgckehdbehLheGceckekIeZdhdc)fc8ehehedcjVc,cb1e9ci"), C3397x.m6972b("028Ncb%cfQccchdgckehdbehLheGceckekIeZdhdc)fc8ehehedcjVc,cb1e9ci"));
        file.setReadOnly();
        File parentFile = file.getParentFile();
        WeakHashMap<String, Object> weakHashMap = f4685k;
        synchronized (weakHashMap) {
            try {
                objNewInstance = weakHashMap.get(str);
                if (objNewInstance == null) {
                    objNewInstance = ReflectHelper.newInstance(C3397x.m6972b("028(cbOcf=ccchdgckehdbehLheSceckekQe+dhdcJfcMehehedcjEc0cb5eJci"), file.getAbsolutePath(), parentFile.getAbsolutePath(), parentFile.getAbsolutePath(), objInvokeInstanceMethod);
                    weakHashMap.put(str, objNewInstance);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ResHelper.deleteFileAndFolder(parentFile);
        String strM6811a = C3379f.m6811a((FlyProduct) null);
        final Object objInvokeInstanceMethod2 = ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeInstanceMethod(objNewInstance, C3397x.m6972b("009f1cj!cWcbdcHfcAeheh"), str2), C3397x.m6972b("009_diLehRgbMehg%cjcb"), str3, String.class);
        HashMap map = new HashMap();
        map.put(C3397x.m6972b("004Fcbcfchcb"), strM6811a);
        map.put(C3397x.m6972b("004?cecjchcb"), C3449c.m7704a(FlySDK.getContext()).m7709d().mo7541ao());
        map.put(C3397x.m6972b("010=ehcbdgfj*e8ciehchcj9d"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
        map.put(C3397x.m6972b("006ciiMhbVe?db"), C3390q.m6904a());
        map.put(C3397x.m6972b("009ciiMdkDeb9ci5eh"), FlySDK.getAppSecret());
        map.put(C3397x.m6972b("006ZcbcjceGcIch_d"), FlySDK.getDmn().getDomain());
        map.put(C3397x.m6972b("0108decjci:be6ejNhhi@eh"), Boolean.valueOf(FlySDK.checkForceHttps()));
        map.put(C3397x.m6972b("009KdecjciDbe$ddTiKccgg"), Boolean.valueOf(FlySDK.checkV6()));
        Long l11 = (Long) C3327c.m6532a(C3397x.m6972b("004ebeMdh"), 5L);
        l11.longValue();
        map.put(C3397x.m6972b("004ebeRdh"), l11);
        map.put(C3397x.m6972b("002bAcb"), (String) C3327c.m6532a(C3397x.m6972b("002b:cb"), C3397x.m6972b("0066gdgdgegegege")));
        map.put("usridt", C3321ad.m6425f());
        map.put("mdp", MDP.class.getName());
        final String strFromHashMap = HashonHelper.fromHashMap(map);
        ReflectHelper.invokeInstanceMethod(objInvokeInstanceMethod2, C3397x.m6972b("013!ehGeh=ec]bbeOehehcheeUfe"), Boolean.TRUE);
        C3382i.m6832a().m6845a(15);
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.commons.a.c.5
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    C3382i.m6832a().m6845a(16);
                    ReflectHelper.invokeInstanceMethod(objInvokeInstanceMethod2, C3397x.m6972b("006Kch+dIcccjdg-e"), null, new Object[]{strFromHashMap});
                    C3382i.m6832a().m6845a(17);
                } catch (Throwable th3) {
                    C3382i.m6832a().m6846a(7, th3);
                }
                return false;
            }
        });
    }

    /* renamed from: a */
    public static long m6265a(String str, Long l11) {
        Map map = (Map) C3327c.m6532a(C3397x.m6972b("005.eh1f'chIhReh"), (Object) null);
        if (map == null) {
            return 0L;
        }
        return ((Long) ResHelper.forceCast(map.get(str), l11)).longValue();
    }
}
