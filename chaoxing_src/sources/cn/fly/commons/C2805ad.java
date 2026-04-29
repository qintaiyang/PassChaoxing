package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.p046cc.C2831a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p053b.C2934d;
import cn.fly.tools.utils.AbstractRunnableC3008i;
import cn.fly.tools.utils.C2963DH;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.mob.commons.MOBLINK;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import p284n2.C6273f;

/* renamed from: cn.fly.commons.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2805ad {

    /* renamed from: b */
    private static Callable<Map<String, Object>> f3091b;

    /* renamed from: c */
    private static int f3092c;

    /* renamed from: a */
    public static final String[] f3090a = {C2870m.m3590a("008<gnhmhfilikgnhnke"), C2870m.m3590a("006+gnjegngnhnke"), C2870m.m3590a("0074jeijhlhggggike"), C2870m.m3590a("007,jeijhlingmgnhm"), C2870m.m3590a("009?gnikgfimikilggiekn"), "FLYVERIFY"};

    /* renamed from: d */
    private static AtomicBoolean f3093d = new AtomicBoolean(false);

    /* renamed from: e */
    private static AtomicBoolean f3094e = new AtomicBoolean(false);

    /* renamed from: f */
    private static final HashMap<String, FlyProduct> f3095f = new HashMap<>();

    /* renamed from: a */
    public static void m3128a() {
        if (C2802aa.m3087b()) {
            m3138j();
            C2804ac.f3080a.execute(new AbstractRunnableC3008i() { // from class: cn.fly.commons.ad.1
                @Override // cn.fly.tools.utils.AbstractRunnableC3008i
                /* renamed from: a */
                public void mo2871a() {
                    FlyLog.getInstance().m4628d("init sks start", new Object[0]);
                    C2805ad.m3130b();
                    FlyLog.getInstance().m4628d("init sks over", new Object[0]);
                }
            });
        }
    }

    /* renamed from: b */
    public static ArrayList<FlyProduct> m3130b() {
        ArrayList<FlyProduct> arrayList;
        HashMap<String, FlyProduct> map = f3095f;
        synchronized (map) {
            try {
                if (C2802aa.m3087b() && C2802aa.m3094h() && f3093d.compareAndSet(false, true)) {
                    map.putAll(m3139k());
                }
                arrayList = new ArrayList<>();
                arrayList.addAll(map.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static Callable<Map<String, Object>> m3131c() {
        return f3091b;
    }

    /* renamed from: d */
    public static int m3132d() {
        return f3092c;
    }

    /* renamed from: e */
    public static synchronized String m3133e() {
        return m3127a(m3130b(), 0);
    }

    /* renamed from: f */
    public static synchronized String m3134f() {
        return m3127a(m3130b(), 1);
    }

    /* renamed from: g */
    public static synchronized String m3135g() {
        return m3127a(m3130b(), 2);
    }

    /* renamed from: h */
    public static synchronized String m3136h() {
        return m3127a(m3130b(), 3);
    }

    /* renamed from: i */
    public static synchronized String m3137i() {
        return m3127a(m3130b(), 4);
    }

    /* renamed from: k */
    private static HashMap<String, FlyProduct> m3139k() {
        Class<?> cls;
        HashMap<String, FlyProduct> map = new HashMap<>();
        for (Object obj : C2873p.f3415a) {
            try {
                cls = obj instanceof String ? Class.forName(String.valueOf(obj).trim()) : (Class) obj;
            } catch (Throwable unused) {
                FlyLog.getInstance().m4628d("[INI]ini sks [" + obj + "] f", new Object[0]);
            }
            if (!FlyProduct.class.isAssignableFrom(cls) || FlyProduct.class.equals(cls)) {
                cls.newInstance();
            } else {
                FlyProduct flyProduct = (FlyProduct) cls.newInstance();
                String productTag = flyProduct.getProductTag();
                FlyLog.getInstance().m4628d("[INI]ini sks [" + productTag + "] s", new Object[0]);
                String[] strArr = f3090a;
                int length = strArr.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        break;
                    }
                    String str = strArr[i9];
                    if (str.equals(productTag)) {
                        map.put(str, flyProduct);
                        break;
                    }
                    i9++;
                }
                if (C2870m.m3590a("007>jeijhlingmgnhm").equals(productTag)) {
                    if (flyProduct instanceof Callable) {
                        f3092c = 2;
                        f3091b = (Callable) flyProduct;
                    } else {
                        f3092c = 1;
                    }
                }
            }
        }
        return map;
    }

    /* renamed from: j */
    private static void m3138j() {
        if (C2802aa.m3094h() && f3094e.compareAndSet(false, true)) {
            try {
                MOBLINK moblink = new MOBLINK();
                if (moblink instanceof FlyProduct) {
                    moblink.getProductTag();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m3129a(FlyProduct flyProduct) {
        HashMap<String, FlyProduct> map = f3095f;
        synchronized (map) {
            if (flyProduct != null) {
                try {
                    if (!map.containsKey(flyProduct.getProductTag())) {
                        map.put(flyProduct.getProductTag(), flyProduct);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: a */
    private static synchronized String m3127a(final ArrayList<FlyProduct> arrayList, final int i9) {
        final String[] strArr;
        try {
            strArr = new String[]{""};
            C2963DH.RequestBuilder carrierStrict = C2963DH.requester(FlySDK.getContext()).getMIUIVersionForFly().getDetailNetworkTypeForStatic().getCarrierStrict(false);
            if (C2802aa.m3087b() && i9 != 3 && i9 != 4) {
                carrierStrict.getDeviceKey();
            } else {
                carrierStrict.getDeviceKeyFromCache(true);
            }
            carrierStrict.request(new C2963DH.DHResponder() { // from class: cn.fly.commons.ad.2
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) throws Throwable {
                    String str;
                    String str2;
                    int i10;
                    String str3 = "";
                    String strEncode = TextUtils.isEmpty(C2963DH.SyncMtd.getPackageName()) ? "" : URLEncoder.encode(C2963DH.SyncMtd.getPackageName(), "utf-8");
                    String strEncode2 = TextUtils.isEmpty(C2963DH.SyncMtd.getAppVersionName()) ? "" : URLEncoder.encode(C2963DH.SyncMtd.getAppVersionName(), "utf-8");
                    String strEncode3 = TextUtils.isEmpty(C2963DH.SyncMtd.getManufacturerForFly()) ? "" : URLEncoder.encode(C2963DH.SyncMtd.getManufacturerForFly(), "utf-8");
                    String strEncode4 = TextUtils.isEmpty(C2963DH.SyncMtd.getModelForFly()) ? "" : URLEncoder.encode(C2963DH.SyncMtd.getModelForFly(), "utf-8");
                    String strEncode5 = TextUtils.isEmpty(dHResponse.getMIUIVersionForFly()) ? "" : URLEncoder.encode(dHResponse.getMIUIVersionForFly(), "utf-8");
                    String strEncode6 = TextUtils.isEmpty(C2963DH.SyncMtd.getOSVersionNameForFly()) ? "" : URLEncoder.encode(C2963DH.SyncMtd.getOSVersionNameForFly(), "utf-8");
                    HashMap<String, Object> mapM3612b = C2872o.m3607a().m3612b();
                    String str4 = C2870m.m3590a("004:hfinin=n") + strEncode + C6273f.f19308b + strEncode2;
                    String str5 = C2870m.m3590a("012ZgnkngnHnHhfEgNfeflfmfkfeli") + C2963DH.SyncMtd.getOSVersionIntForFly() + C6273f.f19308b + strEncode6;
                    int i11 = 0;
                    String str6 = C2870m.m3590a("004Jgnhngg4n") + ((!C2802aa.m3087b() || (i10 = i9) == 3 || i10 == 4) ? dHResponse.getDeviceKeyFromCache(new int[0]) : dHResponse.getDeviceKey());
                    String str7 = C2870m.m3590a("003_iejeGn") + strEncode3 + C6273f.f19308b + strEncode4;
                    if (!TextUtils.isEmpty(strEncode5)) {
                        str7 = str7 + C6273f.f19308b + strEncode5;
                    }
                    String str8 = C2870m.m3590a("003!giik$n") + dHResponse.getDetailNetworkTypeForStatic() + C6273f.f19308b + dHResponse.getCarrierStrict(new int[0]);
                    String str9 = C2870m.m3590a("005Ehg,fg5gl n") + Locale.getDefault().toString().replace(C2870m.m3590a("002'jmfl"), "-");
                    String str10 = C2870m.m3590a("004SgfhgimCn") + FlySDK.SDK_VERSION_CODE;
                    String strM3590a = C2870m.m3590a("004Bgnhnke0n");
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        while (i11 < size) {
                            try {
                                FlyProduct flyProduct = (FlyProduct) arrayList.get(i11);
                                if (i11 != 0) {
                                    str2 = str3;
                                    try {
                                        strM3590a = strM3590a + ",";
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    str2 = str3;
                                }
                                strM3590a = strM3590a + flyProduct.getProductTag() + C6273f.f19308b + flyProduct.getSdkver() + C6273f.f19308b + mapM3612b.get(flyProduct.getProductTag());
                            } catch (Throwable unused2) {
                                str2 = str3;
                            }
                            i11++;
                            str3 = str2;
                        }
                    }
                    String str11 = str3;
                    String str12 = "DC/" + C2805ad.m3126a(i9);
                    String timezone = C2963DH.SyncMtd.getTimezone();
                    if (TextUtils.isEmpty(timezone)) {
                        str = str11;
                    } else {
                        str = C2870m.m3590a("003[heklfj") + timezone;
                    }
                    String strM3206c = C2807af.m3194a().m3206c();
                    String str13 = "TID/";
                    if (!TextUtils.isEmpty(strM3206c)) {
                        str13 = "TID/" + strM3206c;
                    }
                    int iM3349a = C2831a.m3349a();
                    String str14 = "SVM/" + iM3349a;
                    if (C2934d.m4439c()) {
                        if (!C2870m.m3590a("004'gnhnke9n").equals(strM3590a)) {
                            strM3590a = strM3590a + ",";
                        }
                        strM3590a = strM3590a + "CS;" + iM3349a;
                    }
                    String strM3114a = i9 == 3 ? C2803ab.m3100a().m3114a(true) : C2803ab.m3100a().m3114a(false);
                    String str15 = "RD/";
                    if (!TextUtils.isEmpty(strM3114a)) {
                        str15 = "RD/" + strM3114a;
                    }
                    strArr[0] = str4 + " " + str5 + " " + str6 + " " + str7 + " " + str8 + " " + str9 + " " + str10 + " " + strM3590a + " " + str12 + " " + str + " " + str13 + " " + str14 + " " + str15;
                }
            });
        } catch (Throwable th) {
            throw th;
        }
        return strArr[0];
    }

    /* renamed from: a */
    public static String m3126a(int i9) {
        String str;
        if (CSCenter.getInstance().isCusControllerNotNull()) {
            str = AiChannelData.channel_ppt;
        } else {
            str = "11";
        }
        if (i9 == 1) {
            return "[DC]";
        }
        if (i9 == 2) {
            return "[DC2]";
        }
        return i9 == 4 ? "15" : str;
    }
}
