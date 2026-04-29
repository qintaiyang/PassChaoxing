package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.VersionInfo;
import com.baidu.mapsdkplatform.comapi.Initializer;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.mapsdkplatform.comjni.util.C5023a;
import com.baidu.mshield.C5024MH;
import com.baidu.mshield.p181x6.EngineImpl;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.umeng.analytics.pro.C30777bt;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import p056c2.C3087b;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5021f {

    /* renamed from: C */
    private static String f14233C;

    /* renamed from: F */
    public static String f14236F;

    /* renamed from: c */
    private static String f14239c;

    /* renamed from: d */
    private static String f14240d;

    /* renamed from: e */
    private static String f14241e;

    /* renamed from: f */
    private static String f14242f;

    /* renamed from: g */
    private static String f14243g;

    /* renamed from: h */
    private static String f14244h;

    /* renamed from: i */
    private static int f14245i;

    /* renamed from: j */
    private static int f14246j;

    /* renamed from: k */
    private static int f14247k;

    /* renamed from: l */
    private static int f14248l;

    /* renamed from: m */
    private static int f14249m;

    /* renamed from: n */
    private static int f14250n;

    /* renamed from: o */
    private static String f14251o;

    /* renamed from: t */
    private static String f14256t;

    /* renamed from: u */
    private static String f14257u;

    /* renamed from: x */
    public static Context f14260x;

    /* renamed from: a */
    private static C5023a f14237a = new C5023a();

    /* renamed from: b */
    private static String f14238b = "02";

    /* renamed from: p */
    private static String f14252p = "baidu";

    /* renamed from: q */
    private static String f14253q = "";

    /* renamed from: r */
    private static String f14254r = "";

    /* renamed from: s */
    private static String f14255s = "";

    /* renamed from: v */
    private static String f14258v = "-1";

    /* renamed from: w */
    private static String f14259w = "-1";

    /* renamed from: y */
    public static float f14261y = 1.0f;

    /* renamed from: z */
    private static String f14262z = "";

    /* renamed from: A */
    private static Map<String, String> f14231A = new HashMap();

    /* renamed from: B */
    private static String f14232B = "";

    /* renamed from: D */
    private static boolean f14234D = false;

    /* renamed from: E */
    private static boolean f14235E = false;

    /* renamed from: a */
    public static void m15205a(boolean z11) {
        Context context = f14260x;
        if (context == null) {
            return;
        }
        C5024MH.setAppStatus(context, z11);
    }

    /* renamed from: b */
    public static void m15210b(boolean z11) {
        if (f14235E == z11) {
            return;
        }
        f14235E = z11;
        Context context = f14260x;
        if (context == null) {
            return;
        }
        C5024MH.setAgreePolicy(context, z11);
        if (!f14234D && z11) {
            m15227p();
            f14234D = true;
        }
        m15233v();
    }

    /* renamed from: c */
    private static void m15212c(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            String apiVersion = VersionInfo.getApiVersion();
            f14244h = apiVersion;
            if (apiVersion != null && !apiVersion.equals("")) {
                f14244h = f14244h.replace('_', '.');
            }
            f14245i = packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            f14244h = "1.0.0";
            f14245i = 1;
        }
    }

    /* renamed from: d */
    private static void m15214d(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        if (defaultDisplay != null) {
            f14246j = defaultDisplay.getWidth();
            f14247k = defaultDisplay.getHeight();
            defaultDisplay.getMetrics(displayMetrics);
        }
        f14261y = displayMetrics.density;
        f14248l = (int) displayMetrics.xdpi;
        f14249m = (int) displayMetrics.ydpi;
        int i11 = displayMetrics.densityDpi;
        f14250n = i11;
        if (i11 == 0) {
            f14250n = 160;
        }
    }

    /* renamed from: e */
    public static void m15216e(Context context) {
        f14260x = context;
    }

    /* renamed from: t */
    public static void m15231t() {
        f14236F = null;
    }

    /* renamed from: e */
    public static String m15215e() {
        return f14256t;
    }

    /* renamed from: f */
    public static String m15217f() {
        return f14251o;
    }

    /* renamed from: g */
    public static String m15218g() {
        return f14239c;
    }

    /* renamed from: h */
    public static String m15219h() {
        if (f14231A == null) {
            return null;
        }
        if (TextUtils.isEmpty(f14262z)) {
            f14231A.put("cuid", AppMD5.encodeUrlParamsValue(m15211c()));
        }
        f14231A.put(C30777bt.f117988al, m15226o());
        long time = new Date().getTime() + (r0.getSeconds() * 1000);
        f14231A.put("ctm", AppMD5.encodeUrlParamsValue(String.format("%f", Double.valueOf((time / 1000) + ((time % 1000) / 1000.0d)))));
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : f14231A.entrySet()) {
            sb2.append("&");
            sb2.append(entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
        }
        return sb2.toString();
    }

    /* renamed from: i */
    public static String m15220i() {
        return f14232B;
    }

    /* renamed from: j */
    public static String m15221j() {
        return f14241e;
    }

    /* renamed from: k */
    public static String m15222k() {
        return f14240d;
    }

    /* renamed from: l */
    public static int m15223l() {
        return f14246j;
    }

    /* renamed from: m */
    public static int m15224m() {
        return f14247k;
    }

    /* renamed from: n */
    public static String m15225n() {
        return f14244h;
    }

    /* renamed from: o */
    private static String m15226o() {
        String strGzfi;
        Context context = f14260x;
        if (context == null || (strGzfi = C5024MH.gzfi(context, null, 3041, null, null)) == null || strGzfi.length() <= 0) {
            return "";
        }
        if (!strGzfi.equals(f14233C)) {
            f14233C = strGzfi;
            SysUpdateObservable.getInstance().updateZid(f14233C);
        }
        return strGzfi;
    }

    /* renamed from: p */
    private static boolean m15227p() {
        if (f14260x == null) {
            return false;
        }
        HashMap map = new HashMap();
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.arrayValue();
        byte[] bArrM15207a = m15207a(f14260x);
        if (bArrM15207a != null) {
            for (byte b11 : bArrM15207a) {
                jsonBuilder.value((int) b11);
            }
        }
        jsonBuilder.endArrayValue();
        map.put("cuid", f14262z);
        map.put("p", f14260x.getPackageName());
        map.put("s", jsonBuilder.getJson());
        map.put("arv", f14242f);
        map.put("arl", f14243g);
        map.put("mod", f14240d);
        map.put("ws", f14251o);
        if (Initializer.getCommonInfo() != null) {
            map.put(EngineImpl.KEY_OAID, Initializer.getCommonInfo().getOAID());
        }
        C5024MH.init(f14260x, map);
        return true;
    }

    /* renamed from: q */
    private static void m15228q() {
        f14251o = "0";
    }

    /* renamed from: r */
    public static String m15229r() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        jsonBuilder.putStringValue(C30777bt.f118049w, f14253q);
        jsonBuilder.putStringValue("resid", f14238b);
        jsonBuilder.putStringValue("channel", f14252p);
        jsonBuilder.putStringValue("glr", f14254r);
        jsonBuilder.putStringValue("glv", f14255s);
        jsonBuilder.putStringValue("mb", m15222k());
        jsonBuilder.putStringValue(C37307a.f137772q, m15225n());
        jsonBuilder.putStringValue("os", m15221j());
        jsonBuilder.key("dpi_x").value(m15213d());
        jsonBuilder.key("dpi_y").value(m15213d());
        jsonBuilder.putStringValue(C3087b.f3580k, f14251o);
        jsonBuilder.putStringValue("cuid", f14262z);
        jsonBuilder.putStringValue(C30777bt.f117988al, m15226o());
        if (f14260x == null) {
            f14260x = JNIInitializer.getCachedContext();
        }
        Context context = f14260x;
        if (context != null) {
            jsonBuilder.putStringValue("pcn", context.getPackageName());
        }
        jsonBuilder.key("screen_x").value(m15223l());
        jsonBuilder.key("screen_y").value(m15224m());
        jsonBuilder.endObject();
        String json = jsonBuilder.getJson();
        f14232B = json;
        return json;
    }

    /* renamed from: s */
    public static void m15230s() {
        C5023a c5023a = f14237a;
        if (c5023a != null) {
            c5023a.m15240b();
        }
    }

    /* renamed from: v */
    public static void m15233v() {
        f14231A.put(C3087b.f3580k, AppMD5.encodeUrlParamsValue(m15217f()));
        f14231A.put("appid", AppMD5.encodeUrlParamsValue(f14258v));
        f14231A.put("bduid", "");
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        if (Initializer.isAgreePrivacyMode()) {
            f14241e = "Android" + Build.VERSION.SDK;
            f14242f = Build.VERSION.RELEASE;
            f14240d = Build.MODEL;
            f14243g = String.valueOf(Build.VERSION.SDK_INT);
        } else {
            f14241e = "Android";
            f14242f = "";
            f14240d = "";
            f14243g = "";
        }
        HashMap map = new HashMap();
        map.put("arv", f14242f);
        map.put("arl", f14243g);
        map.put("mod", f14240d);
        map.put("ws", f14251o);
        if (f14234D) {
            m15206a((HashMap<String, String>) map);
        }
        jsonBuilder.putStringValue(C30777bt.f118049w, f14253q);
        jsonBuilder.putStringValue("resid", f14238b);
        jsonBuilder.putStringValue("channel", f14252p);
        jsonBuilder.putStringValue("glr", f14254r);
        jsonBuilder.putStringValue("glv", f14255s);
        jsonBuilder.putStringValue("mb", m15222k());
        jsonBuilder.putStringValue(C37307a.f137772q, m15225n());
        jsonBuilder.putStringValue("os", m15221j());
        jsonBuilder.key("dpi_x").value(m15213d());
        jsonBuilder.key("dpi_y").value(m15213d());
        jsonBuilder.putStringValue(C3087b.f3580k, f14251o);
        jsonBuilder.putStringValue("cuid", f14262z);
        Context context = f14260x;
        if (context != null) {
            jsonBuilder.putStringValue("pcn", context.getPackageName());
        }
        jsonBuilder.key("screen_x").value(m15223l());
        jsonBuilder.key("screen_y").value(m15224m());
        jsonBuilder.putStringValue("appid", f14258v);
        jsonBuilder.putStringValue("duid", f14259w);
        jsonBuilder.putStringValue(C30777bt.f117988al, m15226o());
        if (!TextUtils.isEmpty(f14236F)) {
            jsonBuilder.putStringValue("token", f14236F);
        }
        jsonBuilder.endObject();
        SysUpdateObservable.getInstance().updatePhoneInfo(jsonBuilder.getJson());
    }

    /* renamed from: a */
    public static String m15202a() {
        return f14236F;
    }

    /* renamed from: u */
    public static void m15232u() {
        m15230s();
    }

    /* renamed from: a */
    public static byte[] m15207a(Context context) {
        Signature[] apkContentsSigners;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                if (signingInfo == null) {
                    return null;
                }
                apkContentsSigners = signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo.getSigningCertificateHistory();
            } else {
                apkContentsSigners = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            }
            if (apkContentsSigners != null && apkContentsSigners.length > 0) {
                return apkContentsSigners[0].toByteArray();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: b */
    public static void m15209b(Context context) throws PackageManager.NameNotFoundException {
        f14260x = context;
        if (context.getFilesDir() != null) {
            f14256t = context.getFilesDir().getAbsolutePath();
        }
        if (context.getCacheDir() != null) {
            f14257u = context.getCacheDir().getAbsolutePath();
        }
        C5024MH.setAgreePolicy(f14260x, f14235E);
        if (Initializer.isAgreePrivacyMode()) {
            f14241e = "Android" + Build.VERSION.SDK;
            f14242f = Build.VERSION.RELEASE;
            f14240d = Build.MODEL;
            f14243g = String.valueOf(Build.VERSION.SDK_INT);
            if (!f14234D) {
                m15227p();
                f14234D = true;
            }
        } else {
            f14241e = "Android";
            f14242f = "";
            f14240d = "";
            f14243g = "";
        }
        f14239c = context.getPackageName();
        m15212c(context);
        m15214d(context);
        m15228q();
        f14231A.put(C30777bt.f117988al, m15226o());
        f14231A.put("resid", AppMD5.encodeUrlParamsValue(f14238b));
        f14231A.put("channel", AppMD5.encodeUrlParamsValue(m15208b()));
        f14231A.put("mb", AppMD5.encodeUrlParamsValue(m15222k()));
        f14231A.put(C37307a.f137772q, AppMD5.encodeUrlParamsValue(m15225n()));
        f14231A.put("os", AppMD5.encodeUrlParamsValue(m15221j()));
        f14231A.put("dpi", AppMD5.encodeUrlParamsValue(String.format("%d,%d", Integer.valueOf(m15213d()), Integer.valueOf(m15213d()))));
        if (!TextUtils.isEmpty(f14262z)) {
            f14231A.put("cuid", AppMD5.encodeUrlParamsValue(f14262z));
        }
        Context context2 = f14260x;
        if (context2 != null) {
            f14231A.put("pcn", AppMD5.encodeUrlParamsValue(context2.getPackageName()));
        }
        f14231A.put("screen", AppMD5.encodeUrlParamsValue(String.format("%d,%d", Integer.valueOf(m15223l()), Integer.valueOf(m15224m()))));
        C5023a c5023a = f14237a;
        if (c5023a != null) {
            c5023a.m15239a();
        }
    }

    /* renamed from: c */
    public static String m15211c() {
        String cuid;
        try {
            cuid = LBSAuthManager.getInstance(f14260x).getCUID();
            if (!TextUtils.isEmpty(cuid) && !cuid.equals(f14262z)) {
                f14262z = cuid;
                if (f14231A != null) {
                    f14231A.put("cuid", AppMD5.encodeUrlParamsValue(m15211c()));
                }
                SysUpdateObservable.getInstance().updateCuid(f14262z);
                HashMap map = new HashMap();
                map.put("cuid", f14262z);
                C5024MH.m15242ud(f14260x, map);
            }
        } catch (Exception unused) {
            cuid = "";
        }
        return cuid == null ? "" : cuid;
    }

    /* renamed from: d */
    public static int m15213d() {
        return f14250n;
    }

    /* renamed from: a */
    private static boolean m15206a(HashMap<String, String> map) {
        Context context = f14260x;
        if (context == null) {
            return false;
        }
        C5024MH.m15242ud(context, map);
        return true;
    }

    /* renamed from: a */
    public static void m15203a(String str) {
        f14251o = str;
        m15233v();
    }

    /* renamed from: a */
    public static void m15204a(String str, String str2) {
        f14258v = str2;
        f14259w = str;
        m15233v();
    }

    /* renamed from: b */
    public static String m15208b() {
        return f14252p;
    }
}
