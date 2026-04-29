package cn.fly.commons;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.p078c.C3331d;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.xiaomi.mipush.sdk.Constants;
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
public final class C3301a {

    /* renamed from: a */
    private boolean f4665a = false;

    /* renamed from: b */
    private final byte[] f4666b = new byte[0];

    /* renamed from: cn.fly.commons.a$a */
    public static class a {

        /* renamed from: a */
        private String f4672a;

        /* renamed from: b */
        private long f4673b;

        /* renamed from: c */
        private String f4674c;

        /* renamed from: d */
        private long f4675d;

        /* renamed from: e */
        private String f4676e;

        /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static a m6238a(String str) {
            long jIntValue;
            if (!TextUtils.isEmpty(str)) {
                try {
                    HashMap mapFromJson = HashonHelper.fromJson(str);
                    String str2 = (String) mapFromJson.get(C3397x.m6972b("004;cbcfchcb"));
                    if (TextUtils.isEmpty(str2) || TextUtils.equals("null", str2)) {
                        str2 = null;
                    }
                    String str3 = (String) mapFromJson.get("genType");
                    String str4 = (TextUtils.isEmpty(str3) || TextUtils.equals("null", str3)) ? null : str3;
                    String str5 = (String) mapFromJson.get(C3397x.m6972b("002(di=i"));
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
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
            }
            return null;
        }

        /* renamed from: b */
        public HashMap<String, Object> m6241b() {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C3397x.m6972b("004.cbcfchcb"), this.f4672a);
            map.put("gt", Long.valueOf(this.f4673b));
            map.put("genType", this.f4674c);
            map.put("expTime", Long.valueOf(this.f4675d));
            map.put(C3397x.m6972b("0021diNi"), this.f4676e);
            return map;
        }

        /* renamed from: c */
        public String m6242c() {
            return this.f4672a;
        }

        /* renamed from: d */
        public long m6243d() {
            return this.f4673b;
        }

        /* renamed from: e */
        public String m6244e() {
            return this.f4674c;
        }

        /* renamed from: f */
        public long m6245f() {
            return this.f4675d;
        }

        /* renamed from: g */
        public String m6246g() {
            return this.f4676e;
        }

        public a(String str, long j11, String str2, long j12, String str3) {
            this.f4672a = str;
            this.f4673b = j11;
            this.f4674c = str2;
            this.f4675d = j12;
            this.f4676e = str3;
        }

        /* renamed from: a */
        public String m6239a() {
            return HashonHelper.fromHashMap(m6241b());
        }

        /* renamed from: a */
        public boolean m6240a(long j11) {
            long j12 = this.f4675d;
            return j12 == 0 || j11 + (j12 * 1000) <= System.currentTimeMillis();
        }
    }

    /* renamed from: cn.fly.commons.a$b */
    public static class b {

        /* renamed from: a */
        private static final List<String> f4679a = Arrays.asList("4c5f81a0-4728-476f-a57f-b46fa44f07d3", "f6af99e2-2b64-4eb6-aba6-4d44fb935939", "00000000-0000-0000-0000-000000000000");

        /* renamed from: b */
        private List<String> f4680b;

        private b() {
        }

        /* renamed from: e */
        private c m6254e() {
            try {
                NetworkHelper networkHelper = new NetworkHelper();
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.connectionTimeout = 2000;
                networkTimeOut.readTimout = 5000;
                String strHttpPostNew = networkHelper.httpPostNew(C3383j.m6847a().m6855a("dg") + "/getDuidBlacklist", null, null, networkTimeOut);
                HashMap mapFromJson = HashonHelper.fromJson(strHttpPostNew);
                if (mapFromJson != null && !mapFromJson.isEmpty()) {
                    if (!BasicPushStatus.SUCCESS_CODE.equals(String.valueOf(mapFromJson.get(C3397x.m6972b("006BehAhch.cfeh"))))) {
                        throw new Throwable("RS is illegal: " + strHttpPostNew);
                    }
                    String strValueOf = String.valueOf(mapFromJson.get(C3397x.m6972b("004+cb.chc")));
                    if (!TextUtils.isEmpty(strValueOf)) {
                        c cVarM6259a = c.m6259a(Data.AES128Decode(m6255f(), Base64.decode(strValueOf, 0)));
                        C3322ae.m6432b().m6440a(cVarM6259a);
                        return cVarM6259a;
                    }
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
            return null;
        }

        /* renamed from: a */
        public a m6256a() {
            m6252c();
            return m6257b();
        }

        /* renamed from: b */
        public a m6257b() {
            try {
                String modelForFly = C3479DH.SyncMtd.getModelForFly();
                String strTrim = modelForFly == null ? null : modelForFly.trim();
                boolean z11 = false;
                String strMo7581l = C3449c.m7704a(FlySDK.getContext()).m7709d().mo7581l(false);
                if (TextUtils.isEmpty(strMo7581l)) {
                    strMo7581l = C3449c.m7704a(FlySDK.getContext()).m7709d().mo7576j();
                    if (TextUtils.isEmpty(strMo7581l) || this.f4680b.contains(strMo7581l)) {
                        strMo7581l = null;
                    } else {
                        FlyLog.getInstance().m7919d("ddsrc: " + C3397x.m6972b("002c=cb"), new Object[0]);
                    }
                } else {
                    FlyLog.getInstance().m7919d("ddsrc: dd", new Object[0]);
                }
                if (TextUtils.isEmpty(strMo7581l)) {
                    strMo7581l = m6250a(SystemClock.elapsedRealtime());
                    FlyLog.getInstance().m7919d("ddsrc: " + C3397x.m6972b("002,cfcb"), new Object[0]);
                    z11 = true;
                }
                String str = strTrim + Constants.COLON_SEPARATOR + strMo7581l + Constants.COLON_SEPARATOR + ((Object) null) + Constants.COLON_SEPARATOR + ((Object) null);
                try {
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
                String strByteToHex = !TextUtils.isEmpty(str) ? Data.byteToHex(Data.SHA1(str)) : null;
                if (z11) {
                    strByteToHex = "s_" + strByteToHex;
                }
                a aVar = new a(strByteToHex, System.currentTimeMillis(), "client", 0L, Base64.encodeToString(str.getBytes(), 2));
                C3322ae.m6432b().m6439a(aVar);
                return aVar;
            } catch (Throwable th3) {
                FlyLog.getInstance().m7920d(th3);
                return null;
            }
        }

        /* renamed from: c */
        private void m6252c() {
            c cVarM6472j = FlySDK.SDK_VERSION_CODE + 30 >= m6253d() ? C3322ae.m6432b().m6472j() : m6254e();
            if (cVarM6472j != null && cVarM6472j.m6263c() != null) {
                this.f4680b = cVarM6472j.m6263c();
            }
            if (this.f4680b == null) {
                this.f4680b = f4679a;
            }
        }

        /* renamed from: d */
        private int m6253d() {
            return Integer.parseInt(new SimpleDateFormat("yyyyMMdd").format(new Date()));
        }

        /* renamed from: f */
        private String m6255f() {
            String[] strArr = {"QvxJJ", "FYsAX", "cvWe", "MqlWJL"};
            return strArr[1] + strArr[3] + new String[]{"akuRE", "wbMqR", "uBs", "CDpnc"}[3];
        }

        /* renamed from: a */
        private String m6250a(long j11) {
            String string = UUID.randomUUID().toString();
            return TextUtils.isEmpty(string) ? m6251b(j11) : string;
        }

        /* renamed from: b */
        private String m6251b(long j11) {
            ByteArrayOutputStream byteArrayOutputStream;
            DataOutputStream dataOutputStream;
            try {
                long jNextLong = new SecureRandom().nextLong();
                long jCurrentTimeMillis = j11 + System.currentTimeMillis();
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    try {
                        dataOutputStream.writeLong(jNextLong);
                        dataOutputStream.writeLong(jCurrentTimeMillis);
                        String strByteToHex = Data.byteToHex(byteArrayOutputStream.toByteArray());
                        C3391r.m6924a(dataOutputStream, byteArrayOutputStream);
                        return strByteToHex;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            FlyLog.getInstance().m7920d(th);
                            C3391r.m6924a(dataOutputStream, byteArrayOutputStream);
                            return null;
                        } catch (Throwable th3) {
                            C3391r.m6924a(dataOutputStream, byteArrayOutputStream);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    dataOutputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                byteArrayOutputStream = null;
                dataOutputStream = null;
            }
        }
    }

    /* renamed from: cn.fly.commons.a$c */
    public static class c {

        /* renamed from: a */
        private List<String> f4683a;

        /* renamed from: b */
        private List<String> f4684b;

        /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static c m6259a(String str) {
            List<String> listM6260b;
            List<String> listM6260b2;
            if (!TextUtils.isEmpty(str)) {
                try {
                    HashMap mapFromJson = HashonHelper.fromJson(str);
                    Object obj = mapFromJson.get("idfas");
                    if (obj == null) {
                        listM6260b = null;
                    } else if (obj instanceof String) {
                        listM6260b = m6260b((String) obj);
                    } else if (obj instanceof List) {
                        listM6260b = (List) obj;
                    }
                    Object obj2 = mapFromJson.get("oiid");
                    if (obj2 == null) {
                        listM6260b2 = null;
                    } else if (obj2 instanceof String) {
                        listM6260b2 = m6260b((String) obj2);
                    } else if (obj2 instanceof List) {
                        listM6260b2 = (List) obj2;
                    }
                    return new c(listM6260b, listM6260b2);
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
            }
            return null;
        }

        /* renamed from: b */
        public HashMap<String, Object> m6262b() {
            HashMap<String, Object> map = new HashMap<>();
            map.put("idfas", this.f4683a);
            map.put("oiid", this.f4684b);
            return map;
        }

        /* renamed from: c */
        public List<String> m6263c() {
            return this.f4683a;
        }

        /* renamed from: d */
        public List<String> m6264d() {
            return this.f4684b;
        }

        public c(List<String> list, List<String> list2) {
            this.f4683a = list;
            this.f4684b = list2;
        }

        /* renamed from: b */
        private static List<String> m6260b(String str) {
            String[] strArrSplit;
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(",")) != null && strArrSplit.length > 0) {
                return new ArrayList(Arrays.asList(strArrSplit));
            }
            return new ArrayList();
        }

        /* renamed from: a */
        public String m6261a() {
            return HashonHelper.fromHashMap(m6262b());
        }
    }

    /* renamed from: c */
    private String m6227c() {
        return C3397x.m6972b("016Oehcbdgck$b%cjcececjKdciIckehcbdg");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public File m6229d() {
        return ResHelper.getDataCacheFile(FlySDK.getContext(), C3387n.f5115b, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public HashMap<String, Object> m6232e() {
        try {
            return m6212a(C3479DH.SyncMtd.getModelForFly(), ResHelper.readFromFileNoCompress(m6229d()));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return new HashMap<>();
        }
    }

    /* renamed from: b */
    public synchronized String m6236b() {
        String strM6234a;
        Throwable th2;
        try {
            strM6234a = m6234a();
            try {
            } catch (Throwable th3) {
                th2 = th3;
                FlyLog.getInstance().m7920d(th2);
                return strM6234a;
            }
        } catch (Throwable th4) {
            strM6234a = null;
            th2 = th4;
        }
        if (!TextUtils.isEmpty(strM6234a) && !TextUtils.equals("null", strM6234a)) {
            return strM6234a;
        }
        a aVarM6256a = new b().m6256a();
        if (aVarM6256a != null) {
            strM6234a = aVarM6256a.m6242c();
        }
        return strM6234a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m6233f() {
        C3322ae c3322aeM6432b = C3322ae.m6432b();
        String str = C3322ae.f4806a;
        long jM6450b = c3322aeM6432b.m6450b(str, -1L);
        if (jM6450b == -1) {
            C3322ae.m6432b().m6442a(str, System.currentTimeMillis());
            return false;
        }
        if (System.currentTimeMillis() < jM6450b + (((Long) C3327c.m6532a(C3397x.m6972b("0053cbchdi0ci"), 2592000L)).longValue() * 1000)) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public synchronized String m6234a() {
        a aVarM6473k = C3322ae.m6432b().m6473k();
        if (aVarM6473k == null || TextUtils.isEmpty(aVarM6473k.m6242c())) {
            return null;
        }
        return aVarM6473k.m6242c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static byte[] m6226b(String str, HashMap<String, Object> map) {
        String strFromHashMap = HashonHelper.fromHashMap(map);
        try {
            return Data.AES128Encode(str, strFromHashMap);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return strFromHashMap.getBytes();
        }
    }

    /* renamed from: a */
    public void m6235a(final FlyProduct flyProduct, final AbstractC3519d<Void> abstractC3519d) {
        FlyLog.getInstance().m7919d("di init", new Object[0]);
        C3479DH.RequestBuilder dm2 = C3479DH.requester(FlySDK.getContext()).getAdvertisingID().getCarrierStrict(false).getMemoryInfo().getSizeInfo().m7975cx().isRooted().getDeviceType().checkPad().getScreenSize().getDetailNetworkTypeForStatic().getODH().getOD().getAppLastUpdateTime().getMIUIVersionForFly().getInnerAppLanguage().getGrammaticalGender().getDM(false);
        if (((Integer) C3327c.m6532a("ndi", 0)).intValue() == 1) {
            dm2.getLATime(C3397x.m6972b("028k'cb*chckDehdbehGheEceKkfc'eh?hIgjBgec8cb[eJcickOh0dhFh")).getLATime(C3397x.m6972b("035kTcb7chck>ehdbehKheEce+kXefTchbgf4cheh+hPcgeh?ehhNchGdSdiehckdhce(f")).getLATime(C3397x.m6972b("028kJcb8chck(ehdbehVhe,ceRkf$cj;b^dgeh1ehh8ch?d6diehckcbee")).getLATime(C3397x.m6972b("005k;cbEchc")).getLATime(C3397x.m6972b("012kScbFchckFehdbeh;he3ce")).getLATime(C3397x.m6972b("018k;cb>chck_ehdbehFheOce-kRcfehHe,cieh")).getLATime(C3397x.m6972b("045kVcb+chckXehdbehYhe*ceQk:cfeh1eNcieh%kPegQkNeh^ehhGchNdDdiehcgdechCdWdiRe2ciLiLcichYdh%ckdhce9f"));
        }
        dm2.request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.1
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                try {
                    synchronized (C3301a.this.f4666b) {
                        try {
                            String strM6211a = C3301a.this.m6211a(C3379f.f5045a, dHResponse);
                            HashMap mapM6232e = C3301a.this.m6232e();
                            boolean zM6222a = C3301a.this.m6222a((HashMap<String, Object>) mapM6232e, dHResponse);
                            boolean zM6233f = C3301a.this.m6233f();
                            C3301a.this.f4665a = zM6222a || zM6233f;
                            boolean zM6221a = C3301a.this.m6221a((HashMap<String, Object>) mapM6232e, flyProduct, dHResponse);
                            FlyLog.getInstance().m7919d("map: " + mapM6232e + "\nisCh: " + zM6222a + ", isG: " + zM6233f + ", isReg: " + zM6221a, ", udif:" + C3301a.this.f4665a);
                            if (C3301a.this.f4665a) {
                                if (TextUtils.isEmpty(strM6211a)) {
                                    strM6211a = C3379f.f5045a;
                                }
                                C3301a.this.m6216a((HashMap<String, Object>) mapM6232e, strM6211a, dHResponse);
                            }
                            if (zM6222a || zM6221a) {
                                C3301a.this.m6215a((HashMap<String, Object>) mapM6232e);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } finally {
                    abstractC3519d.mo6292a(null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m6211a(String str, C3479DH.DHResponse dHResponse) {
        try {
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
        if (!C3327c.m6562d()) {
            return null;
        }
        a aVarM6473k = C3322ae.m6432b().m6473k();
        if (aVarM6473k != null && !aVarM6473k.m6240a(C3322ae.m6432b().m6450b("key_request_duid_time", 0L)) && !C3319ab.m6391a().m6409d()) {
            return null;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put(C3397x.m6972b("004ifch"), 1);
        map.put(C3397x.m6972b("0052cecjcb?ef"), C3479DH.SyncMtd.getModelForFly());
        map.put(C3397x.m6972b("007CdeZcbhXcjcidb"), C3479DH.SyncMtd.getManufacturerForFly());
        map.put("admt", dHResponse.getAdvertisingID());
        map.put("oamt", C3449c.m7704a(FlySDK.getContext()).m7709d().mo7541ao());
        map.put("btt", Long.valueOf(SystemClock.elapsedRealtime()));
        map.put(C3397x.m6972b("004Qcicbchcb"), C3319ab.m6391a().m6410e());
        map.put("v", C3319ab.m6391a().m6407b());
        map.put(C3397x.m6972b("004i7cfchcb"), C3319ab.m6391a().m6411f());
        map.put(C3397x.m6972b("005*cbcicechcb"), dHResponse.getDM());
        map.put(C3397x.m6972b("008h:cj$iDcgcbciceeh"), C3319ab.m6391a().m6414i());
        if (aVarM6473k == null) {
            map.put(C3397x.m6972b("004Lcbcfchcb"), str);
            map.put("genType", "common");
        } else {
            map.put(C3397x.m6972b("004?cbcfchcb"), aVarM6473k.m6242c());
            map.put("gt", Long.valueOf(aVarM6473k.m6243d()));
            map.put("genType", aVarM6473k.m6244e());
            map.put("expTime", Long.valueOf(aVarM6473k.m6245f()));
            map.put(C3397x.m6972b("002Ndi7i"), aVarM6473k.m6246g());
        }
        HashMap map2 = (HashMap) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd").requestWithoutEncode(true, null, map, C3383j.m6847a().m6855a("dg") + "/v4/dgen", true);
        if (map2 != null) {
            C3322ae.m6432b().m6442a("key_request_duid_time", System.currentTimeMillis());
            String str2 = (String) map2.get(C3397x.m6972b("004Xcicbchcb"));
            if (!TextUtils.isEmpty(str2)) {
                C3319ab.m6391a().m6406a(str2);
            }
            a aVarM6238a = a.m6238a(HashonHelper.fromHashMap(map2));
            if (aVarM6238a != null) {
                C3322ae.m6432b().m6439a(aVarM6238a);
                return aVarM6238a.m6242c();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m6221a(HashMap<String, Object> map, FlyProduct flyProduct, C3479DH.DHResponse dHResponse) {
        if (flyProduct == null) {
            flyProduct = new FlyProduct() { // from class: cn.fly.commons.Authorizer$2
                @Override // cn.fly.commons.FlyProduct
                public String getProductTag() {
                    return C3397x.m6972b("0064dcfggbgbfgdf");
                }

                @Override // cn.fly.commons.FlyProduct
                public int getSdkver() {
                    return FlySDK.SDK_VERSION_CODE;
                }
            };
        }
        boolean z11 = false;
        try {
            HashMap map2 = (HashMap) map.get(C3397x.m6972b("007ciiOdd%dVdecj"));
            if (map2 == null) {
                map2 = new HashMap();
                map.put(C3397x.m6972b("007ciiNdd'dAdecj"), map2);
                z11 = true;
            }
            HashMap map3 = (HashMap) map2.get(C3479DH.SyncMtd.getPackageName());
            String str = map3 != null ? (String) map3.get(flyProduct.getProductTag()) : null;
            String strM6904a = C3390q.m6904a();
            if (str == null || !str.equals(strM6904a)) {
                if (m6217a(flyProduct, map, dHResponse)) {
                    return true;
                }
            }
            return z11;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return z11;
        }
    }

    /* renamed from: a */
    private boolean m6217a(FlyProduct flyProduct, HashMap<String, Object> map, C3479DH.DHResponse dHResponse) throws Throwable {
        if (!C3327c.m6562d()) {
            return false;
        }
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put(C3397x.m6972b("007iRcicjcbcfBbh"), flyProduct.getProductTag());
        a aVarM6473k = C3322ae.m6432b().m6473k();
        String strM6242c = aVarM6473k != null ? aVarM6473k.m6242c() : null;
        String strValueOf = String.valueOf(C3479DH.SyncMtd.getPackageName());
        map2.put(C3397x.m6972b("006ciiXdgTe$db"), C3390q.m6904a());
        map2.put(C3397x.m6972b("0040cbcfchcb"), strM6242c);
        map2.put(C3397x.m6972b("006ciii_dgdi"), strValueOf);
        map2.put(C3397x.m6972b("006cii7cc0eYci"), String.valueOf(C3479DH.SyncMtd.getAppVersion()));
        map2.put(C3397x.m6972b("006$ehcbdgcc[eLci"), String.valueOf(flyProduct.getSdkver()));
        map2.put(C3397x.m6972b("007deh%efcjcidg"), String.valueOf(dHResponse.getDetailNetworkTypeForStatic()));
        String str = C3383j.m6847a().m6855a("dg") + C3397x.m6972b("006k6cbehchdiJd");
        HashMap<String, String> map3 = new HashMap<>();
        map3.put(C3397x.m6972b("013Mdjeh eDcigjddcbIedhMch3hCdb"), C3321ad.m6424e());
        map3.put(C3397x.m6972b("004(cecjchcb"), dHResponse.getODH());
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 10000;
        HashMap mapFromJson = HashonHelper.fromJson(new NetworkHelper().httpPostNew(str, map2, map3, networkTimeOut));
        if (C3397x.m6972b("004h(cicf^e").equals(String.valueOf(mapFromJson.get(C3397x.m6972b("004Wci^eYcf[i"))))) {
            this.f4665a = true;
        }
        if (!BasicPushStatus.SUCCESS_CODE.equals(String.valueOf(mapFromJson.get(C3397x.m6972b("006=ehShchNcfeh"))))) {
            return false;
        }
        HashMap map4 = (HashMap) map.get(C3397x.m6972b("007ciiGddVd4decj"));
        HashMap map5 = (HashMap) map4.get(strValueOf);
        if (map5 == null) {
            map5 = new HashMap();
        }
        map5.put(flyProduct.getProductTag(), C3390q.m6904a());
        map4.put(strValueOf, map5);
        map.put(C3397x.m6972b("007ciiGddYdUdecj"), map4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6216a(HashMap<String, Object> map, String str, C3479DH.DHResponse dHResponse) {
        try {
            if (C3327c.m6562d()) {
                HashMap map2 = (HashMap) map.get(C3397x.m6972b("010Gcb@e^ccchHbe*ddUd'decj"));
                HashMap map3 = new HashMap();
                map3.put(C3397x.m6972b("005h[cjdgWed"), C3323af.m6485a().m6496b());
                for (Map.Entry entry : map2.entrySet()) {
                    map3.put(entry.getKey(), entry.getValue());
                }
                try {
                    map3.put(C3397x.m6972b("007bcLcicichYeEci"), Integer.valueOf(Integer.parseInt(String.valueOf(map3.get(C3397x.m6972b("007bc5cicichQe<ci"))))));
                } catch (Throwable unused) {
                }
                map3.put(C3397x.m6972b("004Bcbcfchcb"), str);
                HashMap<String, Long> memoryInfo = dHResponse.getMemoryInfo();
                HashMap<String, HashMap<String, Long>> sizeInfo = dHResponse.getSizeInfo();
                if (memoryInfo != null) {
                    map3.put(C3397x.m6972b("0030ciSc<ce"), memoryInfo.get(C3397x.m6972b("005h@cjIhcf")));
                }
                if (sizeInfo != null) {
                    HashMap<String, Long> map4 = sizeInfo.get(C3397x.m6972b("006[ehcb.bc cicb"));
                    if (map4 != null) {
                        map3.put(C3397x.m6972b("013(ehcbWbc9cicbdkVh<cjciIc,di:e"), map4.get(C3397x.m6972b("005hLcjZhcf")));
                    }
                    HashMap<String, Long> map5 = sizeInfo.get(C3397x.m6972b("004Gcb%chc"));
                    if (map5 != null) {
                        map3.put(C3397x.m6972b("0110cb1chc:dk3hWcjci%c5di$e"), map5.get(C3397x.m6972b("005hLcjPhcf")));
                    }
                }
                try {
                    String str2 = (String) map3.get("fsuud");
                    if (!TextUtils.isEmpty(str2)) {
                        map3.put("fsuud", HashonHelper.fromJson(str2));
                    }
                } catch (Throwable unused2) {
                }
                map3.put(C3397x.m6972b("006Qcicjceddcedi"), dHResponse.getMIUIVersionForFly());
                String strEncodeToString = Base64.encodeToString(Data.AES128Encode(m6227c(), HashonHelper.fromHashMap(map3)), 2);
                HashMap<String, Object> map6 = new HashMap<>();
                map6.put(NBSSpanMetricUnit.Minute, strEncodeToString);
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 30000;
                networkTimeOut.connectionTimeout = 30000;
                NetworkHelper networkHelper = new NetworkHelper();
                String str3 = C3383j.m6847a().m6855a("dg") + C3397x.m6972b("006k-cbchKdLdecj");
                HashMap<String, String> map7 = new HashMap<>();
                map7.put(C3397x.m6972b("013KdjehFeYcigjddcbAedh ch-hCdb"), C3321ad.m6424e());
                map7.put(C3397x.m6972b("004Kcecjchcb"), C3449c.m7704a(FlySDK.getContext()).m7709d().mo7542ap());
                if (BasicPushStatus.SUCCESS_CODE.equals(String.valueOf(HashonHelper.fromJson(networkHelper.httpPostNew(str3, map6, map7, networkTimeOut)).get(C3397x.m6972b("006[eh,hchQcfeh"))))) {
                    C3322ae.m6432b().m6442a(C3322ae.f4806a, System.currentTimeMillis());
                }
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6215a(final HashMap<String, Object> map) {
        C3395v.m6948a(C3395v.m6947a(C3395v.f5138c), new InterfaceC3394u() { // from class: cn.fly.commons.a.2
            @Override // cn.fly.commons.InterfaceC3394u
            /* renamed from: a */
            public boolean mo6237a(FileLocker fileLocker) throws IOException {
                ResHelper.writeToFileNoCompress(C3301a.this.m6229d(), C3301a.m6226b(C3479DH.SyncMtd.getModelForFly(), map));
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
    public boolean m6222a(HashMap<String, Object> map, C3479DH.DHResponse dHResponse) {
        boolean z11;
        boolean z12;
        int i11;
        boolean z13 = true;
        if (map == null) {
            map = new HashMap<>();
            z11 = true;
        } else {
            z11 = false;
        }
        HashMap map2 = (HashMap) map.get(C3397x.m6972b("010GcbOe,ccch*be>ddYdNdecj"));
        if (map2 == null) {
            map2 = new HashMap();
            map.put(C3397x.m6972b("0107cb:eVccchWbe dd;dJdecj"), map2);
            z11 = true;
        }
        Object obj = map2.get("admt");
        String advertisingID = dHResponse.getAdvertisingID();
        if (advertisingID == null || advertisingID.equals(obj)) {
            z12 = false;
        } else {
            map2.put("admt", advertisingID);
            z12 = true;
        }
        Object obj2 = map2.get(C3397x.m6972b("004-cj:cTchcb"));
        String od2 = dHResponse.getOD();
        if ((obj2 != null || TextUtils.isEmpty(od2)) && (obj2 == null || TextUtils.isEmpty(od2) || String.valueOf(obj2).equals(od2))) {
            i11 = 0;
        } else {
            map2.put(C3397x.m6972b("004'cjZc$chcb"), od2);
            z12 = true;
            i11 = 1;
        }
        Object obj3 = map2.get(C3397x.m6972b("004[cicbchcb"));
        String strM6408c = C3319ab.m6391a().m6408c();
        if ((obj3 == null && !TextUtils.isEmpty(strM6408c)) || (obj3 != null && !TextUtils.isEmpty(strM6408c) && !String.valueOf(obj3).equals(strM6408c))) {
            map2.put(C3397x.m6972b("004=cicbchcb"), strM6408c);
            i11 |= 2;
            z12 = true;
        }
        Object obj4 = map2.get(C3397x.m6972b("005:cbcicechcb"));
        String dm2 = dHResponse.getDM();
        if ((obj4 == null && !TextUtils.isEmpty(dm2)) || (obj4 != null && !TextUtils.isEmpty(dm2) && !String.valueOf(obj4).equals(dm2))) {
            map2.put(C3397x.m6972b("005Rcbcicechcb"), dm2);
            i11 |= 4;
            z12 = true;
        }
        Object obj5 = map2.get(C3397x.m6972b("004iFcfchcb"));
        String strM6411f = C3319ab.m6391a().m6411f();
        if ((obj5 == null && !TextUtils.isEmpty(strM6411f)) || (obj5 != null && !TextUtils.isEmpty(strM6411f) && !String.valueOf(obj5).equals(strM6411f))) {
            map2.put(C3397x.m6972b("004i1cfchcb"), strM6411f);
            i11 |= 8;
            z12 = true;
        }
        Object obj6 = map2.get("v");
        String strM6407b = C3319ab.m6391a().m6407b();
        if ((obj6 == null && !TextUtils.isEmpty(strM6407b)) || (obj6 != null && !TextUtils.isEmpty(strM6407b) && !String.valueOf(obj6).equals(strM6407b))) {
            map2.put("v", strM6407b);
            z12 = true;
        }
        map2.put("cid_modify", Integer.valueOf(i11));
        if (z12) {
            z11 = true;
        }
        Object obj7 = map2.get(C3397x.m6972b("005Icecjcb:ef"));
        String modelForFly = C3479DH.SyncMtd.getModelForFly();
        if (modelForFly != null && !modelForFly.equals(obj7)) {
            map2.put(C3397x.m6972b("005(cecjcb[ef"), modelForFly);
            z11 = true;
        }
        Object obj8 = map2.get(C3397x.m6972b("007Gde[cbhDcjcidb"));
        String manufacturerForFly = C3479DH.SyncMtd.getManufacturerForFly();
        if (manufacturerForFly != null && !manufacturerForFly.equals(obj8)) {
            map2.put(C3397x.m6972b("0073deTcbh>cjcidb"), manufacturerForFly);
            z11 = true;
        }
        Object obj9 = map2.get(C3397x.m6972b("007bcGcicichBe:ci"));
        String carrierStrict = dHResponse.getCarrierStrict(new int[0]);
        if (carrierStrict != null && !carrierStrict.equals(obj9)) {
            map2.put(C3397x.m6972b("007bcAcicich$e:ci"), carrierStrict);
            z11 = true;
        }
        Object obj10 = map2.get(C3397x.m6972b("0061ehdbehcc@e8ci"));
        String oSVersionNameForFly = C3479DH.SyncMtd.getOSVersionNameForFly();
        if (oSVersionNameForFly != null && !oSVersionNameForFly.equals(obj10)) {
            map2.put(C3397x.m6972b("006?ehdbehccAe)ci"), oSVersionNameForFly);
            z11 = true;
        }
        Object obj11 = map2.get(C3397x.m6972b("0021dh9i"));
        boolean zM7969cx = dHResponse.m7969cx();
        if (obj11 == null || !String.valueOf(zM7969cx ? 1 : 0).equals(String.valueOf(obj11))) {
            map2.put(C3397x.m6972b("002AdhPi"), Integer.valueOf(zM7969cx ? 1 : 0));
            z11 = true;
        }
        Object obj12 = map2.get(C3397x.m6972b("007PeeciUecPdg@eVcb"));
        boolean zIsRooted = dHResponse.isRooted();
        map2.put(C3397x.m6972b("007!eeci0ecXdg*eEcb"), Boolean.valueOf(zIsRooted));
        if ((obj12 == null && zIsRooted) || (obj12 != null && !String.valueOf(obj12).equals(String.valueOf(zIsRooted)))) {
            z11 = true;
        }
        String strValueOf = String.valueOf(map2.get("prelangmt"));
        String strValueOf2 = String.valueOf(dHResponse.getInnerAppLanguage());
        if (!TextUtils.equals(strValueOf, strValueOf2)) {
            map2.put("prelangmt", strValueOf2);
            z11 = true;
        }
        Object obj13 = map2.get("gramgendt");
        int grammaticalGender = dHResponse.getGrammaticalGender();
        if (obj13 == null || !TextUtils.equals(String.valueOf(obj13), String.valueOf(grammaticalGender))) {
            map2.put("gramgendt", Integer.valueOf(grammaticalGender));
            z11 = true;
        }
        if (((Integer) C3327c.m6532a("ndi", 0)).intValue() == 1) {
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
                z13 = z11;
            } else {
                map2.put("fsuud", strFromHashMap);
            }
        }
        map2.put(C3397x.m6972b("004ifch"), Integer.valueOf(C3479DH.SyncMtd.getPlatformCode()));
        map2.put(C3397x.m6972b("0106cbNe[ccch3beHebdb8ie"), dHResponse.getDeviceType());
        map2.put(C3397x.m6972b("003icGcb"), Integer.valueOf(dHResponse.checkPad() ? 1 : 0));
        map2.put(C3397x.m6972b("010Eeh;bHci3eed(ehchfcUe"), dHResponse.getScreenSize());
        HashMap<String, Object> mapM6599a = C3331d.m6599a(FlySDK.getContext());
        if (mapM6599a != null && mapM6599a.size() > 0) {
            map2.putAll(mapM6599a);
        }
        return z13;
    }

    /* renamed from: a */
    private static HashMap<String, Object> m6212a(String str, byte[] bArr) throws Throwable {
        return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
    }
}
