package com.huawei.hms.support.log;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.AndroidException;
import com.huawei.hms.base.log.C27277a;
import com.huawei.hms.base.log.C27278b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HMSLog {

    /* renamed from: a */
    private static final C27278b f105070a = new C27278b();

    /* renamed from: e */
    public static void m112534e(String str, String str2) {
        f105070a.m109634a(6, str, str2);
    }

    /* renamed from: d */
    public static void m112531d(String str, String str2) {
        f105070a.m109634a(3, str, str2);
    }

    /* renamed from: e */
    public static void m112535e(String str, String str2, Throwable th2) {
        f105070a.m109639b(6, str, str2, th2);
    }

    /* renamed from: i */
    public static void m112536i(String str, String str2) {
        f105070a.m109634a(4, str, str2);
    }

    public static void init(Context context, int i11, String str) {
        C27278b c27278b = f105070a;
        c27278b.m109635a(context, i11, str);
        c27278b.m109637a(str, "============================================================================\n====== " + m112530a(context) + "\n============================================================================");
    }

    public static boolean isErrorEnable() {
        return f105070a.m109638a(6);
    }

    public static boolean isInfoEnable() {
        return f105070a.m109638a(4);
    }

    public static boolean isWarnEnable() {
        return f105070a.m109638a(5);
    }

    public static void setExtLogger(HMSExtLogger hMSExtLogger, boolean z11) throws IllegalArgumentException {
        if (hMSExtLogger == null) {
            throw new IllegalArgumentException("extLogger is not able to be null");
        }
        C27277a c27277a = new C27277a(hMSExtLogger);
        if (z11) {
            f105070a.m109636a(c27277a);
        } else {
            f105070a.m109633a().mo109629a(c27277a);
        }
    }

    /* renamed from: w */
    public static void m112537w(String str, String str2) {
        f105070a.m109634a(5, str, str2);
    }

    /* renamed from: a */
    private static String m112530a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 16384);
                return "HMS-" + packageInfo.versionName + "(" + packageInfo.versionCode + ")";
            } catch (AndroidException | RuntimeException unused) {
            }
        }
        return "HMS-[unknown-version]";
    }

    /* renamed from: e */
    public static void m112532e(String str, long j11, String str2) {
        f105070a.m109634a(6, str, "[" + j11 + "] " + str2);
    }

    /* renamed from: e */
    public static void m112533e(String str, long j11, String str2, Throwable th2) {
        f105070a.m109639b(6, str, "[" + j11 + "] " + str2, th2);
    }
}
