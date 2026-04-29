package com.umeng.analytics.pro;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.android.SystemUtils;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.umeng.analytics.pro.br */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30775br {

    /* renamed from: a */
    private static final String f117920a = "ro.build.version.emui";

    /* renamed from: b */
    private static final String f117921b = "hw_sc.build.platform.version";

    /* renamed from: a */
    public static boolean m125272a() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return !TextUtils.isEmpty((String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, "ro.build.flyme.version", ""));
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m125275d() {
        return Build.MANUFACTURER.equalsIgnoreCase(SystemUtils.PRODUCT_HONOR);
    }

    /* renamed from: e */
    public static boolean m125276e() {
        String str = Build.BRAND;
        if (!str.equalsIgnoreCase("huawei") && !str.equalsIgnoreCase("honor") && !str.equalsIgnoreCase("华为")) {
            String strM125271a = m125271a("ro.build.version.emui");
            String strM125271a2 = m125271a(f117921b);
            if (TextUtils.isEmpty(strM125271a) && TextUtils.isEmpty(strM125271a2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public static boolean m125277f() {
        return !TextUtils.isEmpty(m125271a("ro.coolos.version"));
    }

    /* renamed from: g */
    private static boolean m125278g() {
        return !TextUtils.isEmpty(m125271a("ro.build.version.emui"));
    }

    /* renamed from: b */
    public static boolean m125273b() {
        if (m125275d() && !m125278g()) {
            return true;
        }
        return false;
    }

    @Deprecated
    /* renamed from: c */
    public static boolean m125274c() {
        if (m125275d() && m125278g()) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    private static String m125271a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod(C40592d.f148095f, String.class).invoke(null, str);
        } catch (Throwable unused) {
            return "";
        }
    }
}
