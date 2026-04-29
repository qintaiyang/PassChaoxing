package com.umeng.socialize.p459a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.Closeable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31336c {

    /* renamed from: a */
    public static String f120540a;

    /* renamed from: b */
    public static String f120541b;

    /* renamed from: c */
    public static String f120542c;

    /* renamed from: a */
    public static String m126971a() {
        if (TextUtils.isEmpty(f120540a)) {
            String str = Build.BRAND;
            f120540a = str;
            if (TextUtils.isEmpty(str)) {
                f120540a = Build.MANUFACTURER;
            }
        }
        return f120540a;
    }

    /* renamed from: b */
    public static String m126974b() {
        if (TextUtils.isEmpty(f120541b)) {
            f120541b = Build.MODEL;
        }
        return f120541b;
    }

    /* renamed from: c */
    public static String m126976c() {
        if (TextUtils.isEmpty(f120542c)) {
            f120542c = Build.BOARD;
        }
        return f120542c;
    }

    /* renamed from: b */
    public static boolean m126975b(Context context) {
        return UMUtils.checkPermission(context, "android.permission.QUERY_ALL_PACKAGES");
    }

    /* renamed from: a */
    public static void m126972a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static Object m126970a(Object obj, String str, int i11) {
        try {
            return ((PackageManager) obj).getPackageInfo(str, i11);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m126973a(Context context) {
        return UMUtils.isMainProgress(context);
    }
}
