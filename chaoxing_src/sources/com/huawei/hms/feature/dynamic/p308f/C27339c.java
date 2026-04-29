package com.huawei.hms.feature.dynamic.p308f;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.huawei.hms.common.util.Logger;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.feature.dynamic.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27339c {

    /* renamed from: a */
    public static final String f103021a = "HMSPkgManager";

    /* renamed from: b */
    public static final List<String> f103022b = new a();

    /* renamed from: c */
    public static final int f103023c = 8;

    /* renamed from: d */
    public static final int f103024d = 4;

    /* renamed from: e */
    public static final int f103025e = 5;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.f.c$b */
    public static class b implements PrivilegedAction {

        /* renamed from: a */
        public final /* synthetic */ Field f103026a;

        public b(Field field) {
            this.f103026a = field;
        }

        @Override // java.security.PrivilegedAction
        public Object run() throws SecurityException {
            this.f103026a.setAccessible(true);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m109842a(Context context) {
        if (context == null) {
            Logger.m109752e(f103021a, "The given context is null.");
            return false;
        }
        for (String str : f103022b) {
            try {
            } catch (PackageManager.NameNotFoundException unused) {
                Logger.m109759w(f103021a, "Query for HMS Core package name:" + str + " failed.");
            }
            if (context.getPackageManager().getPackageInfo(str, 0) != null) {
                Logger.m109755i(f103021a, "The HMS Core is installed, pkgName:" + str);
                return true;
            }
            continue;
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m109845c(Context context, String str) throws PackageManager.NameNotFoundException {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.m109759w(f103021a, "context is null or pkgName is null.");
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
            boolean z11 = (packageInfo == null || (packageInfo.applicationInfo.flags & 1) == 0) ? false : true;
            Logger.m109755i(f103021a, "isHMSSystemApp:" + z11);
            if (z11) {
                Logger.m109755i(f103021a, "The HMS package:" + str + " is SystemApp");
                return true;
            }
        } catch (PackageManager.NameNotFoundException e11) {
            Logger.m109752e(f103021a, "getSystemApp flag error for " + str + Constants.COLON_SEPARATOR + e11.getMessage());
        }
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.f.c$a */
    public static class a extends ArrayList<String> {
        public a() {
            add("com.huawei.hwid");
            add("com.huawei.hwid.tv");
        }
    }

    /* renamed from: a */
    public static boolean m109843a(Context context, String str) throws IOException {
        String str2;
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.m109752e(f103021a, "context is null or filePath is null.");
            return false;
        }
        try {
        } catch (IOException unused) {
            Logger.m109752e(f103021a, "checkPathValidity IOException");
        }
        if (!new File(str).exists()) {
            Logger.m109759w(f103021a, "the file does not exist.");
            return false;
        }
        String canonicalPath = new File(str).getCanonicalPath();
        if (canonicalPath.startsWith("/system/app/HFF")) {
            Logger.m109755i(f103021a, "HFF file path, need not to verify.");
            return true;
        }
        if (canonicalPath.startsWith("/data/data/")) {
            String[] strArrSplit = canonicalPath.split("/");
            if (strArrSplit.length >= 4) {
                str2 = strArrSplit[3];
                return m109844b(context, str2);
            }
            return false;
        }
        if (canonicalPath.startsWith("/data/user_de/") || canonicalPath.startsWith("/data/user/")) {
            String[] strArrSplit2 = canonicalPath.split("/");
            if (strArrSplit2.length >= 5) {
                str2 = strArrSplit2[4];
                return m109844b(context, str2);
            }
        } else {
            Logger.m109759w(f103021a, "illegal path.");
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m109844b(Context context, String str) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, IllegalArgumentException {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.m109752e(f103021a, "context is null or pkgName is null.");
            return false;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
        } catch (PackageManager.NameNotFoundException e11) {
            Logger.m109752e(f103021a, "get PrivAppFlag err for " + str + Constants.COLON_SEPARATOR + e11.getMessage());
            packageInfo = null;
        }
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
            Logger.m109755i(f103021a, "Get pkg application null:" + str);
            return false;
        }
        try {
            Field field = applicationInfo.getClass().getField("privateFlags");
            AccessController.doPrivileged(new b(field));
            Object obj = field.get(applicationInfo);
            if (!(obj instanceof Integer)) {
                Logger.m109755i(f103021a, "Get privFlag instance error.");
                return false;
            }
            int iIntValue = ((Integer) obj).intValue();
            Logger.m109750d(f103021a, "privFlag of " + str + " is:" + iIntValue);
            boolean z11 = (iIntValue & 8) != 0;
            Logger.m109755i(f103021a, "pkgName:" + str + ", isPrivApp:" + z11);
            return z11;
        } catch (IllegalAccessException e12) {
            e = e12;
            Logger.m109752e(f103021a, "get Priv App Flag err for " + str + Constants.COLON_SEPARATOR + e.getMessage());
            return false;
        } catch (NoSuchFieldException e13) {
            e = e13;
            Logger.m109752e(f103021a, "get Priv App Flag err for " + str + Constants.COLON_SEPARATOR + e.getMessage());
            return false;
        }
    }
}
