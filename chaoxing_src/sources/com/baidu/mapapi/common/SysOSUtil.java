package com.baidu.mapapi.common;

import android.text.TextUtils;
import com.baidu.mapsdkplatform.comapi.util.C5021f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SysOSUtil {
    public static float getDensity() {
        return C5021f.f14261y;
    }

    public static String getAuthToken() {
        return C5021f.m15202a();
    }

    public static int getDensityDpi() {
        return C5021f.m15213d();
    }

    public static String getDeviceID() {
        String strM15211c = C5021f.m15211c();
        if (TextUtils.isEmpty(strM15211c)) {
            return strM15211c;
        }
        return strM15211c.substring(0, strM15211c.indexOf("|"));
    }

    public static String getModuleFileName() {
        return C5021f.m15215e();
    }

    public static String getPhoneType() {
        return C5021f.m15222k();
    }

    public static int getScreenSizeX() {
        return C5021f.m15223l();
    }

    public static int getScreenSizeY() {
        return C5021f.m15224m();
    }

    public static void updateCuid() {
        C5021f.m15211c();
    }
}
