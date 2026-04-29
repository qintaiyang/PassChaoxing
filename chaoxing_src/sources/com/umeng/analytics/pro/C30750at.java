package com.umeng.analytics.pro;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.android.SystemUtils;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.at */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30750at {

    /* renamed from: a */
    private static String f117785a = "";

    /* renamed from: b */
    private static String f117786b = "";

    /* renamed from: c */
    private static final String f117787c = "hw_sc.build.platform.version";

    /* renamed from: d */
    private static final String f117788d = "ro.build.version.emui";

    /* renamed from: e */
    private static final String f117789e = "ro.build.version.magic";

    /* renamed from: f */
    private static final String f117790f = "ro.miui.ui.version.name";

    /* renamed from: g */
    private static final String f117791g = "ro.build.version.opporom";

    /* renamed from: h */
    private static final String f117792h = "ro.vivo.os.name";

    /* renamed from: i */
    private static final String f117793i = "ro.vivo.os.version";

    /* renamed from: j */
    private static final String f117794j = "ro.build.version.oplusrom";

    /* renamed from: k */
    private static final String f117795k = "ro.rom.version";

    /* renamed from: a */
    private static boolean m125184a() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m125185b(String str) {
        if (TextUtils.isEmpty(f117785a)) {
            m125188e(str);
        }
        return f117786b;
    }

    /* renamed from: d */
    private static String m125187d(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod(C40592d.f148095f, String.class).invoke(cls, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c2, code lost:
    
        if (r5.equals("XIAOMI") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00da, code lost:
    
        if (r5.equals("REALME") != false) goto L46;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m125188e(String str) {
        try {
            String strM125186c = m125186c(str);
            switch (strM125186c.hashCode()) {
                case -1881642058:
                    break;
                case -1706170181:
                    break;
                case -602397472:
                    if (strM125186c.equals("ONEPLUS")) {
                        f117785a = "HydrogenOS";
                        String strM125187d = m125187d(f117795k);
                        if (TextUtils.isEmpty(strM125187d)) {
                            f117785a = "ColorOS";
                            strM125187d = m125187d(f117794j);
                        }
                        f117786b = strM125187d;
                        break;
                    }
                    f117785a = "Android";
                    f117786b = Build.VERSION.RELEASE;
                    break;
                case 2432928:
                    if (strM125186c.equals("OPPO")) {
                        f117785a = "ColorOS";
                        f117786b = m125187d("ro.build.version.opporom");
                        break;
                    }
                    f117785a = "Android";
                    f117786b = Build.VERSION.RELEASE;
                    break;
                case 2634924:
                    if (strM125186c.equals("VIVO")) {
                        f117785a = "Funtouch";
                        f117786b = m125187d("ro.vivo.os.version");
                        break;
                    }
                    f117785a = "Android";
                    f117786b = Build.VERSION.RELEASE;
                    break;
                case 68924490:
                    if (strM125186c.equals(SystemUtils.PRODUCT_HONOR)) {
                        if (!TextUtils.isEmpty(m125187d("ro.build.version.magic"))) {
                            f117785a = "MagicUI";
                            f117786b = m125187d("ro.build.version.magic");
                            break;
                        } else {
                            f117785a = "EMUI";
                            f117786b = m125187d("ro.build.version.emui");
                            break;
                        }
                    }
                    f117785a = "Android";
                    f117786b = Build.VERSION.RELEASE;
                    break;
                case 77852109:
                    if (strM125186c.equals("REDMI")) {
                        f117785a = "MIUI";
                        f117786b = m125187d("ro.miui.ui.version.name");
                        break;
                    }
                    f117785a = "Android";
                    f117786b = Build.VERSION.RELEASE;
                    break;
                case 2141820391:
                    if (strM125186c.equals("HUAWEI")) {
                        if (!m125184a()) {
                            f117785a = "EMUI";
                            f117786b = m125187d("ro.build.version.emui");
                            break;
                        } else {
                            f117786b = m125187d(f117787c);
                            f117785a = "HarmonyOS";
                            break;
                        }
                    }
                    f117785a = "Android";
                    f117786b = Build.VERSION.RELEASE;
                    break;
                default:
                    f117785a = "Android";
                    f117786b = Build.VERSION.RELEASE;
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public static String m125186c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replaceAll(" ", "").toUpperCase();
    }

    /* renamed from: a */
    public static String m125183a(String str) {
        if (TextUtils.isEmpty(f117785a)) {
            m125188e(str);
        }
        return f117785a;
    }
}
