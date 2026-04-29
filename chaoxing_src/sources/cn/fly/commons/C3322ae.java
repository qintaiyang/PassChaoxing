package cn.fly.commons;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.C3301a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.AbstractC3525j;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.C3517b;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.SharePrefrenceHelper;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.commons.ae */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3322ae {

    /* renamed from: a */
    public static final String f4806a = C3387n.m6897a("009BcfTdFcabfbabgch_bh");

    /* renamed from: b */
    public static final String f4807b = C3387n.m6897a("010Ncf3dOcabfTc(beVhQbh;aUba");

    /* renamed from: c */
    public static final String f4808c = C3387n.m6897a("009?cf@dFcabf(c]beNebe");

    /* renamed from: d */
    public static final String f4809d = C3387n.m6897a("010Bcf4d1cabfdg-cGbeMebe");

    /* renamed from: e */
    public static final String f4810e = C3387n.m6897a("011.cfDdRcabfMhh1bfchbh-gJba");

    /* renamed from: f */
    public static final String f4811f = C3387n.m6897a("031WcfZd3cabf0cdWcgQgSbfbeOheMbi7bYbabf6bhh,bfFbag5bgbbHd1bf9g[bgbd:d");

    /* renamed from: g */
    public static final String f4812g = C3387n.m6897a("0253cf=d<cabfddbecdcd-d+bh(d>babf^e>bi>abg bgbi7cUbfbdbafg");

    /* renamed from: h */
    public static final String f4813h = C3387n.m6897a("038+cfEdQcabf%cdBcgKg4bfbe(he[bi,bPbabfddbecdcdLdVbh;d*babf]e*bi'abgSbgbiZcQbf gFbgbd,d");

    /* renamed from: i */
    public static final String f4814i = C3387n.m6897a("014UdebgcdbgbfReb@dg+g*bfbg)cDcdbi");

    /* renamed from: j */
    public static final String f4815j = C3387n.m6897a("0184cfTd6cabfdebgcdbgbf[eGbgdgUg:bfDfbUdgYf");

    /* renamed from: k */
    public static final String f4816k = C3387n.m6897a("030^cfNdXcabfBcdQcgIgSbfbeXheDbiDb)babfdebgcdbgbf)eCbgdg-gUbf6g^bgbd>d");

    /* renamed from: l */
    public static final String f4817l = C3387n.m6897a("012.cf9dFcabfdgdebg4gafd2dg");

    /* renamed from: m */
    public static final String f4818m = C3387n.m6897a("022Qcf.d6cabfdgdebg.gafdSdgbfYgUbgbdAdDdgIgbKbdCh");

    /* renamed from: n */
    private static final String f4819n = C3387n.m6897a("019HcfFdVcabfJbhhBbf+bag-bgbb2dMbf0g<bgbdWd");

    /* renamed from: o */
    private static final String f4820o = C3387n.m6897a("012 cfRd)cabf afbccdeMdg");

    /* renamed from: p */
    private static AtomicBoolean f4821p = new AtomicBoolean(false);

    /* renamed from: q */
    private static AtomicBoolean f4822q = new AtomicBoolean(false);

    /* renamed from: r */
    private static C3322ae f4823r;

    /* renamed from: s */
    private SharePrefrenceHelper f4824s;

    /* renamed from: a */
    public static String m6431a() {
        return "fvv_cms_1";
    }

    /* renamed from: b */
    public static synchronized C3322ae m6432b() {
        try {
            if (f4823r == null) {
                f4823r = new C3322ae();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f4823r;
    }

    /* renamed from: c */
    public static boolean m6433c() {
        if (FlySDK.getContext() == null) {
            return false;
        }
        if (SharePrefrenceHelper.isMpfFileExist(FlySDK.getContext(), "fvv_cms", 1)) {
            return true;
        }
        boolean zIsMbSpFileExist = SharePrefrenceHelper.isMbSpFileExist(FlySDK.getContext(), "fvv_cms", 1);
        return !zIsMbSpFileExist ? C3517b.m8232a() || C3517b.m8233b() : zIsMbSpFileExist;
    }

    /* renamed from: d */
    public String m6460d() {
        String strM6451b = m6451b(f4817l, (String) null);
        if (!TextUtils.isEmpty(strM6451b)) {
            try {
                String strM6435x = m6435x();
                return Data.AES128PaddingDecode(strM6435x.getBytes("UTF-8"), Base64.decode(strM6451b, 0));
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return strM6451b;
    }

    /* renamed from: e */
    public String m6463e() {
        String strM6451b = m6451b("key_gfrt", (String) null);
        if (!TextUtils.isEmpty(strM6451b)) {
            try {
                String strM6435x = m6435x();
                return Data.AES128PaddingDecode(strM6435x.getBytes("UTF-8"), Base64.decode(strM6451b, 0));
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return strM6451b;
    }

    /* renamed from: f */
    public void m6466f() {
        m6458c((String) null);
        m6461d((String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public HashMap<Long, Long> m6468g() {
        HashMap mapFromJson;
        String string = this.f4824s.getString(f4819n);
        HashMap<Long, Long> map = new HashMap<>();
        if (!TextUtils.isEmpty(string) && (mapFromJson = HashonHelper.fromJson(string)) != null && !mapFromJson.isEmpty()) {
            for (Map.Entry entry : mapFromJson.entrySet()) {
                if (entry != null) {
                    map.put(Long.valueOf(Long.parseLong((String) entry.getKey())), entry.getValue());
                }
            }
        }
        return map;
    }

    /* renamed from: k */
    public C3301a.a m6473k() {
        try {
            String strM6451b = m6451b("key_duid_entity", (String) null);
            if (!TextUtils.isEmpty(strM6451b)) {
                return C3301a.a.m6238a(Data.AES128Decode(C3479DH.SyncMtd.getModelForFly(), Base64.decode(strM6451b, 0)));
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
        return null;
    }

    /* renamed from: w */
    public static void m6434w() {
        if (f4821p.compareAndSet(false, true)) {
            new AbstractC3525j(C3387n.m6897a("004Idjgjfied")) { // from class: cn.fly.commons.ae.1
                @Override // cn.fly.tools.utils.AbstractC3525j
                /* renamed from: a */
                public void mo6390a() {
                    ConcurrentHashMap<String, Object> concurrentHashMapM6568f;
                    Object obj = C3395v.f5144i;
                    synchronized (obj) {
                        try {
                            obj.wait(600000L);
                            C3382i.m6832a().m6845a(11);
                            concurrentHashMapM6568f = C3327c.m6568f();
                        } finally {
                        }
                        if (concurrentHashMapM6568f != null && concurrentHashMapM6568f.size() > 0) {
                            C3382i.m6832a().m6845a(12);
                            Object obj2 = concurrentHashMapM6568f.get("h");
                            Object obj3 = concurrentHashMapM6568f.get("k");
                            Object obj4 = concurrentHashMapM6568f.get("b");
                            Object obj5 = concurrentHashMapM6568f.get("s");
                            Object obj6 = concurrentHashMapM6568f.get(AdvanceSetting.CLEAR_NOTIFICATION);
                            Object obj7 = concurrentHashMapM6568f.get("fn");
                            concurrentHashMapM6568f.clear();
                            C3373d.m6771a(obj2, obj3, obj4, obj5, obj6, obj7);
                        }
                    }
                }
            }.start();
        }
        m6436y();
    }

    /* renamed from: y */
    private static void m6436y() {
        if (f4822q.compareAndSet(false, true)) {
            new AbstractC3525j("DS-W") { // from class: cn.fly.commons.ae.2
                @Override // cn.fly.tools.utils.AbstractC3525j
                /* renamed from: a */
                public void mo6390a() {
                    Object obj = C3395v.f5145j;
                    synchronized (obj) {
                        try {
                            obj.wait();
                            ConcurrentHashMap<String, Object> concurrentHashMapM6569g = C3327c.m6569g();
                            ArrayList arrayList = (ArrayList) concurrentHashMapM6569g.get(C3387n.m6897a("002eg"));
                            concurrentHashMapM6569g.clear();
                            C3373d.m6770a((ArrayList<HashMap<String, Object>>) arrayList, new AbstractC3519d<Void>() { // from class: cn.fly.commons.ae.2.1
                                @Override // cn.fly.tools.utils.AbstractC3519d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo6292a(Void r12) {
                                }
                            });
                        } finally {
                        }
                    }
                }
            }.start();
        }
    }

    /* renamed from: a */
    public void m6442a(String str, long j11) {
        this.f4824s.putLong(str, Long.valueOf(j11));
    }

    /* renamed from: h */
    public HashMap<String, Object> m6470h() {
        String strM6451b = m6451b(f4820o, (String) null);
        if (TextUtils.isEmpty(strM6451b)) {
            return null;
        }
        return HashonHelper.fromJson(strM6451b);
    }

    /* renamed from: i */
    public int m6471i() {
        return m6449b("key_mstrgy", 0);
    }

    /* renamed from: j */
    public C3301a.c m6472j() {
        return C3301a.c.m6259a(m6451b("key_duid_param_blacklist", (String) null));
    }

    @Deprecated
    /* renamed from: l */
    public long m6474l() {
        return m6450b("key_a_rmt_tm", 0L);
    }

    @Deprecated
    /* renamed from: m */
    public int m6475m() {
        return m6449b("key_lch_tms", 0);
    }

    @Deprecated
    /* renamed from: n */
    public boolean m6476n() {
        return m6455b("keyR_drt_lch", false);
    }

    /* renamed from: o */
    public String m6477o() {
        return m6451b("key_chd_ak", (String) null);
    }

    /* renamed from: p */
    public String m6478p() {
        return m6451b("key_chd_as", (String) null);
    }

    /* renamed from: q */
    public HashMap<String, HashMap<String, ArrayList<String>>> m6479q() {
        return HashonHelper.fromJson(m6451b("key_chd_busi_dm", (String) null));
    }

    /* renamed from: r */
    public HashMap<String, String> m6480r() {
        return HashonHelper.fromJson(m6451b("key_ckd_busi_dm", (String) null));
    }

    /* renamed from: s */
    public ArrayList<String> m6481s() {
        HashMap mapFromJson = HashonHelper.fromJson(m6451b("key_chd_prx_dm", (String) null));
        return (mapFromJson == null || mapFromJson.isEmpty()) ? new ArrayList<>() : (ArrayList) mapFromJson.get(C3387n.m6897a("008VcdFbAcfMdeYbgdgXg"));
    }

    /* renamed from: t */
    public HashMap<String, Long> m6482t() {
        return HashonHelper.fromJson(m6451b("key_dm_ck_tm", (String) null));
    }

    @Deprecated
    /* renamed from: u */
    public long m6483u() {
        return m6450b("key_fst_lnch_tm", 0L);
    }

    /* renamed from: v */
    public String m6484v() {
        return m6451b("key_rid", (String) null);
    }

    private C3322ae() {
        if (this.f4824s == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            this.f4824s = sharePrefrenceHelper;
            sharePrefrenceHelper.open("fvv_cms", 1);
        }
    }

    /* renamed from: x */
    private static String m6435x() {
        return Data.MD5(C3479DH.SyncMtd.getModelForFly());
    }

    /* renamed from: a */
    public void m6441a(String str, int i11) {
        this.f4824s.putInt(str, Integer.valueOf(i11));
    }

    /* renamed from: f */
    public void m6467f(String str) {
        m6444a("key_chd_as", str);
    }

    /* renamed from: a */
    public void m6445a(String str, boolean z11) {
        this.f4824s.putBoolean(str, Boolean.valueOf(z11));
    }

    /* renamed from: b */
    public long m6450b(String str, long j11) {
        return this.f4824s.getLong(str, j11);
    }

    /* renamed from: a */
    public void m6444a(String str, String str2) {
        if (str2 == null) {
            this.f4824s.remove(str);
        } else {
            this.f4824s.putString(str, str2);
        }
    }

    /* renamed from: b */
    public int m6449b(String str, int i11) {
        return this.f4824s.getInt(str, i11);
    }

    /* renamed from: c */
    public Object m6457c(String str, Object obj) {
        return this.f4824s.get(str, obj);
    }

    /* renamed from: b */
    public boolean m6455b(String str, boolean z11) {
        return this.f4824s.getBoolean(str, z11);
    }

    /* renamed from: c */
    public void m6458c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = Base64.encodeToString(Data.AES128Encode(m6435x(), str), 0);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        m6444a(f4817l, str);
    }

    /* renamed from: a */
    public void m6443a(String str, Object obj) {
        this.f4824s.put(str, obj);
    }

    /* renamed from: b */
    public String m6451b(String str, String str2) {
        return this.f4824s.getString(str, str2);
    }

    /* renamed from: d */
    public void m6461d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = Base64.encodeToString(Data.AES128Encode(m6435x(), str), 0);
                m6442a(f4818m, System.currentTimeMillis());
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        m6444a("key_gfrt", str);
    }

    /* renamed from: e */
    public void m6464e(String str) {
        m6444a("key_chd_ak", str);
    }

    /* renamed from: a */
    public Object m6437a(String str) {
        return this.f4824s.get(str);
    }

    /* renamed from: b */
    public void m6453b(String str, Object obj) {
        this.f4824s.put(str, obj);
    }

    /* renamed from: e */
    public void m6465e(HashMap<String, Long> map) {
        m6444a("key_dm_ck_tm", HashonHelper.fromHashMap(map));
    }

    /* renamed from: g */
    public void m6469g(String str) {
        m6444a("key_rid", str);
    }

    /* renamed from: a */
    public void m6447a(HashMap<Long, Long> map) {
        if (map != null && !map.isEmpty()) {
            HashMap map2 = new HashMap();
            for (Map.Entry<Long, Long> entry : map.entrySet()) {
                if (entry != null) {
                    map2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            this.f4824s.putString(f4819n, HashonHelper.fromHashMap(map2));
            return;
        }
        this.f4824s.remove(f4819n);
    }

    /* renamed from: b */
    public void m6452b(String str) {
        this.f4824s.remove(str);
    }

    /* renamed from: b */
    public void m6454b(HashMap<String, Object> map) {
        m6444a(f4820o, HashonHelper.fromHashMap(map));
    }

    @Deprecated
    /* renamed from: b */
    public int m6448b(int i11) {
        return m6449b("key_wt_dys", i11);
    }

    /* renamed from: c */
    public int m6456c(int i11) {
        return m6449b("key_wt_tms", i11);
    }

    /* renamed from: c */
    public void m6459c(HashMap<String, HashMap<String, ArrayList<String>>> map) {
        m6444a("key_chd_busi_dm", HashonHelper.fromHashMap(map));
    }

    /* renamed from: d */
    public void m6462d(HashMap<String, String> map) {
        m6444a("key_ckd_busi_dm", HashonHelper.fromHashMap(map));
    }

    /* renamed from: a */
    public void m6438a(int i11) {
        if (i11 >= 0) {
            m6441a("key_mstrgy", i11);
        }
    }

    /* renamed from: a */
    public void m6440a(C3301a.c cVar) {
        m6444a("key_duid_param_blacklist", cVar != null ? cVar.m6261a() : null);
    }

    /* renamed from: a */
    public void m6439a(C3301a.a aVar) {
        String strM6239a;
        if (aVar != null) {
            try {
                strM6239a = aVar.m6239a();
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return;
            }
        } else {
            strM6239a = null;
        }
        m6444a("key_duid_entity", Base64.encodeToString(Data.EncodeNoPadding(C3479DH.SyncMtd.getModelForFly(), strM6239a), 0));
    }

    /* renamed from: a */
    public void m6446a(ArrayList<String> arrayList) {
        m6444a("key_chd_prx_dm", (arrayList == null || arrayList.isEmpty()) ? null : HashonHelper.fromObject(arrayList));
    }
}
