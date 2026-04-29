package cn.fly.commons;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.fly.FlySDK;
import cn.fly.commons.p030c.C2732d;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: cn.fly.commons.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2702a {

    /* renamed from: a */
    private boolean f2716a = false;

    /* renamed from: b */
    private final byte[] f2717b = new byte[0];

    /* renamed from: cn.fly.commons.a$a */
    public static class a {

        /* renamed from: a */
        private String f2723a;

        /* renamed from: b */
        private long f2724b;

        /* renamed from: c */
        private String f2725c;

        /* renamed from: d */
        private long f2726d;

        /* renamed from: e */
        private String f2727e;

        /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static a m2642a(String str) {
            long jIntValue;
            if (!TextUtils.isEmpty(str)) {
                try {
                    HashMap mapFromJson = HashonHelper.fromJson(str);
                    String str2 = (String) mapFromJson.get(C2798x.m3412b("004;cbcfchcb"));
                    if (TextUtils.isEmpty(str2) || TextUtils.equals("null", str2)) {
                        str2 = null;
                    }
                    String str3 = (String) mapFromJson.get("genType");
                    String str4 = (TextUtils.isEmpty(str3) || TextUtils.equals("null", str3)) ? null : str3;
                    String str5 = (String) mapFromJson.get(C2798x.m3412b("002(di=i"));
                    String str6 = (TextUtils.isEmpty(str5) || TextUtils.equals("null", str5)) ? null : str5;
                    Object obj = mapFromJson.get("gt");
                    long jIntValue2 = 0;
                    if (obj == null) {
                        jIntValue = 0;
                    } else if (obj instanceof Long) {
                        jIntValue = ((Long) obj).longValue();
                    } else if (obj instanceof Integer) {
                        jIntValue = ((Integer) obj).intValue();
                    }
                    Object obj2 = mapFromJson.get("expTime");
                    if (obj2 != null) {
                        if (obj2 instanceof Long) {
                            jIntValue2 = ((Long) obj2).longValue();
                        } else if (obj2 instanceof Integer) {
                            jIntValue2 = ((Integer) obj2).intValue();
                        }
                    }
                    return new a(str2, jIntValue, str4, jIntValue2, str6);
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                }
            }
            return null;
        }

        /* renamed from: b */
        public HashMap<String, Object> m2645b() {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C2798x.m3412b("004.cbcfchcb"), this.f2723a);
            map.put("gt", Long.valueOf(this.f2724b));
            map.put("genType", this.f2725c);
            map.put("expTime", Long.valueOf(this.f2726d));
            map.put(C2798x.m3412b("0021diNi"), this.f2727e);
            return map;
        }

        /* renamed from: c */
        public String m2646c() {
            return this.f2723a;
        }

        /* renamed from: d */
        public long m2647d() {
            return this.f2724b;
        }

        /* renamed from: e */
        public String m2648e() {
            return this.f2725c;
        }

        /* renamed from: f */
        public long m2649f() {
            return this.f2726d;
        }

        /* renamed from: g */
        public String m2650g() {
            return this.f2727e;
        }

        public a(String str, long j2, String str2, long j3, String str3) {
            this.f2723a = str;
            this.f2724b = j2;
            this.f2725c = str2;
            this.f2726d = j3;
            this.f2727e = str3;
        }

        /* renamed from: a */
        public String m2643a() {
            return HashonHelper.fromHashMap(m2645b());
        }

        /* renamed from: a */
        public boolean m2644a(long j2) {
            long j3 = this.f2726d;
            return j3 == 0 || j2 + (j3 * 1000) <= System.currentTimeMillis();
        }
    }

    /* renamed from: cn.fly.commons.a$b */
    public static class b {

        /* renamed from: a */
        private static final List<String> f2730a = Arrays.asList("4c5f81a0-4728-476f-a57f-b46fa44f07d3", "f6af99e2-2b64-4eb6-aba6-4d44fb935939", "00000000-0000-0000-0000-000000000000");

        /* renamed from: b */
        private List<String> f2731b;

        private b() {
        }

        /* renamed from: e */
        private c m2658e() {
            try {
                NetworkHelper networkHelper = new NetworkHelper();
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.connectionTimeout = 2000;
                networkTimeOut.readTimout = 5000;
                String strHttpPostNew = networkHelper.httpPostNew(C2784j.m3284a().m3292a("dg") + "/getDuidBlacklist", (HashMap) null, (HashMap) null, networkTimeOut);
                HashMap mapFromJson = HashonHelper.fromJson(strHttpPostNew);
                if (mapFromJson != null && !mapFromJson.isEmpty()) {
                    if (!"200".equals(String.valueOf(mapFromJson.get(C2798x.m3412b("006BehAhch.cfeh"))))) {
                        throw new Throwable("RS is illegal: " + strHttpPostNew);
                    }
                    String strValueOf = String.valueOf(mapFromJson.get(C2798x.m3412b("004+cb.chc")));
                    if (!TextUtils.isEmpty(strValueOf)) {
                        c cVarM2663a = c.m2663a(Data.AES128Decode(m2659f(), Base64.decode(strValueOf, 0)));
                        C2723ae.m2847b().m2855a(cVarM2663a);
                        return cVarM2663a;
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
            return null;
        }

        /* renamed from: a */
        public a m2660a() {
            m2656c();
            return m2661b();
        }

        /* renamed from: b */
        public a m2661b() {
            try {
                String modelForFly = DH.SyncMtd.getModelForFly();
                String strTrim = modelForFly == null ? null : modelForFly.trim();
                boolean z = false;
                String strL = cn.fly.tools.b.c.a(FlySDK.getContext()).d().l(false);
                if (TextUtils.isEmpty(strL)) {
                    strL = cn.fly.tools.b.c.a(FlySDK.getContext()).d().j();
                    if (TextUtils.isEmpty(strL) || this.f2731b.contains(strL)) {
                        strL = null;
                    } else {
                        FlyLog.getInstance().d("ddsrc: " + C2798x.m3412b("002c=cb"), new Object[0]);
                    }
                } else {
                    FlyLog.getInstance().d("ddsrc: dd", new Object[0]);
                }
                if (TextUtils.isEmpty(strL)) {
                    strL = m2654a(SystemClock.elapsedRealtime());
                    FlyLog.getInstance().d("ddsrc: " + C2798x.m3412b("002,cfcb"), new Object[0]);
                    z = true;
                }
                String str = strTrim + ":" + strL + ":" + ((Object) null) + ":" + ((Object) null);
                try {
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                }
                String strByteToHex = !TextUtils.isEmpty(str) ? Data.byteToHex(Data.SHA1(str)) : null;
                if (z) {
                    strByteToHex = "s_" + strByteToHex;
                }
                a aVar = new a(strByteToHex, System.currentTimeMillis(), "client", 0L, Base64.encodeToString(str.getBytes(), 2));
                C2723ae.m2847b().m2854a(aVar);
                return aVar;
            } catch (Throwable th2) {
                FlyLog.getInstance().d(th2);
                return null;
            }
        }

        /* renamed from: c */
        private void m2656c() {
            c cVarM2887j = FlySDK.SDK_VERSION_CODE + 30 >= m2657d() ? C2723ae.m2847b().m2887j() : m2658e();
            if (cVarM2887j != null && cVarM2887j.m2667c() != null) {
                this.f2731b = cVarM2887j.m2667c();
            }
            if (this.f2731b == null) {
                this.f2731b = f2730a;
            }
        }

        /* renamed from: d */
        private int m2657d() {
            return Integer.parseInt(new SimpleDateFormat("yyyyMMdd").format(new Date()));
        }

        /* renamed from: f */
        private String m2659f() {
            String[] strArr = {"QvxJJ", "FYsAX", "cvWe", "MqlWJL"};
            return strArr[1] + strArr[3] + new String[]{"akuRE", "wbMqR", "uBs", "CDpnc"}[3];
        }

        /* renamed from: a */
        private String m2654a(long j2) {
            String string = UUID.randomUUID().toString();
            return TextUtils.isEmpty(string) ? m2655b(j2) : string;
        }

        /* renamed from: b */
        private String m2655b(long j2) {
            ByteArrayOutputStream byteArrayOutputStream;
            DataOutputStream dataOutputStream;
            try {
                long jNextLong = new SecureRandom().nextLong();
                long jCurrentTimeMillis = j2 + System.currentTimeMillis();
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    try {
                        dataOutputStream.writeLong(jNextLong);
                        dataOutputStream.writeLong(jCurrentTimeMillis);
                        String strByteToHex = Data.byteToHex(byteArrayOutputStream.toByteArray());
                        C2792r.m3361a(dataOutputStream, byteArrayOutputStream);
                        return strByteToHex;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            FlyLog.getInstance().d(th);
                            C2792r.m3361a(dataOutputStream, byteArrayOutputStream);
                            return null;
                        } catch (Throwable th2) {
                            C2792r.m3361a(dataOutputStream, byteArrayOutputStream);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    dataOutputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
                dataOutputStream = null;
            }
        }
    }

    /* renamed from: cn.fly.commons.a$c */
    public static class c {

        /* renamed from: a */
        private List<String> f2734a;

        /* renamed from: b */
        private List<String> f2735b;

        /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static c m2663a(String str) {
            List<String> listM2664b;
            List<String> listM2664b2;
            if (!TextUtils.isEmpty(str)) {
                try {
                    HashMap mapFromJson = HashonHelper.fromJson(str);
                    Object obj = mapFromJson.get("idfas");
                    if (obj == null) {
                        listM2664b = null;
                    } else if (obj instanceof String) {
                        listM2664b = m2664b((String) obj);
                    } else if (obj instanceof List) {
                        listM2664b = (List) obj;
                    }
                    Object obj2 = mapFromJson.get("oiid");
                    if (obj2 == null) {
                        listM2664b2 = null;
                    } else if (obj2 instanceof String) {
                        listM2664b2 = m2664b((String) obj2);
                    } else if (obj2 instanceof List) {
                        listM2664b2 = (List) obj2;
                    }
                    return new c(listM2664b, listM2664b2);
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                }
            }
            return null;
        }

        /* renamed from: b */
        public HashMap<String, Object> m2666b() {
            HashMap<String, Object> map = new HashMap<>();
            map.put("idfas", this.f2734a);
            map.put("oiid", this.f2735b);
            return map;
        }

        /* renamed from: c */
        public List<String> m2667c() {
            return this.f2734a;
        }

        /* renamed from: d */
        public List<String> m2668d() {
            return this.f2735b;
        }

        public c(List<String> list, List<String> list2) {
            this.f2734a = list;
            this.f2735b = list2;
        }

        /* renamed from: b */
        private static List<String> m2664b(String str) {
            String[] strArrSplit;
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(",")) != null && strArrSplit.length > 0) {
                return new ArrayList(Arrays.asList(strArrSplit));
            }
            return new ArrayList();
        }

        /* renamed from: a */
        public String m2665a() {
            return HashonHelper.fromHashMap(m2666b());
        }
    }

    /* renamed from: c */
    private String m2631c() {
        return C2798x.m3412b("016Oehcbdgck$b%cjcececjKdciIckehcbdg");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public File m2633d() {
        return ResHelper.getDataCacheFile(FlySDK.getContext(), C2788n.f3166b, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public HashMap<String, Object> m2636e() {
        try {
            return m2616a(DH.SyncMtd.getModelForFly(), ResHelper.readFromFileNoCompress(m2633d()));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return new HashMap<>();
        }
    }

    /* renamed from: b */
    public synchronized String m2640b() {
        String strM2638a;
        Throwable th;
        try {
            strM2638a = m2638a();
            try {
            } catch (Throwable th2) {
                th = th2;
                FlyLog.getInstance().d(th);
                return strM2638a;
            }
        } catch (Throwable th3) {
            strM2638a = null;
            th = th3;
        }
        if (!TextUtils.isEmpty(strM2638a) && !TextUtils.equals("null", strM2638a)) {
            return strM2638a;
        }
        a aVarM2660a = new b().m2660a();
        if (aVarM2660a != null) {
            strM2638a = aVarM2660a.m2646c();
        }
        return strM2638a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m2637f() {
        C2723ae c2723aeM2847b = C2723ae.m2847b();
        String str = C2723ae.f2857a;
        long jM2865b = c2723aeM2847b.m2865b(str, -1L);
        if (jM2865b == -1) {
            C2723ae.m2847b().m2857a(str, System.currentTimeMillis());
            return false;
        }
        if (System.currentTimeMillis() < jM2865b + (((Long) C2728c.m2953a(C2798x.m3412b("0053cbchdi0ci"), 2592000L)).longValue() * 1000)) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public synchronized String m2638a() {
        a aVarM2888k = C2723ae.m2847b().m2888k();
        if (aVarM2888k == null || TextUtils.isEmpty(aVarM2888k.m2646c())) {
            return null;
        }
        return aVarM2888k.m2646c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static byte[] m2630b(String str, HashMap<String, Object> map) {
        String strFromHashMap = HashonHelper.fromHashMap(map);
        try {
            return Data.AES128Encode(str, strFromHashMap);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return strFromHashMap.getBytes();
        }
    }

    /* renamed from: a */
    public void m2639a(final FlyProduct flyProduct, final cn.fly.tools.utils.d<Void> dVar) {
        FlyLog.getInstance().d("di init", new Object[0]);
        DH.RequestBuilder dm = DH.requester(FlySDK.getContext()).getAdvertisingID().getCarrierStrict(false).getMemoryInfo().getSizeInfo().cx().isRooted().getDeviceType().checkPad().getScreenSize().getDetailNetworkTypeForStatic().getODH().getOD().getAppLastUpdateTime().getMIUIVersionForFly().getInnerAppLanguage().getGrammaticalGender().getDM(false);
        if (((Integer) C2728c.m2953a("ndi", 0)).intValue() == 1) {
            dm.getLATime(C2798x.m3412b("028k'cb*chckDehdbehGheEceKkfc'eh?hIgjBgec8cb[eJcickOh0dhFh")).getLATime(C2798x.m3412b("035kTcb7chck>ehdbehKheEce+kXefTchbgf4cheh+hPcgeh?ehhNchGdSdiehckdhce(f")).getLATime(C2798x.m3412b("028kJcb8chck(ehdbehVhe,ceRkf$cj;b^dgeh1ehh8ch?d6diehckcbee")).getLATime(C2798x.m3412b("005k;cbEchc")).getLATime(C2798x.m3412b("012kScbFchckFehdbeh;he3ce")).getLATime(C2798x.m3412b("018k;cb>chck_ehdbehFheOce-kRcfehHe,cieh")).getLATime(C2798x.m3412b("045kVcb+chckXehdbehYhe*ceQk:cfeh1eNcieh%kPegQkNeh^ehhGchNdDdiehcgdechCdWdiRe2ciLiLcichYdh%ckdhce9f"));
        }
        dm.request(new DH.DHResponder() { // from class: cn.fly.commons.a.1
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    synchronized (C2702a.this.f2717b) {
                        try {
                            String strM2615a = C2702a.this.m2615a(C2780f.f3096a, dHResponse);
                            HashMap mapM2636e = C2702a.this.m2636e();
                            boolean zM2626a = C2702a.this.m2626a((HashMap<String, Object>) mapM2636e, dHResponse);
                            boolean zM2637f = C2702a.this.m2637f();
                            C2702a.this.f2716a = zM2626a || zM2637f;
                            boolean zM2625a = C2702a.this.m2625a((HashMap<String, Object>) mapM2636e, flyProduct, dHResponse);
                            FlyLog.getInstance().d("map: " + mapM2636e + "\nisCh: " + zM2626a + ", isG: " + zM2637f + ", isReg: " + zM2625a, new Object[]{", udif:" + C2702a.this.f2716a});
                            if (C2702a.this.f2716a) {
                                if (TextUtils.isEmpty(strM2615a)) {
                                    strM2615a = C2780f.f3096a;
                                }
                                C2702a.this.m2620a((HashMap<String, Object>) mapM2636e, strM2615a, dHResponse);
                            }
                            if (zM2626a || zM2625a) {
                                C2702a.this.m2619a((HashMap<String, Object>) mapM2636e);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } finally {
                    dVar.a((Object) null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m2615a(String str, DH.DHResponse dHResponse) {
        try {
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
        if (!C2728c.m2983d()) {
            return null;
        }
        a aVarM2888k = C2723ae.m2847b().m2888k();
        if (aVarM2888k != null && !aVarM2888k.m2644a(C2723ae.m2847b().m2865b("key_request_duid_time", 0L)) && !C2720ab.m2804a().m2822d()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(C2798x.m3412b("004ifch"), 1);
        map.put(C2798x.m3412b("0052cecjcb?ef"), DH.SyncMtd.getModelForFly());
        map.put(C2798x.m3412b("007CdeZcbhXcjcidb"), DH.SyncMtd.getManufacturerForFly());
        map.put("admt", dHResponse.getAdvertisingID());
        map.put("oamt", cn.fly.tools.b.c.a(FlySDK.getContext()).d().ao());
        map.put("btt", Long.valueOf(SystemClock.elapsedRealtime()));
        map.put(C2798x.m3412b("004Qcicbchcb"), C2720ab.m2804a().m2823e());
        map.put(DispatchConstants.VERSION, C2720ab.m2804a().m2820b());
        map.put(C2798x.m3412b("004i7cfchcb"), C2720ab.m2804a().m2824f());
        map.put(C2798x.m3412b("005*cbcicechcb"), dHResponse.getDM());
        map.put(C2798x.m3412b("008h:cj$iDcgcbciceeh"), C2720ab.m2804a().m2827i());
        if (aVarM2888k == null) {
            map.put(C2798x.m3412b("004Lcbcfchcb"), str);
            map.put("genType", "common");
        } else {
            map.put(C2798x.m3412b("004?cbcfchcb"), aVarM2888k.m2646c());
            map.put("gt", Long.valueOf(aVarM2888k.m2647d()));
            map.put("genType", aVarM2888k.m2648e());
            map.put("expTime", Long.valueOf(aVarM2888k.m2649f()));
            map.put(C2798x.m3412b("002Ndi7i"), aVarM2888k.m2650g());
        }
        HashMap map2 = (HashMap) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd").requestWithoutEncode(true, (HashMap) null, map, C2784j.m3284a().m3292a("dg") + "/v4/dgen", true);
        if (map2 != null) {
            C2723ae.m2847b().m2857a("key_request_duid_time", System.currentTimeMillis());
            String str2 = (String) map2.get(C2798x.m3412b("004Xcicbchcb"));
            if (!TextUtils.isEmpty(str2)) {
                C2720ab.m2804a().m2819a(str2);
            }
            a aVarM2642a = a.m2642a(HashonHelper.fromHashMap(map2));
            if (aVarM2642a != null) {
                C2723ae.m2847b().m2854a(aVarM2642a);
                return aVarM2642a.m2646c();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m2625a(HashMap<String, Object> map, FlyProduct flyProduct, DH.DHResponse dHResponse) {
        if (flyProduct == null) {
            flyProduct = new FlyProduct() { // from class: cn.fly.commons.Authorizer$2
                @Override // cn.fly.commons.FlyProduct
                public String getProductTag() {
                    return C2798x.m3412b("0064dcfggbgbfgdf");
                }

                @Override // cn.fly.commons.FlyProduct
                public int getSdkver() {
                    return FlySDK.SDK_VERSION_CODE;
                }
            };
        }
        boolean z = false;
        try {
            HashMap map2 = (HashMap) map.get(C2798x.m3412b("007ciiOdd%dVdecj"));
            if (map2 == null) {
                map2 = new HashMap();
                map.put(C2798x.m3412b("007ciiNdd'dAdecj"), map2);
                z = true;
            }
            HashMap map3 = (HashMap) map2.get(DH.SyncMtd.getPackageName());
            String str = map3 != null ? (String) map3.get(flyProduct.getProductTag()) : null;
            String strM3341a = C2791q.m3341a();
            if (str == null || !str.equals(strM3341a)) {
                if (m2621a(flyProduct, map, dHResponse)) {
                    return true;
                }
            }
            return z;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return z;
        }
    }

    /* renamed from: a */
    private boolean m2621a(FlyProduct flyProduct, HashMap<String, Object> map, DH.DHResponse dHResponse) throws Throwable {
        if (!C2728c.m2983d()) {
            return false;
        }
        HashMap map2 = new HashMap();
        map2.put(C2798x.m3412b("007iRcicjcbcfBbh"), flyProduct.getProductTag());
        a aVarM2888k = C2723ae.m2847b().m2888k();
        String strM2646c = aVarM2888k != null ? aVarM2888k.m2646c() : null;
        String strValueOf = String.valueOf(DH.SyncMtd.getPackageName());
        map2.put(C2798x.m3412b("006ciiXdgTe$db"), C2791q.m3341a());
        map2.put(C2798x.m3412b("0040cbcfchcb"), strM2646c);
        map2.put(C2798x.m3412b("006ciii_dgdi"), strValueOf);
        map2.put(C2798x.m3412b("006cii7cc0eYci"), String.valueOf(DH.SyncMtd.getAppVersion()));
        map2.put(C2798x.m3412b("006$ehcbdgcc[eLci"), String.valueOf(flyProduct.getSdkver()));
        map2.put(C2798x.m3412b("007deh%efcjcidg"), String.valueOf(dHResponse.getDetailNetworkTypeForStatic()));
        String str = C2784j.m3284a().m3292a("dg") + C2798x.m3412b("006k6cbehchdiJd");
        HashMap map3 = new HashMap();
        map3.put(C2798x.m3412b("013Mdjeh eDcigjddcbIedhMch3hCdb"), C2722ad.m2838e());
        map3.put(C2798x.m3412b("004(cecjchcb"), dHResponse.getODH());
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 10000;
        HashMap mapFromJson = HashonHelper.fromJson(new NetworkHelper().httpPostNew(str, map2, map3, networkTimeOut));
        if (C2798x.m3412b("004h(cicf^e").equals(String.valueOf(mapFromJson.get(C2798x.m3412b("004Wci^eYcf[i"))))) {
            this.f2716a = true;
        }
        if (!"200".equals(String.valueOf(mapFromJson.get(C2798x.m3412b("006=ehShchNcfeh"))))) {
            return false;
        }
        HashMap map4 = (HashMap) map.get(C2798x.m3412b("007ciiGddVd4decj"));
        HashMap map5 = (HashMap) map4.get(strValueOf);
        if (map5 == null) {
            map5 = new HashMap();
        }
        map5.put(flyProduct.getProductTag(), C2791q.m3341a());
        map4.put(strValueOf, map5);
        map.put(C2798x.m3412b("007ciiGddYdUdecj"), map4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2620a(HashMap<String, Object> map, String str, DH.DHResponse dHResponse) {
        try {
            if (C2728c.m2983d()) {
                HashMap map2 = (HashMap) map.get(C2798x.m3412b("010Gcb@e^ccchHbe*ddUd'decj"));
                HashMap map3 = new HashMap();
                map3.put(C2798x.m3412b("005h[cjdgWed"), C2724af.m2904a().m2915b());
                for (Map.Entry entry : map2.entrySet()) {
                    map3.put(entry.getKey(), entry.getValue());
                }
                try {
                    map3.put(C2798x.m3412b("007bcLcicichYeEci"), Integer.valueOf(Integer.parseInt(String.valueOf(map3.get(C2798x.m3412b("007bc5cicichQe<ci"))))));
                } catch (Throwable unused) {
                }
                map3.put(C2798x.m3412b("004Bcbcfchcb"), str);
                HashMap memoryInfo = dHResponse.getMemoryInfo();
                HashMap sizeInfo = dHResponse.getSizeInfo();
                if (memoryInfo != null) {
                    map3.put(C2798x.m3412b("0030ciSc<ce"), memoryInfo.get(C2798x.m3412b("005h@cjIhcf")));
                }
                if (sizeInfo != null) {
                    HashMap map4 = (HashMap) sizeInfo.get(C2798x.m3412b("006[ehcb.bc cicb"));
                    if (map4 != null) {
                        map3.put(C2798x.m3412b("013(ehcbWbc9cicbdkVh<cjciIc,di:e"), map4.get(C2798x.m3412b("005hLcjZhcf")));
                    }
                    HashMap map5 = (HashMap) sizeInfo.get(C2798x.m3412b("004Gcb%chc"));
                    if (map5 != null) {
                        map3.put(C2798x.m3412b("0110cb1chc:dk3hWcjci%c5di$e"), map5.get(C2798x.m3412b("005hLcjPhcf")));
                    }
                }
                try {
                    String str2 = (String) map3.get("fsuud");
                    if (!TextUtils.isEmpty(str2)) {
                        map3.put("fsuud", HashonHelper.fromJson(str2));
                    }
                } catch (Throwable unused2) {
                }
                map3.put(C2798x.m3412b("006Qcicjceddcedi"), dHResponse.getMIUIVersionForFly());
                String strEncodeToString = Base64.encodeToString(Data.AES128Encode(m2631c(), HashonHelper.fromHashMap(map3)), 2);
                HashMap map6 = new HashMap();
                map6.put("m", strEncodeToString);
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 30000;
                networkTimeOut.connectionTimeout = 30000;
                NetworkHelper networkHelper = new NetworkHelper();
                String str3 = C2784j.m3284a().m3292a("dg") + C2798x.m3412b("006k-cbchKdLdecj");
                HashMap map7 = new HashMap();
                map7.put(C2798x.m3412b("013KdjehFeYcigjddcbAedh ch-hCdb"), C2722ad.m2838e());
                map7.put(C2798x.m3412b("004Kcecjchcb"), cn.fly.tools.b.c.a(FlySDK.getContext()).d().ap());
                if ("200".equals(String.valueOf(HashonHelper.fromJson(networkHelper.httpPostNew(str3, map6, map7, networkTimeOut)).get(C2798x.m3412b("006[eh,hchQcfeh"))))) {
                    C2723ae.m2847b().m2857a(C2723ae.f2857a, System.currentTimeMillis());
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2619a(final HashMap<String, Object> map) {
        C2796v.m3386a(C2796v.m3385a(C2796v.f3189c), new InterfaceC2795u() { // from class: cn.fly.commons.a.2
            @Override // cn.fly.commons.InterfaceC2795u
            /* renamed from: a */
            public boolean mo2641a(FileLocker fileLocker) {
                ResHelper.writeToFileNoCompress(C2702a.this.m2633d(), C2702a.m2630b(DH.SyncMtd.getModelForFly(), map));
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:114:0x033b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m2626a(HashMap<String, Object> map, DH.DHResponse dHResponse) {
        boolean z;
        boolean z2;
        int i2;
        boolean z3 = true;
        if (map == null) {
            map = new HashMap<>();
            z = true;
        } else {
            z = false;
        }
        HashMap map2 = (HashMap) map.get(C2798x.m3412b("010GcbOe,ccch*be>ddYdNdecj"));
        if (map2 == null) {
            map2 = new HashMap();
            map.put(C2798x.m3412b("0107cb:eVccchWbe dd;dJdecj"), map2);
            z = true;
        }
        Object obj = map2.get("admt");
        String advertisingID = dHResponse.getAdvertisingID();
        if (advertisingID == null || advertisingID.equals(obj)) {
            z2 = false;
        } else {
            map2.put("admt", advertisingID);
            z2 = true;
        }
        Object obj2 = map2.get(C2798x.m3412b("004-cj:cTchcb"));
        String od = dHResponse.getOD();
        if ((obj2 != null || TextUtils.isEmpty(od)) && (obj2 == null || TextUtils.isEmpty(od) || String.valueOf(obj2).equals(od))) {
            i2 = 0;
        } else {
            map2.put(C2798x.m3412b("004'cjZc$chcb"), od);
            z2 = true;
            i2 = 1;
        }
        Object obj3 = map2.get(C2798x.m3412b("004[cicbchcb"));
        String strM2821c = C2720ab.m2804a().m2821c();
        if ((obj3 == null && !TextUtils.isEmpty(strM2821c)) || (obj3 != null && !TextUtils.isEmpty(strM2821c) && !String.valueOf(obj3).equals(strM2821c))) {
            map2.put(C2798x.m3412b("004=cicbchcb"), strM2821c);
            i2 |= 2;
            z2 = true;
        }
        Object obj4 = map2.get(C2798x.m3412b("005:cbcicechcb"));
        String dm = dHResponse.getDM();
        if ((obj4 == null && !TextUtils.isEmpty(dm)) || (obj4 != null && !TextUtils.isEmpty(dm) && !String.valueOf(obj4).equals(dm))) {
            map2.put(C2798x.m3412b("005Rcbcicechcb"), dm);
            i2 |= 4;
            z2 = true;
        }
        Object obj5 = map2.get(C2798x.m3412b("004iFcfchcb"));
        String strM2824f = C2720ab.m2804a().m2824f();
        if ((obj5 == null && !TextUtils.isEmpty(strM2824f)) || (obj5 != null && !TextUtils.isEmpty(strM2824f) && !String.valueOf(obj5).equals(strM2824f))) {
            map2.put(C2798x.m3412b("004i1cfchcb"), strM2824f);
            i2 |= 8;
            z2 = true;
        }
        Object obj6 = map2.get(DispatchConstants.VERSION);
        String strM2820b = C2720ab.m2804a().m2820b();
        if ((obj6 == null && !TextUtils.isEmpty(strM2820b)) || (obj6 != null && !TextUtils.isEmpty(strM2820b) && !String.valueOf(obj6).equals(strM2820b))) {
            map2.put(DispatchConstants.VERSION, strM2820b);
            z2 = true;
        }
        map2.put("cid_modify", Integer.valueOf(i2));
        if (z2) {
            z = true;
        }
        Object obj7 = map2.get(C2798x.m3412b("005Icecjcb:ef"));
        String modelForFly = DH.SyncMtd.getModelForFly();
        if (modelForFly != null && !modelForFly.equals(obj7)) {
            map2.put(C2798x.m3412b("005(cecjcb[ef"), modelForFly);
            z = true;
        }
        Object obj8 = map2.get(C2798x.m3412b("007Gde[cbhDcjcidb"));
        String manufacturerForFly = DH.SyncMtd.getManufacturerForFly();
        if (manufacturerForFly != null && !manufacturerForFly.equals(obj8)) {
            map2.put(C2798x.m3412b("0073deTcbh>cjcidb"), manufacturerForFly);
            z = true;
        }
        Object obj9 = map2.get(C2798x.m3412b("007bcGcicichBe:ci"));
        String carrierStrict = dHResponse.getCarrierStrict(new int[0]);
        if (carrierStrict != null && !carrierStrict.equals(obj9)) {
            map2.put(C2798x.m3412b("007bcAcicich$e:ci"), carrierStrict);
            z = true;
        }
        Object obj10 = map2.get(C2798x.m3412b("0061ehdbehcc@e8ci"));
        String oSVersionNameForFly = DH.SyncMtd.getOSVersionNameForFly();
        if (oSVersionNameForFly != null && !oSVersionNameForFly.equals(obj10)) {
            map2.put(C2798x.m3412b("006?ehdbehccAe)ci"), oSVersionNameForFly);
            z = true;
        }
        Object obj11 = map2.get(C2798x.m3412b("0021dh9i"));
        boolean zCx = dHResponse.cx();
        if (obj11 == null || !String.valueOf(zCx ? 1 : 0).equals(String.valueOf(obj11))) {
            map2.put(C2798x.m3412b("002AdhPi"), Integer.valueOf(zCx ? 1 : 0));
            z = true;
        }
        Object obj12 = map2.get(C2798x.m3412b("007PeeciUecPdg@eVcb"));
        boolean zIsRooted = dHResponse.isRooted();
        map2.put(C2798x.m3412b("007!eeci0ecXdg*eEcb"), Boolean.valueOf(zIsRooted));
        if ((obj12 == null && zIsRooted) || (obj12 != null && !String.valueOf(obj12).equals(String.valueOf(zIsRooted)))) {
            z = true;
        }
        String strValueOf = String.valueOf(map2.get("prelangmt"));
        String strValueOf2 = String.valueOf(dHResponse.getInnerAppLanguage());
        if (!TextUtils.equals(strValueOf, strValueOf2)) {
            map2.put("prelangmt", strValueOf2);
            z = true;
        }
        Object obj13 = map2.get("gramgendt");
        int grammaticalGender = dHResponse.getGrammaticalGender();
        if (obj13 == null || !TextUtils.equals(String.valueOf(obj13), String.valueOf(grammaticalGender))) {
            map2.put("gramgendt", Integer.valueOf(grammaticalGender));
            z = true;
        }
        if (((Integer) C2728c.m2953a("ndi", 0)).intValue() == 1) {
            String str = (String) map2.get("fsuud");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("fbt", Long.valueOf(dHResponse.getLATime(new int[]{0})));
            linkedHashMap.put("fwt", Long.valueOf(dHResponse.getLATime(new int[]{1})));
            linkedHashMap.put("fls", Long.valueOf(dHResponse.getLATime(new int[]{2})));
            linkedHashMap.put("fda", Long.valueOf(dHResponse.getLATime(new int[]{3})));
            linkedHashMap.put("fsm", Long.valueOf(dHResponse.getLATime(new int[]{4})));
            linkedHashMap.put("fus", Long.valueOf(dHResponse.getLATime(new int[]{5})));
            linkedHashMap.put("fsf", Long.valueOf(dHResponse.getLATime(new int[]{6})));
            String strFromHashMap = HashonHelper.fromHashMap(linkedHashMap);
            if (TextUtils.equals(str, strFromHashMap)) {
                z3 = z;
            } else {
                map2.put("fsuud", strFromHashMap);
            }
        }
        map2.put(C2798x.m3412b("004ifch"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
        map2.put(C2798x.m3412b("0106cbNe[ccch3beHebdb8ie"), dHResponse.getDeviceType());
        map2.put(C2798x.m3412b("003icGcb"), Integer.valueOf(dHResponse.checkPad() ? 1 : 0));
        map2.put(C2798x.m3412b("010Eeh;bHci3eed(ehchfcUe"), dHResponse.getScreenSize());
        HashMap<String, Object> mapM3029a = C2732d.m3029a(FlySDK.getContext());
        if (mapM3029a != null && mapM3029a.size() > 0) {
            map2.putAll(mapM3029a);
        }
        return z3;
    }

    /* renamed from: a */
    private static HashMap<String, Object> m2616a(String str, byte[] bArr) throws Throwable {
        return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
    }
}
