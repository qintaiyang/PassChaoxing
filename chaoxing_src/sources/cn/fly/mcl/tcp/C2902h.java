package cn.fly.mcl.tcp;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.view.PointerIconCompat;
import cn.fly.FlySDK;
import cn.fly.apc.C2774a;
import cn.fly.commons.C2804ac;
import cn.fly.commons.C2805ad;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2867j;
import cn.fly.commons.C2872o;
import cn.fly.commons.FlyProduct;
import cn.fly.mcl.BusinessCallBack;
import cn.fly.mcl.BusinessMessageCallback;
import cn.fly.mcl.BusinessMessageListener;
import cn.fly.mcl.C2886a;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.TcpStatus;
import cn.fly.mcl.TcpStatusListener;
import cn.fly.mcl.p048a.C2887a;
import cn.fly.mcl.p049b.C2889a;
import cn.fly.mcl.p050c.C2892b;
import cn.fly.mcl.p050c.C2893c;
import cn.fly.mcl.tcp.PSIDManager;
import cn.fly.mgs.OnIdChangeListener;
import cn.fly.tools.C2947c;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.AbstractRunnableC3008i;
import cn.fly.tools.utils.ActivityTracker;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.UIHandler;
import com.baidu.location.LocationConst;
import com.chaoxing.aivoiceui.image.camera.InterfaceC5441d;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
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
import p284n2.C6273f;

/* renamed from: cn.fly.mcl.tcp.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2902h implements InterfaceC2898d {

    /* renamed from: n */
    private static volatile C2902h f3592n;

    /* renamed from: A */
    private TcpStatus f3593A;

    /* renamed from: a */
    public long f3594a;

    /* renamed from: b */
    public String f3595b;

    /* renamed from: d */
    public ArrayList<String> f3597d;

    /* renamed from: g */
    public boolean f3600g;

    /* renamed from: h */
    public boolean f3601h;

    /* renamed from: i */
    public boolean f3602i;

    /* renamed from: j */
    public boolean f3603j;

    /* renamed from: k */
    public String f3604k;

    /* renamed from: l */
    public long f3605l;

    /* renamed from: m */
    public boolean f3606m;

    /* renamed from: o */
    private NetworkHelper f3607o;

    /* renamed from: p */
    private HashonHelper f3608p;

    /* renamed from: q */
    private C2900f f3609q;

    /* renamed from: r */
    private String f3610r;

    /* renamed from: s */
    private String f3611s;

    /* renamed from: t */
    private Context f3612t;

    /* renamed from: u */
    private FlyMCL.ELPMessageListener f3613u;

    /* renamed from: v */
    private HashMap<Integer, HashSet<BusinessMessageListener>> f3614v;

    /* renamed from: w */
    private boolean f3615w;

    /* renamed from: x */
    private C2893c f3616x;

    /* renamed from: y */
    private OnIdChangeListener f3617y;

    /* renamed from: z */
    private TcpStatusListener f3618z;

    /* renamed from: c */
    public AtomicLong f3596c = new AtomicLong(0);

    /* renamed from: e */
    public int f3598e = InterfaceC5441d.f15850j;

    /* renamed from: f */
    public int f3599f = 500;

    /* renamed from: i */
    public void m3880i() {
        this.f3593A = null;
    }

    /* renamed from: b */
    public static C2902h m3839b() {
        if (f3592n == null) {
            synchronized (C2902h.class) {
                try {
                    if (f3592n == null) {
                        f3592n = new C2902h();
                    }
                } finally {
                }
            }
        }
        return f3592n;
    }

    /* renamed from: j */
    private String m3847j() {
        ArrayList<FlyProduct> arrayListM3130b = C2805ad.m3130b();
        HashMap<String, Object> mapM3612b = C2872o.m3607a().m3612b();
        StringBuilder sb = new StringBuilder("COMMON;" + FlySDK.SDK_VERSION_CODE);
        int size = arrayListM3130b.size();
        for (int i9 = 0; i9 < size; i9++) {
            try {
                FlyProduct flyProduct = arrayListM3130b.get(i9);
                if (!TextUtils.equals(C2872o.m3608a("006Kedghhchcgheg"), flyProduct.getProductTag())) {
                    sb.append(",");
                    sb.append(flyProduct.getProductTag());
                    sb.append(C6273f.f19308b);
                    sb.append(flyProduct.getSdkver());
                    sb.append(C6273f.f19308b);
                    sb.append(mapM3612b.get(flyProduct.getProductTag()));
                }
            } catch (Throwable unused) {
            }
        }
        return sb.toString();
    }

    /* renamed from: l */
    private void m3849l() {
        C2889a.f3525a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.h.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    if (!C2902h.this.m3874c()) {
                        if (!C2902h.this.m3875d()) {
                            C2902h.this.m3877f();
                        }
                        C2902h.this.m3863a(new AbstractC3003d<Boolean>() { // from class: cn.fly.mcl.tcp.h.4.1
                            @Override // cn.fly.tools.utils.AbstractC3003d
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo3001a(Boolean bool) {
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
    public boolean m3874c() {
        C2900f c2900f = this.f3609q;
        return (c2900f == null || !c2900f.m3821b() || this.f3596c.get() == 0) ? false : true;
    }

    /* renamed from: d */
    public boolean m3875d() {
        ArrayList<String> arrayList;
        return this.f3600g && this.f3601h && !this.f3615w && (arrayList = this.f3597d) != null && arrayList.size() > 0 && !TextUtils.isEmpty(this.f3595b);
    }

    /* renamed from: f */
    public void m3877f() {
        boolean zBooleanValue;
        boolean zIsInMainProcess = C2963DH.SyncMtd.isInMainProcess();
        C2892b.m3772a().m3776b("TP cf, main p: " + zIsInMainProcess);
        if (zIsInMainProcess) {
            if (TextUtils.isEmpty(this.f3611s) || this.f3612t == null) {
                C2892b.m3772a().m3776b("TP mcl has not been initialized");
                return;
            }
            try {
                String strM3160b = C2806ae.m3141b().m3160b("tcp_config", (String) null);
                if (!TextUtils.isEmpty(strM3160b)) {
                    HashMap<String, Object> mapFromJson = HashonHelper.fromJson(strM3160b);
                    if (mapFromJson.containsKey("requestTimes")) {
                        Object obj = mapFromJson.get("requestTimes");
                        if (((obj == null || !(obj instanceof Long)) ? (obj == null || !(obj instanceof Integer)) ? 0L : ((Integer) obj).intValue() : ((Long) obj).longValue()) + 86400000 > System.currentTimeMillis() && m3839b().m3836a(mapFromJson) && C2806ae.m3141b().m3164b("use_config", true)) {
                            C2892b.m3772a().m3776b("TP cfg src: cc" + strM3160b);
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                C2892b.m3772a().m3776b(th.getMessage());
            }
            try {
                C2892b.m3772a().m3776b("TP cfg no cc");
                HashMap map = (HashMap) C2811c.m3241a("sti", (Object) null);
                HashMap<String, Object> map2 = new HashMap<>();
                if (map == null || map.isEmpty() || PSIDManager.m3781a().m3792e()) {
                    final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                    C2963DH.requester(FlySDK.getContext()).checkNetworkAvailableForce(true).request(new C2963DH.DHResponder() { // from class: cn.fly.mcl.tcp.h.8
                        @Override // cn.fly.tools.utils.C2963DH.DHResponder
                        public void onResponse(C2963DH.DHResponse dHResponse) throws Throwable {
                            linkedBlockingQueue.offer(Boolean.valueOf(dHResponse.checkNetworkAvailableForce(new int[0])));
                        }
                    });
                    try {
                        zBooleanValue = ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
                    } catch (Throwable th2) {
                        C2892b.m3772a().m3775a(th2);
                        zBooleanValue = false;
                    }
                    C2892b.m3772a().m3776b("TP cfg net: " + zBooleanValue);
                    if (zBooleanValue) {
                        C2892b.m3772a().m3776b("TP cfg src: init");
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.readTimout = 10000;
                        networkTimeOut.connectionTimeout = 5000;
                        String str = "/tcp/config/init";
                        HashMap<String, Object> map3 = new HashMap<>();
                        map3.put(C2872o.m3608a("006djjCehIfYec"), this.f3610r);
                        map3.put("pushId", PSIDManager.m3781a().m3791d());
                        map3.put("products", m3847j());
                        if (C2805ad.m3132d() == 2) {
                            map3.put(C2872o.m3608a("004<dcdgdidc"), this.f3611s);
                            map3.put(C2872o.m3608a("006djjjDehej"), C2963DH.SyncMtd.getPackageName());
                            str = "/tcp/config/v2/init";
                        }
                        String str2 = C2867j.m3556a().m3564a("tcig") + str;
                        C2892b.m3772a().m3776b("TP cf url : " + str2 + " -> bd : " + map3);
                        String strHttpPostNew = this.f3607o.httpPostNew(str2, map3, null, networkTimeOut);
                        C2892b.m3772a().m3776b("TP cf url : " + str2 + " -> rp : " + strHttpPostNew);
                        map2 = HashonHelper.fromJson(strHttpPostNew);
                    }
                } else {
                    C2892b.m3772a().m3776b("TP cfg src: g*f");
                    map2.put(C2872o.m3608a("004cVdkdc7f"), 200);
                    map2.put(C2872o.m3608a("004$dc^did"), map);
                }
                if (map2.isEmpty()) {
                    return;
                }
                map2.put("requestTimes", Long.valueOf(System.currentTimeMillis()));
                if (m3839b().m3836a(map2)) {
                    C2806ae.m3141b().m3154a("use_config", true);
                    C2806ae.m3141b().m3153a("tcp_config", HashonHelper.fromHashMap(map2));
                }
            } catch (Throwable th3) {
                C2892b.m3772a().m3776b(th3.getMessage());
            }
        }
    }

    /* renamed from: g */
    public void m3878g() {
        if (TextUtils.isEmpty(this.f3604k) || this.f3605l <= 0) {
            String strM3160b = C2806ae.m3141b().m3160b("suid", "");
            long jM3159b = C2806ae.m3141b().m3159b("create_suid_time", 0L);
            if (TextUtils.isEmpty(strM3160b)) {
                strM3160b = UUID.randomUUID().toString();
            }
            if (jM3159b <= 0) {
                jM3159b = System.currentTimeMillis();
            }
            m3865a(strM3160b, jM3159b);
        }
    }

    /* renamed from: h */
    public String m3879h() throws PSIDManager.NoPsrdException {
        return String.format("%16s", Integer.valueOf(Math.abs(Arrays.hashCode(new Object[]{this.f3610r, PSIDManager.m3781a().m3791d()})))).replaceAll(" ", "0").substring(0, 16);
    }

    private C2902h() {
        C2892b.m3772a().m3776b("TP tpHelper init");
        this.f3609q = new C2900f(this);
        this.f3607o = new NetworkHelper();
        this.f3608p = new HashonHelper();
        this.f3614v = new HashMap<>();
        this.f3616x = new C2893c(FlySDK.getContext());
        this.f3612t = FlySDK.getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m3848k() {
        if (m3874c()) {
            return;
        }
        m3849l();
    }

    /* renamed from: e */
    public boolean m3876e() {
        if (m3875d() && this.f3602i) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    private void m3846c(final AbstractC3003d<String> abstractC3003d) {
        final HashMap map = new HashMap();
        try {
            map.put(C2872o.m3608a("006djj+eh5fQec"), this.f3610r);
            map.put(C2872o.m3608a("006djjj7ehej"), this.f3612t.getPackageName());
            map.put(C2872o.m3608a("004jgdi"), 1);
            map.put("pushId", PSIDManager.m3781a().m3791d());
            if (C2805ad.m3132d() == 2) {
                map.put(C2872o.m3608a("004Pdcdgdidc"), this.f3611s);
            }
            map.put("guardId", this.f3604k);
            C2963DH.requester(this.f3612t).getMpfo(this.f3612t.getPackageName(), 128).request(new C2963DH.DHResponder() { // from class: cn.fly.mcl.tcp.h.10
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) {
                    ApplicationInfo applicationInfoM4605a;
                    Bundle bundle;
                    Object obj;
                    Object mpfo = dHResponse.getMpfo(new int[0]);
                    if (mpfo != null && (applicationInfoM4605a = C2947c.m4605a(mpfo, C2902h.this.f3612t.getPackageName())) != null && (bundle = applicationInfoM4605a.metaData) != null && !bundle.isEmpty() && (obj = bundle.get("fly_id_ver")) != null) {
                        map.put(C2872o.m3608a("007'dd:fOdjfididk1e"), String.valueOf(obj));
                    }
                    HashonHelper unused = C2902h.this.f3608p;
                    String strFromHashMap = HashonHelper.fromHashMap(map);
                    AbstractC3003d abstractC3003d2 = abstractC3003d;
                    if (abstractC3003d2 != null) {
                        abstractC3003d2.mo3001a(strFromHashMap);
                    }
                }
            });
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
            String strFromHashMap = HashonHelper.fromHashMap(map);
            if (abstractC3003d != null) {
                abstractC3003d.mo3001a(strFromHashMap);
            }
        }
    }

    /* renamed from: a */
    public boolean m3866a() {
        return this.f3615w;
    }

    /* renamed from: a */
    public void m3862a(OnIdChangeListener onIdChangeListener) {
        this.f3617y = onIdChangeListener;
    }

    /* renamed from: a */
    public void m3864a(String str) {
        this.f3616x.m3780b(str);
    }

    /* renamed from: a */
    public void m3859a(FlyMCL.ELPMessageListener eLPMessageListener) {
        this.f3613u = eLPMessageListener;
    }

    /* renamed from: b */
    private void m3844b(long j9, boolean z9) {
        if (this.f3609q != null) {
            try {
                String strM3840b = m3840b(this.f3596c.get());
                HashMap map = new HashMap();
                map.put("repeat", Boolean.valueOf(z9));
                String strFromHashMap = HashonHelper.fromHashMap(map);
                C2899e c2899e = new C2899e(PointerIconCompat.TYPE_CROSSHAIR, m3841b(strM3840b, strFromHashMap));
                c2899e.f3584c = j9;
                this.f3609q.m3818a(c2899e);
                C2892b.m3772a().m3776b("TP sd ty = " + c2899e.f3583b + " , u = " + j9 + " bo : " + strFromHashMap);
            } catch (Throwable th) {
                C2892b.m3772a().m3775a(th);
            }
        }
    }

    /* renamed from: a */
    public void m3855a(int i9, BusinessMessageListener businessMessageListener) {
        HashSet<BusinessMessageListener> hashSet;
        try {
            C2892b.m3772a().m3776b("TP tpHelper addBMListener: bisType = " + i9 + ", listener = " + businessMessageListener);
            Integer numValueOf = Integer.valueOf(i9);
            if (businessMessageListener == null) {
                C2892b.m3772a().m3776b("TP tpHelper addBMListener: remove key = " + numValueOf);
                this.f3614v.remove(numValueOf);
                return;
            }
            if (this.f3614v.containsKey(numValueOf)) {
                hashSet = this.f3614v.get(numValueOf);
            } else {
                hashSet = new HashSet<>();
                this.f3614v.put(numValueOf, hashSet);
            }
            hashSet.add(businessMessageListener);
            if (C2901g.m3822a().m3825b()) {
                C2892b.m3772a().m3776b("TP tpHelper addBMListener: has cached msg");
                List<Map<String, Object>> listM3826c = C2901g.m3822a().m3826c();
                ArrayList<Map<String, Object>> arrayList = new ArrayList();
                for (Map<String, Object> map : listM3826c) {
                    Object obj = map.get("bisType");
                    final int iIntValue = obj != null ? ((Integer) obj).intValue() : 0;
                    final String str = (String) map.get("workId");
                    final String str2 = (String) map.get(C2901g.f3589a);
                    C2892b.m3772a().m3776b("TP tpHelper addBMListener: cachedBisType = " + iIntValue + ", target bisType = " + numValueOf);
                    if (iIntValue == i9) {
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
                                        C2892b.m3772a().m3776b("TP tpHelper addBMListener: callback to messageReceived. bisType: " + iIntValue + ", workId: " + str + ", msg: " + str2);
                                        next.messageReceived(iIntValue, str, str2);
                                        return false;
                                    } catch (Throwable th) {
                                        C2892b.m3772a().m3775a(th);
                                        return false;
                                    }
                                }
                            });
                        }
                        C2892b.m3772a().m3776b("TP tpHelper addBMListener: mark msg to rm. msg = " + map);
                        arrayList.add(map);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                for (Map<String, Object> map2 : arrayList) {
                    C2892b.m3772a().m3776b("TP tpHelper addBMListener: rm msg = " + map2);
                    C2901g.m3822a().m3824b(map2);
                }
                return;
            }
            C2892b.m3772a().m3776b("TP tpHelper addBMListener: no cached msg");
        } catch (Throwable th) {
            C2892b.m3772a().m3776b("TP tpHelper addBMListener: error");
            C2892b.m3772a().m3775a(th);
        }
    }

    /* renamed from: b */
    public void m3870b(final BusinessCallBack<Boolean> businessCallBack) {
        final boolean zM3874c = m3874c();
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mcl.tcp.h.7
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    BusinessCallBack businessCallBack2 = businessCallBack;
                    if (businessCallBack2 == null) {
                        return false;
                    }
                    businessCallBack2.callback(Boolean.valueOf(zM3874c));
                    return false;
                } catch (Throwable th) {
                    C2892b.m3772a().m3775a(th);
                    return false;
                }
            }
        });
    }

    /* renamed from: b */
    public void m3873b(final AbstractC3003d<Boolean> abstractC3003d) {
        m3846c(new AbstractC3003d<String>() { // from class: cn.fly.mcl.tcp.h.11
            @Override // cn.fly.tools.utils.AbstractC3003d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo3001a(String str) {
                if (C2902h.this.m3853a(1003, str) != null) {
                    AbstractC3003d abstractC3003d2 = abstractC3003d;
                    if (abstractC3003d2 != null) {
                        abstractC3003d2.mo3001a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                AbstractC3003d abstractC3003d3 = abstractC3003d;
                if (abstractC3003d3 != null) {
                    abstractC3003d3.mo3001a(Boolean.FALSE);
                }
            }
        });
    }

    /* renamed from: b */
    private String m3841b(String str, String str2) throws Throwable {
        return Base64.encodeToString(Data.AES128Encode(str, str2), 2);
    }

    /* renamed from: b */
    private String m3840b(long j9) {
        return String.format("%16s", Integer.valueOf(Math.abs(Arrays.hashCode(new long[]{j9})))).replaceAll(" ", "0").substring(0, 16);
    }

    /* renamed from: b */
    private HashMap<String, Object> m3843b(HashMap<String, Object> map) {
        return (m3827a(map, C2872o.m3608a("004cLdkdcRf"), 0) == 200 && map.containsKey(C2872o.m3608a("004RdcGdid"))) ? (HashMap) map.get(C2872o.m3608a("004_dc9did")) : new HashMap<>();
    }

    /* renamed from: b */
    private HashMap<String, Object> m3842b(String str) {
        HashMap<String, Object> map = new HashMap<>();
        try {
            if (TextUtils.isEmpty(str) || !str.startsWith("{")) {
                return map;
            }
            C2892b.m3772a().m3776b(str);
            return m3843b(HashonHelper.fromJson(str));
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
            return map;
        }
    }

    /* renamed from: b */
    public void m3872b(TcpStatusListener tcpStatusListener) {
        if (this.f3618z == tcpStatusListener) {
            this.f3618z = null;
        }
    }

    /* renamed from: b */
    public void m3871b(TcpStatus tcpStatus) {
        TcpStatusListener tcpStatusListener = this.f3618z;
        if (tcpStatusListener != null) {
            TcpStatus tcpStatus2 = this.f3593A;
            if (tcpStatus2 != null) {
                tcpStatus = tcpStatus2;
            }
            tcpStatusListener.onStatus(tcpStatus);
            m3880i();
        }
    }

    /* renamed from: a */
    public void m3857a(Context context, String str, String str2) {
        this.f3612t = context;
        this.f3610r = str;
        if (!TextUtils.isEmpty(str2)) {
            this.f3611s = str2;
        }
        m3878g();
        ActivityTracker.getInstance(context).addTracker(C2886a.m3724a(new C2886a.a() { // from class: cn.fly.mcl.tcp.h.5
            @Override // cn.fly.mcl.C2886a.a
            /* renamed from: a */
            public void mo3725a() {
                C2902h.this.m3848k();
            }

            @Override // cn.fly.mcl.C2886a.a
            /* renamed from: b */
            public void mo3726b() {
                C2902h.this.m3848k();
            }
        }));
        this.f3616x.m3778a();
    }

    /* renamed from: a */
    public HashMap<String, Object> m3854a(String str, String str2, int i9) throws Throwable {
        if (this.f3609q == null) {
            return null;
        }
        C2892b.m3772a().m3776b("TP rg main = " + str + " , bo = " + str2 + " , out = " + i9);
        String[] strArrSplit = str.split(":");
        this.f3609q.m3820a(new InetSocketAddress(strArrSplit[0], Integer.parseInt(strArrSplit[1])), true, true, 5000);
        C2899e c2899e = new C2899e(1001, m3841b(this.f3595b, str2));
        c2899e.f3584c = this.f3594a;
        C2899e c2899e2 = this.f3609q.m3818a(c2899e).get((long) i9, TimeUnit.MILLISECONDS);
        if (c2899e2 != null && c2899e2.f3583b == 1000) {
            String strM3851a = m3851a(this.f3595b, c2899e2.f3585d);
            c2899e2.f3585d = strM3851a;
            return m3842b(strM3851a);
        }
        C2892b.m3772a().m3776b("TP rp : " + c2899e2);
        return null;
    }

    /* renamed from: a */
    public HashMap<String, Object> m3853a(int i9, String str) {
        return m3852a(i9, 10000, str);
    }

    /* renamed from: a */
    public HashMap<String, Object> m3852a(int i9, int i10, String str) {
        C2899e c2899e;
        if (this.f3609q == null) {
            return null;
        }
        try {
            String strM3840b = m3840b(this.f3596c.get());
            C2892b.m3772a().m3776b("TP sd ty = " + i9 + " , bo = " + str + " , out = " + i10);
            if (TextUtils.isEmpty(str)) {
                c2899e = new C2899e(i9);
            } else {
                c2899e = new C2899e(i9, m3841b(strM3840b, str));
            }
            FutureC2897c futureC2897cM3818a = this.f3609q.m3818a(c2899e);
            if (futureC2897cM3818a != null) {
                C2899e c2899e2 = futureC2897cM3818a.get(i10, TimeUnit.MILLISECONDS);
                if (c2899e2 != null && c2899e2.f3583b == 1000) {
                    String strM3851a = m3851a(strM3840b, c2899e2.f3585d);
                    c2899e2.f3585d = strM3851a;
                    return m3842b(strM3851a);
                }
                C2892b.m3772a().m3776b("TP rp : " + c2899e2);
                return null;
            }
            C2892b.m3772a().m3776b("TP rp : null");
            return null;
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
            return null;
        }
    }

    /* renamed from: a */
    private void m3831a(long j9, boolean z9) {
        if (this.f3609q != null) {
            try {
                String strM3840b = m3840b(this.f3596c.get());
                HashMap map = new HashMap();
                map.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, Boolean.valueOf(z9));
                String strFromHashMap = HashonHelper.fromHashMap(map);
                C2899e c2899e = new C2899e(1006, m3841b(strM3840b, strFromHashMap));
                C2892b.m3772a().m3776b("TP sd ty = " + c2899e.f3583b + " , u = " + j9 + " bo : " + strFromHashMap);
                c2899e.f3584c = j9;
                this.f3609q.m3818a(c2899e);
            } catch (Throwable th) {
                C2892b.m3772a().m3775a(th);
            }
        }
    }

    /* renamed from: a */
    private FutureC2897c m3828a(long j9) {
        if (this.f3609q == null) {
            return null;
        }
        try {
            C2899e c2899e = new C2899e(1005);
            c2899e.f3584c = j9;
            FutureC2897c futureC2897cM3818a = this.f3609q.m3818a(c2899e);
            C2892b.m3772a().m3776b("TP sd ty = " + c2899e.f3583b + " , u = " + j9 + " bo : " + c2899e.f3585d);
            return futureC2897cM3818a;
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
            return null;
        }
    }

    /* renamed from: a */
    public boolean m3867a(int i9, int i10) {
        if (i10 >= 4) {
            return false;
        }
        if (m3852a(1002, i9, (String) null) != null) {
            return true;
        }
        if (i10 != 0 && i10 != 1) {
            m3867a(3000, i10 + 1);
            return false;
        }
        m3867a(1000, i10 + 1);
        return false;
    }

    /* renamed from: a */
    public void m3858a(BusinessCallBack<Boolean> businessCallBack) {
        boolean zM3874c = m3874c();
        if (businessCallBack != null) {
            businessCallBack.callback(Boolean.valueOf(zM3874c));
        }
        if (zM3874c) {
            return;
        }
        C2889a.f3525a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.h.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    if (!C2902h.m3839b().m3875d()) {
                        C2902h.m3839b().m3877f();
                    }
                    C2902h.this.m3863a(new AbstractC3003d<Boolean>() { // from class: cn.fly.mcl.tcp.h.6.1
                        @Override // cn.fly.tools.utils.AbstractC3003d
                        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public void mo3001a(Boolean bool) {
                        }
                    });
                } catch (Throwable unused) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    private boolean m3836a(HashMap<String, Object> map) {
        try {
            this.f3606m = false;
            HashMap<String, Object> mapM3843b = m3843b(map);
            if (mapM3843b.containsKey("domains") && mapM3843b.containsKey("uniqueId") && mapM3843b.containsKey("uniqueKey")) {
                this.f3597d = (ArrayList) mapM3843b.get("domains");
                this.f3594a = ((Long) mapM3843b.get("uniqueId")).longValue();
                this.f3595b = (String) mapM3843b.get("uniqueKey");
                this.f3598e = m3827a(mapM3843b, "tick", this.f3598e);
                this.f3600g = m3827a(mapM3843b, "globalSwitch", 0) == 1;
                this.f3601h = m3827a(mapM3843b, "connectSwitch", 0) == 1;
                this.f3602i = m3827a(mapM3843b, "forwardSwitch", 0) == 1;
                this.f3603j = m3827a(mapM3843b, "bindRequestSwitch", 0) == 1;
                this.f3599f = m3827a(mapM3843b, "wr", this.f3599f);
                if (mapM3843b.containsKey("determineDomain")) {
                    String str = (String) mapM3843b.get("determineDomain");
                    if (!TextUtils.isEmpty(str)) {
                        if (this.f3597d == null) {
                            this.f3597d = new ArrayList<>();
                        }
                        this.f3597d.remove(str);
                        this.f3597d.add(0, str);
                    }
                }
                ArrayList<String> arrayList = this.f3597d;
                if (arrayList != null && arrayList.size() > 0 && !TextUtils.isEmpty(this.f3595b)) {
                    C2892b.m3772a().m3776b("tp cfg load: s");
                    return true;
                }
            }
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
        }
        C2892b.m3772a().m3776b("tp cfg load: f");
        return false;
    }

    /* renamed from: a */
    public void m3863a(AbstractC3003d<Boolean> abstractC3003d) {
        m3856a(5000, abstractC3003d);
    }

    /* renamed from: a */
    public synchronized void m3856a(final int i9, final AbstractC3003d<Boolean> abstractC3003d) {
        try {
            if (m3875d()) {
                m3846c(new AbstractC3003d<String>() { // from class: cn.fly.mcl.tcp.h.9
                    @Override // cn.fly.tools.utils.AbstractC3003d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo3001a(String str) {
                        C2902h c2902h = C2902h.this;
                        boolean zM3837a = c2902h.m3837a(c2902h.f3606m, c2902h.f3597d.get(0), 0, str, i9);
                        AbstractC3003d abstractC3003d2 = abstractC3003d;
                        if (abstractC3003d2 != null) {
                            abstractC3003d2.mo3001a(Boolean.valueOf(zM3837a));
                        }
                    }
                });
            } else {
                m3839b().m3860a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + this.f3600g + ", connect: " + this.f3601h + ", forceClose:" + this.f3615w + ")"));
                if (abstractC3003d != null) {
                    abstractC3003d.mo3001a(Boolean.FALSE);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0139 A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean m3837a(boolean z9, String str, int i9, String str2, int i10) {
        String message;
        C2902h c2902h;
        String str3;
        int i11;
        int i12;
        Throwable th;
        HashMap<String, Object> mapM3854a;
        try {
            if (i9 < this.f3597d.size() && i9 < 3) {
                C2892b.m3772a().m3776b("TP rg domain : " + str + " count : " + i9);
                try {
                    mapM3854a = m3854a(str, str2, i10);
                } catch (Throwable th2) {
                    th = th2;
                    c2902h = this;
                    str3 = str2;
                    i11 = i10;
                }
                if (mapM3854a != null && mapM3854a.containsKey(C2872o.m3608a("004i8ec jf"))) {
                    int iIntValue = ((Integer) mapM3854a.get(C2872o.m3608a("004iYec$jf"))).intValue();
                    if (iIntValue == 1) {
                        try {
                            if (mapM3854a.containsKey(C2872o.m3608a("005iJdkeh%fe"))) {
                                this.f3596c.set(((Long) mapM3854a.get(C2872o.m3608a("005iZdkeh<fe"))).longValue());
                                C2896b.m3798a().m3804b();
                                C2892b.m3772a().m3773a("TP register success");
                                PSIDManager.m3781a().m3793f();
                                m3839b().m3860a(TcpStatus.obtain(10));
                                return true;
                            }
                        } catch (Throwable th3) {
                            str3 = str2;
                            i11 = i10;
                            th = th3;
                            c2902h = this;
                        }
                    }
                    try {
                        if (iIntValue == 2 && mapM3854a.containsKey(C2872o.m3608a("006:dcdkdfKdVdiGe"))) {
                            String str4 = (String) mapM3854a.get(C2872o.m3608a("006.dcdkdfHdKdiAe"));
                            if (!TextUtils.isEmpty(str4)) {
                                try {
                                    return m3837a(true, str4, 2, str2, i10);
                                } catch (Throwable th4) {
                                    th = th4;
                                    c2902h = this;
                                    str3 = str2;
                                    i11 = i10;
                                }
                            }
                            c2902h = this;
                            str3 = str2;
                            i11 = i10;
                            i12 = i9 + 1;
                            if (i12 < c2902h.f3597d.size()) {
                            }
                        } else {
                            c2902h = this;
                            str3 = str2;
                            i11 = i10;
                            if (iIntValue == 3) {
                                try {
                                    c2902h.f3615w = true;
                                    c2902h.f3609q.m3819a();
                                    PSIDManager.m3781a().m3793f();
                                    m3839b().m3860a(TcpStatus.obtain(24).setDetailedMsg("Connection out of limit"));
                                    return false;
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            }
                            i12 = i9 + 1;
                            if (i12 < c2902h.f3597d.size()) {
                                return c2902h.m3837a(false, c2902h.f3597d.get(i12), i12, str3, i11);
                            }
                        }
                        C2892b.m3772a().m3776b("TP register exp : " + th.getMessage());
                        i12 = i9 + 1;
                        if (i12 < c2902h.f3597d.size()) {
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        Throwable th7 = th;
                        message = th7.getMessage();
                        C2892b.m3772a().m3775a(th7);
                        PSIDManager.m3781a().m3793f();
                        m3839b().m3860a(TcpStatus.obtain(24).setDetailedMsg("Exception: " + message));
                        return false;
                    }
                    th = th;
                } else {
                    c2902h = this;
                    str3 = str2;
                    i11 = i10;
                    i12 = i9 + 1;
                    if (i12 < c2902h.f3597d.size() && !z9) {
                        try {
                            return c2902h.m3837a(false, c2902h.f3597d.get(i12), i12, str3, i11);
                        } catch (Throwable th8) {
                            th = th8;
                            Throwable th72 = th;
                            message = th72.getMessage();
                            C2892b.m3772a().m3775a(th72);
                            PSIDManager.m3781a().m3793f();
                            m3839b().m3860a(TcpStatus.obtain(24).setDetailedMsg("Exception: " + message));
                            return false;
                        }
                    }
                }
            }
            c2902h = this;
            message = null;
            C2806ae.m3141b().m3153a("tcp_config", (String) null);
            c2902h.f3597d = null;
        } catch (Throwable th9) {
            th = th9;
        }
        PSIDManager.m3781a().m3793f();
        m3839b().m3860a(TcpStatus.obtain(24).setDetailedMsg("Exception: " + message));
        return false;
    }

    /* renamed from: a */
    public synchronized void m3865a(String str, long j9) {
        try {
            if (this.f3617y != null && !String.valueOf(this.f3604k).equals(str)) {
                this.f3617y.onChanged(this.f3604k, str);
            }
            this.f3604k = str;
            this.f3605l = j9;
            C2806ae.m3141b().m3153a("suid", this.f3604k);
            C2806ae.m3141b().m3151a("create_suid_time", this.f3605l);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // cn.fly.mcl.tcp.InterfaceC2898d
    /* renamed from: a */
    public void mo3810a(C2895a c2895a, C2899e c2899e) {
        Throwable th;
        try {
            FutureC2897c futureC2897cM3828a = m3828a(c2899e.f3584c);
            if (!TextUtils.isEmpty(c2899e.f3585d)) {
                if (this.f3596c.get() == 0) {
                    try {
                        C2892b.m3772a().m3776b("TP received push msg, but send token is 0");
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        C2892b.m3772a().m3775a(th);
                    }
                }
                String strM3851a = m3851a(m3840b(this.f3596c.get()), c2899e.f3585d);
                c2899e.f3585d = strM3851a;
                int i9 = c2899e.f3583b;
                try {
                    if (i9 != 9001) {
                        if (i9 == 9002) {
                            final String str = (String) m3842b(strM3851a).get(C2872o.m3608a("006QdcdkdfCd_diAe"));
                            if (TextUtils.isEmpty(str)) {
                                return;
                            }
                            this.f3606m = true;
                            m3846c(new AbstractC3003d<String>() { // from class: cn.fly.mcl.tcp.h.12
                                @Override // cn.fly.tools.utils.AbstractC3003d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo3001a(String str2) {
                                    C2902h.this.m3837a(true, str, 2, str2, 5000);
                                }
                            });
                            return;
                        }
                        if (i9 == 9004) {
                            C2892b.m3772a().m3776b("TP mg ty: " + c2899e.f3583b + " bo = " + c2899e.f3585d);
                            m3828a(c2899e.f3584c);
                            HashMap<String, Object> mapM3842b = m3842b(c2899e.f3585d);
                            if (mapM3842b.containsKey(C2872o.m3608a("004 dc=did")) && mapM3842b.containsKey("targetPackage")) {
                                String str2 = (String) mapM3842b.get("targetPackage");
                                String str3 = (String) mapM3842b.get(C2872o.m3608a("004WdcZdid"));
                                int iM3827a = m3827a(mapM3842b, "logicTimeout", 1000);
                                if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2)) {
                                    return;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString(C2872o.m3608a("004$dcWdid"), str3);
                                bundle.putLong("uniqueId", c2899e.f3584c);
                                C2774a c2774aM3731a = C2887a.m3727a().m3731a(9004, bundle, str2, iM3827a);
                                if (c2774aM3731a != null && c2774aM3731a.f2912e != null) {
                                    m3831a(c2899e.f3584c, true);
                                    return;
                                } else {
                                    C2892b.m3772a().m3776b("TP apc fw rp mg is null");
                                    m3831a(c2899e.f3584c, false);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    C2892b.m3772a().m3776b("TP msg push msgType: " + c2899e.f3583b + " body = " + c2899e.f3585d);
                    HashMap<String, Object> mapM3842b2 = m3842b(c2899e.f3585d);
                    if (mapM3842b2.containsKey(C2872o.m3608a("004Qdc]did"))) {
                        int iM3827a2 = m3827a(mapM3842b2, "expire", 0);
                        String str4 = (String) mapM3842b2.get("workId");
                        String str5 = (String) mapM3842b2.get(C2872o.m3608a("004^dc'did"));
                        boolean z9 = m3827a(mapM3842b2, "needRepeat", 0) == 1;
                        int iM3827a3 = m3827a(mapM3842b2, C2872o.m3608a("004i]ec3jf"), 0);
                        if (iM3827a3 != 1 && iM3827a3 != 2) {
                            boolean zM3869a = m3869a(c2899e.f3584c, str4, iM3827a2, iM3827a3, str5, futureC2897cM3828a);
                            if (z9) {
                                m3844b(c2899e.f3584c, zM3869a);
                                return;
                            }
                            return;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString(C2872o.m3608a("004,dcLdid"), str5);
                        bundle2.putInt("expire", iM3827a2);
                        bundle2.putString("workId", str4);
                        bundle2.putLong("uniqueId", c2899e.f3584c);
                        bundle2.putInt("msgType", iM3827a3);
                        boolean z10 = m3850a(bundle2) == 1;
                        if (z9) {
                            m3844b(c2899e.f3584c, z10);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    C2892b.m3772a().m3775a(th);
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: a */
    public int m3850a(Bundle bundle) {
        if (this.f3613u == null) {
            return -1;
        }
        if (m3835a(bundle.getString("workId"), bundle.getInt("expire"))) {
            return 1;
        }
        return this.f3613u.messageReceived(bundle) ? 1 : 0;
    }

    /* renamed from: a */
    private synchronized boolean m3835a(String str, int i9) {
        if (i9 != 0) {
            if (!TextUtils.isEmpty(str)) {
                if (System.currentTimeMillis() <= this.f3616x.m3777a(str)) {
                    return true;
                }
                this.f3616x.m3779a(str, System.currentTimeMillis() + (i9 * 1000));
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m3868a(long j9, String str, int i9, int i10, String str2) {
        try {
            if (m3835a(str, i9)) {
                return true;
            }
            m3829a(j9, str, i10, str2);
            return false;
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m3869a(final long j9, final String str, int i9, final int i10, final String str2, final FutureC2897c futureC2897c) {
        try {
            if (m3835a(str, i9)) {
                return true;
            }
            C2804ac.f3080a.execute(new AbstractRunnableC3008i() { // from class: cn.fly.mcl.tcp.h.2
                @Override // cn.fly.tools.utils.AbstractRunnableC3008i
                /* renamed from: a */
                public void mo2871a() throws Throwable {
                    C2899e c2899e;
                    int i11;
                    FutureC2897c futureC2897c2 = futureC2897c;
                    if (futureC2897c2 != null) {
                        try {
                            c2899e = futureC2897c2.get(C2902h.this.f3599f, TimeUnit.MILLISECONDS);
                        } catch (Throwable th) {
                            C2892b.m3772a().m3775a(th);
                            c2899e = null;
                        }
                        if (c2899e == null || c2899e.f3583b != 1000) {
                            C2892b.m3772a().m3776b("TP rp : " + c2899e);
                            i11 = 0;
                        } else {
                            C2892b.m3772a().m3776b("TP rp acked: ");
                            i11 = 1;
                        }
                    } else {
                        i11 = 0;
                    }
                    C2902h.this.m3830a(j9, str, i10, str2, i11);
                }
            });
            return false;
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
            return false;
        }
    }

    /* renamed from: a */
    private void m3829a(long j9, String str, int i9, String str2) {
        m3830a(j9, str, i9, str2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3830a(long j9, String str, int i9, String str2, int i10) {
        try {
            HashMap mapFromJson = HashonHelper.fromJson(str2);
            mapFromJson.put("uniqueId", Long.valueOf(j9));
            final String strFromHashMap = HashonHelper.fromHashMap(mapFromJson);
            final Integer numValueOf = Integer.valueOf(i9);
            if (this.f3614v.containsKey(numValueOf)) {
                C2892b.m3772a().m3776b("[dealBusinessMsg]TP Biz msg listener detected, callback directly. bisType: " + numValueOf);
                Iterator<BusinessMessageListener> it = this.f3614v.get(numValueOf).iterator();
                while (it.hasNext()) {
                    final BusinessMessageListener next = it.next();
                    final String str3 = str;
                    final int i11 = i10;
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mcl.tcp.h.3
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            try {
                                BusinessMessageListener businessMessageListener = next;
                                if (businessMessageListener != null) {
                                    if (businessMessageListener instanceof BusinessMessageCallback) {
                                        C2892b.m3772a().m3776b("[dealBusinessMsg]TP callback to messageReceived with st. bisType: " + numValueOf + ", workId: " + str3 + ", msg: " + strFromHashMap);
                                        ((BusinessMessageCallback) next).messageReceived(i11, numValueOf.intValue(), str3, strFromHashMap);
                                    } else {
                                        C2892b.m3772a().m3776b("[dealBusinessMsg]TP callback to messageReceived. bisType: " + numValueOf + ", workId: " + str3 + ", msg: " + strFromHashMap);
                                        next.messageReceived(numValueOf.intValue(), str3, strFromHashMap);
                                    }
                                }
                                return false;
                            } catch (Throwable th) {
                                C2892b.m3772a().m3775a(th);
                                return false;
                            }
                        }
                    });
                    str = str3;
                    i10 = i11;
                }
                return;
            }
            C2892b.m3772a().m3776b("[dealBusinessMsg]TP No biz msg listener detected, cache msg. bisType: " + numValueOf);
            HashMap map = new HashMap();
            map.put("bisType", numValueOf);
            map.put("workId", str);
            map.put(C2901g.f3589a, strFromHashMap);
            C2901g.m3822a().m3823a(map);
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
        }
    }

    @Override // cn.fly.mcl.tcp.InterfaceC2898d
    /* renamed from: a */
    public void mo3811a(C2895a c2895a, Throwable th) {
        C2892b c2892bM3772a = C2892b.m3772a();
        StringBuilder sb = new StringBuilder();
        sb.append("TP exceptionCaught : ");
        sb.append(th != null ? th.getMessage() : "");
        c2892bM3772a.m3776b(sb.toString());
    }

    @Override // cn.fly.mcl.tcp.InterfaceC2898d
    /* renamed from: a */
    public void mo3809a(C2895a c2895a) {
        C2892b.m3772a().m3776b("TP sessionOpened");
    }

    @Override // cn.fly.mcl.tcp.InterfaceC2898d
    /* renamed from: a */
    public void mo3812a(C2895a c2895a, boolean z9) {
        C2892b.m3772a().m3776b("TP sessionClosed " + z9);
        C2896b.m3798a().m3805c();
        if (z9) {
            m3849l();
        }
    }

    /* renamed from: a */
    public String m3851a(String str, String str2) throws Throwable {
        return Data.AES128Decode(str, Base64.decode(str2, 2));
    }

    /* renamed from: a */
    public static int m3827a(HashMap<String, Object> map, String str, int i9) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return i9;
    }

    /* renamed from: a */
    public void m3861a(TcpStatusListener tcpStatusListener) {
        C2892b.m3772a().m3776b("reg TpSt lis. prev: " + this.f3618z + ", curr: " + tcpStatusListener);
        this.f3618z = tcpStatusListener;
    }

    /* renamed from: a */
    public void m3860a(TcpStatus tcpStatus) {
        this.f3593A = tcpStatus;
    }
}
