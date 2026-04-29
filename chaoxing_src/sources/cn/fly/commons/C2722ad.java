package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.p031cc.C2748a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import com.mob.commons.MOBLINK;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.commons.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2722ad {

    /* renamed from: b */
    private static Callable<Map<String, Object>> f2849b;

    /* renamed from: c */
    private static int f2850c;

    /* renamed from: a */
    public static final String[] f2848a = {C2787m.m3318a("008<gnhmhfilikgnhnke"), C2787m.m3318a("006+gnjegngnhnke"), C2787m.m3318a("0074jeijhlhggggike"), C2787m.m3318a("007,jeijhlingmgnhm"), C2787m.m3318a("009?gnikgfimikilggiekn"), "FLYVERIFY"};

    /* renamed from: d */
    private static AtomicBoolean f2851d = new AtomicBoolean(false);

    /* renamed from: e */
    private static AtomicBoolean f2852e = new AtomicBoolean(false);

    /* renamed from: f */
    private static final HashMap<String, FlyProduct> f2853f = new HashMap<>();

    /* renamed from: a */
    public static void m2833a() {
        if (C2719aa.m2790b()) {
            m2843j();
            C2721ac.f2838a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.ad.1
                /* renamed from: a */
                public void m2845a() {
                    FlyLog.getInstance().d("init sks start", new Object[0]);
                    C2722ad.m2835b();
                    FlyLog.getInstance().d("init sks over", new Object[0]);
                }
            });
        }
    }

    /* renamed from: b */
    public static ArrayList<FlyProduct> m2835b() {
        ArrayList<FlyProduct> arrayList;
        HashMap<String, FlyProduct> map = f2853f;
        synchronized (map) {
            try {
                if (C2719aa.m2790b() && C2719aa.m2797h() && f2851d.compareAndSet(false, true)) {
                    map.putAll(m2844k());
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
    public static Callable<Map<String, Object>> m2836c() {
        return f2849b;
    }

    /* renamed from: d */
    public static int m2837d() {
        return f2850c;
    }

    /* renamed from: e */
    public static synchronized String m2838e() {
        return m2832a(m2835b(), 0);
    }

    /* renamed from: f */
    public static synchronized String m2839f() {
        return m2832a(m2835b(), 1);
    }

    /* renamed from: g */
    public static synchronized String m2840g() {
        return m2832a(m2835b(), 2);
    }

    /* renamed from: h */
    public static synchronized String m2841h() {
        return m2832a(m2835b(), 3);
    }

    /* renamed from: i */
    public static synchronized String m2842i() {
        return m2832a(m2835b(), 4);
    }

    /* renamed from: k */
    private static HashMap<String, FlyProduct> m2844k() {
        Class<?> cls;
        HashMap<String, FlyProduct> map = new HashMap<>();
        for (Object obj : C2790p.f3173a) {
            try {
                cls = obj instanceof String ? Class.forName(String.valueOf(obj).trim()) : (Class) obj;
            } catch (Throwable unused) {
                FlyLog.getInstance().d("[INI]ini sks [" + obj + "] f", new Object[0]);
            }
            if (!FlyProduct.class.isAssignableFrom(cls) || FlyProduct.class.equals(cls)) {
                cls.newInstance();
            } else {
                FlyProduct flyProduct = (FlyProduct) cls.newInstance();
                String productTag = flyProduct.getProductTag();
                FlyLog.getInstance().d("[INI]ini sks [" + productTag + "] s", new Object[0]);
                String[] strArr = f2848a;
                int length = strArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    String str = strArr[i2];
                    if (str.equals(productTag)) {
                        map.put(str, flyProduct);
                        break;
                    }
                    i2++;
                }
                if (C2787m.m3318a("007>jeijhlingmgnhm").equals(productTag)) {
                    if (flyProduct instanceof Callable) {
                        f2850c = 2;
                        f2849b = (Callable) flyProduct;
                    } else {
                        f2850c = 1;
                    }
                }
            }
        }
        return map;
    }

    /* renamed from: j */
    private static void m2843j() {
        if (C2719aa.m2797h() && f2852e.compareAndSet(false, true)) {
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
    public static void m2834a(FlyProduct flyProduct) {
        HashMap<String, FlyProduct> map = f2853f;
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
    private static synchronized String m2832a(final ArrayList<FlyProduct> arrayList, final int i2) {
        final String[] strArr;
        try {
            strArr = new String[]{""};
            DH.RequestBuilder carrierStrict = DH.requester(FlySDK.getContext()).getMIUIVersionForFly().getDetailNetworkTypeForStatic().getCarrierStrict(false);
            if (C2719aa.m2790b() && i2 != 3 && i2 != 4) {
                carrierStrict.getDeviceKey();
            } else {
                carrierStrict.getDeviceKeyFromCache(true);
            }
            carrierStrict.request(new DH.DHResponder() { // from class: cn.fly.commons.ad.2
                public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                    String str;
                    String str2;
                    int i3;
                    String str3 = "";
                    String strEncode = TextUtils.isEmpty(DH.SyncMtd.getPackageName()) ? "" : URLEncoder.encode(DH.SyncMtd.getPackageName(), "utf-8");
                    String strEncode2 = TextUtils.isEmpty(DH.SyncMtd.getAppVersionName()) ? "" : URLEncoder.encode(DH.SyncMtd.getAppVersionName(), "utf-8");
                    String strEncode3 = TextUtils.isEmpty(DH.SyncMtd.getManufacturerForFly()) ? "" : URLEncoder.encode(DH.SyncMtd.getManufacturerForFly(), "utf-8");
                    String strEncode4 = TextUtils.isEmpty(DH.SyncMtd.getModelForFly()) ? "" : URLEncoder.encode(DH.SyncMtd.getModelForFly(), "utf-8");
                    String strEncode5 = TextUtils.isEmpty(dHResponse.getMIUIVersionForFly()) ? "" : URLEncoder.encode(dHResponse.getMIUIVersionForFly(), "utf-8");
                    String strEncode6 = TextUtils.isEmpty(DH.SyncMtd.getOSVersionNameForFly()) ? "" : URLEncoder.encode(DH.SyncMtd.getOSVersionNameForFly(), "utf-8");
                    HashMap<String, Object> mapM3340b = C2789o.m3335a().m3340b();
                    String str4 = C2787m.m3318a("004:hfinin=n") + strEncode + ";" + strEncode2;
                    String str5 = C2787m.m3318a("012ZgnkngnHnHhfEgNfeflfmfkfeli") + DH.SyncMtd.getOSVersionIntForFly() + ";" + strEncode6;
                    int i4 = 0;
                    String str6 = C2787m.m3318a("004Jgnhngg4n") + ((!C2719aa.m2790b() || (i3 = i2) == 3 || i3 == 4) ? dHResponse.getDeviceKeyFromCache(new int[0]) : dHResponse.getDeviceKey());
                    String str7 = C2787m.m3318a("003_iejeGn") + strEncode3 + ";" + strEncode4;
                    if (!TextUtils.isEmpty(strEncode5)) {
                        str7 = str7 + ";" + strEncode5;
                    }
                    String str8 = C2787m.m3318a("003!giik$n") + dHResponse.getDetailNetworkTypeForStatic() + ";" + dHResponse.getCarrierStrict(new int[0]);
                    String str9 = C2787m.m3318a("005Ehg,fg5gl n") + Locale.getDefault().toString().replace(C2787m.m3318a("002'jmfl"), "-");
                    String str10 = C2787m.m3318a("004SgfhgimCn") + FlySDK.SDK_VERSION_CODE;
                    String strM3318a = C2787m.m3318a("004Bgnhnke0n");
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        while (i4 < size) {
                            try {
                                FlyProduct flyProduct = (FlyProduct) arrayList.get(i4);
                                if (i4 != 0) {
                                    str2 = str3;
                                    try {
                                        strM3318a = strM3318a + ",";
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    str2 = str3;
                                }
                                strM3318a = strM3318a + flyProduct.getProductTag() + ";" + flyProduct.getSdkver() + ";" + mapM3340b.get(flyProduct.getProductTag());
                            } catch (Throwable unused2) {
                                str2 = str3;
                            }
                            i4++;
                            str3 = str2;
                        }
                    }
                    String str11 = str3;
                    String str12 = "DC/" + C2722ad.m2831a(i2);
                    String timezone = DH.SyncMtd.getTimezone();
                    if (TextUtils.isEmpty(timezone)) {
                        str = str11;
                    } else {
                        str = C2787m.m3318a("003[heklfj") + timezone;
                    }
                    String strM2916c = C2724af.m2904a().m2916c();
                    String str13 = "TID/";
                    if (!TextUtils.isEmpty(strM2916c)) {
                        str13 = "TID/" + strM2916c;
                    }
                    int iM3070a = C2748a.m3070a();
                    String str14 = "SVM/" + iM3070a;
                    if (cn.fly.tools.b.d.c()) {
                        if (!C2787m.m3318a("004'gnhnke9n").equals(strM3318a)) {
                            strM3318a = strM3318a + ",";
                        }
                        strM3318a = strM3318a + "CS;" + iM3070a;
                    }
                    String strM2818a = i2 == 3 ? C2720ab.m2804a().m2818a(true) : C2720ab.m2804a().m2818a(false);
                    String str15 = "RD/";
                    if (!TextUtils.isEmpty(strM2818a)) {
                        str15 = "RD/" + strM2818a;
                    }
                    strArr[0] = str4 + " " + str5 + " " + str6 + " " + str7 + " " + str8 + " " + str9 + " " + str10 + " " + strM3318a + " " + str12 + " " + str + " " + str13 + " " + str14 + " " + str15;
                }
            });
        } catch (Throwable th) {
            throw th;
        }
        return strArr[0];
    }

    /* renamed from: a */
    public static String m2831a(int i2) {
        String str;
        if (CSCenter.getInstance().isCusControllerNotNull()) {
            str = "13";
        } else {
            str = "11";
        }
        if (i2 == 1) {
            return "[DC]";
        }
        if (i2 == 2) {
            return "[DC2]";
        }
        return i2 == 4 ? "15" : str;
    }
}
