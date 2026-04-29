package com.android.msasdk;

import android.content.Context;
import android.content.pm.PackageInfo;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AppUtil {
    public static native PackageInfo getAppInfo(Context context, String str);

    public static native boolean isDebuggable(Context context);

    public static native boolean isInstalled(Context context, String str);

    public static native boolean isSystemApp(Context context, String str);
}
