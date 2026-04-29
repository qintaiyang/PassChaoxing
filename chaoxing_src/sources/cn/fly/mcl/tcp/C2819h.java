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
import cn.fly.apc.C2691a;
import cn.fly.commons.C2721ac;
import cn.fly.commons.C2722ad;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2784j;
import cn.fly.commons.C2789o;
import cn.fly.commons.FlyProduct;
import cn.fly.mcl.BusinessCallBack;
import cn.fly.mcl.BusinessMessageCallback;
import cn.fly.mcl.BusinessMessageListener;
import cn.fly.mcl.C2803a;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.TcpStatus;
import cn.fly.mcl.TcpStatusListener;
import cn.fly.mcl.p033a.C2804a;
import cn.fly.mcl.p034b.C2806a;
import cn.fly.mcl.p035c.C2809b;
import cn.fly.mcl.p035c.C2810c;
import cn.fly.mcl.tcp.PSIDManager;
import cn.fly.mgs.OnIdChangeListener;
import cn.fly.tools.C2848c;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.ActivityTracker;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.UIHandler;
import cn.fly.tools.utils.i;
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

/* renamed from: cn.fly.mcl.tcp.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2819h implements InterfaceC2815d {

    /* renamed from: n */
    private static volatile C2819h f3350n;

    /* renamed from: A */
    private TcpStatus f3351A;

    /* renamed from: a */
    public long f3352a;

    /* renamed from: b */
    public String f3353b;

    /* renamed from: d */
    public ArrayList<String> f3355d;

    /* renamed from: g */
    public boolean f3358g;

    /* renamed from: h */
    public boolean f3359h;

    /* renamed from: i */
    public boolean f3360i;

    /* renamed from: j */
    public boolean f3361j;

    /* renamed from: k */
    public String f3362k;

    /* renamed from: l */
    public long f3363l;

    /* renamed from: m */
    public boolean f3364m;

    /* renamed from: o */
    private NetworkHelper f3365o;

    /* renamed from: p */
    private HashonHelper f3366p;

    /* renamed from: q */
    private C2817f f3367q;

    /* renamed from: r */
    private String f3368r;

    /* renamed from: s */
    private String f3369s;

    /* renamed from: t */
    private Context f3370t;

    /* renamed from: u */
    private FlyMCL.ELPMessageListener f3371u;

    /* renamed from: v */
    private HashMap<Integer, HashSet<BusinessMessageListener>> f3372v;

    /* renamed from: w */
    private boolean f3373w;

    /* renamed from: x */
    private C2810c f3374x;

    /* renamed from: y */
    private OnIdChangeListener f3375y;

    /* renamed from: z */
    private TcpStatusListener f3376z;

    /* renamed from: c */
    public AtomicLong f3354c = new AtomicLong(0);

    /* renamed from: e */
    public int f3356e = 270;

    /* renamed from: f */
    public int f3357f = 500;

    /* renamed from: i */
    public void m3648i() {
        this.f3351A = null;
    }

    /* renamed from: b */
    public static C2819h m3607b() {
        if (f3350n == null) {
            synchronized (C2819h.class) {
                try {
                    if (f3350n == null) {
                        f3350n = new C2819h();
                    }
                } finally {
                }
            }
        }
        return f3350n;
    }

    /* renamed from: j */
    private String m3615j() {
        ArrayList<FlyProduct> arrayListM2835b = C2722ad.m2835b();
        HashMap<String, Object> mapM3340b = C2789o.m3335a().m3340b();
        StringBuilder sb = new StringBuilder("COMMON;" + FlySDK.SDK_VERSION_CODE);
        int size = arrayListM2835b.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                FlyProduct flyProduct = arrayListM2835b.get(i2);
                if (!TextUtils.equals(C2789o.m3336a("006Kedghhchcgheg"), flyProduct.getProductTag())) {
                    sb.append(",");
                    sb.append(flyProduct.getProductTag());
                    sb.append(";");
                    sb.append(flyProduct.getSdkver());
                    sb.append(";");
                    sb.append(mapM3340b.get(flyProduct.getProductTag()));
                }
            } catch (Throwable unused) {
            }
        }
        return sb.toString();
    }

    /* renamed from: l */
    private void m3617l() {
        C2806a.f3283a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.h.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    if (!C2819h.this.m3642c()) {
                        if (!C2819h.this.m3643d()) {
                            C2819h.this.m3645f();
                        }
                        C2819h.this.m3631a(new cn.fly.tools.utils.d<Boolean>() { // from class: cn.fly.mcl.tcp.h.4.1
                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                            public void m3655a(Boolean bool) {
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
    public boolean m3642c() {
        C2817f c2817f = this.f3367q;
        return (c2817f == null || !c2817f.m3589b() || this.f3354c.get() == 0) ? false : true;
    }

    /* renamed from: d */
    public boolean m3643d() {
        ArrayList<String> arrayList;
        return this.f3358g && this.f3359h && !this.f3373w && (arrayList = this.f3355d) != null && arrayList.size() > 0 && !TextUtils.isEmpty(this.f3353b);
    }

    /* renamed from: f */
    public void m3645f() {
        boolean zBooleanValue;
        boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
        C2809b.m3533a().m3537b("TP cf, main p: " + zIsInMainProcess);
        if (zIsInMainProcess) {
            if (TextUtils.isEmpty(this.f3369s) || this.f3370t == null) {
                C2809b.m3533a().m3537b("TP mcl has not been initialized");
                return;
            }
            try {
                String strM2866b = C2723ae.m2847b().m2866b("tcp_config", (String) null);
                if (!TextUtils.isEmpty(strM2866b)) {
                    HashMap<String, Object> mapFromJson = HashonHelper.fromJson(strM2866b);
                    if (mapFromJson.containsKey("requestTimes")) {
                        Object obj = mapFromJson.get("requestTimes");
                        if (((obj == null || !(obj instanceof Long)) ? (obj == null || !(obj instanceof Integer)) ? 0L : ((Integer) obj).intValue() : ((Long) obj).longValue()) + 86400000 > System.currentTimeMillis() && m3607b().m3604a(mapFromJson) && C2723ae.m2847b().m2870b("use_config", true)) {
                            C2809b.m3533a().m3537b("TP cfg src: cc" + strM2866b);
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                C2809b.m3533a().m3537b(th.getMessage());
            }
            try {
                C2809b.m3533a().m3537b("TP cfg no cc");
                HashMap map = (HashMap) C2728c.m2953a("sti", (Object) null);
                HashMap<String, Object> map2 = new HashMap<>();
                if (map == null || map.isEmpty() || PSIDManager.m3542a().m3553e()) {
                    final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                    DH.requester(FlySDK.getContext()).checkNetworkAvailableForce(true).request(new DH.DHResponder() { // from class: cn.fly.mcl.tcp.h.8
                        public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                            linkedBlockingQueue.offer(Boolean.valueOf(dHResponse.checkNetworkAvailableForce(new int[0])));
                        }
                    });
                    try {
                        zBooleanValue = ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
                    } catch (Throwable th2) {
                        C2809b.m3533a().m3536a(th2);
                        zBooleanValue = false;
                    }
                    C2809b.m3533a().m3537b("TP cfg net: " + zBooleanValue);
                    if (zBooleanValue) {
                        C2809b.m3533a().m3537b("TP cfg src: init");
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.readTimout = 10000;
                        networkTimeOut.connectionTimeout = 5000;
                        String str = "/tcp/config/init";
                        HashMap map3 = new HashMap();
                        map3.put(C2789o.m3336a("006djjCehIfYec"), this.f3368r);
                        map3.put("pushId", PSIDManager.m3542a().m3552d());
                        map3.put("products", m3615j());
                        if (C2722ad.m2837d() == 2) {
                            map3.put(C2789o.m3336a("004<dcdgdidc"), this.f3369s);
                            map3.put(C2789o.m3336a("006djjjDehej"), DH.SyncMtd.getPackageName());
                            str = "/tcp/config/v2/init";
                        }
                        String str2 = C2784j.m3284a().m3292a("tcig") + str;
                        C2809b.m3533a().m3537b("TP cf url : " + str2 + " -> bd : " + map3);
                        String strHttpPostNew = this.f3365o.httpPostNew(str2, map3, (HashMap) null, networkTimeOut);
                        C2809b.m3533a().m3537b("TP cf url : " + str2 + " -> rp : " + strHttpPostNew);
                        map2 = HashonHelper.fromJson(strHttpPostNew);
                    }
                } else {
                    C2809b.m3533a().m3537b("TP cfg src: g*f");
                    map2.put(C2789o.m3336a("004cVdkdc7f"), 200);
                    map2.put(C2789o.m3336a("004$dc^did"), map);
                }
                if (map2.isEmpty()) {
                    return;
                }
                map2.put("requestTimes", Long.valueOf(System.currentTimeMillis()));
                if (m3607b().m3604a(map2)) {
                    C2723ae.m2847b().m2860a("use_config", true);
                    C2723ae.m2847b().m2859a("tcp_config", HashonHelper.fromHashMap(map2));
                }
            } catch (Throwable th3) {
                C2809b.m3533a().m3537b(th3.getMessage());
            }
        }
    }

    /* renamed from: g */
    public void m3646g() {
        if (TextUtils.isEmpty(this.f3362k) || this.f3363l <= 0) {
            String strM2866b = C2723ae.m2847b().m2866b("suid", "");
            long jM2865b = C2723ae.m2847b().m2865b("create_suid_time", 0L);
            if (TextUtils.isEmpty(strM2866b)) {
                strM2866b = UUID.randomUUID().toString();
            }
            if (jM2865b <= 0) {
                jM2865b = System.currentTimeMillis();
            }
            m3633a(strM2866b, jM2865b);
        }
    }

    /* renamed from: h */
    public String m3647h() throws PSIDManager.NoPsrdException {
        return String.format("%16s", Integer.valueOf(Math.abs(Arrays.hashCode(new Object[]{this.f3368r, PSIDManager.m3542a().m3552d()})))).replaceAll(" ", "0").substring(0, 16);
    }

    private C2819h() {
        C2809b.m3533a().m3537b("TP tpHelper init");
        this.f3367q = new C2817f(this);
        this.f3365o = new NetworkHelper();
        this.f3366p = new HashonHelper();
        this.f3372v = new HashMap<>();
        this.f3374x = new C2810c(FlySDK.getContext());
        this.f3370t = FlySDK.getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m3616k() {
        if (m3642c()) {
            return;
        }
        m3617l();
    }

    /* renamed from: e */
    public boolean m3644e() {
        if (m3643d() && this.f3360i) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    private void m3614c(final cn.fly.tools.utils.d<String> dVar) {
        final HashMap map = new HashMap();
        try {
            map.put(C2789o.m3336a("006djj+eh5fQec"), this.f3368r);
            map.put(C2789o.m3336a("006djjj7ehej"), this.f3370t.getPackageName());
            map.put(C2789o.m3336a("004jgdi"), 1);
            map.put("pushId", PSIDManager.m3542a().m3552d());
            if (C2722ad.m2837d() == 2) {
                map.put(C2789o.m3336a("004Pdcdgdidc"), this.f3369s);
            }
            map.put("guardId", this.f3362k);
            DH.requester(this.f3370t).getMpfo(this.f3370t.getPackageName(), 128).request(new DH.DHResponder() { // from class: cn.fly.mcl.tcp.h.10
                public void onResponse(DH.DHResponse dHResponse) {
                    ApplicationInfo applicationInfoM4007a;
                    Bundle bundle;
                    Object obj;
                    Object mpfo = dHResponse.getMpfo(new int[0]);
                    if (mpfo != null && (applicationInfoM4007a = C2848c.m4007a(mpfo, C2819h.this.f3370t.getPackageName())) != null && (bundle = applicationInfoM4007a.metaData) != null && !bundle.isEmpty() && (obj = bundle.get("fly_id_ver")) != null) {
                        map.put(C2789o.m3336a("007'dd:fOdjfididk1e"), String.valueOf(obj));
                    }
                    HashonHelper unused = C2819h.this.f3366p;
                    String strFromHashMap = HashonHelper.fromHashMap(map);
                    cn.fly.tools.utils.d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.a(strFromHashMap);
                    }
                }
            });
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
            String strFromHashMap = HashonHelper.fromHashMap(map);
            if (dVar != null) {
                dVar.a(strFromHashMap);
            }
        }
    }

    /* renamed from: a */
    public boolean m3634a() {
        return this.f3373w;
    }

    /* renamed from: a */
    public void m3630a(OnIdChangeListener onIdChangeListener) {
        this.f3375y = onIdChangeListener;
    }

    /* renamed from: a */
    public void m3632a(String str) {
        this.f3374x.m3541b(str);
    }

    /* renamed from: a */
    public void m3627a(FlyMCL.ELPMessageListener eLPMessageListener) {
        this.f3371u = eLPMessageListener;
    }

    /* renamed from: b */
    private void m3612b(long j2, boolean z) {
        if (this.f3367q != null) {
            try {
                String strM3608b = m3608b(this.f3354c.get());
                HashMap map = new HashMap();
                map.put("repeat", Boolean.valueOf(z));
                String strFromHashMap = HashonHelper.fromHashMap(map);
                C2816e c2816e = new C2816e(PointerIconCompat.TYPE_CROSSHAIR, m3609b(strM3608b, strFromHashMap));
                c2816e.f3342c = j2;
                this.f3367q.m3586a(c2816e);
                C2809b.m3533a().m3537b("TP sd ty = " + c2816e.f3341b + " , u = " + j2 + " bo : " + strFromHashMap);
            } catch (Throwable th) {
                C2809b.m3533a().m3536a(th);
            }
        }
    }

    /* renamed from: a */
    public void m3623a(int i2, BusinessMessageListener businessMessageListener) {
        HashSet<BusinessMessageListener> hashSet;
        try {
            C2809b.m3533a().m3537b("TP tpHelper addBMListener: bisType = " + i2 + ", listener = " + businessMessageListener);
            Integer numValueOf = Integer.valueOf(i2);
            if (businessMessageListener == null) {
                C2809b.m3533a().m3537b("TP tpHelper addBMListener: remove key = " + numValueOf);
                this.f3372v.remove(numValueOf);
                return;
            }
            if (this.f3372v.containsKey(numValueOf)) {
                hashSet = this.f3372v.get(numValueOf);
            } else {
                hashSet = new HashSet<>();
                this.f3372v.put(numValueOf, hashSet);
            }
            hashSet.add(businessMessageListener);
            if (C2818g.m3590a().m3593b()) {
                C2809b.m3533a().m3537b("TP tpHelper addBMListener: has cached msg");
                List<Map<String, Object>> listM3594c = C2818g.m3590a().m3594c();
                ArrayList<Map<String, Object>> arrayList = new ArrayList();
                for (Map<String, Object> map : listM3594c) {
                    Object obj = map.get("bisType");
                    final int iIntValue = obj != null ? ((Integer) obj).intValue() : 0;
                    final String str = (String) map.get("workId");
                    final String str2 = (String) map.get(C2818g.f3347a);
                    C2809b.m3533a().m3537b("TP tpHelper addBMListener: cachedBisType = " + iIntValue + ", target bisType = " + numValueOf);
                    if (iIntValue == i2) {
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
                                        C2809b.m3533a().m3537b("TP tpHelper addBMListener: callback to messageReceived. bisType: " + iIntValue + ", workId: " + str + ", msg: " + str2);
                                        next.messageReceived(iIntValue, str, str2);
                                        return false;
                                    } catch (Throwable th) {
                                        C2809b.m3533a().m3536a(th);
                                        return false;
                                    }
                                }
                            });
                        }
                        C2809b.m3533a().m3537b("TP tpHelper addBMListener: mark msg to rm. msg = " + map);
                        arrayList.add(map);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                for (Map<String, Object> map2 : arrayList) {
                    C2809b.m3533a().m3537b("TP tpHelper addBMListener: rm msg = " + map2);
                    C2818g.m3590a().m3592b(map2);
                }
                return;
            }
            C2809b.m3533a().m3537b("TP tpHelper addBMListener: no cached msg");
        } catch (Throwable th) {
            C2809b.m3533a().m3537b("TP tpHelper addBMListener: error");
            C2809b.m3533a().m3536a(th);
        }
    }

    /* renamed from: b */
    public void m3638b(final BusinessCallBack<Boolean> businessCallBack) {
        final boolean zM3642c = m3642c();
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mcl.tcp.h.7
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    BusinessCallBack businessCallBack2 = businessCallBack;
                    if (businessCallBack2 == null) {
                        return false;
                    }
                    businessCallBack2.callback(Boolean.valueOf(zM3642c));
                    return false;
                } catch (Throwable th) {
                    C2809b.m3533a().m3536a(th);
                    return false;
                }
            }
        });
    }

    /* renamed from: b */
    public void m3641b(final cn.fly.tools.utils.d<Boolean> dVar) {
        m3614c(new cn.fly.tools.utils.d<String>() { // from class: cn.fly.mcl.tcp.h.11
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void m3649a(String str) {
                if (C2819h.this.m3621a(PointerIconCompat.TYPE_HELP, str) != null) {
                    cn.fly.tools.utils.d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                cn.fly.tools.utils.d dVar3 = dVar;
                if (dVar3 != null) {
                    dVar3.a(Boolean.FALSE);
                }
            }
        });
    }

    /* renamed from: b */
    private String m3609b(String str, String str2) throws Throwable {
        return Base64.encodeToString(Data.AES128Encode(str, str2), 2);
    }

    /* renamed from: b */
    private String m3608b(long j2) {
        return String.format("%16s", Integer.valueOf(Math.abs(Arrays.hashCode(new long[]{j2})))).replaceAll(" ", "0").substring(0, 16);
    }

    /* renamed from: b */
    private HashMap<String, Object> m3611b(HashMap<String, Object> map) {
        return (m3595a(map, C2789o.m3336a("004cLdkdcRf"), 0) == 200 && map.containsKey(C2789o.m3336a("004RdcGdid"))) ? (HashMap) map.get(C2789o.m3336a("004_dc9did")) : new HashMap<>();
    }

    /* renamed from: b */
    private HashMap<String, Object> m3610b(String str) {
        HashMap<String, Object> map = new HashMap<>();
        try {
            if (TextUtils.isEmpty(str) || !str.startsWith("{")) {
                return map;
            }
            C2809b.m3533a().m3537b(str);
            return m3611b(HashonHelper.fromJson(str));
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
            return map;
        }
    }

    /* renamed from: b */
    public void m3640b(TcpStatusListener tcpStatusListener) {
        if (this.f3376z == tcpStatusListener) {
            this.f3376z = null;
        }
    }

    /* renamed from: b */
    public void m3639b(TcpStatus tcpStatus) {
        TcpStatusListener tcpStatusListener = this.f3376z;
        if (tcpStatusListener != null) {
            TcpStatus tcpStatus2 = this.f3351A;
            if (tcpStatus2 != null) {
                tcpStatus = tcpStatus2;
            }
            tcpStatusListener.onStatus(tcpStatus);
            m3648i();
        }
    }

    /* renamed from: a */
    public void m3625a(Context context, String str, String str2) {
        this.f3370t = context;
        this.f3368r = str;
        if (!TextUtils.isEmpty(str2)) {
            this.f3369s = str2;
        }
        m3646g();
        ActivityTracker.getInstance(context).addTracker(C2803a.m3459a(new C2803a.a() { // from class: cn.fly.mcl.tcp.h.5
            @Override // cn.fly.mcl.C2803a.a
            /* renamed from: a */
            public void mo3460a() {
                C2819h.this.m3616k();
            }

            @Override // cn.fly.mcl.C2803a.a
            /* renamed from: b */
            public void mo3461b() {
                C2819h.this.m3616k();
            }
        }));
        this.f3374x.m3539a();
    }

    /* renamed from: a */
    public HashMap<String, Object> m3622a(String str, String str2, int i2) throws Throwable {
        if (this.f3367q == null) {
            return null;
        }
        C2809b.m3533a().m3537b("TP rg main = " + str + " , bo = " + str2 + " , out = " + i2);
        String[] strArrSplit = str.split(":");
        this.f3367q.m3588a(new InetSocketAddress(strArrSplit[0], Integer.parseInt(strArrSplit[1])), true, true, 5000);
        C2816e c2816e = new C2816e(PointerIconCompat.TYPE_CONTEXT_MENU, m3609b(this.f3353b, str2));
        c2816e.f3342c = this.f3352a;
        C2816e c2816e2 = this.f3367q.m3586a(c2816e).get((long) i2, TimeUnit.MILLISECONDS);
        if (c2816e2 != null && c2816e2.f3341b == 1000) {
            String strM3619a = m3619a(this.f3353b, c2816e2.f3343d);
            c2816e2.f3343d = strM3619a;
            return m3610b(strM3619a);
        }
        C2809b.m3533a().m3537b("TP rp : " + c2816e2);
        return null;
    }

    /* renamed from: a */
    public HashMap<String, Object> m3621a(int i2, String str) {
        return m3620a(i2, 10000, str);
    }

    /* renamed from: a */
    public HashMap<String, Object> m3620a(int i2, int i3, String str) {
        C2816e c2816e;
        if (this.f3367q == null) {
            return null;
        }
        try {
            String strM3608b = m3608b(this.f3354c.get());
            C2809b.m3533a().m3537b("TP sd ty = " + i2 + " , bo = " + str + " , out = " + i3);
            if (TextUtils.isEmpty(str)) {
                c2816e = new C2816e(i2);
            } else {
                c2816e = new C2816e(i2, m3609b(strM3608b, str));
            }
            FutureC2814c futureC2814cM3586a = this.f3367q.m3586a(c2816e);
            if (futureC2814cM3586a != null) {
                C2816e c2816e2 = futureC2814cM3586a.get(i3, TimeUnit.MILLISECONDS);
                if (c2816e2 != null && c2816e2.f3341b == 1000) {
                    String strM3619a = m3619a(strM3608b, c2816e2.f3343d);
                    c2816e2.f3343d = strM3619a;
                    return m3610b(strM3619a);
                }
                C2809b.m3533a().m3537b("TP rp : " + c2816e2);
                return null;
            }
            C2809b.m3533a().m3537b("TP rp : null");
            return null;
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
            return null;
        }
    }

    /* renamed from: a */
    private void m3599a(long j2, boolean z) {
        if (this.f3367q != null) {
            try {
                String strM3608b = m3608b(this.f3354c.get());
                HashMap map = new HashMap();
                map.put("state", Boolean.valueOf(z));
                String strFromHashMap = HashonHelper.fromHashMap(map);
                C2816e c2816e = new C2816e(PointerIconCompat.TYPE_CELL, m3609b(strM3608b, strFromHashMap));
                C2809b.m3533a().m3537b("TP sd ty = " + c2816e.f3341b + " , u = " + j2 + " bo : " + strFromHashMap);
                c2816e.f3342c = j2;
                this.f3367q.m3586a(c2816e);
            } catch (Throwable th) {
                C2809b.m3533a().m3536a(th);
            }
        }
    }

    /* renamed from: a */
    private FutureC2814c m3596a(long j2) {
        if (this.f3367q == null) {
            return null;
        }
        try {
            C2816e c2816e = new C2816e(1005);
            c2816e.f3342c = j2;
            FutureC2814c futureC2814cM3586a = this.f3367q.m3586a(c2816e);
            C2809b.m3533a().m3537b("TP sd ty = " + c2816e.f3341b + " , u = " + j2 + " bo : " + c2816e.f3343d);
            return futureC2814cM3586a;
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
            return null;
        }
    }

    /* renamed from: a */
    public boolean m3635a(int i2, int i3) {
        if (i3 >= 4) {
            return false;
        }
        if (m3620a(PointerIconCompat.TYPE_HAND, i2, (String) null) != null) {
            return true;
        }
        if (i3 != 0 && i3 != 1) {
            m3635a(3000, i3 + 1);
            return false;
        }
        m3635a(1000, i3 + 1);
        return false;
    }

    /* renamed from: a */
    public void m3626a(BusinessCallBack<Boolean> businessCallBack) {
        boolean zM3642c = m3642c();
        if (businessCallBack != null) {
            businessCallBack.callback(Boolean.valueOf(zM3642c));
        }
        if (zM3642c) {
            return;
        }
        C2806a.f3283a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.h.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    if (!C2819h.m3607b().m3643d()) {
                        C2819h.m3607b().m3645f();
                    }
                    C2819h.this.m3631a(new cn.fly.tools.utils.d<Boolean>() { // from class: cn.fly.mcl.tcp.h.6.1
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void m3657a(Boolean bool) {
                        }
                    });
                } catch (Throwable unused) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    private boolean m3604a(HashMap<String, Object> map) {
        try {
            this.f3364m = false;
            HashMap<String, Object> mapM3611b = m3611b(map);
            if (mapM3611b.containsKey("domains") && mapM3611b.containsKey("uniqueId") && mapM3611b.containsKey("uniqueKey")) {
                this.f3355d = (ArrayList) mapM3611b.get("domains");
                this.f3352a = ((Long) mapM3611b.get("uniqueId")).longValue();
                this.f3353b = (String) mapM3611b.get("uniqueKey");
                this.f3356e = m3595a(mapM3611b, "tick", this.f3356e);
                this.f3358g = m3595a(mapM3611b, "globalSwitch", 0) == 1;
                this.f3359h = m3595a(mapM3611b, "connectSwitch", 0) == 1;
                this.f3360i = m3595a(mapM3611b, "forwardSwitch", 0) == 1;
                this.f3361j = m3595a(mapM3611b, "bindRequestSwitch", 0) == 1;
                this.f3357f = m3595a(mapM3611b, "wr", this.f3357f);
                if (mapM3611b.containsKey("determineDomain")) {
                    String str = (String) mapM3611b.get("determineDomain");
                    if (!TextUtils.isEmpty(str)) {
                        if (this.f3355d == null) {
                            this.f3355d = new ArrayList<>();
                        }
                        this.f3355d.remove(str);
                        this.f3355d.add(0, str);
                    }
                }
                ArrayList<String> arrayList = this.f3355d;
                if (arrayList != null && arrayList.size() > 0 && !TextUtils.isEmpty(this.f3353b)) {
                    C2809b.m3533a().m3537b("tp cfg load: s");
                    return true;
                }
            }
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
        }
        C2809b.m3533a().m3537b("tp cfg load: f");
        return false;
    }

    /* renamed from: a */
    public void m3631a(cn.fly.tools.utils.d<Boolean> dVar) {
        m3624a(5000, dVar);
    }

    /* renamed from: a */
    public synchronized void m3624a(final int i2, final cn.fly.tools.utils.d<Boolean> dVar) {
        try {
            if (m3643d()) {
                m3614c(new cn.fly.tools.utils.d<String>() { // from class: cn.fly.mcl.tcp.h.9
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void m3658a(String str) {
                        C2819h c2819h = C2819h.this;
                        boolean zM3605a = c2819h.m3605a(c2819h.f3364m, c2819h.f3355d.get(0), 0, str, i2);
                        cn.fly.tools.utils.d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.a(Boolean.valueOf(zM3605a));
                        }
                    }
                });
            } else {
                m3607b().m3628a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + this.f3358g + ", connect: " + this.f3359h + ", forceClose:" + this.f3373w + ")"));
                if (dVar != null) {
                    dVar.a(Boolean.FALSE);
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
    public synchronized boolean m3605a(boolean z, String str, int i2, String str2, int i3) {
        String message;
        C2819h c2819h;
        String str3;
        int i4;
        int i5;
        Throwable th;
        HashMap<String, Object> mapM3622a;
        try {
            if (i2 < this.f3355d.size() && i2 < 3) {
                C2809b.m3533a().m3537b("TP rg domain : " + str + " count : " + i2);
                try {
                    mapM3622a = m3622a(str, str2, i3);
                } catch (Throwable th2) {
                    th = th2;
                    c2819h = this;
                    str3 = str2;
                    i4 = i3;
                }
                if (mapM3622a != null && mapM3622a.containsKey(C2789o.m3336a("004i8ec jf"))) {
                    int iIntValue = ((Integer) mapM3622a.get(C2789o.m3336a("004iYec$jf"))).intValue();
                    if (iIntValue == 1) {
                        try {
                            if (mapM3622a.containsKey(C2789o.m3336a("005iJdkeh%fe"))) {
                                this.f3354c.set(((Long) mapM3622a.get(C2789o.m3336a("005iZdkeh<fe"))).longValue());
                                C2813b.m3560a().m3566b();
                                C2809b.m3533a().m3534a("TP register success");
                                PSIDManager.m3542a().m3554f();
                                m3607b().m3628a(TcpStatus.obtain(10));
                                return true;
                            }
                        } catch (Throwable th3) {
                            str3 = str2;
                            i4 = i3;
                            th = th3;
                            c2819h = this;
                        }
                    }
                    try {
                        if (iIntValue == 2 && mapM3622a.containsKey(C2789o.m3336a("006:dcdkdfKdVdiGe"))) {
                            String str4 = (String) mapM3622a.get(C2789o.m3336a("006.dcdkdfHdKdiAe"));
                            if (!TextUtils.isEmpty(str4)) {
                                try {
                                    return m3605a(true, str4, 2, str2, i3);
                                } catch (Throwable th4) {
                                    th = th4;
                                    c2819h = this;
                                    str3 = str2;
                                    i4 = i3;
                                }
                            }
                            c2819h = this;
                            str3 = str2;
                            i4 = i3;
                            i5 = i2 + 1;
                            if (i5 < c2819h.f3355d.size()) {
                            }
                        } else {
                            c2819h = this;
                            str3 = str2;
                            i4 = i3;
                            if (iIntValue == 3) {
                                try {
                                    c2819h.f3373w = true;
                                    c2819h.f3367q.m3587a();
                                    PSIDManager.m3542a().m3554f();
                                    m3607b().m3628a(TcpStatus.obtain(24).setDetailedMsg("Connection out of limit"));
                                    return false;
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            }
                            i5 = i2 + 1;
                            if (i5 < c2819h.f3355d.size()) {
                                return c2819h.m3605a(false, c2819h.f3355d.get(i5), i5, str3, i4);
                            }
                        }
                        C2809b.m3533a().m3537b("TP register exp : " + th.getMessage());
                        i5 = i2 + 1;
                        if (i5 < c2819h.f3355d.size()) {
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        Throwable th7 = th;
                        message = th7.getMessage();
                        C2809b.m3533a().m3536a(th7);
                        PSIDManager.m3542a().m3554f();
                        m3607b().m3628a(TcpStatus.obtain(24).setDetailedMsg("Exception: " + message));
                        return false;
                    }
                    th = th;
                } else {
                    c2819h = this;
                    str3 = str2;
                    i4 = i3;
                    i5 = i2 + 1;
                    if (i5 < c2819h.f3355d.size() && !z) {
                        try {
                            return c2819h.m3605a(false, c2819h.f3355d.get(i5), i5, str3, i4);
                        } catch (Throwable th8) {
                            th = th8;
                            Throwable th72 = th;
                            message = th72.getMessage();
                            C2809b.m3533a().m3536a(th72);
                            PSIDManager.m3542a().m3554f();
                            m3607b().m3628a(TcpStatus.obtain(24).setDetailedMsg("Exception: " + message));
                            return false;
                        }
                    }
                }
            }
            c2819h = this;
            message = null;
            C2723ae.m2847b().m2859a("tcp_config", (String) null);
            c2819h.f3355d = null;
        } catch (Throwable th9) {
            th = th9;
        }
        PSIDManager.m3542a().m3554f();
        m3607b().m3628a(TcpStatus.obtain(24).setDetailedMsg("Exception: " + message));
        return false;
    }

    /* renamed from: a */
    public synchronized void m3633a(String str, long j2) {
        try {
            if (this.f3375y != null && !String.valueOf(this.f3362k).equals(str)) {
                this.f3375y.onChanged(this.f3362k, str);
            }
            this.f3362k = str;
            this.f3363l = j2;
            C2723ae.m2847b().m2859a("suid", this.f3362k);
            C2723ae.m2847b().m2857a("create_suid_time", this.f3363l);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // cn.fly.mcl.tcp.InterfaceC2815d
    /* renamed from: a */
    public void mo3578a(C2812a c2812a, C2816e c2816e) {
        Throwable th;
        try {
            FutureC2814c futureC2814cM3596a = m3596a(c2816e.f3342c);
            if (!TextUtils.isEmpty(c2816e.f3343d)) {
                if (this.f3354c.get() == 0) {
                    try {
                        C2809b.m3533a().m3537b("TP received push msg, but send token is 0");
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        C2809b.m3533a().m3536a(th);
                    }
                }
                String strM3619a = m3619a(m3608b(this.f3354c.get()), c2816e.f3343d);
                c2816e.f3343d = strM3619a;
                int i2 = c2816e.f3341b;
                try {
                    if (i2 != 9001) {
                        if (i2 == 9002) {
                            final String str = (String) m3610b(strM3619a).get(C2789o.m3336a("006QdcdkdfCd_diAe"));
                            if (TextUtils.isEmpty(str)) {
                                return;
                            }
                            this.f3364m = true;
                            m3614c(new cn.fly.tools.utils.d<String>() { // from class: cn.fly.mcl.tcp.h.12
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void m3651a(String str2) {
                                    C2819h.this.m3605a(true, str, 2, str2, 5000);
                                }
                            });
                            return;
                        }
                        if (i2 == 9004) {
                            C2809b.m3533a().m3537b("TP mg ty: " + c2816e.f3341b + " bo = " + c2816e.f3343d);
                            m3596a(c2816e.f3342c);
                            HashMap<String, Object> mapM3610b = m3610b(c2816e.f3343d);
                            if (mapM3610b.containsKey(C2789o.m3336a("004 dc=did")) && mapM3610b.containsKey("targetPackage")) {
                                String str2 = (String) mapM3610b.get("targetPackage");
                                String str3 = (String) mapM3610b.get(C2789o.m3336a("004WdcZdid"));
                                int iM3595a = m3595a(mapM3610b, "logicTimeout", 1000);
                                if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2)) {
                                    return;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString(C2789o.m3336a("004$dcWdid"), str3);
                                bundle.putLong("uniqueId", c2816e.f3342c);
                                C2691a c2691aM3466a = C2804a.m3462a().m3466a(9004, bundle, str2, iM3595a);
                                if (c2691aM3466a != null && c2691aM3466a.f2670e != null) {
                                    m3599a(c2816e.f3342c, true);
                                    return;
                                } else {
                                    C2809b.m3533a().m3537b("TP apc fw rp mg is null");
                                    m3599a(c2816e.f3342c, false);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    C2809b.m3533a().m3537b("TP msg push msgType: " + c2816e.f3341b + " body = " + c2816e.f3343d);
                    HashMap<String, Object> mapM3610b2 = m3610b(c2816e.f3343d);
                    if (mapM3610b2.containsKey(C2789o.m3336a("004Qdc]did"))) {
                        int iM3595a2 = m3595a(mapM3610b2, "expire", 0);
                        String str4 = (String) mapM3610b2.get("workId");
                        String str5 = (String) mapM3610b2.get(C2789o.m3336a("004^dc'did"));
                        boolean z = m3595a(mapM3610b2, "needRepeat", 0) == 1;
                        int iM3595a3 = m3595a(mapM3610b2, C2789o.m3336a("004i]ec3jf"), 0);
                        if (iM3595a3 != 1 && iM3595a3 != 2) {
                            boolean zM3637a = m3637a(c2816e.f3342c, str4, iM3595a2, iM3595a3, str5, futureC2814cM3596a);
                            if (z) {
                                m3612b(c2816e.f3342c, zM3637a);
                                return;
                            }
                            return;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString(C2789o.m3336a("004,dcLdid"), str5);
                        bundle2.putInt("expire", iM3595a2);
                        bundle2.putString("workId", str4);
                        bundle2.putLong("uniqueId", c2816e.f3342c);
                        bundle2.putInt("msgType", iM3595a3);
                        boolean z2 = m3618a(bundle2) == 1;
                        if (z) {
                            m3612b(c2816e.f3342c, z2);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    C2809b.m3533a().m3536a(th);
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: a */
    public int m3618a(Bundle bundle) {
        if (this.f3371u == null) {
            return -1;
        }
        if (m3603a(bundle.getString("workId"), bundle.getInt("expire"))) {
            return 1;
        }
        return this.f3371u.messageReceived(bundle) ? 1 : 0;
    }

    /* renamed from: a */
    private synchronized boolean m3603a(String str, int i2) {
        if (i2 != 0) {
            if (!TextUtils.isEmpty(str)) {
                if (System.currentTimeMillis() <= this.f3374x.m3538a(str)) {
                    return true;
                }
                this.f3374x.m3540a(str, System.currentTimeMillis() + (i2 * 1000));
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m3636a(long j2, String str, int i2, int i3, String str2) {
        try {
            if (m3603a(str, i2)) {
                return true;
            }
            m3597a(j2, str, i3, str2);
            return false;
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m3637a(final long j2, final String str, int i2, final int i3, final String str2, final FutureC2814c futureC2814c) {
        try {
            if (m3603a(str, i2)) {
                return true;
            }
            C2721ac.f2838a.execute(new i() { // from class: cn.fly.mcl.tcp.h.2
                /* renamed from: a */
                public void m3653a() throws Throwable {
                    C2816e c2816e;
                    int i4;
                    FutureC2814c futureC2814c2 = futureC2814c;
                    if (futureC2814c2 != null) {
                        try {
                            c2816e = futureC2814c2.get(C2819h.this.f3357f, TimeUnit.MILLISECONDS);
                        } catch (Throwable th) {
                            C2809b.m3533a().m3536a(th);
                            c2816e = null;
                        }
                        if (c2816e == null || c2816e.f3341b != 1000) {
                            C2809b.m3533a().m3537b("TP rp : " + c2816e);
                            i4 = 0;
                        } else {
                            C2809b.m3533a().m3537b("TP rp acked: ");
                            i4 = 1;
                        }
                    } else {
                        i4 = 0;
                    }
                    C2819h.this.m3598a(j2, str, i3, str2, i4);
                }
            });
            return false;
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
            return false;
        }
    }

    /* renamed from: a */
    private void m3597a(long j2, String str, int i2, String str2) {
        m3598a(j2, str, i2, str2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3598a(long j2, String str, int i2, String str2, int i3) {
        try {
            HashMap mapFromJson = HashonHelper.fromJson(str2);
            mapFromJson.put("uniqueId", Long.valueOf(j2));
            final String strFromHashMap = HashonHelper.fromHashMap(mapFromJson);
            final Integer numValueOf = Integer.valueOf(i2);
            if (this.f3372v.containsKey(numValueOf)) {
                C2809b.m3533a().m3537b("[dealBusinessMsg]TP Biz msg listener detected, callback directly. bisType: " + numValueOf);
                Iterator<BusinessMessageListener> it = this.f3372v.get(numValueOf).iterator();
                while (it.hasNext()) {
                    final BusinessMessageListener next = it.next();
                    final String str3 = str;
                    final int i4 = i3;
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mcl.tcp.h.3
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            try {
                                BusinessMessageListener businessMessageListener = next;
                                if (businessMessageListener != null) {
                                    if (businessMessageListener instanceof BusinessMessageCallback) {
                                        C2809b.m3533a().m3537b("[dealBusinessMsg]TP callback to messageReceived with st. bisType: " + numValueOf + ", workId: " + str3 + ", msg: " + strFromHashMap);
                                        ((BusinessMessageCallback) next).messageReceived(i4, numValueOf.intValue(), str3, strFromHashMap);
                                    } else {
                                        C2809b.m3533a().m3537b("[dealBusinessMsg]TP callback to messageReceived. bisType: " + numValueOf + ", workId: " + str3 + ", msg: " + strFromHashMap);
                                        next.messageReceived(numValueOf.intValue(), str3, strFromHashMap);
                                    }
                                }
                                return false;
                            } catch (Throwable th) {
                                C2809b.m3533a().m3536a(th);
                                return false;
                            }
                        }
                    });
                    str = str3;
                    i3 = i4;
                }
                return;
            }
            C2809b.m3533a().m3537b("[dealBusinessMsg]TP No biz msg listener detected, cache msg. bisType: " + numValueOf);
            HashMap map = new HashMap();
            map.put("bisType", numValueOf);
            map.put("workId", str);
            map.put(C2818g.f3347a, strFromHashMap);
            C2818g.m3590a().m3591a(map);
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
        }
    }

    @Override // cn.fly.mcl.tcp.InterfaceC2815d
    /* renamed from: a */
    public void mo3579a(C2812a c2812a, Throwable th) {
        C2809b c2809bM3533a = C2809b.m3533a();
        StringBuilder sb = new StringBuilder();
        sb.append("TP exceptionCaught : ");
        sb.append(th != null ? th.getMessage() : "");
        c2809bM3533a.m3537b(sb.toString());
    }

    @Override // cn.fly.mcl.tcp.InterfaceC2815d
    /* renamed from: a */
    public void mo3577a(C2812a c2812a) {
        C2809b.m3533a().m3537b("TP sessionOpened");
    }

    @Override // cn.fly.mcl.tcp.InterfaceC2815d
    /* renamed from: a */
    public void mo3580a(C2812a c2812a, boolean z) {
        C2809b.m3533a().m3537b("TP sessionClosed " + z);
        C2813b.m3560a().m3567c();
        if (z) {
            m3617l();
        }
    }

    /* renamed from: a */
    public String m3619a(String str, String str2) throws Throwable {
        return Data.AES128Decode(str, Base64.decode(str2, 2));
    }

    /* renamed from: a */
    public static int m3595a(HashMap<String, Object> map, String str, int i2) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return i2;
    }

    /* renamed from: a */
    public void m3629a(TcpStatusListener tcpStatusListener) {
        C2809b.m3533a().m3537b("reg TpSt lis. prev: " + this.f3376z + ", curr: " + tcpStatusListener);
        this.f3376z = tcpStatusListener;
    }

    /* renamed from: a */
    public void m3628a(TcpStatus tcpStatus) {
        this.f3351A = tcpStatus;
    }
}
