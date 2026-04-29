package com.baidu.speech.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.speech.utils.cuid.util.DeviceId;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Util {
    public static final boolean DEBUG = false;
    public static final int SDK_ANDROID_M = 23;
    public static final String TAG = "DeviceId";

    public static boolean hasOtherServiceRuninMyPid(Context context, String str) {
        for (ActivityManager.RunningServiceInfo runningServiceInfo : ((ActivityManager) context.getApplicationContext().getSystemService("activity")).getRunningServices(100)) {
            if (runningServiceInfo.pid == Process.myPid() && !TextUtils.equals(runningServiceInfo.service.getClassName(), str)) {
                return true;
            }
        }
        return false;
    }

    public static String pfm(Context context) throws SecurityException {
        StringBuilder sb2;
        String str;
        boolean zIsUsingWifi = Utility.isUsingWifi(context);
        String strGeneratePlatformString = Utility.generatePlatformString();
        if (zIsUsingWifi) {
            sb2 = new StringBuilder();
            sb2.append(strGeneratePlatformString);
            str = "&1";
        } else {
            sb2 = new StringBuilder();
            sb2.append(strGeneratePlatformString);
            str = "&3";
        }
        sb2.append(str);
        String string = sb2.toString();
        String cuid = DeviceId.getCUID(context);
        if (!TextUtils.isEmpty(cuid)) {
            return (string + "&") + cuid;
        }
        return string;
    }

    public static String toHexString(byte[] bArr, String str, boolean z11) {
        return MD5Util.toHexString(bArr, str, z11);
    }

    public static String toMd5(byte[] bArr, boolean z11) {
        return MD5Util.toMd5(bArr, z11);
    }
}
