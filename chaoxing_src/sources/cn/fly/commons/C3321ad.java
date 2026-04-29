package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.p079cc.C3347a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p086b.C3450d;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import cn.fly.tools.utils.C3479DH;
import com.mob.commons.MOBLINK;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.commons.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3321ad {

    /* renamed from: b */
    private static Callable<Map<String, Object>> f4798b;

    /* renamed from: c */
    private static int f4799c;

    /* renamed from: a */
    public static final String[] f4797a = {C3386m.m6881a("008<gnhmhfilikgnhnke"), C3386m.m6881a("006+gnjegngnhnke"), C3386m.m6881a("0074jeijhlhggggike"), C3386m.m6881a("007,jeijhlingmgnhm"), C3386m.m6881a("009?gnikgfimikilggiekn"), "FLYVERIFY"};

    /* renamed from: d */
    private static AtomicBoolean f4800d = new AtomicBoolean(false);

    /* renamed from: e */
    private static AtomicBoolean f4801e = new AtomicBoolean(false);

    /* renamed from: f */
    private static final HashMap<String, FlyProduct> f4802f = new HashMap<>();

    /* renamed from: a */
    public static void m6419a() {
        if (C3318aa.m6378b()) {
            m6429j();
            C3320ac.f4787a.execute(new AbstractRunnableC3524i() { // from class: cn.fly.commons.ad.1
                @Override // cn.fly.tools.utils.AbstractRunnableC3524i
                /* renamed from: a */
                public void mo6162a() {
                    FlyLog.getInstance().m7919d("init sks start", new Object[0]);
                    C3321ad.m6421b();
                    FlyLog.getInstance().m7919d("init sks over", new Object[0]);
                }
            });
        }
    }

    /* renamed from: b */
    public static ArrayList<FlyProduct> m6421b() {
        ArrayList<FlyProduct> arrayList;
        HashMap<String, FlyProduct> map = f4802f;
        synchronized (map) {
            try {
                if (C3318aa.m6378b() && C3318aa.m6385h() && f4800d.compareAndSet(false, true)) {
                    map.putAll(m6430k());
                }
                arrayList = new ArrayList<>();
                arrayList.addAll(map.values());
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static Callable<Map<String, Object>> m6422c() {
        return f4798b;
    }

    /* renamed from: d */
    public static int m6423d() {
        return f4799c;
    }

    /* renamed from: e */
    public static synchronized String m6424e() {
        return m6418a(m6421b(), 0);
    }

    /* renamed from: f */
    public static synchronized String m6425f() {
        return m6418a(m6421b(), 1);
    }

    /* renamed from: g */
    public static synchronized String m6426g() {
        return m6418a(m6421b(), 2);
    }

    /* renamed from: h */
    public static synchronized String m6427h() {
        return m6418a(m6421b(), 3);
    }

    /* renamed from: i */
    public static synchronized String m6428i() {
        return m6418a(m6421b(), 4);
    }

    /* renamed from: k */
    private static HashMap<String, FlyProduct> m6430k() {
        Class<?> cls;
        HashMap<String, FlyProduct> map = new HashMap<>();
        for (Object obj : C3389p.f5122a) {
            try {
                cls = obj instanceof String ? Class.forName(String.valueOf(obj).trim()) : (Class) obj;
            } catch (Throwable unused) {
                FlyLog.getInstance().m7919d("[INI]ini sks [" + obj + "] f", new Object[0]);
            }
            if (!FlyProduct.class.isAssignableFrom(cls) || FlyProduct.class.equals(cls)) {
                cls.newInstance();
            } else {
                FlyProduct flyProduct = (FlyProduct) cls.newInstance();
                String productTag = flyProduct.getProductTag();
                FlyLog.getInstance().m7919d("[INI]ini sks [" + productTag + "] s", new Object[0]);
                String[] strArr = f4797a;
                int length = strArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    String str = strArr[i11];
                    if (str.equals(productTag)) {
                        map.put(str, flyProduct);
                        break;
                    }
                    i11++;
                }
                if (C3386m.m6881a("007>jeijhlingmgnhm").equals(productTag)) {
                    if (flyProduct instanceof Callable) {
                        f4799c = 2;
                        f4798b = (Callable) flyProduct;
                    } else {
                        f4799c = 1;
                    }
                }
            }
        }
        return map;
    }

    /* renamed from: j */
    private static void m6429j() {
        if (C3318aa.m6385h() && f4801e.compareAndSet(false, true)) {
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
    public static void m6420a(FlyProduct flyProduct) {
        HashMap<String, FlyProduct> map = f4802f;
        synchronized (map) {
            if (flyProduct != null) {
                try {
                    if (!map.containsKey(flyProduct.getProductTag())) {
                        map.put(flyProduct.getProductTag(), flyProduct);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: a */
    private static synchronized String m6418a(final ArrayList<FlyProduct> arrayList, final int i11) {
        final String[] strArr;
        try {
            strArr = new String[]{""};
            C3479DH.RequestBuilder carrierStrict = C3479DH.requester(FlySDK.getContext()).getMIUIVersionForFly().getDetailNetworkTypeForStatic().getCarrierStrict(false);
            if (C3318aa.m6378b() && i11 != 3 && i11 != 4) {
                carrierStrict.getDeviceKey();
            } else {
                carrierStrict.getDeviceKeyFromCache(true);
            }
            carrierStrict.request(new C3479DH.DHResponder() { // from class: cn.fly.commons.ad.2
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) throws Throwable {
                    String str;
                    String str2;
                    int i12;
                    String str3 = "";
                    String strEncode = TextUtils.isEmpty(C3479DH.SyncMtd.getPackageName()) ? "" : URLEncoder.encode(C3479DH.SyncMtd.getPackageName(), "utf-8");
                    String strEncode2 = TextUtils.isEmpty(C3479DH.SyncMtd.getAppVersionName()) ? "" : URLEncoder.encode(C3479DH.SyncMtd.getAppVersionName(), "utf-8");
                    String strEncode3 = TextUtils.isEmpty(C3479DH.SyncMtd.getManufacturerForFly()) ? "" : URLEncoder.encode(C3479DH.SyncMtd.getManufacturerForFly(), "utf-8");
                    String strEncode4 = TextUtils.isEmpty(C3479DH.SyncMtd.getModelForFly()) ? "" : URLEncoder.encode(C3479DH.SyncMtd.getModelForFly(), "utf-8");
                    String strEncode5 = TextUtils.isEmpty(dHResponse.getMIUIVersionForFly()) ? "" : URLEncoder.encode(dHResponse.getMIUIVersionForFly(), "utf-8");
                    String strEncode6 = TextUtils.isEmpty(C3479DH.SyncMtd.getOSVersionNameForFly()) ? "" : URLEncoder.encode(C3479DH.SyncMtd.getOSVersionNameForFly(), "utf-8");
                    HashMap<String, Object> mapM6903b = C3388o.m6898a().m6903b();
                    String str4 = C3386m.m6881a("004:hfinin=n") + strEncode + ";" + strEncode2;
                    String str5 = C3386m.m6881a("012ZgnkngnHnHhfEgNfeflfmfkfeli") + C3479DH.SyncMtd.getOSVersionIntForFly() + ";" + strEncode6;
                    int i13 = 0;
                    String str6 = C3386m.m6881a("004Jgnhngg4n") + ((!C3318aa.m6378b() || (i12 = i11) == 3 || i12 == 4) ? dHResponse.getDeviceKeyFromCache(new int[0]) : dHResponse.getDeviceKey());
                    String str7 = C3386m.m6881a("003_iejeGn") + strEncode3 + ";" + strEncode4;
                    if (!TextUtils.isEmpty(strEncode5)) {
                        str7 = str7 + ";" + strEncode5;
                    }
                    String str8 = C3386m.m6881a("003!giik$n") + dHResponse.getDetailNetworkTypeForStatic() + ";" + dHResponse.getCarrierStrict(new int[0]);
                    String str9 = C3386m.m6881a("005Ehg,fg5gl n") + Locale.getDefault().toString().replace(C3386m.m6881a("002'jmfl"), Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    String str10 = C3386m.m6881a("004SgfhgimCn") + FlySDK.SDK_VERSION_CODE;
                    String strM6881a = C3386m.m6881a("004Bgnhnke0n");
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        while (i13 < size) {
                            try {
                                FlyProduct flyProduct = (FlyProduct) arrayList.get(i13);
                                if (i13 != 0) {
                                    str2 = str3;
                                    try {
                                        strM6881a = strM6881a + ",";
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    str2 = str3;
                                }
                                strM6881a = strM6881a + flyProduct.getProductTag() + ";" + flyProduct.getSdkver() + ";" + mapM6903b.get(flyProduct.getProductTag());
                            } catch (Throwable unused2) {
                                str2 = str3;
                            }
                            i13++;
                            str3 = str2;
                        }
                    }
                    String str11 = str3;
                    String str12 = "DC/" + C3321ad.m6417a(i11);
                    String timezone = C3479DH.SyncMtd.getTimezone();
                    if (TextUtils.isEmpty(timezone)) {
                        str = str11;
                    } else {
                        str = C3386m.m6881a("003[heklfj") + timezone;
                    }
                    String strM6497c = C3323af.m6485a().m6497c();
                    String str13 = "TID/";
                    if (!TextUtils.isEmpty(strM6497c)) {
                        str13 = "TID/" + strM6497c;
                    }
                    int iM6640a = C3347a.m6640a();
                    String str14 = "SVM/" + iM6640a;
                    if (C3450d.m7730c()) {
                        if (!C3386m.m6881a("004'gnhnke9n").equals(strM6881a)) {
                            strM6881a = strM6881a + ",";
                        }
                        strM6881a = strM6881a + "CS;" + iM6640a;
                    }
                    String strM6405a = i11 == 3 ? C3319ab.m6391a().m6405a(true) : C3319ab.m6391a().m6405a(false);
                    String str15 = "RD/";
                    if (!TextUtils.isEmpty(strM6405a)) {
                        str15 = "RD/" + strM6405a;
                    }
                    strArr[0] = str4 + " " + str5 + " " + str6 + " " + str7 + " " + str8 + " " + str9 + " " + str10 + " " + strM6881a + " " + str12 + " " + str + " " + str13 + " " + str14 + " " + str15;
                }
            });
        } catch (Throwable th2) {
            throw th2;
        }
        return strArr[0];
    }

    /* renamed from: a */
    public static String m6417a(int i11) {
        String str;
        if (CSCenter.getInstance().isCusControllerNotNull()) {
            str = "13";
        } else {
            str = "11";
        }
        if (i11 == 1) {
            return "[DC]";
        }
        if (i11 == 2) {
            return "[DC2]";
        }
        return i11 == 4 ? "15" : str;
    }
}
