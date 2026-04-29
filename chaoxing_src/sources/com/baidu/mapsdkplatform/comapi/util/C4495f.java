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
import com.baidu.mapsdkplatform.comjni.util.C4497a;
import com.baidu.mshield.C4498MH;
import com.baidu.mshield.p148x6.EngineImpl;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.baidu.speech.asr.SpeechConstant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import p026c2.C2656b;
import p264l2.C6120a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4495f {

    /* renamed from: C */
    private static String f12506C;

    /* renamed from: F */
    public static String f12509F;

    /* renamed from: c */
    private static String f12512c;

    /* renamed from: d */
    private static String f12513d;

    /* renamed from: e */
    private static String f12514e;

    /* renamed from: f */
    private static String f12515f;

    /* renamed from: g */
    private static String f12516g;

    /* renamed from: h */
    private static String f12517h;

    /* renamed from: i */
    private static int f12518i;

    /* renamed from: j */
    private static int f12519j;

    /* renamed from: k */
    private static int f12520k;

    /* renamed from: l */
    private static int f12521l;

    /* renamed from: m */
    private static int f12522m;

    /* renamed from: n */
    private static int f12523n;

    /* renamed from: o */
    private static String f12524o;

    /* renamed from: t */
    private static String f12529t;

    /* renamed from: u */
    private static String f12530u;

    /* renamed from: x */
    public static Context f12533x;

    /* renamed from: a */
    private static C4497a f12510a = new C4497a();

    /* renamed from: b */
    private static String f12511b = "02";

    /* renamed from: p */
    private static String f12525p = "baidu";

    /* renamed from: q */
    private static String f12526q = "";

    /* renamed from: r */
    private static String f12527r = "";

    /* renamed from: s */
    private static String f12528s = "";

    /* renamed from: v */
    private static String f12531v = "-1";

    /* renamed from: w */
    private static String f12532w = "-1";

    /* renamed from: y */
    public static float f12534y = 1.0f;

    /* renamed from: z */
    private static String f12535z = "";

    /* renamed from: A */
    private static Map<String, String> f12504A = new HashMap();

    /* renamed from: B */
    private static String f12505B = "";

    /* renamed from: D */
    private static boolean f12507D = false;

    /* renamed from: E */
    private static boolean f12508E = false;

    /* renamed from: a */
    public static void m11924a(boolean z9) {
        Context context = f12533x;
        if (context == null) {
            return;
        }
        C4498MH.setAppStatus(context, z9);
    }

    /* renamed from: b */
    public static void m11929b(boolean z9) {
        if (f12508E == z9) {
            return;
        }
        f12508E = z9;
        Context context = f12533x;
        if (context == null) {
            return;
        }
        C4498MH.setAgreePolicy(context, z9);
        if (!f12507D && z9) {
            m11946p();
            f12507D = true;
        }
        m11952v();
    }

    /* renamed from: c */
    private static void m11931c(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            String apiVersion = VersionInfo.getApiVersion();
            f12517h = apiVersion;
            if (apiVersion != null && !apiVersion.equals("")) {
                f12517h = f12517h.replace('_', '.');
            }
            f12518i = packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            f12517h = "1.0.0";
            f12518i = 1;
        }
    }

    /* renamed from: d */
    private static void m11933d(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        if (defaultDisplay != null) {
            f12519j = defaultDisplay.getWidth();
            f12520k = defaultDisplay.getHeight();
            defaultDisplay.getMetrics(displayMetrics);
        }
        f12534y = displayMetrics.density;
        f12521l = (int) displayMetrics.xdpi;
        f12522m = (int) displayMetrics.ydpi;
        int i9 = displayMetrics.densityDpi;
        f12523n = i9;
        if (i9 == 0) {
            f12523n = 160;
        }
    }

    /* renamed from: e */
    public static void m11935e(Context context) {
        f12533x = context;
    }

    /* renamed from: t */
    public static void m11950t() {
        f12509F = null;
    }

    /* renamed from: e */
    public static String m11934e() {
        return f12529t;
    }

    /* renamed from: f */
    public static String m11936f() {
        return f12524o;
    }

    /* renamed from: g */
    public static String m11937g() {
        return f12512c;
    }

    /* renamed from: h */
    public static String m11938h() {
        if (f12504A == null) {
            return null;
        }
        if (TextUtils.isEmpty(f12535z)) {
            f12504A.put("cuid", AppMD5.encodeUrlParamsValue(m11930c()));
        }
        f12504A.put("zid", m11945o());
        long time = new Date().getTime() + (r0.getSeconds() * 1000);
        f12504A.put("ctm", AppMD5.encodeUrlParamsValue(String.format("%f", Double.valueOf((time / 1000) + ((time % 1000) / 1000.0d)))));
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : f12504A.entrySet()) {
            sb.append("&");
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
        }
        return sb.toString();
    }

    /* renamed from: i */
    public static String m11939i() {
        return f12505B;
    }

    /* renamed from: j */
    public static String m11940j() {
        return f12514e;
    }

    /* renamed from: k */
    public static String m11941k() {
        return f12513d;
    }

    /* renamed from: l */
    public static int m11942l() {
        return f12519j;
    }

    /* renamed from: m */
    public static int m11943m() {
        return f12520k;
    }

    /* renamed from: n */
    public static String m11944n() {
        return f12517h;
    }

    /* renamed from: o */
    private static String m11945o() {
        String strGzfi;
        Context context = f12533x;
        if (context == null || (strGzfi = C4498MH.gzfi(context, null, 3041, null, null)) == null || strGzfi.length() <= 0) {
            return "";
        }
        if (!strGzfi.equals(f12506C)) {
            f12506C = strGzfi;
            SysUpdateObservable.getInstance().updateZid(f12506C);
        }
        return strGzfi;
    }

    /* renamed from: p */
    private static boolean m11946p() {
        if (f12533x == null) {
            return false;
        }
        HashMap map = new HashMap();
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.arrayValue();
        byte[] bArrM11926a = m11926a(f12533x);
        if (bArrM11926a != null) {
            for (byte b2 : bArrM11926a) {
                jsonBuilder.value((int) b2);
            }
        }
        jsonBuilder.endArrayValue();
        map.put("cuid", f12535z);
        map.put("p", f12533x.getPackageName());
        map.put("s", jsonBuilder.getJson());
        map.put("arv", f12515f);
        map.put("arl", f12516g);
        map.put("mod", f12513d);
        map.put("ws", f12524o);
        if (Initializer.getCommonInfo() != null) {
            map.put(EngineImpl.KEY_OAID, Initializer.getCommonInfo().getOAID());
        }
        C4498MH.init(f12533x, map);
        return true;
    }

    /* renamed from: q */
    private static void m11947q() {
        f12524o = "0";
    }

    /* renamed from: r */
    public static String m11948r() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        jsonBuilder.putStringValue("cpu", f12526q);
        jsonBuilder.putStringValue("resid", f12511b);
        jsonBuilder.putStringValue("channel", f12525p);
        jsonBuilder.putStringValue("glr", f12527r);
        jsonBuilder.putStringValue("glv", f12528s);
        jsonBuilder.putStringValue("mb", m11941k());
        jsonBuilder.putStringValue(C6120a.f18908q, m11944n());
        jsonBuilder.putStringValue("os", m11940j());
        jsonBuilder.key("dpi_x").value(m11932d());
        jsonBuilder.key("dpi_y").value(m11932d());
        jsonBuilder.putStringValue(C2656b.f2123k, f12524o);
        jsonBuilder.putStringValue("cuid", f12535z);
        jsonBuilder.putStringValue("zid", m11945o());
        if (f12533x == null) {
            f12533x = JNIInitializer.getCachedContext();
        }
        Context context = f12533x;
        if (context != null) {
            jsonBuilder.putStringValue("pcn", context.getPackageName());
        }
        jsonBuilder.key("screen_x").value(m11942l());
        jsonBuilder.key("screen_y").value(m11943m());
        jsonBuilder.endObject();
        String json = jsonBuilder.getJson();
        f12505B = json;
        return json;
    }

    /* renamed from: s */
    public static void m11949s() {
        C4497a c4497a = f12510a;
        if (c4497a != null) {
            c4497a.m11959b();
        }
    }

    /* renamed from: v */
    public static void m11952v() {
        f12504A.put(C2656b.f2123k, AppMD5.encodeUrlParamsValue(m11936f()));
        f12504A.put(SpeechConstant.APP_ID, AppMD5.encodeUrlParamsValue(f12531v));
        f12504A.put("bduid", "");
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        if (Initializer.isAgreePrivacyMode()) {
            f12514e = "Android" + Build.VERSION.SDK;
            f12515f = Build.VERSION.RELEASE;
            f12513d = Build.MODEL;
            f12516g = String.valueOf(Build.VERSION.SDK_INT);
        } else {
            f12514e = "Android";
            f12515f = "";
            f12513d = "";
            f12516g = "";
        }
        HashMap map = new HashMap();
        map.put("arv", f12515f);
        map.put("arl", f12516g);
        map.put("mod", f12513d);
        map.put("ws", f12524o);
        if (f12507D) {
            m11925a((HashMap<String, String>) map);
        }
        jsonBuilder.putStringValue("cpu", f12526q);
        jsonBuilder.putStringValue("resid", f12511b);
        jsonBuilder.putStringValue("channel", f12525p);
        jsonBuilder.putStringValue("glr", f12527r);
        jsonBuilder.putStringValue("glv", f12528s);
        jsonBuilder.putStringValue("mb", m11941k());
        jsonBuilder.putStringValue(C6120a.f18908q, m11944n());
        jsonBuilder.putStringValue("os", m11940j());
        jsonBuilder.key("dpi_x").value(m11932d());
        jsonBuilder.key("dpi_y").value(m11932d());
        jsonBuilder.putStringValue(C2656b.f2123k, f12524o);
        jsonBuilder.putStringValue("cuid", f12535z);
        Context context = f12533x;
        if (context != null) {
            jsonBuilder.putStringValue("pcn", context.getPackageName());
        }
        jsonBuilder.key("screen_x").value(m11942l());
        jsonBuilder.key("screen_y").value(m11943m());
        jsonBuilder.putStringValue(SpeechConstant.APP_ID, f12531v);
        jsonBuilder.putStringValue("duid", f12532w);
        jsonBuilder.putStringValue("zid", m11945o());
        if (!TextUtils.isEmpty(f12509F)) {
            jsonBuilder.putStringValue("token", f12509F);
        }
        jsonBuilder.endObject();
        SysUpdateObservable.getInstance().updatePhoneInfo(jsonBuilder.getJson());
    }

    /* renamed from: a */
    public static String m11921a() {
        return f12509F;
    }

    /* renamed from: u */
    public static void m11951u() {
        m11949s();
    }

    /* renamed from: a */
    public static byte[] m11926a(Context context) {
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
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return null;
    }

    /* renamed from: b */
    public static void m11928b(Context context) throws PackageManager.NameNotFoundException {
        f12533x = context;
        if (context.getFilesDir() != null) {
            f12529t = context.getFilesDir().getAbsolutePath();
        }
        if (context.getCacheDir() != null) {
            f12530u = context.getCacheDir().getAbsolutePath();
        }
        C4498MH.setAgreePolicy(f12533x, f12508E);
        if (Initializer.isAgreePrivacyMode()) {
            f12514e = "Android" + Build.VERSION.SDK;
            f12515f = Build.VERSION.RELEASE;
            f12513d = Build.MODEL;
            f12516g = String.valueOf(Build.VERSION.SDK_INT);
            if (!f12507D) {
                m11946p();
                f12507D = true;
            }
        } else {
            f12514e = "Android";
            f12515f = "";
            f12513d = "";
            f12516g = "";
        }
        f12512c = context.getPackageName();
        m11931c(context);
        m11933d(context);
        m11947q();
        f12504A.put("zid", m11945o());
        f12504A.put("resid", AppMD5.encodeUrlParamsValue(f12511b));
        f12504A.put("channel", AppMD5.encodeUrlParamsValue(m11927b()));
        f12504A.put("mb", AppMD5.encodeUrlParamsValue(m11941k()));
        f12504A.put(C6120a.f18908q, AppMD5.encodeUrlParamsValue(m11944n()));
        f12504A.put("os", AppMD5.encodeUrlParamsValue(m11940j()));
        f12504A.put("dpi", AppMD5.encodeUrlParamsValue(String.format("%d,%d", Integer.valueOf(m11932d()), Integer.valueOf(m11932d()))));
        if (!TextUtils.isEmpty(f12535z)) {
            f12504A.put("cuid", AppMD5.encodeUrlParamsValue(f12535z));
        }
        Context context2 = f12533x;
        if (context2 != null) {
            f12504A.put("pcn", AppMD5.encodeUrlParamsValue(context2.getPackageName()));
        }
        f12504A.put("screen", AppMD5.encodeUrlParamsValue(String.format("%d,%d", Integer.valueOf(m11942l()), Integer.valueOf(m11943m()))));
        C4497a c4497a = f12510a;
        if (c4497a != null) {
            c4497a.m11958a();
        }
    }

    /* renamed from: c */
    public static String m11930c() {
        String cuid;
        try {
            cuid = LBSAuthManager.getInstance(f12533x).getCUID();
            if (!TextUtils.isEmpty(cuid) && !cuid.equals(f12535z)) {
                f12535z = cuid;
                if (f12504A != null) {
                    f12504A.put("cuid", AppMD5.encodeUrlParamsValue(m11930c()));
                }
                SysUpdateObservable.getInstance().updateCuid(f12535z);
                HashMap map = new HashMap();
                map.put("cuid", f12535z);
                C4498MH.m11961ud(f12533x, map);
            }
        } catch (Exception unused) {
            cuid = "";
        }
        return cuid == null ? "" : cuid;
    }

    /* renamed from: d */
    public static int m11932d() {
        return f12523n;
    }

    /* renamed from: a */
    private static boolean m11925a(HashMap<String, String> map) {
        Context context = f12533x;
        if (context == null) {
            return false;
        }
        C4498MH.m11961ud(context, map);
        return true;
    }

    /* renamed from: a */
    public static void m11922a(String str) {
        f12524o = str;
        m11952v();
    }

    /* renamed from: a */
    public static void m11923a(String str, String str2) {
        f12531v = str2;
        f12532w = str;
        m11952v();
    }

    /* renamed from: b */
    public static String m11927b() {
        return f12525p;
    }
}
