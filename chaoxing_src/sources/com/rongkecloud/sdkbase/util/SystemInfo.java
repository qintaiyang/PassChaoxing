package com.rongkecloud.sdkbase.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SystemInfo {
    private static final String TAG = "SystemInfo";

    public static String getSystemMetaData(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return null;
            }
            return bundle.getString("RKCLOUD_KEY");
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "get client key error, info=" + e11.getMessage());
            e11.getStackTrace();
            return null;
        }
    }

    public static String getDeviceModel() {
        String str = Build.MODEL;
        Locale locale = Locale.US;
        return str.toLowerCase(locale).toLowerCase(locale).trim();
    }

    public static String getImei(Context context) {
        return "";
    }

    public static String getImsi(Context context) {
        return "";
    }

    public static String getManufacturer() {
        return Build.MANUFACTURER.toLowerCase(Locale.US).trim();
    }

    public static String getOsName() {
        return "android";
    }

    public static String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    public static String getPackage(Context context) {
        return context.getPackageName();
    }
}
