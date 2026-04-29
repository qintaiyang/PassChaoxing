package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.android.SystemUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32106r {

    /* renamed from: a */
    private static Context f123818a;

    /* renamed from: a */
    private static String f123819a;

    /* renamed from: a */
    public static void m130599a(Context context) {
        f123818a = context.getApplicationContext();
    }

    /* renamed from: b */
    public static boolean m130603b() {
        try {
            return m130597a(null, "miui.os.Build").getField("IS_GLOBAL_BUILD").getBoolean(Boolean.FALSE);
        } catch (ClassNotFoundException unused) {
            AbstractC31818b.m128241d("miui.os.Build ClassNotFound");
            return false;
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
            return false;
        }
    }

    /* renamed from: a */
    public static Context m130596a() {
        return f123818a;
    }

    /* renamed from: c */
    private static String m130604c() {
        String strM130594a = C32105q.m130594a("ro.build.version.opporom", "");
        if (!TextUtils.isEmpty(strM130594a) && !strM130594a.startsWith("ColorOS_")) {
            f123819a = "ColorOS_" + strM130594a;
        }
        return f123819a;
    }

    /* renamed from: d */
    private static String m130605d() {
        String strM130594a = C32105q.m130594a("ro.vivo.os.version", "");
        if (!TextUtils.isEmpty(strM130594a) && !strM130594a.startsWith("FuntouchOS_")) {
            f123819a = "FuntouchOS_" + strM130594a;
        }
        return f123819a;
    }

    /* renamed from: a */
    public static int m130595a() {
        try {
            Class<?> clsM130597a = m130597a(null, "miui.os.Build");
            if (clsM130597a.getField("IS_STABLE_VERSION").getBoolean(null)) {
                return 3;
            }
            return clsM130597a.getField("IS_DEVELOPMENT_VERSION").getBoolean(null) ? 2 : 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: b */
    private static String m130602b() {
        String strM130594a = C32105q.m130594a("ro.build.version.emui", "");
        f123819a = strM130594a;
        return strM130594a;
    }

    /* renamed from: a */
    public static boolean m130601a(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m130600a() {
        return TextUtils.equals((String) C31891aw.m128705a("android.os.SystemProperties", C40592d.f148095f, "sys.boot_completed"), "1");
    }

    /* renamed from: a */
    public static synchronized String m130598a() {
        try {
            String str = f123819a;
            if (str != null) {
                return str;
            }
            String strValueOf = Build.VERSION.INCREMENTAL;
            if (m130595a() <= 0) {
                String strM130602b = m130602b();
                if (TextUtils.isEmpty(strM130602b)) {
                    strM130602b = m130604c();
                    if (TextUtils.isEmpty(strM130602b)) {
                        strM130602b = m130605d();
                        if (TextUtils.isEmpty(strM130602b)) {
                            strValueOf = String.valueOf(C32105q.m130594a(SystemUtils.PRODUCT_BRAND, "Android") + "_" + strValueOf);
                        }
                    }
                    strValueOf = strM130602b;
                } else {
                    strValueOf = strM130602b;
                }
            }
            f123819a = strValueOf;
            return strValueOf;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public static Class<?> m130597a(Context context, String str) throws ClassNotFoundException {
        if (str != null && str.trim().length() != 0) {
            boolean z11 = context != null;
            if (z11 && Build.VERSION.SDK_INT >= 29) {
                try {
                    return context.getClassLoader().loadClass(str);
                } catch (Throwable unused) {
                }
            }
            try {
                return Class.forName(str);
            } catch (Throwable th2) {
                AbstractC31818b.m128227a(String.format("loadClass fail hasContext= %s, errMsg = %s", Boolean.valueOf(z11), th2.getLocalizedMessage()));
                throw new ClassNotFoundException("loadClass fail ", th2);
            }
        }
        throw new ClassNotFoundException("class is empty");
    }
}
