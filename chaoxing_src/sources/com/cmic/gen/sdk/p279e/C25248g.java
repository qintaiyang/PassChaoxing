package com.cmic.gen.sdk.p279e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.e.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25248g {
    /* renamed from: a */
    public static String m103199a(Context context) {
        String str = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            String str2 = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(m103202d(context), 0));
            if (str2 != null) {
                return str2;
            }
            try {
                PackageInfo packageInfoM103201c = m103201c(context);
                if (packageInfoM103201c == null) {
                    return null;
                }
                return context.getResources().getString(packageInfoM103201c.applicationInfo.labelRes);
            } catch (Exception e11) {
                e = e11;
                str = str2;
                e.printStackTrace();
                return str;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: b */
    public static String m103200b(Context context) {
        try {
            PackageInfo packageInfoM103201c = m103201c(context);
            if (packageInfoM103201c != null) {
                return m103202d(context) + "&" + packageInfoM103201c.versionName;
            }
            return "";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    private static PackageInfo m103201c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    private static String m103202d(Context context) {
        PackageInfo packageInfoM103201c = m103201c(context);
        if (packageInfoM103201c == null) {
            return "";
        }
        return packageInfoM103201c.packageName;
    }
}
