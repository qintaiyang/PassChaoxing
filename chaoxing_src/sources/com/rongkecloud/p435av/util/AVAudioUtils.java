package com.rongkecloud.p435av.util;

import android.os.Build;
import com.rongkecloud.sdkbase.RKCloud;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AVAudioUtils {
    private static int getAndroidSDKVersion() {
        return Build.VERSION.SDK_INT;
    }

    private static String getBrand() {
        String strReplaceAll = Build.BRAND.replaceAll(" +", "");
        return strReplaceAll != null ? strReplaceAll.toLowerCase(Locale.US) : "unknown";
    }

    private static String getDeviceModel() {
        String strReplaceAll = Build.MODEL.replaceAll(" +", "");
        return strReplaceAll != null ? strReplaceAll.toLowerCase(Locale.US) : "unknown";
    }

    private static String getManufacturer() {
        String strReplaceAll = Build.MANUFACTURER.replaceAll(" +", "");
        return strReplaceAll != null ? strReplaceAll.toLowerCase(Locale.US) : "unknown";
    }

    public static boolean checkCameraHardware() {
        if (RKCloud.getContext() != null && RKCloud.getContext().getPackageManager().hasSystemFeature("android.hardware.camera")) {
            return true;
        }
        return false;
    }

    public static int getAudioMode() {
        if (getAndroidSDKVersion() > 10) {
            return 3;
        }
        return 2;
    }

    public static int getStreamType() {
        String deviceModel = getDeviceModel();
        String brand = getBrand();
        if ("xiaomi".equals(brand)) {
            return 3;
        }
        if ("sony".equals(brand)) {
            if ("l36h".equals(deviceModel)) {
                return 3;
            }
            return 0;
        }
        if ("huawei".equals(brand) && "huaweig520-0000".equals(deviceModel)) {
            return 3;
        }
        return 0;
    }
}
