package com.huawei.hms.hatool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.lang.reflect.InvocationTargetException;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27444o {
    /* renamed from: a */
    private static Object m110345a(Class cls, String str, Class[] clsArr, Object[] objArr) throws a {
        String str2;
        if (cls == null) {
            throw new a("class is null in invokeStaticFun");
        }
        if (clsArr == null) {
            if (objArr != null) {
                throw new a("paramsType is null, but params is not null");
            }
        } else {
            if (objArr == null) {
                throw new a("paramsType or params should be same");
            }
            if (clsArr.length != objArr.length) {
                throw new a("paramsType len:" + clsArr.length + " should equal params.len:" + objArr.length);
            }
        }
        try {
        } catch (NoSuchMethodException unused) {
            C27460v.m110479f("hmsSdk", "invokeStaticFun(): cls.getMethod(),No Such Method !");
        }
        try {
            return cls.getMethod(str, clsArr).invoke(null, objArr);
        } catch (IllegalAccessException unused2) {
            str2 = "invokeStaticFun(): method invoke Exception!";
            C27460v.m110479f("hmsSdk", str2);
            return null;
        } catch (IllegalArgumentException unused3) {
            str2 = "invokeStaticFun(): Illegal Argument!";
            C27460v.m110479f("hmsSdk", str2);
            return null;
        } catch (InvocationTargetException unused4) {
            str2 = "invokeStaticFun(): Invocation Target Exception!";
            C27460v.m110479f("hmsSdk", str2);
            return null;
        }
    }

    /* renamed from: b */
    public static String m110351b() {
        String strM110350a = m110350a("com.huawei.android.os.SystemPropertiesEx", "ro.huawei.build.display.id", "");
        C27460v.m110474c("hmsSdk", "SystemPropertiesEx: get rom_ver: " + strM110350a);
        if (!TextUtils.isEmpty(strM110350a)) {
            return strM110350a;
        }
        String str = Build.DISPLAY;
        C27460v.m110474c("hmsSdk", "SystemProperties: get rom_ver: " + str);
        return str;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hatool.o$a */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* renamed from: a */
    private static Object m110346a(String str, String str2, Class[] clsArr, Object[] objArr) {
        String str3;
        try {
            return m110345a(Class.forName(str), str2, clsArr, objArr);
        } catch (a unused) {
            str3 = "invokeStaticFun(): Static function call Exception ";
            C27460v.m110479f("hmsSdk", str3);
            return null;
        } catch (ClassNotFoundException unused2) {
            str3 = "invokeStaticFun() Not found class!";
            C27460v.m110479f("hmsSdk", str3);
            return null;
        }
    }

    /* renamed from: b */
    public static String m110352b(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && (obj = bundle.get("CHANNEL")) != null) {
                String string = obj.toString();
                return string.length() > 256 ? "Unknown" : string;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            C27460v.m110479f("hmsSdk", "getChannel(): The packageName is not correct!");
        }
        return "Unknown";
    }

    /* renamed from: c */
    public static String m110353c(Context context) {
        return context == null ? "" : context.getPackageName();
    }

    /* renamed from: d */
    public static String m110354d(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(m110353c(context), 16384).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            C27460v.m110479f("hmsSdk", "getVersion(): The package name is not correct!");
            return "";
        }
    }

    /* renamed from: a */
    public static String m110347a() {
        return m110349a("ro.build.version.emui", "");
    }

    @SuppressLint({"HardwareIds"})
    /* renamed from: a */
    public static String m110348a(Context context) {
        return context == null ? "" : Settings.Secure.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
    }

    /* renamed from: a */
    public static String m110349a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        String strM110350a = m110350a("android.os.SystemProperties", str, str2);
        return TextUtils.isEmpty(strM110350a) ? m110350a("com.huawei.android.os.SystemPropertiesEx", str, str2) : strM110350a;
    }

    /* renamed from: a */
    private static String m110350a(String str, String str2, String str3) {
        Object objM110346a = m110346a(str, C40592d.f148095f, new Class[]{String.class, String.class}, new Object[]{str2, str3});
        return objM110346a != null ? (String) objM110346a : str3;
    }
}
