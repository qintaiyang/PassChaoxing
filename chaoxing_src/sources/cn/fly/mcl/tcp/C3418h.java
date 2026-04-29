package cn.fly.mcl.tcp;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.apc.C3290a;
import cn.fly.commons.C3320ac;
import cn.fly.commons.C3321ad;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3383j;
import cn.fly.commons.C3388o;
import cn.fly.commons.FlyProduct;
import cn.fly.mcl.BusinessCallBack;
import cn.fly.mcl.BusinessMessageCallback;
import cn.fly.mcl.BusinessMessageListener;
import cn.fly.mcl.C3402a;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.TcpStatus;
import cn.fly.mcl.TcpStatusListener;
import cn.fly.mcl.p081a.C3403a;
import cn.fly.mcl.p082b.C3405a;
import cn.fly.mcl.p083c.C3408b;
import cn.fly.mcl.p083c.C3409c;
import cn.fly.mcl.tcp.PSIDManager;
import cn.fly.mgs.OnIdChangeListener;
import cn.fly.tools.C3463c;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import cn.fly.tools.utils.ActivityTracker;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.UIHandler;
import com.huawei.hms.api.ConnectionResult;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: cn.fly.mcl.tcp.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3418h implements InterfaceC3414d {

    /* renamed from: n */
    private static volatile C3418h f5299n;

    /* renamed from: A */
    private TcpStatus f5300A;

    /* renamed from: a */
    public long f5301a;

    /* renamed from: b */
    public String f5302b;

    /* renamed from: d */
    public ArrayList<String> f5304d;

    /* renamed from: g */
    public boolean f5307g;

    /* renamed from: h */
    public boolean f5308h;

    /* renamed from: i */
    public boolean f5309i;

    /* renamed from: j */
    public boolean f5310j;

    /* renamed from: k */
    public String f5311k;

    /* renamed from: l */
    public long f5312l;

    /* renamed from: m */
    public boolean f5313m;

    /* renamed from: o */
    private NetworkHelper f5314o;

    /* renamed from: p */
    private HashonHelper f5315p;

    /* renamed from: q */
    private C3416f f5316q;

    /* renamed from: r */
    private String f5317r;

    /* renamed from: s */
    private String f5318s;

    /* renamed from: t */
    private Context f5319t;

    /* renamed from: u */
    private FlyMCL.ELPMessageListener f5320u;

    /* renamed from: v */
    private HashMap<Integer, HashSet<BusinessMessageListener>> f5321v;

    /* renamed from: w */
    private boolean f5322w;

    /* renamed from: x */
    private C3409c f5323x;

    /* renamed from: y */
    private OnIdChangeListener f5324y;

    /* renamed from: z */
    private TcpStatusListener f5325z;

    /* renamed from: c */
    public AtomicLong f5303c = new AtomicLong(0);

    /* renamed from: e */
    public int f5305e = 270;

    /* renamed from: f */
    public int f5306f = 500;

    /* renamed from: i */
    public void m7171i() {
        this.f5300A = null;
    }

    /* renamed from: b */
    public static C3418h m7130b() {
        if (f5299n == null) {
            synchronized (C3418h.class) {
                try {
                    if (f5299n == null) {
                        f5299n = new C3418h();
                    }
                } finally {
                }
            }
        }
        return f5299n;
    }

    /* renamed from: j */
    private String m7138j() {
        ArrayList<FlyProduct> arrayListM6421b = C3321ad.m6421b();
        HashMap<String, Object> mapM6903b = C3388o.m6898a().m6903b();
        StringBuilder sb2 = new StringBuilder("COMMON;" + FlySDK.SDK_VERSION_CODE);
        int size = arrayListM6421b.size();
        for (int i11 = 0; i11 < size; i11++) {
            try {
                FlyProduct flyProduct = arrayListM6421b.get(i11);
                if (!TextUtils.equals(C3388o.m6899a("006Kedghhchcgheg"), flyProduct.getProductTag())) {
                    sb2.append(",");
                    sb2.append(flyProduct.getProductTag());
                    sb2.append(";");
                    sb2.append(flyProduct.getSdkver());
                    sb2.append(";");
                    sb2.append(mapM6903b.get(flyProduct.getProductTag()));
                }
            } catch (Throwable unused) {
            }
        }
        return sb2.toString();
    }

    /* renamed from: l */
    private void m7140l() {
        C3405a.f5232a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.h.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    if (!C3418h.this.m7165c()) {
                        if (!C3418h.this.m7166d()) {
                            C3418h.this.m7168f();
                        }
                        C3418h.this.m7154a(new AbstractC3519d<Boolean>() { // from class: cn.fly.mcl.tcp.h.4.1
                            @Override // cn.fly.tools.utils.AbstractC3519d
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo6292a(Boolean bool) {
                            }
                        });
                    }
                } catch (Throwable unused) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: c */
    public boolean m7165c() {
        C3416f c3416f = this.f5316q;
        return (c3416f == null || !c3416f.m7112b() || this.f5303c.get() == 0) ? false : true;
    }

    /* renamed from: d */
    public boolean m7166d() {
        ArrayList<String> arrayList;
        return this.f5307g && this.f5308h && !this.f5322w && (arrayList = this.f5304d) != null && arrayList.size() > 0 && !TextUtils.isEmpty(this.f5302b);
    }

    /* renamed from: f */
    public void m7168f() {
        boolean zBooleanValue;
        boolean zIsInMainProcess = C3479DH.SyncMtd.isInMainProcess();
        C3408b.m7063a().m7067b("TP cf, main p: " + zIsInMainProcess);
        if (zIsInMainProcess) {
            if (TextUtils.isEmpty(this.f5318s) || this.f5319t == null) {
                C3408b.m7063a().m7067b("TP mcl has not been initialized");
                return;
            }
            try {
                String strM6451b = C3322ae.m6432b().m6451b("tcp_config", (String) null);
                if (!TextUtils.isEmpty(strM6451b)) {
                    HashMap<String, Object> mapFromJson = HashonHelper.fromJson(strM6451b);
                    if (mapFromJson.containsKey("requestTimes")) {
                        Object obj = mapFromJson.get("requestTimes");
                        if (((obj == null || !(obj instanceof Long)) ? (obj == null || !(obj instanceof Integer)) ? 0L : ((Integer) obj).intValue() : ((Long) obj).longValue()) + 86400000 > System.currentTimeMillis() && m7130b().m7127a(mapFromJson) && C3322ae.m6432b().m6455b("use_config", true)) {
                            C3408b.m7063a().m7067b("TP cfg src: cc" + strM6451b);
                            return;
                        }
                    }
                }
            } catch (Throwable th2) {
                C3408b.m7063a().m7067b(th2.getMessage());
            }
            try {
                C3408b.m7063a().m7067b("TP cfg no cc");
                HashMap map = (HashMap) C3327c.m6532a("sti", (Object) null);
                HashMap<String, Object> map2 = new HashMap<>();
                if (map == null || map.isEmpty() || PSIDManager.m7072a().m7083e()) {
                    final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                    C3479DH.requester(FlySDK.getContext()).checkNetworkAvailableForce(true).request(new C3479DH.DHResponder() { // from class: cn.fly.mcl.tcp.h.8
                        @Override // cn.fly.tools.utils.C3479DH.DHResponder
                        public void onResponse(C3479DH.DHResponse dHResponse) throws Throwable {
                            linkedBlockingQueue.offer(Boolean.valueOf(dHResponse.checkNetworkAvailableForce(new int[0])));
                        }
                    });
                    try {
                        zBooleanValue = ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
                    } catch (Throwable th3) {
                        C3408b.m7063a().m7066a(th3);
                        zBooleanValue = false;
                    }
                    C3408b.m7063a().m7067b("TP cfg net: " + zBooleanValue);
                    if (zBooleanValue) {
                        C3408b.m7063a().m7067b("TP cfg src: init");
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.readTimout = 10000;
                        networkTimeOut.connectionTimeout = 5000;
                        String str = "/tcp/config/init";
                        HashMap<String, Object> map3 = new HashMap<>();
                        map3.put(C3388o.m6899a("006djjCehIfYec"), this.f5317r);
                        map3.put(PushConstants.KEY_PUSH_ID, PSIDManager.m7072a().m7082d());
                        map3.put("products", m7138j());
                        if (C3321ad.m6423d() == 2) {
                            map3.put(C3388o.m6899a("004<dcdgdidc"), this.f5318s);
                            map3.put(C3388o.m6899a("006djjjDehej"), C3479DH.SyncMtd.getPackageName());
                            str = "/tcp/config/v2/init";
                        }
                        String str2 = C3383j.m6847a().m6855a("tcig") + str;
                        C3408b.m7063a().m7067b("TP cf url : " + str2 + " -> bd : " + map3);
                        String strHttpPostNew = this.f5314o.httpPostNew(str2, map3, null, networkTimeOut);
                        C3408b.m7063a().m7067b("TP cf url : " + str2 + " -> rp : " + strHttpPostNew);
                        map2 = HashonHelper.fromJson(strHttpPostNew);
                    }
                } else {
                    C3408b.m7063a().m7067b("TP cfg src: g*f");
                    map2.put(C3388o.m6899a("004cVdkdc7f"), 200);
                    map2.put(C3388o.m6899a("004$dc^did"), map);
                }
                if (map2.isEmpty()) {
                    return;
                }
                map2.put("requestTimes", Long.valueOf(System.currentTimeMillis()));
                if (m7130b().m7127a(map2)) {
                    C3322ae.m6432b().m6445a("use_config", true);
                    C3322ae.m6432b().m6444a("tcp_config", HashonHelper.fromHashMap(map2));
                }
            } catch (Throwable th4) {
                C3408b.m7063a().m7067b(th4.getMessage());
            }
        }
    }

    /* renamed from: g */
    public void m7169g() {
        if (TextUtils.isEmpty(this.f5311k) || this.f5312l <= 0) {
            String strM6451b = C3322ae.m6432b().m6451b("suid", "");
            long jM6450b = C3322ae.m6432b().m6450b("create_suid_time", 0L);
            if (TextUtils.isEmpty(strM6451b)) {
                strM6451b = UUID.randomUUID().toString();
            }
            if (jM6450b <= 0) {
                jM6450b = System.currentTimeMillis();
            }
            m7156a(strM6451b, jM6450b);
        }
    }

    /* renamed from: h */
    public String m7170h() throws PSIDManager.NoPsrdException {
        return String.format("%16s", Integer.valueOf(Math.abs(Arrays.hashCode(new Object[]{this.f5317r, PSIDManager.m7072a().m7082d()})))).replaceAll(" ", "0").substring(0, 16);
    }

    private C3418h() {
        C3408b.m7063a().m7067b("TP tpHelper init");
        this.f5316q = new C3416f(this);
        this.f5314o = new NetworkHelper();
        this.f5315p = new HashonHelper();
        this.f5321v = new HashMap<>();
        this.f5323x = new C3409c(FlySDK.getContext());
        this.f5319t = FlySDK.getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m7139k() {
        if (m7165c()) {
            return;
        }
        m7140l();
    }

    /* renamed from: e */
    public boolean m7167e() {
        if (m7166d() && this.f5309i) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    private void m7137c(final AbstractC3519d<String> abstractC3519d) {
        final HashMap map = new HashMap();
        try {
            map.put(C3388o.m6899a("006djj+eh5fQec"), this.f5317r);
            map.put(C3388o.m6899a("006djjj7ehej"), this.f5319t.getPackageName());
            map.put(C3388o.m6899a("004jgdi"), 1);
            map.put(PushConstants.KEY_PUSH_ID, PSIDManager.m7072a().m7082d());
            if (C3321ad.m6423d() == 2) {
                map.put(C3388o.m6899a("004Pdcdgdidc"), this.f5318s);
            }
            map.put("guardId", this.f5311k);
            C3479DH.requester(this.f5319t).getMpfo(this.f5319t.getPackageName(), 128).request(new C3479DH.DHResponder() { // from class: cn.fly.mcl.tcp.h.10
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) {
                    ApplicationInfo applicationInfoM7896a;
                    Bundle bundle;
                    Object obj;
                    Object mpfo = dHResponse.getMpfo(new int[0]);
                    if (mpfo != null && (applicationInfoM7896a = C3463c.m7896a(mpfo, C3418h.this.f5319t.getPackageName())) != null && (bundle = applicationInfoM7896a.metaData) != null && !bundle.isEmpty() && (obj = bundle.get("fly_id_ver")) != null) {
                        map.put(C3388o.m6899a("007'dd:fOdjfididk1e"), String.valueOf(obj));
                    }
                    HashonHelper unused = C3418h.this.f5315p;
                    String strFromHashMap = HashonHelper.fromHashMap(map);
                    AbstractC3519d abstractC3519d2 = abstractC3519d;
                    if (abstractC3519d2 != null) {
                        abstractC3519d2.mo6292a(strFromHashMap);
                    }
                }
            });
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
            String strFromHashMap = HashonHelper.fromHashMap(map);
            if (abstractC3519d != null) {
                abstractC3519d.mo6292a(strFromHashMap);
            }
        }
    }

    /* renamed from: a */
    public boolean m7157a() {
        return this.f5322w;
    }

    /* renamed from: a */
    public void m7153a(OnIdChangeListener onIdChangeListener) {
        this.f5324y = onIdChangeListener;
    }

    /* renamed from: a */
    public void m7155a(String str) {
        this.f5323x.m7071b(str);
    }

    /* renamed from: a */
    public void m7150a(FlyMCL.ELPMessageListener eLPMessageListener) {
        this.f5320u = eLPMessageListener;
    }

    /* renamed from: b */
    private void m7135b(long j11, boolean z11) {
        if (this.f5316q != null) {
            try {
                String strM7131b = m7131b(this.f5303c.get());
                HashMap map = new HashMap();
                map.put(ConfigurationName.TCP_PING_REPEAT, Boolean.valueOf(z11));
                String strFromHashMap = HashonHelper.fromHashMap(map);
                C3415e c3415e = new C3415e(1007, m7132b(strM7131b, strFromHashMap));
                c3415e.f5291c = j11;
                this.f5316q.m7109a(c3415e);
                C3408b.m7063a().m7067b("TP sd ty = " + c3415e.f5290b + " , u = " + j11 + " bo : " + strFromHashMap);
            } catch (Throwable th2) {
                C3408b.m7063a().m7066a(th2);
            }
        }
    }

    /* renamed from: a */
    public void m7146a(int i11, BusinessMessageListener businessMessageListener) {
        HashSet<BusinessMessageListener> hashSet;
        try {
            C3408b.m7063a().m7067b("TP tpHelper addBMListener: bisType = " + i11 + ", listener = " + businessMessageListener);
            Integer numValueOf = Integer.valueOf(i11);
            if (businessMessageListener == null) {
                C3408b.m7063a().m7067b("TP tpHelper addBMListener: remove key = " + numValueOf);
                this.f5321v.remove(numValueOf);
                return;
            }
            if (this.f5321v.containsKey(numValueOf)) {
                hashSet = this.f5321v.get(numValueOf);
            } else {
                hashSet = new HashSet<>();
                this.f5321v.put(numValueOf, hashSet);
            }
            hashSet.add(businessMessageListener);
            if (C3417g.m7113a().m7116b()) {
                C3408b.m7063a().m7067b("TP tpHelper addBMListener: has cached msg");
                List<Map<String, Object>> listM7117c = C3417g.m7113a().m7117c();
                ArrayList<Map<String, Object>> arrayList = new ArrayList();
                for (Map<String, Object> map : listM7117c) {
                    Object obj = map.get("bisType");
                    final int iIntValue = obj != null ? ((Integer) obj).intValue() : 0;
                    final String str = (String) map.get("workId");
                    final String str2 = (String) map.get(C3417g.f5296a);
                    C3408b.m7063a().m7067b("TP tpHelper addBMListener: cachedBisType = " + iIntValue + ", target bisType = " + numValueOf);
                    if (iIntValue == i11) {
                        Iterator<BusinessMessageListener> it = hashSet.iterator();
                        while (it.hasNext()) {
                            final BusinessMessageListener next = it.next();
                            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mcl.tcp.h.1
                                @Override // android.os.Handler.Callback
                                public boolean handleMessage(Message message) {
                                    if (next == null) {
                                        return false;
                                    }
                                    try {
                                        C3408b.m7063a().m7067b("TP tpHelper addBMListener: callback to messageReceived. bisType: " + iIntValue + ", workId: " + str + ", msg: " + str2);
                                        next.messageReceived(iIntValue, str, str2);
                                        return false;
                                    } catch (Throwable th2) {
                                        C3408b.m7063a().m7066a(th2);
                                        return false;
                                    }
                                }
                            });
                        }
                        C3408b.m7063a().m7067b("TP tpHelper addBMListener: mark msg to rm. msg = " + map);
                        arrayList.add(map);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                for (Map<String, Object> map2 : arrayList) {
                    C3408b.m7063a().m7067b("TP tpHelper addBMListener: rm msg = " + map2);
                    C3417g.m7113a().m7115b(map2);
                }
                return;
            }
            C3408b.m7063a().m7067b("TP tpHelper addBMListener: no cached msg");
        } catch (Throwable th2) {
            C3408b.m7063a().m7067b("TP tpHelper addBMListener: error");
            C3408b.m7063a().m7066a(th2);
        }
    }

    /* renamed from: b */
    public void m7161b(final BusinessCallBack<Boolean> businessCallBack) {
        final boolean zM7165c = m7165c();
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mcl.tcp.h.7
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    BusinessCallBack businessCallBack2 = businessCallBack;
                    if (businessCallBack2 == null) {
                        return false;
                    }
                    businessCallBack2.callback(Boolean.valueOf(zM7165c));
                    return false;
                } catch (Throwable th2) {
                    C3408b.m7063a().m7066a(th2);
                    return false;
                }
            }
        });
    }

    /* renamed from: b */
    public void m7164b(final AbstractC3519d<Boolean> abstractC3519d) {
        m7137c(new AbstractC3519d<String>() { // from class: cn.fly.mcl.tcp.h.11
            @Override // cn.fly.tools.utils.AbstractC3519d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo6292a(String str) {
                if (C3418h.this.m7144a(1003, str) != null) {
                    AbstractC3519d abstractC3519d2 = abstractC3519d;
                    if (abstractC3519d2 != null) {
                        abstractC3519d2.mo6292a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                AbstractC3519d abstractC3519d3 = abstractC3519d;
                if (abstractC3519d3 != null) {
                    abstractC3519d3.mo6292a(Boolean.FALSE);
                }
            }
        });
    }

    /* renamed from: b */
    private String m7132b(String str, String str2) throws Throwable {
        return Base64.encodeToString(Data.AES128Encode(str, str2), 2);
    }

    /* renamed from: b */
    private String m7131b(long j11) {
        return String.format("%16s", Integer.valueOf(Math.abs(Arrays.hashCode(new long[]{j11})))).replaceAll(" ", "0").substring(0, 16);
    }

    /* renamed from: b */
    private HashMap<String, Object> m7134b(HashMap<String, Object> map) {
        return (m7118a(map, C3388o.m6899a("004cLdkdcRf"), 0) == 200 && map.containsKey(C3388o.m6899a("004RdcGdid"))) ? (HashMap) map.get(C3388o.m6899a("004_dc9did")) : new HashMap<>();
    }

    /* renamed from: b */
    private HashMap<String, Object> m7133b(String str) {
        HashMap<String, Object> map = new HashMap<>();
        try {
            if (TextUtils.isEmpty(str) || !str.startsWith("{")) {
                return map;
            }
            C3408b.m7063a().m7067b(str);
            return m7134b(HashonHelper.fromJson(str));
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
            return map;
        }
    }

    /* renamed from: b */
    public void m7163b(TcpStatusListener tcpStatusListener) {
        if (this.f5325z == tcpStatusListener) {
            this.f5325z = null;
        }
    }

    /* renamed from: b */
    public void m7162b(TcpStatus tcpStatus) {
        TcpStatusListener tcpStatusListener = this.f5325z;
        if (tcpStatusListener != null) {
            TcpStatus tcpStatus2 = this.f5300A;
            if (tcpStatus2 != null) {
                tcpStatus = tcpStatus2;
            }
            tcpStatusListener.onStatus(tcpStatus);
            m7171i();
        }
    }

    /* renamed from: a */
    public void m7148a(Context context, String str, String str2) {
        this.f5319t = context;
        this.f5317r = str;
        if (!TextUtils.isEmpty(str2)) {
            this.f5318s = str2;
        }
        m7169g();
        ActivityTracker.getInstance(context).addTracker(C3402a.m7015a(new C3402a.a() { // from class: cn.fly.mcl.tcp.h.5
            @Override // cn.fly.mcl.C3402a.a
            /* renamed from: a */
            public void mo7016a() {
                C3418h.this.m7139k();
            }

            @Override // cn.fly.mcl.C3402a.a
            /* renamed from: b */
            public void mo7017b() {
                C3418h.this.m7139k();
            }
        }));
        this.f5323x.m7069a();
    }

    /* renamed from: a */
    public HashMap<String, Object> m7145a(String str, String str2, int i11) throws Throwable {
        if (this.f5316q == null) {
            return null;
        }
        C3408b.m7063a().m7067b("TP rg main = " + str + " , bo = " + str2 + " , out = " + i11);
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        this.f5316q.m7111a(new InetSocketAddress(strArrSplit[0], Integer.parseInt(strArrSplit[1])), true, true, 5000);
        C3415e c3415e = new C3415e(1001, m7132b(this.f5302b, str2));
        c3415e.f5291c = this.f5301a;
        C3415e c3415e2 = this.f5316q.m7109a(c3415e).get((long) i11, TimeUnit.MILLISECONDS);
        if (c3415e2 != null && c3415e2.f5290b == 1000) {
            String strM7142a = m7142a(this.f5302b, c3415e2.f5292d);
            c3415e2.f5292d = strM7142a;
            return m7133b(strM7142a);
        }
        C3408b.m7063a().m7067b("TP rp : " + c3415e2);
        return null;
    }

    /* renamed from: a */
    public HashMap<String, Object> m7144a(int i11, String str) {
        return m7143a(i11, 10000, str);
    }

    /* renamed from: a */
    public HashMap<String, Object> m7143a(int i11, int i12, String str) {
        C3415e c3415e;
        if (this.f5316q == null) {
            return null;
        }
        try {
            String strM7131b = m7131b(this.f5303c.get());
            C3408b.m7063a().m7067b("TP sd ty = " + i11 + " , bo = " + str + " , out = " + i12);
            if (TextUtils.isEmpty(str)) {
                c3415e = new C3415e(i11);
            } else {
                c3415e = new C3415e(i11, m7132b(strM7131b, str));
            }
            FutureC3413c futureC3413cM7109a = this.f5316q.m7109a(c3415e);
            if (futureC3413cM7109a != null) {
                C3415e c3415e2 = futureC3413cM7109a.get(i12, TimeUnit.MILLISECONDS);
                if (c3415e2 != null && c3415e2.f5290b == 1000) {
                    String strM7142a = m7142a(strM7131b, c3415e2.f5292d);
                    c3415e2.f5292d = strM7142a;
                    return m7133b(strM7142a);
                }
                C3408b.m7063a().m7067b("TP rp : " + c3415e2);
                return null;
            }
            C3408b.m7063a().m7067b("TP rp : null");
            return null;
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
            return null;
        }
    }

    /* renamed from: a */
    private void m7122a(long j11, boolean z11) {
        if (this.f5316q != null) {
            try {
                String strM7131b = m7131b(this.f5303c.get());
                HashMap map = new HashMap();
                map.put("state", Boolean.valueOf(z11));
                String strFromHashMap = HashonHelper.fromHashMap(map);
                C3415e c3415e = new C3415e(1006, m7132b(strM7131b, strFromHashMap));
                C3408b.m7063a().m7067b("TP sd ty = " + c3415e.f5290b + " , u = " + j11 + " bo : " + strFromHashMap);
                c3415e.f5291c = j11;
                this.f5316q.m7109a(c3415e);
            } catch (Throwable th2) {
                C3408b.m7063a().m7066a(th2);
            }
        }
    }

    /* renamed from: a */
    private FutureC3413c m7119a(long j11) {
        if (this.f5316q == null) {
            return null;
        }
        try {
            C3415e c3415e = new C3415e(1005);
            c3415e.f5291c = j11;
            FutureC3413c futureC3413cM7109a = this.f5316q.m7109a(c3415e);
            C3408b.m7063a().m7067b("TP sd ty = " + c3415e.f5290b + " , u = " + j11 + " bo : " + c3415e.f5292d);
            return futureC3413cM7109a;
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public boolean m7158a(int i11, int i12) {
        if (i12 >= 4) {
            return false;
        }
        if (m7143a(1002, i11, (String) null) != null) {
            return true;
        }
        if (i12 != 0 && i12 != 1) {
            m7158a(3000, i12 + 1);
            return false;
        }
        m7158a(1000, i12 + 1);
        return false;
    }

    /* renamed from: a */
    public void m7149a(BusinessCallBack<Boolean> businessCallBack) {
        boolean zM7165c = m7165c();
        if (businessCallBack != null) {
            businessCallBack.callback(Boolean.valueOf(zM7165c));
        }
        if (zM7165c) {
            return;
        }
        C3405a.f5232a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.h.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    if (!C3418h.m7130b().m7166d()) {
                        C3418h.m7130b().m7168f();
                    }
                    C3418h.this.m7154a(new AbstractC3519d<Boolean>() { // from class: cn.fly.mcl.tcp.h.6.1
                        @Override // cn.fly.tools.utils.AbstractC3519d
                        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public void mo6292a(Boolean bool) {
                        }
                    });
                } catch (Throwable unused) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    private boolean m7127a(HashMap<String, Object> map) {
        try {
            this.f5313m = false;
            HashMap<String, Object> mapM7134b = m7134b(map);
            if (mapM7134b.containsKey("domains") && mapM7134b.containsKey("uniqueId") && mapM7134b.containsKey("uniqueKey")) {
                this.f5304d = (ArrayList) mapM7134b.get("domains");
                this.f5301a = ((Long) mapM7134b.get("uniqueId")).longValue();
                this.f5302b = (String) mapM7134b.get("uniqueKey");
                this.f5305e = m7118a(mapM7134b, "tick", this.f5305e);
                this.f5307g = m7118a(mapM7134b, "globalSwitch", 0) == 1;
                this.f5308h = m7118a(mapM7134b, "connectSwitch", 0) == 1;
                this.f5309i = m7118a(mapM7134b, "forwardSwitch", 0) == 1;
                this.f5310j = m7118a(mapM7134b, "bindRequestSwitch", 0) == 1;
                this.f5306f = m7118a(mapM7134b, "wr", this.f5306f);
                if (mapM7134b.containsKey("determineDomain")) {
                    String str = (String) mapM7134b.get("determineDomain");
                    if (!TextUtils.isEmpty(str)) {
                        if (this.f5304d == null) {
                            this.f5304d = new ArrayList<>();
                        }
                        this.f5304d.remove(str);
                        this.f5304d.add(0, str);
                    }
                }
                ArrayList<String> arrayList = this.f5304d;
                if (arrayList != null && arrayList.size() > 0 && !TextUtils.isEmpty(this.f5302b)) {
                    C3408b.m7063a().m7067b("tp cfg load: s");
                    return true;
                }
            }
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
        }
        C3408b.m7063a().m7067b("tp cfg load: f");
        return false;
    }

    /* renamed from: a */
    public void m7154a(AbstractC3519d<Boolean> abstractC3519d) {
        m7147a(5000, abstractC3519d);
    }

    /* renamed from: a */
    public synchronized void m7147a(final int i11, final AbstractC3519d<Boolean> abstractC3519d) {
        try {
            if (m7166d()) {
                m7137c(new AbstractC3519d<String>() { // from class: cn.fly.mcl.tcp.h.9
                    @Override // cn.fly.tools.utils.AbstractC3519d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo6292a(String str) {
                        C3418h c3418h = C3418h.this;
                        boolean zM7128a = c3418h.m7128a(c3418h.f5313m, c3418h.f5304d.get(0), 0, str, i11);
                        AbstractC3519d abstractC3519d2 = abstractC3519d;
                        if (abstractC3519d2 != null) {
                            abstractC3519d2.mo6292a(Boolean.valueOf(zM7128a));
                        }
                    }
                });
            } else {
                m7130b().m7151a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + this.f5307g + ", connect: " + this.f5308h + ", forceClose:" + this.f5322w + ")"));
                if (abstractC3519d != null) {
                    abstractC3519d.mo6292a(Boolean.FALSE);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0139 A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean m7128a(boolean z11, String str, int i11, String str2, int i12) {
        String message;
        C3418h c3418h;
        String str3;
        int i13;
        int i14;
        Throwable th2;
        HashMap<String, Object> mapM7145a;
        try {
            if (i11 < this.f5304d.size() && i11 < 3) {
                C3408b.m7063a().m7067b("TP rg domain : " + str + " count : " + i11);
                try {
                    mapM7145a = m7145a(str, str2, i12);
                } catch (Throwable th3) {
                    th = th3;
                    c3418h = this;
                    str3 = str2;
                    i13 = i12;
                }
                if (mapM7145a != null && mapM7145a.containsKey(C3388o.m6899a("004i8ec jf"))) {
                    int iIntValue = ((Integer) mapM7145a.get(C3388o.m6899a("004iYec$jf"))).intValue();
                    if (iIntValue == 1) {
                        try {
                            if (mapM7145a.containsKey(C3388o.m6899a("005iJdkeh%fe"))) {
                                this.f5303c.set(((Long) mapM7145a.get(C3388o.m6899a("005iZdkeh<fe"))).longValue());
                                C3412b.m7089a().m7095b();
                                C3408b.m7063a().m7064a("TP register success");
                                PSIDManager.m7072a().m7084f();
                                m7130b().m7151a(TcpStatus.obtain(10));
                                return true;
                            }
                        } catch (Throwable th4) {
                            str3 = str2;
                            i13 = i12;
                            th2 = th4;
                            c3418h = this;
                        }
                    }
                    try {
                        if (iIntValue == 2 && mapM7145a.containsKey(C3388o.m6899a("006:dcdkdfKdVdiGe"))) {
                            String str4 = (String) mapM7145a.get(C3388o.m6899a("006.dcdkdfHdKdiAe"));
                            if (!TextUtils.isEmpty(str4)) {
                                try {
                                    return m7128a(true, str4, 2, str2, i12);
                                } catch (Throwable th5) {
                                    th = th5;
                                    c3418h = this;
                                    str3 = str2;
                                    i13 = i12;
                                }
                            }
                            c3418h = this;
                            str3 = str2;
                            i13 = i12;
                            i14 = i11 + 1;
                            if (i14 < c3418h.f5304d.size()) {
                            }
                        } else {
                            c3418h = this;
                            str3 = str2;
                            i13 = i12;
                            if (iIntValue == 3) {
                                try {
                                    c3418h.f5322w = true;
                                    c3418h.f5316q.m7110a();
                                    PSIDManager.m7072a().m7084f();
                                    m7130b().m7151a(TcpStatus.obtain(24).setDetailedMsg("Connection out of limit"));
                                    return false;
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            }
                            i14 = i11 + 1;
                            if (i14 < c3418h.f5304d.size()) {
                                return c3418h.m7128a(false, c3418h.f5304d.get(i14), i14, str3, i13);
                            }
                        }
                        C3408b.m7063a().m7067b("TP register exp : " + th2.getMessage());
                        i14 = i11 + 1;
                        if (i14 < c3418h.f5304d.size()) {
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        Throwable th8 = th;
                        message = th8.getMessage();
                        C3408b.m7063a().m7066a(th8);
                        PSIDManager.m7072a().m7084f();
                        m7130b().m7151a(TcpStatus.obtain(24).setDetailedMsg("Exception: " + message));
                        return false;
                    }
                    th2 = th;
                } else {
                    c3418h = this;
                    str3 = str2;
                    i13 = i12;
                    i14 = i11 + 1;
                    if (i14 < c3418h.f5304d.size() && !z11) {
                        try {
                            return c3418h.m7128a(false, c3418h.f5304d.get(i14), i14, str3, i13);
                        } catch (Throwable th9) {
                            th = th9;
                            Throwable th82 = th;
                            message = th82.getMessage();
                            C3408b.m7063a().m7066a(th82);
                            PSIDManager.m7072a().m7084f();
                            m7130b().m7151a(TcpStatus.obtain(24).setDetailedMsg("Exception: " + message));
                            return false;
                        }
                    }
                }
            }
            c3418h = this;
            message = null;
            C3322ae.m6432b().m6444a("tcp_config", (String) null);
            c3418h.f5304d = null;
        } catch (Throwable th10) {
            th = th10;
        }
        PSIDManager.m7072a().m7084f();
        m7130b().m7151a(TcpStatus.obtain(24).setDetailedMsg("Exception: " + message));
        return false;
    }

    /* renamed from: a */
    public synchronized void m7156a(String str, long j11) {
        try {
            if (this.f5324y != null && !String.valueOf(this.f5311k).equals(str)) {
                this.f5324y.onChanged(this.f5311k, str);
            }
            this.f5311k = str;
            this.f5312l = j11;
            C3322ae.m6432b().m6444a("suid", this.f5311k);
            C3322ae.m6432b().m6442a("create_suid_time", this.f5312l);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // cn.fly.mcl.tcp.InterfaceC3414d
    /* renamed from: a */
    public void mo7101a(C3411a c3411a, C3415e c3415e) {
        Throwable th2;
        try {
            FutureC3413c futureC3413cM7119a = m7119a(c3415e.f5291c);
            if (!TextUtils.isEmpty(c3415e.f5292d)) {
                if (this.f5303c.get() == 0) {
                    try {
                        C3408b.m7063a().m7067b("TP received push msg, but send token is 0");
                        return;
                    } catch (Throwable th3) {
                        th2 = th3;
                        C3408b.m7063a().m7066a(th2);
                    }
                }
                String strM7142a = m7142a(m7131b(this.f5303c.get()), c3415e.f5292d);
                c3415e.f5292d = strM7142a;
                int i11 = c3415e.f5290b;
                try {
                    if (i11 != 9001) {
                        if (i11 == 9002) {
                            final String str = (String) m7133b(strM7142a).get(C3388o.m6899a("006QdcdkdfCd_diAe"));
                            if (TextUtils.isEmpty(str)) {
                                return;
                            }
                            this.f5313m = true;
                            m7137c(new AbstractC3519d<String>() { // from class: cn.fly.mcl.tcp.h.12
                                @Override // cn.fly.tools.utils.AbstractC3519d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo6292a(String str2) {
                                    C3418h.this.m7128a(true, str, 2, str2, 5000);
                                }
                            });
                            return;
                        }
                        if (i11 == 9004) {
                            C3408b.m7063a().m7067b("TP mg ty: " + c3415e.f5290b + " bo = " + c3415e.f5292d);
                            m7119a(c3415e.f5291c);
                            HashMap<String, Object> mapM7133b = m7133b(c3415e.f5292d);
                            if (mapM7133b.containsKey(C3388o.m6899a("004 dc=did")) && mapM7133b.containsKey("targetPackage")) {
                                String str2 = (String) mapM7133b.get("targetPackage");
                                String str3 = (String) mapM7133b.get(C3388o.m6899a("004WdcZdid"));
                                int iM7118a = m7118a(mapM7133b, "logicTimeout", 1000);
                                if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2)) {
                                    return;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString(C3388o.m6899a("004$dcWdid"), str3);
                                bundle.putLong("uniqueId", c3415e.f5291c);
                                C3290a c3290aM7022a = C3403a.m7018a().m7022a(ConnectionResult.SERVICE_UPDATING, bundle, str2, iM7118a);
                                if (c3290aM7022a != null && c3290aM7022a.f4619e != null) {
                                    m7122a(c3415e.f5291c, true);
                                    return;
                                } else {
                                    C3408b.m7063a().m7067b("TP apc fw rp mg is null");
                                    m7122a(c3415e.f5291c, false);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    C3408b.m7063a().m7067b("TP msg push msgType: " + c3415e.f5290b + " body = " + c3415e.f5292d);
                    HashMap<String, Object> mapM7133b2 = m7133b(c3415e.f5292d);
                    if (mapM7133b2.containsKey(C3388o.m6899a("004Qdc]did"))) {
                        int iM7118a2 = m7118a(mapM7133b2, "expire", 0);
                        String str4 = (String) mapM7133b2.get("workId");
                        String str5 = (String) mapM7133b2.get(C3388o.m6899a("004^dc'did"));
                        boolean z11 = m7118a(mapM7133b2, "needRepeat", 0) == 1;
                        int iM7118a3 = m7118a(mapM7133b2, C3388o.m6899a("004i]ec3jf"), 0);
                        if (iM7118a3 != 1 && iM7118a3 != 2) {
                            boolean zM7160a = m7160a(c3415e.f5291c, str4, iM7118a2, iM7118a3, str5, futureC3413cM7119a);
                            if (z11) {
                                m7135b(c3415e.f5291c, zM7160a);
                                return;
                            }
                            return;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString(C3388o.m6899a("004,dcLdid"), str5);
                        bundle2.putInt("expire", iM7118a2);
                        bundle2.putString("workId", str4);
                        bundle2.putLong("uniqueId", c3415e.f5291c);
                        bundle2.putInt("msgType", iM7118a3);
                        boolean z12 = m7141a(bundle2) == 1;
                        if (z11) {
                            m7135b(c3415e.f5291c, z12);
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    C3408b.m7063a().m7066a(th2);
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: a */
    public int m7141a(Bundle bundle) {
        if (this.f5320u == null) {
            return -1;
        }
        if (m7126a(bundle.getString("workId"), bundle.getInt("expire"))) {
            return 1;
        }
        return this.f5320u.messageReceived(bundle) ? 1 : 0;
    }

    /* renamed from: a */
    private synchronized boolean m7126a(String str, int i11) {
        if (i11 != 0) {
            if (!TextUtils.isEmpty(str)) {
                if (System.currentTimeMillis() <= this.f5323x.m7068a(str)) {
                    return true;
                }
                this.f5323x.m7070a(str, System.currentTimeMillis() + (i11 * 1000));
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m7159a(long j11, String str, int i11, int i12, String str2) {
        try {
            if (m7126a(str, i11)) {
                return true;
            }
            m7120a(j11, str, i12, str2);
            return false;
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m7160a(final long j11, final String str, int i11, final int i12, final String str2, final FutureC3413c futureC3413c) {
        try {
            if (m7126a(str, i11)) {
                return true;
            }
            C3320ac.f4787a.execute(new AbstractRunnableC3524i() { // from class: cn.fly.mcl.tcp.h.2
                @Override // cn.fly.tools.utils.AbstractRunnableC3524i
                /* renamed from: a */
                public void mo6162a() throws Throwable {
                    C3415e c3415e;
                    int i13;
                    FutureC3413c futureC3413c2 = futureC3413c;
                    if (futureC3413c2 != null) {
                        try {
                            c3415e = futureC3413c2.get(C3418h.this.f5306f, TimeUnit.MILLISECONDS);
                        } catch (Throwable th2) {
                            C3408b.m7063a().m7066a(th2);
                            c3415e = null;
                        }
                        if (c3415e == null || c3415e.f5290b != 1000) {
                            C3408b.m7063a().m7067b("TP rp : " + c3415e);
                            i13 = 0;
                        } else {
                            C3408b.m7063a().m7067b("TP rp acked: ");
                            i13 = 1;
                        }
                    } else {
                        i13 = 0;
                    }
                    C3418h.this.m7121a(j11, str, i12, str2, i13);
                }
            });
            return false;
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
            return false;
        }
    }

    /* renamed from: a */
    private void m7120a(long j11, String str, int i11, String str2) {
        m7121a(j11, str, i11, str2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7121a(long j11, String str, int i11, String str2, int i12) {
        try {
            HashMap mapFromJson = HashonHelper.fromJson(str2);
            mapFromJson.put("uniqueId", Long.valueOf(j11));
            final String strFromHashMap = HashonHelper.fromHashMap(mapFromJson);
            final Integer numValueOf = Integer.valueOf(i11);
            if (this.f5321v.containsKey(numValueOf)) {
                C3408b.m7063a().m7067b("[dealBusinessMsg]TP Biz msg listener detected, callback directly. bisType: " + numValueOf);
                Iterator<BusinessMessageListener> it = this.f5321v.get(numValueOf).iterator();
                while (it.hasNext()) {
                    final BusinessMessageListener next = it.next();
                    final String str3 = str;
                    final int i13 = i12;
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mcl.tcp.h.3
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            try {
                                BusinessMessageListener businessMessageListener = next;
                                if (businessMessageListener != null) {
                                    if (businessMessageListener instanceof BusinessMessageCallback) {
                                        C3408b.m7063a().m7067b("[dealBusinessMsg]TP callback to messageReceived with st. bisType: " + numValueOf + ", workId: " + str3 + ", msg: " + strFromHashMap);
                                        ((BusinessMessageCallback) next).messageReceived(i13, numValueOf.intValue(), str3, strFromHashMap);
                                    } else {
                                        C3408b.m7063a().m7067b("[dealBusinessMsg]TP callback to messageReceived. bisType: " + numValueOf + ", workId: " + str3 + ", msg: " + strFromHashMap);
                                        next.messageReceived(numValueOf.intValue(), str3, strFromHashMap);
                                    }
                                }
                                return false;
                            } catch (Throwable th2) {
                                C3408b.m7063a().m7066a(th2);
                                return false;
                            }
                        }
                    });
                    str = str3;
                    i12 = i13;
                }
                return;
            }
            C3408b.m7063a().m7067b("[dealBusinessMsg]TP No biz msg listener detected, cache msg. bisType: " + numValueOf);
            HashMap map = new HashMap();
            map.put("bisType", numValueOf);
            map.put("workId", str);
            map.put(C3417g.f5296a, strFromHashMap);
            C3417g.m7113a().m7114a(map);
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
        }
    }

    @Override // cn.fly.mcl.tcp.InterfaceC3414d
    /* renamed from: a */
    public void mo7102a(C3411a c3411a, Throwable th2) {
        C3408b c3408bM7063a = C3408b.m7063a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("TP exceptionCaught : ");
        sb2.append(th2 != null ? th2.getMessage() : "");
        c3408bM7063a.m7067b(sb2.toString());
    }

    @Override // cn.fly.mcl.tcp.InterfaceC3414d
    /* renamed from: a */
    public void mo7100a(C3411a c3411a) {
        C3408b.m7063a().m7067b("TP sessionOpened");
    }

    @Override // cn.fly.mcl.tcp.InterfaceC3414d
    /* renamed from: a */
    public void mo7103a(C3411a c3411a, boolean z11) {
        C3408b.m7063a().m7067b("TP sessionClosed " + z11);
        C3412b.m7089a().m7096c();
        if (z11) {
            m7140l();
        }
    }

    /* renamed from: a */
    public String m7142a(String str, String str2) throws Throwable {
        return Data.AES128Decode(str, Base64.decode(str2, 2));
    }

    /* renamed from: a */
    public static int m7118a(HashMap<String, Object> map, String str, int i11) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return i11;
    }

    /* renamed from: a */
    public void m7152a(TcpStatusListener tcpStatusListener) {
        C3408b.m7063a().m7067b("reg TpSt lis. prev: " + this.f5325z + ", curr: " + tcpStatusListener);
        this.f5325z = tcpStatusListener;
    }

    /* renamed from: a */
    public void m7151a(TcpStatus tcpStatus) {
        this.f5300A = tcpStatus;
    }
}
