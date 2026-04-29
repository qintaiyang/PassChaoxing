package cn.fly.commons;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.fly.FlySDK;
import cn.fly.commons.p045c.C2815d;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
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
public final class C2785a {

    /* renamed from: a */
    private boolean f2958a = false;

    /* renamed from: b */
    private final byte[] f2959b = new byte[0];

    /* renamed from: cn.fly.commons.a$a */
    public static class a {

        /* renamed from: a */
        private String f2965a;

        /* renamed from: b */
        private long f2966b;

        /* renamed from: c */
        private String f2967c;

        /* renamed from: d */
        private long f2968d;

        /* renamed from: e */
        private String f2969e;

        /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static a m2947a(String str) {
            long jIntValue;
            if (!TextUtils.isEmpty(str)) {
                try {
                    HashMap mapFromJson = HashonHelper.fromJson(str);
                    String str2 = (String) mapFromJson.get(C2881x.m3681b("004;cbcfchcb"));
                    if (TextUtils.isEmpty(str2) || TextUtils.equals("null", str2)) {
                        str2 = null;
                    }
                    String str3 = (String) mapFromJson.get("genType");
                    String str4 = (TextUtils.isEmpty(str3) || TextUtils.equals("null", str3)) ? null : str3;
                    String str5 = (String) mapFromJson.get(C2881x.m3681b("002(di=i"));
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
                    FlyLog.getInstance().m4629d(th);
                }
            }
            return null;
        }

        /* renamed from: b */
        public HashMap<String, Object> m2950b() {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C2881x.m3681b("004.cbcfchcb"), this.f2965a);
            map.put("gt", Long.valueOf(this.f2966b));
            map.put("genType", this.f2967c);
            map.put("expTime", Long.valueOf(this.f2968d));
            map.put(C2881x.m3681b("0021diNi"), this.f2969e);
            return map;
        }

        /* renamed from: c */
        public String m2951c() {
            return this.f2965a;
        }

        /* renamed from: d */
        public long m2952d() {
            return this.f2966b;
        }

        /* renamed from: e */
        public String m2953e() {
            return this.f2967c;
        }

        /* renamed from: f */
        public long m2954f() {
            return this.f2968d;
        }

        /* renamed from: g */
        public String m2955g() {
            return this.f2969e;
        }

        public a(String str, long j9, String str2, long j10, String str3) {
            this.f2965a = str;
            this.f2966b = j9;
            this.f2967c = str2;
            this.f2968d = j10;
            this.f2969e = str3;
        }

        /* renamed from: a */
        public String m2948a() {
            return HashonHelper.fromHashMap(m2950b());
        }

        /* renamed from: a */
        public boolean m2949a(long j9) {
            long j10 = this.f2968d;
            return j10 == 0 || j9 + (j10 * 1000) <= System.currentTimeMillis();
        }
    }

    /* renamed from: cn.fly.commons.a$b */
    public static class b {

        /* renamed from: a */
        private static final List<String> f2972a = Arrays.asList("4c5f81a0-4728-476f-a57f-b46fa44f07d3", "f6af99e2-2b64-4eb6-aba6-4d44fb935939", "00000000-0000-0000-0000-000000000000");

        /* renamed from: b */
        private List<String> f2973b;

        private b() {
        }

        /* renamed from: e */
        private c m2963e() {
            try {
                NetworkHelper networkHelper = new NetworkHelper();
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.connectionTimeout = 2000;
                networkTimeOut.readTimout = 5000;
                String strHttpPostNew = networkHelper.httpPostNew(C2867j.m3556a().m3564a("dg") + "/getDuidBlacklist", null, null, networkTimeOut);
                HashMap mapFromJson = HashonHelper.fromJson(strHttpPostNew);
                if (mapFromJson != null && !mapFromJson.isEmpty()) {
                    if (!"200".equals(String.valueOf(mapFromJson.get(C2881x.m3681b("006BehAhch.cfeh"))))) {
                        throw new Throwable("RS is illegal: " + strHttpPostNew);
                    }
                    String strValueOf = String.valueOf(mapFromJson.get(C2881x.m3681b("004+cb.chc")));
                    if (!TextUtils.isEmpty(strValueOf)) {
                        c cVarM2968a = c.m2968a(Data.AES128Decode(m2964f(), Base64.decode(strValueOf, 0)));
                        C2806ae.m3141b().m3149a(cVarM2968a);
                        return cVarM2968a;
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
            return null;
        }

        /* renamed from: a */
        public a m2965a() {
            m2961c();
            return m2966b();
        }

        /* renamed from: b */
        public a m2966b() {
            try {
                String modelForFly = C2963DH.SyncMtd.getModelForFly();
                String strTrim = modelForFly == null ? null : modelForFly.trim();
                boolean z9 = false;
                String strMo4290l = C2933c.m4413a(FlySDK.getContext()).m4418d().mo4290l(false);
                if (TextUtils.isEmpty(strMo4290l)) {
                    strMo4290l = C2933c.m4413a(FlySDK.getContext()).m4418d().mo4285j();
                    if (TextUtils.isEmpty(strMo4290l) || this.f2973b.contains(strMo4290l)) {
                        strMo4290l = null;
                    } else {
                        FlyLog.getInstance().m4628d("ddsrc: " + C2881x.m3681b("002c=cb"), new Object[0]);
                    }
                } else {
                    FlyLog.getInstance().m4628d("ddsrc: dd", new Object[0]);
                }
                if (TextUtils.isEmpty(strMo4290l)) {
                    strMo4290l = m2959a(SystemClock.elapsedRealtime());
                    FlyLog.getInstance().m4628d("ddsrc: " + C2881x.m3681b("002,cfcb"), new Object[0]);
                    z9 = true;
                }
                String str = strTrim + ":" + strMo4290l + ":" + ((Object) null) + ":" + ((Object) null);
                try {
                } catch (Throwable th) {
                    FlyLog.getInstance().m4629d(th);
                }
                String strByteToHex = !TextUtils.isEmpty(str) ? Data.byteToHex(Data.SHA1(str)) : null;
                if (z9) {
                    strByteToHex = "s_" + strByteToHex;
                }
                a aVar = new a(strByteToHex, System.currentTimeMillis(), "client", 0L, Base64.encodeToString(str.getBytes(), 2));
                C2806ae.m3141b().m3148a(aVar);
                return aVar;
            } catch (Throwable th2) {
                FlyLog.getInstance().m4629d(th2);
                return null;
            }
        }

        /* renamed from: c */
        private void m2961c() {
            c cVarM3181j = FlySDK.SDK_VERSION_CODE + 30 >= m2962d() ? C2806ae.m3141b().m3181j() : m2963e();
            if (cVarM3181j != null && cVarM3181j.m2972c() != null) {
                this.f2973b = cVarM3181j.m2972c();
            }
            if (this.f2973b == null) {
                this.f2973b = f2972a;
            }
        }

        /* renamed from: d */
        private int m2962d() {
            return Integer.parseInt(new SimpleDateFormat("yyyyMMdd").format(new Date()));
        }

        /* renamed from: f */
        private String m2964f() {
            String[] strArr = {"QvxJJ", "FYsAX", "cvWe", "MqlWJL"};
            return strArr[1] + strArr[3] + new String[]{"akuRE", "wbMqR", "uBs", "CDpnc"}[3];
        }

        /* renamed from: a */
        private String m2959a(long j9) {
            String string = UUID.randomUUID().toString();
            return TextUtils.isEmpty(string) ? m2960b(j9) : string;
        }

        /* renamed from: b */
        private String m2960b(long j9) {
            ByteArrayOutputStream byteArrayOutputStream;
            DataOutputStream dataOutputStream;
            try {
                long jNextLong = new SecureRandom().nextLong();
                long jCurrentTimeMillis = j9 + System.currentTimeMillis();
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    try {
                        dataOutputStream.writeLong(jNextLong);
                        dataOutputStream.writeLong(jCurrentTimeMillis);
                        String strByteToHex = Data.byteToHex(byteArrayOutputStream.toByteArray());
                        C2875r.m3633a(dataOutputStream, byteArrayOutputStream);
                        return strByteToHex;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            FlyLog.getInstance().m4629d(th);
                            C2875r.m3633a(dataOutputStream, byteArrayOutputStream);
                            return null;
                        } catch (Throwable th2) {
                            C2875r.m3633a(dataOutputStream, byteArrayOutputStream);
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
        private List<String> f2976a;

        /* renamed from: b */
        private List<String> f2977b;

        /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static c m2968a(String str) {
            List<String> listM2969b;
            List<String> listM2969b2;
            if (!TextUtils.isEmpty(str)) {
                try {
                    HashMap mapFromJson = HashonHelper.fromJson(str);
                    Object obj = mapFromJson.get("idfas");
                    if (obj == null) {
                        listM2969b = null;
                    } else if (obj instanceof String) {
                        listM2969b = m2969b((String) obj);
                    } else if (obj instanceof List) {
                        listM2969b = (List) obj;
                    }
                    Object obj2 = mapFromJson.get("oiid");
                    if (obj2 == null) {
                        listM2969b2 = null;
                    } else if (obj2 instanceof String) {
                        listM2969b2 = m2969b((String) obj2);
                    } else if (obj2 instanceof List) {
                        listM2969b2 = (List) obj2;
                    }
                    return new c(listM2969b, listM2969b2);
                } catch (Throwable th) {
                    FlyLog.getInstance().m4629d(th);
                }
            }
            return null;
        }

        /* renamed from: b */
        public HashMap<String, Object> m2971b() {
            HashMap<String, Object> map = new HashMap<>();
            map.put("idfas", this.f2976a);
            map.put("oiid", this.f2977b);
            return map;
        }

        /* renamed from: c */
        public List<String> m2972c() {
            return this.f2976a;
        }

        /* renamed from: d */
        public List<String> m2973d() {
            return this.f2977b;
        }

        public c(List<String> list, List<String> list2) {
            this.f2976a = list;
            this.f2977b = list2;
        }

        /* renamed from: b */
        private static List<String> m2969b(String str) {
            String[] strArrSplit;
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(",")) != null && strArrSplit.length > 0) {
                return new ArrayList(Arrays.asList(strArrSplit));
            }
            return new ArrayList();
        }

        /* renamed from: a */
        public String m2970a() {
            return HashonHelper.fromHashMap(m2971b());
        }
    }

    /* renamed from: c */
    private String m2936c() {
        return C2881x.m3681b("016Oehcbdgck$b%cjcececjKdciIckehcbdg");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public File m2938d() {
        return ResHelper.getDataCacheFile(FlySDK.getContext(), C2871n.f3408b, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public HashMap<String, Object> m2941e() {
        try {
            return m2921a(C2963DH.SyncMtd.getModelForFly(), ResHelper.readFromFileNoCompress(m2938d()));
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return new HashMap<>();
        }
    }

    /* renamed from: b */
    public synchronized String m2945b() {
        String strM2943a;
        Throwable th;
        try {
            strM2943a = m2943a();
            try {
            } catch (Throwable th2) {
                th = th2;
                FlyLog.getInstance().m4629d(th);
                return strM2943a;
            }
        } catch (Throwable th3) {
            strM2943a = null;
            th = th3;
        }
        if (!TextUtils.isEmpty(strM2943a) && !TextUtils.equals("null", strM2943a)) {
            return strM2943a;
        }
        a aVarM2965a = new b().m2965a();
        if (aVarM2965a != null) {
            strM2943a = aVarM2965a.m2951c();
        }
        return strM2943a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m2942f() {
        C2806ae c2806aeM3141b = C2806ae.m3141b();
        String str = C2806ae.f3099a;
        long jM3159b = c2806aeM3141b.m3159b(str, -1L);
        if (jM3159b == -1) {
            C2806ae.m3141b().m3151a(str, System.currentTimeMillis());
            return false;
        }
        if (System.currentTimeMillis() < jM3159b + (((Long) C2811c.m3241a(C2881x.m3681b("0053cbchdi0ci"), 2592000L)).longValue() * 1000)) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public synchronized String m2943a() {
        a aVarM3182k = C2806ae.m3141b().m3182k();
        if (aVarM3182k == null || TextUtils.isEmpty(aVarM3182k.m2951c())) {
            return null;
        }
        return aVarM3182k.m2951c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static byte[] m2935b(String str, HashMap<String, Object> map) {
        String strFromHashMap = HashonHelper.fromHashMap(map);
        try {
            return Data.AES128Encode(str, strFromHashMap);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return strFromHashMap.getBytes();
        }
    }

    /* renamed from: a */
    public void m2944a(final FlyProduct flyProduct, final AbstractC3003d<Void> abstractC3003d) {
        FlyLog.getInstance().m4628d("di init", new Object[0]);
        C2963DH.RequestBuilder dm = C2963DH.requester(FlySDK.getContext()).getAdvertisingID().getCarrierStrict(false).getMemoryInfo().getSizeInfo().m4684cx().isRooted().getDeviceType().checkPad().getScreenSize().getDetailNetworkTypeForStatic().getODH().getOD().getAppLastUpdateTime().getMIUIVersionForFly().getInnerAppLanguage().getGrammaticalGender().getDM(false);
        if (((Integer) C2811c.m3241a("ndi", 0)).intValue() == 1) {
            dm.getLATime(C2881x.m3681b("028k'cb*chckDehdbehGheEceKkfc'eh?hIgjBgec8cb[eJcickOh0dhFh")).getLATime(C2881x.m3681b("035kTcb7chck>ehdbehKheEce+kXefTchbgf4cheh+hPcgeh?ehhNchGdSdiehckdhce(f")).getLATime(C2881x.m3681b("028kJcb8chck(ehdbehVhe,ceRkf$cj;b^dgeh1ehh8ch?d6diehckcbee")).getLATime(C2881x.m3681b("005k;cbEchc")).getLATime(C2881x.m3681b("012kScbFchckFehdbeh;he3ce")).getLATime(C2881x.m3681b("018k;cb>chck_ehdbehFheOce-kRcfehHe,cieh")).getLATime(C2881x.m3681b("045kVcb+chckXehdbehYhe*ceQk:cfeh1eNcieh%kPegQkNeh^ehhGchNdDdiehcgdechCdWdiRe2ciLiLcichYdh%ckdhce9f"));
        }
        dm.request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.1
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                try {
                    synchronized (C2785a.this.f2959b) {
                        try {
                            String strM2920a = C2785a.this.m2920a(C2863f.f3338a, dHResponse);
                            HashMap mapM2941e = C2785a.this.m2941e();
                            boolean zM2931a = C2785a.this.m2931a((HashMap<String, Object>) mapM2941e, dHResponse);
                            boolean zM2942f = C2785a.this.m2942f();
                            C2785a.this.f2958a = zM2931a || zM2942f;
                            boolean zM2930a = C2785a.this.m2930a((HashMap<String, Object>) mapM2941e, flyProduct, dHResponse);
                            FlyLog.getInstance().m4628d("map: " + mapM2941e + "\nisCh: " + zM2931a + ", isG: " + zM2942f + ", isReg: " + zM2930a, ", udif:" + C2785a.this.f2958a);
                            if (C2785a.this.f2958a) {
                                if (TextUtils.isEmpty(strM2920a)) {
                                    strM2920a = C2863f.f3338a;
                                }
                                C2785a.this.m2925a((HashMap<String, Object>) mapM2941e, strM2920a, dHResponse);
                            }
                            if (zM2931a || zM2930a) {
                                C2785a.this.m2924a((HashMap<String, Object>) mapM2941e);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } finally {
                    abstractC3003d.mo3001a(null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m2920a(String str, C2963DH.DHResponse dHResponse) {
        try {
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
        }
        if (!C2811c.m3271d()) {
            return null;
        }
        a aVarM3182k = C2806ae.m3141b().m3182k();
        if (aVarM3182k != null && !aVarM3182k.m2949a(C2806ae.m3141b().m3159b("key_request_duid_time", 0L)) && !C2803ab.m3100a().m3118d()) {
            return null;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put(C2881x.m3681b("004ifch"), 1);
        map.put(C2881x.m3681b("0052cecjcb?ef"), C2963DH.SyncMtd.getModelForFly());
        map.put(C2881x.m3681b("007CdeZcbhXcjcidb"), C2963DH.SyncMtd.getManufacturerForFly());
        map.put("admt", dHResponse.getAdvertisingID());
        map.put("oamt", C2933c.m4413a(FlySDK.getContext()).m4418d().mo4250ao());
        map.put("btt", Long.valueOf(SystemClock.elapsedRealtime()));
        map.put(C2881x.m3681b("004Qcicbchcb"), C2803ab.m3100a().m3119e());
        map.put(DispatchConstants.VERSION, C2803ab.m3100a().m3116b());
        map.put(C2881x.m3681b("004i7cfchcb"), C2803ab.m3100a().m3120f());
        map.put(C2881x.m3681b("005*cbcicechcb"), dHResponse.getDM());
        map.put(C2881x.m3681b("008h:cj$iDcgcbciceeh"), C2803ab.m3100a().m3123i());
        if (aVarM3182k == null) {
            map.put(C2881x.m3681b("004Lcbcfchcb"), str);
            map.put("genType", "common");
        } else {
            map.put(C2881x.m3681b("004?cbcfchcb"), aVarM3182k.m2951c());
            map.put("gt", Long.valueOf(aVarM3182k.m2952d()));
            map.put("genType", aVarM3182k.m2953e());
            map.put("expTime", Long.valueOf(aVarM3182k.m2954f()));
            map.put(C2881x.m3681b("002Ndi7i"), aVarM3182k.m2955g());
        }
        HashMap map2 = (HashMap) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd").requestWithoutEncode(true, null, map, C2867j.m3556a().m3564a("dg") + "/v4/dgen", true);
        if (map2 != null) {
            C2806ae.m3141b().m3151a("key_request_duid_time", System.currentTimeMillis());
            String str2 = (String) map2.get(C2881x.m3681b("004Xcicbchcb"));
            if (!TextUtils.isEmpty(str2)) {
                C2803ab.m3100a().m3115a(str2);
            }
            a aVarM2947a = a.m2947a(HashonHelper.fromHashMap(map2));
            if (aVarM2947a != null) {
                C2806ae.m3141b().m3148a(aVarM2947a);
                return aVarM2947a.m2951c();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m2930a(HashMap<String, Object> map, FlyProduct flyProduct, C2963DH.DHResponse dHResponse) {
        if (flyProduct == null) {
            flyProduct = new FlyProduct() { // from class: cn.fly.commons.Authorizer$2
                @Override // cn.fly.commons.FlyProduct
                public String getProductTag() {
                    return C2881x.m3681b("0064dcfggbgbfgdf");
                }

                @Override // cn.fly.commons.FlyProduct
                public int getSdkver() {
                    return FlySDK.SDK_VERSION_CODE;
                }
            };
        }
        boolean z9 = false;
        try {
            HashMap map2 = (HashMap) map.get(C2881x.m3681b("007ciiOdd%dVdecj"));
            if (map2 == null) {
                map2 = new HashMap();
                map.put(C2881x.m3681b("007ciiNdd'dAdecj"), map2);
                z9 = true;
            }
            HashMap map3 = (HashMap) map2.get(C2963DH.SyncMtd.getPackageName());
            String str = map3 != null ? (String) map3.get(flyProduct.getProductTag()) : null;
            String strM3613a = C2874q.m3613a();
            if (str == null || !str.equals(strM3613a)) {
                if (m2926a(flyProduct, map, dHResponse)) {
                    return true;
                }
            }
            return z9;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return z9;
        }
    }

    /* renamed from: a */
    private boolean m2926a(FlyProduct flyProduct, HashMap<String, Object> map, C2963DH.DHResponse dHResponse) throws Throwable {
        if (!C2811c.m3271d()) {
            return false;
        }
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put(C2881x.m3681b("007iRcicjcbcfBbh"), flyProduct.getProductTag());
        a aVarM3182k = C2806ae.m3141b().m3182k();
        String strM2951c = aVarM3182k != null ? aVarM3182k.m2951c() : null;
        String strValueOf = String.valueOf(C2963DH.SyncMtd.getPackageName());
        map2.put(C2881x.m3681b("006ciiXdgTe$db"), C2874q.m3613a());
        map2.put(C2881x.m3681b("0040cbcfchcb"), strM2951c);
        map2.put(C2881x.m3681b("006ciii_dgdi"), strValueOf);
        map2.put(C2881x.m3681b("006cii7cc0eYci"), String.valueOf(C2963DH.SyncMtd.getAppVersion()));
        map2.put(C2881x.m3681b("006$ehcbdgcc[eLci"), String.valueOf(flyProduct.getSdkver()));
        map2.put(C2881x.m3681b("007deh%efcjcidg"), String.valueOf(dHResponse.getDetailNetworkTypeForStatic()));
        String str = C2867j.m3556a().m3564a("dg") + C2881x.m3681b("006k6cbehchdiJd");
        HashMap<String, String> map3 = new HashMap<>();
        map3.put(C2881x.m3681b("013Mdjeh eDcigjddcbIedhMch3hCdb"), C2805ad.m3133e());
        map3.put(C2881x.m3681b("004(cecjchcb"), dHResponse.getODH());
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 10000;
        HashMap mapFromJson = HashonHelper.fromJson(new NetworkHelper().httpPostNew(str, map2, map3, networkTimeOut));
        if (C2881x.m3681b("004h(cicf^e").equals(String.valueOf(mapFromJson.get(C2881x.m3681b("004Wci^eYcf[i"))))) {
            this.f2958a = true;
        }
        if (!"200".equals(String.valueOf(mapFromJson.get(C2881x.m3681b("006=ehShchNcfeh"))))) {
            return false;
        }
        HashMap map4 = (HashMap) map.get(C2881x.m3681b("007ciiGddVd4decj"));
        HashMap map5 = (HashMap) map4.get(strValueOf);
        if (map5 == null) {
            map5 = new HashMap();
        }
        map5.put(flyProduct.getProductTag(), C2874q.m3613a());
        map4.put(strValueOf, map5);
        map.put(C2881x.m3681b("007ciiGddYdUdecj"), map4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2925a(HashMap<String, Object> map, String str, C2963DH.DHResponse dHResponse) {
        try {
            if (C2811c.m3271d()) {
                HashMap map2 = (HashMap) map.get(C2881x.m3681b("010Gcb@e^ccchHbe*ddUd'decj"));
                HashMap map3 = new HashMap();
                map3.put(C2881x.m3681b("005h[cjdgWed"), C2807af.m3194a().m3205b());
                for (Map.Entry entry : map2.entrySet()) {
                    map3.put(entry.getKey(), entry.getValue());
                }
                try {
                    map3.put(C2881x.m3681b("007bcLcicichYeEci"), Integer.valueOf(Integer.parseInt(String.valueOf(map3.get(C2881x.m3681b("007bc5cicichQe<ci"))))));
                } catch (Throwable unused) {
                }
                map3.put(C2881x.m3681b("004Bcbcfchcb"), str);
                HashMap<String, Long> memoryInfo = dHResponse.getMemoryInfo();
                HashMap<String, HashMap<String, Long>> sizeInfo = dHResponse.getSizeInfo();
                if (memoryInfo != null) {
                    map3.put(C2881x.m3681b("0030ciSc<ce"), memoryInfo.get(C2881x.m3681b("005h@cjIhcf")));
                }
                if (sizeInfo != null) {
                    HashMap<String, Long> map4 = sizeInfo.get(C2881x.m3681b("006[ehcb.bc cicb"));
                    if (map4 != null) {
                        map3.put(C2881x.m3681b("013(ehcbWbc9cicbdkVh<cjciIc,di:e"), map4.get(C2881x.m3681b("005hLcjZhcf")));
                    }
                    HashMap<String, Long> map5 = sizeInfo.get(C2881x.m3681b("004Gcb%chc"));
                    if (map5 != null) {
                        map3.put(C2881x.m3681b("0110cb1chc:dk3hWcjci%c5di$e"), map5.get(C2881x.m3681b("005hLcjPhcf")));
                    }
                }
                try {
                    String str2 = (String) map3.get("fsuud");
                    if (!TextUtils.isEmpty(str2)) {
                        map3.put("fsuud", HashonHelper.fromJson(str2));
                    }
                } catch (Throwable unused2) {
                }
                map3.put(C2881x.m3681b("006Qcicjceddcedi"), dHResponse.getMIUIVersionForFly());
                String strEncodeToString = Base64.encodeToString(Data.AES128Encode(m2936c(), HashonHelper.fromHashMap(map3)), 2);
                HashMap<String, Object> map6 = new HashMap<>();
                map6.put("m", strEncodeToString);
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 30000;
                networkTimeOut.connectionTimeout = 30000;
                NetworkHelper networkHelper = new NetworkHelper();
                String str3 = C2867j.m3556a().m3564a("dg") + C2881x.m3681b("006k-cbchKdLdecj");
                HashMap<String, String> map7 = new HashMap<>();
                map7.put(C2881x.m3681b("013KdjehFeYcigjddcbAedh ch-hCdb"), C2805ad.m3133e());
                map7.put(C2881x.m3681b("004Kcecjchcb"), C2933c.m4413a(FlySDK.getContext()).m4418d().mo4251ap());
                if ("200".equals(String.valueOf(HashonHelper.fromJson(networkHelper.httpPostNew(str3, map6, map7, networkTimeOut)).get(C2881x.m3681b("006[eh,hchQcfeh"))))) {
                    C2806ae.m3141b().m3151a(C2806ae.f3099a, System.currentTimeMillis());
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2924a(final HashMap<String, Object> map) {
        C2879v.m3657a(C2879v.m3656a(C2879v.f3431c), new InterfaceC2878u() { // from class: cn.fly.commons.a.2
            @Override // cn.fly.commons.InterfaceC2878u
            /* renamed from: a */
            public boolean mo2946a(FileLocker fileLocker) throws IOException {
                ResHelper.writeToFileNoCompress(C2785a.this.m2938d(), C2785a.m2935b(C2963DH.SyncMtd.getModelForFly(), map));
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
    public boolean m2931a(HashMap<String, Object> map, C2963DH.DHResponse dHResponse) {
        boolean z9;
        boolean z10;
        int i9;
        boolean z11 = true;
        if (map == null) {
            map = new HashMap<>();
            z9 = true;
        } else {
            z9 = false;
        }
        HashMap map2 = (HashMap) map.get(C2881x.m3681b("010GcbOe,ccch*be>ddYdNdecj"));
        if (map2 == null) {
            map2 = new HashMap();
            map.put(C2881x.m3681b("0107cb:eVccchWbe dd;dJdecj"), map2);
            z9 = true;
        }
        Object obj = map2.get("admt");
        String advertisingID = dHResponse.getAdvertisingID();
        if (advertisingID == null || advertisingID.equals(obj)) {
            z10 = false;
        } else {
            map2.put("admt", advertisingID);
            z10 = true;
        }
        Object obj2 = map2.get(C2881x.m3681b("004-cj:cTchcb"));
        String od = dHResponse.getOD();
        if ((obj2 != null || TextUtils.isEmpty(od)) && (obj2 == null || TextUtils.isEmpty(od) || String.valueOf(obj2).equals(od))) {
            i9 = 0;
        } else {
            map2.put(C2881x.m3681b("004'cjZc$chcb"), od);
            z10 = true;
            i9 = 1;
        }
        Object obj3 = map2.get(C2881x.m3681b("004[cicbchcb"));
        String strM3117c = C2803ab.m3100a().m3117c();
        if ((obj3 == null && !TextUtils.isEmpty(strM3117c)) || (obj3 != null && !TextUtils.isEmpty(strM3117c) && !String.valueOf(obj3).equals(strM3117c))) {
            map2.put(C2881x.m3681b("004=cicbchcb"), strM3117c);
            i9 |= 2;
            z10 = true;
        }
        Object obj4 = map2.get(C2881x.m3681b("005:cbcicechcb"));
        String dm = dHResponse.getDM();
        if ((obj4 == null && !TextUtils.isEmpty(dm)) || (obj4 != null && !TextUtils.isEmpty(dm) && !String.valueOf(obj4).equals(dm))) {
            map2.put(C2881x.m3681b("005Rcbcicechcb"), dm);
            i9 |= 4;
            z10 = true;
        }
        Object obj5 = map2.get(C2881x.m3681b("004iFcfchcb"));
        String strM3120f = C2803ab.m3100a().m3120f();
        if ((obj5 == null && !TextUtils.isEmpty(strM3120f)) || (obj5 != null && !TextUtils.isEmpty(strM3120f) && !String.valueOf(obj5).equals(strM3120f))) {
            map2.put(C2881x.m3681b("004i1cfchcb"), strM3120f);
            i9 |= 8;
            z10 = true;
        }
        Object obj6 = map2.get(DispatchConstants.VERSION);
        String strM3116b = C2803ab.m3100a().m3116b();
        if ((obj6 == null && !TextUtils.isEmpty(strM3116b)) || (obj6 != null && !TextUtils.isEmpty(strM3116b) && !String.valueOf(obj6).equals(strM3116b))) {
            map2.put(DispatchConstants.VERSION, strM3116b);
            z10 = true;
        }
        map2.put("cid_modify", Integer.valueOf(i9));
        if (z10) {
            z9 = true;
        }
        Object obj7 = map2.get(C2881x.m3681b("005Icecjcb:ef"));
        String modelForFly = C2963DH.SyncMtd.getModelForFly();
        if (modelForFly != null && !modelForFly.equals(obj7)) {
            map2.put(C2881x.m3681b("005(cecjcb[ef"), modelForFly);
            z9 = true;
        }
        Object obj8 = map2.get(C2881x.m3681b("007Gde[cbhDcjcidb"));
        String manufacturerForFly = C2963DH.SyncMtd.getManufacturerForFly();
        if (manufacturerForFly != null && !manufacturerForFly.equals(obj8)) {
            map2.put(C2881x.m3681b("0073deTcbh>cjcidb"), manufacturerForFly);
            z9 = true;
        }
        Object obj9 = map2.get(C2881x.m3681b("007bcGcicichBe:ci"));
        String carrierStrict = dHResponse.getCarrierStrict(new int[0]);
        if (carrierStrict != null && !carrierStrict.equals(obj9)) {
            map2.put(C2881x.m3681b("007bcAcicich$e:ci"), carrierStrict);
            z9 = true;
        }
        Object obj10 = map2.get(C2881x.m3681b("0061ehdbehcc@e8ci"));
        String oSVersionNameForFly = C2963DH.SyncMtd.getOSVersionNameForFly();
        if (oSVersionNameForFly != null && !oSVersionNameForFly.equals(obj10)) {
            map2.put(C2881x.m3681b("006?ehdbehccAe)ci"), oSVersionNameForFly);
            z9 = true;
        }
        Object obj11 = map2.get(C2881x.m3681b("0021dh9i"));
        boolean zM4678cx = dHResponse.m4678cx();
        if (obj11 == null || !String.valueOf(zM4678cx ? 1 : 0).equals(String.valueOf(obj11))) {
            map2.put(C2881x.m3681b("002AdhPi"), Integer.valueOf(zM4678cx ? 1 : 0));
            z9 = true;
        }
        Object obj12 = map2.get(C2881x.m3681b("007PeeciUecPdg@eVcb"));
        boolean zIsRooted = dHResponse.isRooted();
        map2.put(C2881x.m3681b("007!eeci0ecXdg*eEcb"), Boolean.valueOf(zIsRooted));
        if ((obj12 == null && zIsRooted) || (obj12 != null && !String.valueOf(obj12).equals(String.valueOf(zIsRooted)))) {
            z9 = true;
        }
        String strValueOf = String.valueOf(map2.get("prelangmt"));
        String strValueOf2 = String.valueOf(dHResponse.getInnerAppLanguage());
        if (!TextUtils.equals(strValueOf, strValueOf2)) {
            map2.put("prelangmt", strValueOf2);
            z9 = true;
        }
        Object obj13 = map2.get("gramgendt");
        int grammaticalGender = dHResponse.getGrammaticalGender();
        if (obj13 == null || !TextUtils.equals(String.valueOf(obj13), String.valueOf(grammaticalGender))) {
            map2.put("gramgendt", Integer.valueOf(grammaticalGender));
            z9 = true;
        }
        if (((Integer) C2811c.m3241a("ndi", 0)).intValue() == 1) {
            String str = (String) map2.get("fsuud");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("fbt", Long.valueOf(dHResponse.getLATime(0)));
            linkedHashMap.put("fwt", Long.valueOf(dHResponse.getLATime(1)));
            linkedHashMap.put("fls", Long.valueOf(dHResponse.getLATime(2)));
            linkedHashMap.put("fda", Long.valueOf(dHResponse.getLATime(3)));
            linkedHashMap.put("fsm", Long.valueOf(dHResponse.getLATime(4)));
            linkedHashMap.put("fus", Long.valueOf(dHResponse.getLATime(5)));
            linkedHashMap.put("fsf", Long.valueOf(dHResponse.getLATime(6)));
            String strFromHashMap = HashonHelper.fromHashMap(linkedHashMap);
            if (TextUtils.equals(str, strFromHashMap)) {
                z11 = z9;
            } else {
                map2.put("fsuud", strFromHashMap);
            }
        }
        map2.put(C2881x.m3681b("004ifch"), Integer.valueOf(C2963DH.SyncMtd.getPlatformCode()));
        map2.put(C2881x.m3681b("0106cbNe[ccch3beHebdb8ie"), dHResponse.getDeviceType());
        map2.put(C2881x.m3681b("003icGcb"), Integer.valueOf(dHResponse.checkPad() ? 1 : 0));
        map2.put(C2881x.m3681b("010Eeh;bHci3eed(ehchfcUe"), dHResponse.getScreenSize());
        HashMap<String, Object> mapM3308a = C2815d.m3308a(FlySDK.getContext());
        if (mapM3308a != null && mapM3308a.size() > 0) {
            map2.putAll(mapM3308a);
        }
        return z11;
    }

    /* renamed from: a */
    private static HashMap<String, Object> m2921a(String str, byte[] bArr) throws Throwable {
        return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
    }
}
