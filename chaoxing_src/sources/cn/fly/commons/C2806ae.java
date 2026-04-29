package cn.fly.commons;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.C2785a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.AbstractC3009j;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.C3001b;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.SharePrefrenceHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.commons.ae */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2806ae {

    /* renamed from: a */
    public static final String f3099a = C2871n.m3606a("009BcfTdFcabfbabgch_bh");

    /* renamed from: b */
    public static final String f3100b = C2871n.m3606a("010Ncf3dOcabfTc(beVhQbh;aUba");

    /* renamed from: c */
    public static final String f3101c = C2871n.m3606a("009?cf@dFcabf(c]beNebe");

    /* renamed from: d */
    public static final String f3102d = C2871n.m3606a("010Bcf4d1cabfdg-cGbeMebe");

    /* renamed from: e */
    public static final String f3103e = C2871n.m3606a("011.cfDdRcabfMhh1bfchbh-gJba");

    /* renamed from: f */
    public static final String f3104f = C2871n.m3606a("031WcfZd3cabf0cdWcgQgSbfbeOheMbi7bYbabf6bhh,bfFbag5bgbbHd1bf9g[bgbd:d");

    /* renamed from: g */
    public static final String f3105g = C2871n.m3606a("0253cf=d<cabfddbecdcd-d+bh(d>babf^e>bi>abg bgbi7cUbfbdbafg");

    /* renamed from: h */
    public static final String f3106h = C2871n.m3606a("038+cfEdQcabf%cdBcgKg4bfbe(he[bi,bPbabfddbecdcdLdVbh;d*babf]e*bi'abgSbgbiZcQbf gFbgbd,d");

    /* renamed from: i */
    public static final String f3107i = C2871n.m3606a("014UdebgcdbgbfReb@dg+g*bfbg)cDcdbi");

    /* renamed from: j */
    public static final String f3108j = C2871n.m3606a("0184cfTd6cabfdebgcdbgbf[eGbgdgUg:bfDfbUdgYf");

    /* renamed from: k */
    public static final String f3109k = C2871n.m3606a("030^cfNdXcabfBcdQcgIgSbfbeXheDbiDb)babfdebgcdbgbf)eCbgdg-gUbf6g^bgbd>d");

    /* renamed from: l */
    public static final String f3110l = C2871n.m3606a("012.cf9dFcabfdgdebg4gafd2dg");

    /* renamed from: m */
    public static final String f3111m = C2871n.m3606a("022Qcf.d6cabfdgdebg.gafdSdgbfYgUbgbdAdDdgIgbKbdCh");

    /* renamed from: n */
    private static final String f3112n = C2871n.m3606a("019HcfFdVcabfJbhhBbf+bag-bgbb2dMbf0g<bgbdWd");

    /* renamed from: o */
    private static final String f3113o = C2871n.m3606a("012 cfRd)cabf afbccdeMdg");

    /* renamed from: p */
    private static AtomicBoolean f3114p = new AtomicBoolean(false);

    /* renamed from: q */
    private static AtomicBoolean f3115q = new AtomicBoolean(false);

    /* renamed from: r */
    private static C2806ae f3116r;

    /* renamed from: s */
    private SharePrefrenceHelper f3117s;

    /* renamed from: a */
    public static String m3140a() {
        return "fvv_cms_1";
    }

    /* renamed from: b */
    public static synchronized C2806ae m3141b() {
        try {
            if (f3116r == null) {
                f3116r = new C2806ae();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3116r;
    }

    /* renamed from: c */
    public static boolean m3142c() {
        if (FlySDK.getContext() == null) {
            return false;
        }
        if (SharePrefrenceHelper.isMpfFileExist(FlySDK.getContext(), "fvv_cms", 1)) {
            return true;
        }
        boolean zIsMbSpFileExist = SharePrefrenceHelper.isMbSpFileExist(FlySDK.getContext(), "fvv_cms", 1);
        return !zIsMbSpFileExist ? C3001b.m4941a() || C3001b.m4942b() : zIsMbSpFileExist;
    }

    /* renamed from: d */
    public String m3169d() {
        String strM3160b = m3160b(f3110l, (String) null);
        if (!TextUtils.isEmpty(strM3160b)) {
            try {
                String strM3144x = m3144x();
                return Data.AES128PaddingDecode(strM3144x.getBytes("UTF-8"), Base64.decode(strM3160b, 0));
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        return strM3160b;
    }

    /* renamed from: e */
    public String m3172e() {
        String strM3160b = m3160b("key_gfrt", (String) null);
        if (!TextUtils.isEmpty(strM3160b)) {
            try {
                String strM3144x = m3144x();
                return Data.AES128PaddingDecode(strM3144x.getBytes("UTF-8"), Base64.decode(strM3160b, 0));
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        return strM3160b;
    }

    /* renamed from: f */
    public void m3175f() {
        m3167c((String) null);
        m3170d((String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public HashMap<Long, Long> m3177g() {
        HashMap mapFromJson;
        String string = this.f3117s.getString(f3112n);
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
    public C2785a.a m3182k() {
        try {
            String strM3160b = m3160b("key_duid_entity", (String) null);
            if (!TextUtils.isEmpty(strM3160b)) {
                return C2785a.a.m2947a(Data.AES128Decode(C2963DH.SyncMtd.getModelForFly(), Base64.decode(strM3160b, 0)));
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
        return null;
    }

    /* renamed from: w */
    public static void m3143w() {
        if (f3114p.compareAndSet(false, true)) {
            new AbstractC3009j(C2871n.m3606a("004Idjgjfied")) { // from class: cn.fly.commons.ae.1
                @Override // cn.fly.tools.utils.AbstractC3009j
                /* renamed from: a */
                public void mo3099a() {
                    ConcurrentHashMap<String, Object> concurrentHashMapM3277f;
                    Object obj = C2879v.f3437i;
                    synchronized (obj) {
                        try {
                            obj.wait(600000L);
                            C2866i.m3541a().m3554a(11);
                            concurrentHashMapM3277f = C2811c.m3277f();
                        } finally {
                        }
                        if (concurrentHashMapM3277f != null && concurrentHashMapM3277f.size() > 0) {
                            C2866i.m3541a().m3554a(12);
                            Object obj2 = concurrentHashMapM3277f.get("h");
                            Object obj3 = concurrentHashMapM3277f.get("k");
                            Object obj4 = concurrentHashMapM3277f.get("b");
                            Object obj5 = concurrentHashMapM3277f.get("s");
                            Object obj6 = concurrentHashMapM3277f.get("cn");
                            Object obj7 = concurrentHashMapM3277f.get("fn");
                            concurrentHashMapM3277f.clear();
                            C2857d.m3480a(obj2, obj3, obj4, obj5, obj6, obj7);
                        }
                    }
                }
            }.start();
        }
        m3145y();
    }

    /* renamed from: y */
    private static void m3145y() {
        if (f3115q.compareAndSet(false, true)) {
            new AbstractC3009j("DS-W") { // from class: cn.fly.commons.ae.2
                @Override // cn.fly.tools.utils.AbstractC3009j
                /* renamed from: a */
                public void mo3099a() {
                    Object obj = C2879v.f3438j;
                    synchronized (obj) {
                        try {
                            obj.wait();
                            ConcurrentHashMap<String, Object> concurrentHashMapM3278g = C2811c.m3278g();
                            ArrayList arrayList = (ArrayList) concurrentHashMapM3278g.get(C2871n.m3606a("002eg"));
                            concurrentHashMapM3278g.clear();
                            C2857d.m3479a((ArrayList<HashMap<String, Object>>) arrayList, new AbstractC3003d<Void>() { // from class: cn.fly.commons.ae.2.1
                                @Override // cn.fly.tools.utils.AbstractC3003d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo3001a(Void r12) {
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
    public void m3151a(String str, long j9) {
        this.f3117s.putLong(str, Long.valueOf(j9));
    }

    /* renamed from: h */
    public HashMap<String, Object> m3179h() {
        String strM3160b = m3160b(f3113o, (String) null);
        if (TextUtils.isEmpty(strM3160b)) {
            return null;
        }
        return HashonHelper.fromJson(strM3160b);
    }

    /* renamed from: i */
    public int m3180i() {
        return m3158b("key_mstrgy", 0);
    }

    /* renamed from: j */
    public C2785a.c m3181j() {
        return C2785a.c.m2968a(m3160b("key_duid_param_blacklist", (String) null));
    }

    @Deprecated
    /* renamed from: l */
    public long m3183l() {
        return m3159b("key_a_rmt_tm", 0L);
    }

    @Deprecated
    /* renamed from: m */
    public int m3184m() {
        return m3158b("key_lch_tms", 0);
    }

    @Deprecated
    /* renamed from: n */
    public boolean m3185n() {
        return m3164b("keyR_drt_lch", false);
    }

    /* renamed from: o */
    public String m3186o() {
        return m3160b("key_chd_ak", (String) null);
    }

    /* renamed from: p */
    public String m3187p() {
        return m3160b("key_chd_as", (String) null);
    }

    /* renamed from: q */
    public HashMap<String, HashMap<String, ArrayList<String>>> m3188q() {
        return HashonHelper.fromJson(m3160b("key_chd_busi_dm", (String) null));
    }

    /* renamed from: r */
    public HashMap<String, String> m3189r() {
        return HashonHelper.fromJson(m3160b("key_ckd_busi_dm", (String) null));
    }

    /* renamed from: s */
    public ArrayList<String> m3190s() {
        HashMap mapFromJson = HashonHelper.fromJson(m3160b("key_chd_prx_dm", (String) null));
        return (mapFromJson == null || mapFromJson.isEmpty()) ? new ArrayList<>() : (ArrayList) mapFromJson.get(C2871n.m3606a("008VcdFbAcfMdeYbgdgXg"));
    }

    /* renamed from: t */
    public HashMap<String, Long> m3191t() {
        return HashonHelper.fromJson(m3160b("key_dm_ck_tm", (String) null));
    }

    @Deprecated
    /* renamed from: u */
    public long m3192u() {
        return m3159b("key_fst_lnch_tm", 0L);
    }

    /* renamed from: v */
    public String m3193v() {
        return m3160b("key_rid", (String) null);
    }

    private C2806ae() {
        if (this.f3117s == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            this.f3117s = sharePrefrenceHelper;
            sharePrefrenceHelper.open("fvv_cms", 1);
        }
    }

    /* renamed from: x */
    private static String m3144x() {
        return Data.MD5(C2963DH.SyncMtd.getModelForFly());
    }

    /* renamed from: a */
    public void m3150a(String str, int i9) {
        this.f3117s.putInt(str, Integer.valueOf(i9));
    }

    /* renamed from: f */
    public void m3176f(String str) {
        m3153a("key_chd_as", str);
    }

    /* renamed from: a */
    public void m3154a(String str, boolean z9) {
        this.f3117s.putBoolean(str, Boolean.valueOf(z9));
    }

    /* renamed from: b */
    public long m3159b(String str, long j9) {
        return this.f3117s.getLong(str, j9);
    }

    /* renamed from: a */
    public void m3153a(String str, String str2) {
        if (str2 == null) {
            this.f3117s.remove(str);
        } else {
            this.f3117s.putString(str, str2);
        }
    }

    /* renamed from: b */
    public int m3158b(String str, int i9) {
        return this.f3117s.getInt(str, i9);
    }

    /* renamed from: c */
    public Object m3166c(String str, Object obj) {
        return this.f3117s.get(str, obj);
    }

    /* renamed from: b */
    public boolean m3164b(String str, boolean z9) {
        return this.f3117s.getBoolean(str, z9);
    }

    /* renamed from: c */
    public void m3167c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = Base64.encodeToString(Data.AES128Encode(m3144x(), str), 0);
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        m3153a(f3110l, str);
    }

    /* renamed from: a */
    public void m3152a(String str, Object obj) {
        this.f3117s.put(str, obj);
    }

    /* renamed from: b */
    public String m3160b(String str, String str2) {
        return this.f3117s.getString(str, str2);
    }

    /* renamed from: d */
    public void m3170d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = Base64.encodeToString(Data.AES128Encode(m3144x(), str), 0);
                m3151a(f3111m, System.currentTimeMillis());
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        m3153a("key_gfrt", str);
    }

    /* renamed from: e */
    public void m3173e(String str) {
        m3153a("key_chd_ak", str);
    }

    /* renamed from: a */
    public Object m3146a(String str) {
        return this.f3117s.get(str);
    }

    /* renamed from: b */
    public void m3162b(String str, Object obj) {
        this.f3117s.put(str, obj);
    }

    /* renamed from: e */
    public void m3174e(HashMap<String, Long> map) {
        m3153a("key_dm_ck_tm", HashonHelper.fromHashMap(map));
    }

    /* renamed from: g */
    public void m3178g(String str) {
        m3153a("key_rid", str);
    }

    /* renamed from: a */
    public void m3156a(HashMap<Long, Long> map) {
        if (map != null && !map.isEmpty()) {
            HashMap map2 = new HashMap();
            for (Map.Entry<Long, Long> entry : map.entrySet()) {
                if (entry != null) {
                    map2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            this.f3117s.putString(f3112n, HashonHelper.fromHashMap(map2));
            return;
        }
        this.f3117s.remove(f3112n);
    }

    /* renamed from: b */
    public void m3161b(String str) {
        this.f3117s.remove(str);
    }

    /* renamed from: b */
    public void m3163b(HashMap<String, Object> map) {
        m3153a(f3113o, HashonHelper.fromHashMap(map));
    }

    @Deprecated
    /* renamed from: b */
    public int m3157b(int i9) {
        return m3158b("key_wt_dys", i9);
    }

    /* renamed from: c */
    public int m3165c(int i9) {
        return m3158b("key_wt_tms", i9);
    }

    /* renamed from: c */
    public void m3168c(HashMap<String, HashMap<String, ArrayList<String>>> map) {
        m3153a("key_chd_busi_dm", HashonHelper.fromHashMap(map));
    }

    /* renamed from: d */
    public void m3171d(HashMap<String, String> map) {
        m3153a("key_ckd_busi_dm", HashonHelper.fromHashMap(map));
    }

    /* renamed from: a */
    public void m3147a(int i9) {
        if (i9 >= 0) {
            m3150a("key_mstrgy", i9);
        }
    }

    /* renamed from: a */
    public void m3149a(C2785a.c cVar) {
        m3153a("key_duid_param_blacklist", cVar != null ? cVar.m2970a() : null);
    }

    /* renamed from: a */
    public void m3148a(C2785a.a aVar) {
        String strM2948a;
        if (aVar != null) {
            try {
                strM2948a = aVar.m2948a();
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
                return;
            }
        } else {
            strM2948a = null;
        }
        m3153a("key_duid_entity", Base64.encodeToString(Data.EncodeNoPadding(C2963DH.SyncMtd.getModelForFly(), strM2948a), 0));
    }

    /* renamed from: a */
    public void m3155a(ArrayList<String> arrayList) {
        m3153a("key_chd_prx_dm", (arrayList == null || arrayList.isEmpty()) ? null : HashonHelper.fromObject(arrayList));
    }
}
