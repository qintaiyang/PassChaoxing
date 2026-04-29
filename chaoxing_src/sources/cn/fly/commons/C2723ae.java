package cn.fly.commons;

import android.text.TextUtils;
import android.util.Base64;
import anet.channel.request.Request;
import cn.fly.FlySDK;
import cn.fly.commons.C2702a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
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
public class C2723ae {

    /* renamed from: a */
    public static final String f2857a = C2788n.m3334a("009BcfTdFcabfbabgch_bh");

    /* renamed from: b */
    public static final String f2858b = C2788n.m3334a("010Ncf3dOcabfTc(beVhQbh;aUba");

    /* renamed from: c */
    public static final String f2859c = C2788n.m3334a("009?cf@dFcabf(c]beNebe");

    /* renamed from: d */
    public static final String f2860d = C2788n.m3334a("010Bcf4d1cabfdg-cGbeMebe");

    /* renamed from: e */
    public static final String f2861e = C2788n.m3334a("011.cfDdRcabfMhh1bfchbh-gJba");

    /* renamed from: f */
    public static final String f2862f = C2788n.m3334a("031WcfZd3cabf0cdWcgQgSbfbeOheMbi7bYbabf6bhh,bfFbag5bgbbHd1bf9g[bgbd:d");

    /* renamed from: g */
    public static final String f2863g = C2788n.m3334a("0253cf=d<cabfddbecdcd-d+bh(d>babf^e>bi>abg bgbi7cUbfbdbafg");

    /* renamed from: h */
    public static final String f2864h = C2788n.m3334a("038+cfEdQcabf%cdBcgKg4bfbe(he[bi,bPbabfddbecdcdLdVbh;d*babf]e*bi'abgSbgbiZcQbf gFbgbd,d");

    /* renamed from: i */
    public static final String f2865i = C2788n.m3334a("014UdebgcdbgbfReb@dg+g*bfbg)cDcdbi");

    /* renamed from: j */
    public static final String f2866j = C2788n.m3334a("0184cfTd6cabfdebgcdbgbf[eGbgdgUg:bfDfbUdgYf");

    /* renamed from: k */
    public static final String f2867k = C2788n.m3334a("030^cfNdXcabfBcdQcgIgSbfbeXheDbiDb)babfdebgcdbgbf)eCbgdg-gUbf6g^bgbd>d");

    /* renamed from: l */
    public static final String f2868l = C2788n.m3334a("012.cf9dFcabfdgdebg4gafd2dg");

    /* renamed from: m */
    public static final String f2869m = C2788n.m3334a("022Qcf.d6cabfdgdebg.gafdSdgbfYgUbgbdAdDdgIgbKbdCh");

    /* renamed from: n */
    private static final String f2870n = C2788n.m3334a("019HcfFdVcabfJbhhBbf+bag-bgbb2dMbf0g<bgbdWd");

    /* renamed from: o */
    private static final String f2871o = C2788n.m3334a("012 cfRd)cabf afbccdeMdg");

    /* renamed from: p */
    private static AtomicBoolean f2872p = new AtomicBoolean(false);

    /* renamed from: q */
    private static AtomicBoolean f2873q = new AtomicBoolean(false);

    /* renamed from: r */
    private static C2723ae f2874r;

    /* renamed from: s */
    private SharePrefrenceHelper f2875s;

    /* renamed from: a */
    public static String m2846a() {
        return "fvv_cms_1";
    }

    /* renamed from: b */
    public static synchronized C2723ae m2847b() {
        try {
            if (f2874r == null) {
                f2874r = new C2723ae();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2874r;
    }

    /* renamed from: c */
    public static boolean m2848c() {
        if (FlySDK.getContext() == null) {
            return false;
        }
        if (SharePrefrenceHelper.isMpfFileExist(FlySDK.getContext(), "fvv_cms", 1)) {
            return true;
        }
        boolean zIsMbSpFileExist = SharePrefrenceHelper.isMbSpFileExist(FlySDK.getContext(), "fvv_cms", 1);
        return !zIsMbSpFileExist ? cn.fly.tools.utils.b.a() || cn.fly.tools.utils.b.b() : zIsMbSpFileExist;
    }

    /* renamed from: d */
    public String m2875d() {
        String strM2866b = m2866b(f2868l, (String) null);
        if (!TextUtils.isEmpty(strM2866b)) {
            try {
                String strM2850x = m2850x();
                return Data.AES128PaddingDecode(strM2850x.getBytes(Request.DEFAULT_CHARSET), Base64.decode(strM2866b, 0));
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return strM2866b;
    }

    /* renamed from: e */
    public String m2878e() {
        String strM2866b = m2866b("key_gfrt", (String) null);
        if (!TextUtils.isEmpty(strM2866b)) {
            try {
                String strM2850x = m2850x();
                return Data.AES128PaddingDecode(strM2850x.getBytes(Request.DEFAULT_CHARSET), Base64.decode(strM2866b, 0));
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return strM2866b;
    }

    /* renamed from: f */
    public void m2881f() {
        m2873c((String) null);
        m2876d((String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public HashMap<Long, Long> m2883g() {
        HashMap mapFromJson;
        String string = this.f2875s.getString(f2870n);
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
    public C2702a.a m2888k() {
        try {
            String strM2866b = m2866b("key_duid_entity", (String) null);
            if (!TextUtils.isEmpty(strM2866b)) {
                return C2702a.a.m2642a(Data.AES128Decode(DH.SyncMtd.getModelForFly(), Base64.decode(strM2866b, 0)));
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        return null;
    }

    /* renamed from: w */
    public static void m2849w() {
        if (f2872p.compareAndSet(false, true)) {
            new cn.fly.tools.utils.j(C2788n.m3334a("004Idjgjfied")) { // from class: cn.fly.commons.ae.1
                /* renamed from: a */
                public void m2900a() {
                    ConcurrentHashMap<String, Object> concurrentHashMapM2989f;
                    Object obj = C2796v.f3195i;
                    synchronized (obj) {
                        try {
                            obj.wait(600000L);
                            C2783i.m3267a().m3280a(11);
                            concurrentHashMapM2989f = C2728c.m2989f();
                        } finally {
                        }
                        if (concurrentHashMapM2989f != null && concurrentHashMapM2989f.size() > 0) {
                            C2783i.m3267a().m3280a(12);
                            Object obj2 = concurrentHashMapM2989f.get("h");
                            Object obj3 = concurrentHashMapM2989f.get("k");
                            Object obj4 = concurrentHashMapM2989f.get("b");
                            Object obj5 = concurrentHashMapM2989f.get("s");
                            Object obj6 = concurrentHashMapM2989f.get("cn");
                            Object obj7 = concurrentHashMapM2989f.get("fn");
                            concurrentHashMapM2989f.clear();
                            C2774d.m3201a(obj2, obj3, obj4, obj5, obj6, obj7);
                        }
                    }
                }
            }.start();
        }
        m2851y();
    }

    /* renamed from: y */
    private static void m2851y() {
        if (f2873q.compareAndSet(false, true)) {
            new cn.fly.tools.utils.j("DS-W") { // from class: cn.fly.commons.ae.2
                /* renamed from: a */
                public void m2901a() {
                    Object obj = C2796v.f3196j;
                    synchronized (obj) {
                        try {
                            obj.wait();
                            ConcurrentHashMap<String, Object> concurrentHashMapM2990g = C2728c.m2990g();
                            ArrayList arrayList = (ArrayList) concurrentHashMapM2990g.get(C2788n.m3334a("002eg"));
                            concurrentHashMapM2990g.clear();
                            C2774d.m3200a((ArrayList<HashMap<String, Object>>) arrayList, new cn.fly.tools.utils.d<Void>() { // from class: cn.fly.commons.ae.2.1
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void m2902a(Void r1) {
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
    public void m2857a(String str, long j2) {
        this.f2875s.putLong(str, Long.valueOf(j2));
    }

    /* renamed from: h */
    public HashMap<String, Object> m2885h() {
        String strM2866b = m2866b(f2871o, (String) null);
        if (TextUtils.isEmpty(strM2866b)) {
            return null;
        }
        return HashonHelper.fromJson(strM2866b);
    }

    /* renamed from: i */
    public int m2886i() {
        return m2864b("key_mstrgy", 0);
    }

    /* renamed from: j */
    public C2702a.c m2887j() {
        return C2702a.c.m2663a(m2866b("key_duid_param_blacklist", (String) null));
    }

    @Deprecated
    /* renamed from: l */
    public long m2889l() {
        return m2865b("key_a_rmt_tm", 0L);
    }

    @Deprecated
    /* renamed from: m */
    public int m2890m() {
        return m2864b("key_lch_tms", 0);
    }

    @Deprecated
    /* renamed from: n */
    public boolean m2891n() {
        return m2870b("keyR_drt_lch", false);
    }

    /* renamed from: o */
    public String m2892o() {
        return m2866b("key_chd_ak", (String) null);
    }

    /* renamed from: p */
    public String m2893p() {
        return m2866b("key_chd_as", (String) null);
    }

    /* renamed from: q */
    public HashMap<String, HashMap<String, ArrayList<String>>> m2894q() {
        return HashonHelper.fromJson(m2866b("key_chd_busi_dm", (String) null));
    }

    /* renamed from: r */
    public HashMap<String, String> m2895r() {
        return HashonHelper.fromJson(m2866b("key_ckd_busi_dm", (String) null));
    }

    /* renamed from: s */
    public ArrayList<String> m2896s() {
        HashMap mapFromJson = HashonHelper.fromJson(m2866b("key_chd_prx_dm", (String) null));
        return (mapFromJson == null || mapFromJson.isEmpty()) ? new ArrayList<>() : (ArrayList) mapFromJson.get(C2788n.m3334a("008VcdFbAcfMdeYbgdgXg"));
    }

    /* renamed from: t */
    public HashMap<String, Long> m2897t() {
        return HashonHelper.fromJson(m2866b("key_dm_ck_tm", (String) null));
    }

    @Deprecated
    /* renamed from: u */
    public long m2898u() {
        return m2865b("key_fst_lnch_tm", 0L);
    }

    /* renamed from: v */
    public String m2899v() {
        return m2866b("key_rid", (String) null);
    }

    private C2723ae() {
        if (this.f2875s == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            this.f2875s = sharePrefrenceHelper;
            sharePrefrenceHelper.open("fvv_cms", 1);
        }
    }

    /* renamed from: x */
    private static String m2850x() {
        return Data.MD5(DH.SyncMtd.getModelForFly());
    }

    /* renamed from: a */
    public void m2856a(String str, int i2) {
        this.f2875s.putInt(str, Integer.valueOf(i2));
    }

    /* renamed from: f */
    public void m2882f(String str) {
        m2859a("key_chd_as", str);
    }

    /* renamed from: a */
    public void m2860a(String str, boolean z) {
        this.f2875s.putBoolean(str, Boolean.valueOf(z));
    }

    /* renamed from: b */
    public long m2865b(String str, long j2) {
        return this.f2875s.getLong(str, j2);
    }

    /* renamed from: a */
    public void m2859a(String str, String str2) {
        if (str2 == null) {
            this.f2875s.remove(str);
        } else {
            this.f2875s.putString(str, str2);
        }
    }

    /* renamed from: b */
    public int m2864b(String str, int i2) {
        return this.f2875s.getInt(str, i2);
    }

    /* renamed from: c */
    public Object m2872c(String str, Object obj) {
        return this.f2875s.get(str, obj);
    }

    /* renamed from: b */
    public boolean m2870b(String str, boolean z) {
        return this.f2875s.getBoolean(str, z);
    }

    /* renamed from: c */
    public void m2873c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = Base64.encodeToString(Data.AES128Encode(m2850x(), str), 0);
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        m2859a(f2868l, str);
    }

    /* renamed from: a */
    public void m2858a(String str, Object obj) {
        this.f2875s.put(str, obj);
    }

    /* renamed from: b */
    public String m2866b(String str, String str2) {
        return this.f2875s.getString(str, str2);
    }

    /* renamed from: d */
    public void m2876d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = Base64.encodeToString(Data.AES128Encode(m2850x(), str), 0);
                m2857a(f2869m, System.currentTimeMillis());
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        m2859a("key_gfrt", str);
    }

    /* renamed from: e */
    public void m2879e(String str) {
        m2859a("key_chd_ak", str);
    }

    /* renamed from: a */
    public Object m2852a(String str) {
        return this.f2875s.get(str);
    }

    /* renamed from: b */
    public void m2868b(String str, Object obj) {
        this.f2875s.put(str, obj);
    }

    /* renamed from: e */
    public void m2880e(HashMap<String, Long> map) {
        m2859a("key_dm_ck_tm", HashonHelper.fromHashMap(map));
    }

    /* renamed from: g */
    public void m2884g(String str) {
        m2859a("key_rid", str);
    }

    /* renamed from: a */
    public void m2862a(HashMap<Long, Long> map) {
        if (map != null && !map.isEmpty()) {
            HashMap map2 = new HashMap();
            for (Map.Entry<Long, Long> entry : map.entrySet()) {
                if (entry != null) {
                    map2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            this.f2875s.putString(f2870n, HashonHelper.fromHashMap(map2));
            return;
        }
        this.f2875s.remove(f2870n);
    }

    /* renamed from: b */
    public void m2867b(String str) {
        this.f2875s.remove(str);
    }

    /* renamed from: b */
    public void m2869b(HashMap<String, Object> map) {
        m2859a(f2871o, HashonHelper.fromHashMap(map));
    }

    @Deprecated
    /* renamed from: b */
    public int m2863b(int i2) {
        return m2864b("key_wt_dys", i2);
    }

    /* renamed from: c */
    public int m2871c(int i2) {
        return m2864b("key_wt_tms", i2);
    }

    /* renamed from: c */
    public void m2874c(HashMap<String, HashMap<String, ArrayList<String>>> map) {
        m2859a("key_chd_busi_dm", HashonHelper.fromHashMap(map));
    }

    /* renamed from: d */
    public void m2877d(HashMap<String, String> map) {
        m2859a("key_ckd_busi_dm", HashonHelper.fromHashMap(map));
    }

    /* renamed from: a */
    public void m2853a(int i2) {
        if (i2 >= 0) {
            m2856a("key_mstrgy", i2);
        }
    }

    /* renamed from: a */
    public void m2855a(C2702a.c cVar) {
        m2859a("key_duid_param_blacklist", cVar != null ? cVar.m2665a() : null);
    }

    /* renamed from: a */
    public void m2854a(C2702a.a aVar) {
        String strM2643a;
        if (aVar != null) {
            try {
                strM2643a = aVar.m2643a();
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
                return;
            }
        } else {
            strM2643a = null;
        }
        m2859a("key_duid_entity", Base64.encodeToString(Data.EncodeNoPadding(DH.SyncMtd.getModelForFly(), strM2643a), 0));
    }

    /* renamed from: a */
    public void m2861a(ArrayList<String> arrayList) {
        m2859a("key_chd_prx_dm", (arrayList == null || arrayList.isEmpty()) ? null : HashonHelper.fromObject(arrayList));
    }
}
