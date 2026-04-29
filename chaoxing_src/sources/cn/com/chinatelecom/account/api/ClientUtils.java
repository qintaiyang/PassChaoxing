package cn.com.chinatelecom.account.api;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import cn.com.chinatelecom.account.api.p068a.C3227b;
import cn.com.chinatelecom.account.api.p071d.C3249d;
import cn.com.chinatelecom.account.api.p071d.C3252g;
import com.umeng.socialize.common.SocializeConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.security.interfaces.RSAPublicKey;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ClientUtils {
    private static final String TAG = "ClientUtils";
    public static final int TYPE_SDK_API = 0;
    public static final int TYPE_SDK_BIO = 2;
    public static final int TYPE_SDK_HY = 1;
    private static int sdkType;

    public static boolean getTimePass(Context context) {
        try {
            if (C3249d.m5795b(context)) {
                return true;
            }
            return C3249d.m5799d();
        } catch (Throwable th2) {
            C3225a.m5673a(TAG, "getTimePass error ：" + th2.getMessage(), th2);
            return false;
        }
    }

    public static boolean isJY() {
        return true;
    }

    public static String getApiVersion() {
        return SocializeConstants.PROTOCOL_VERSON;
    }

    public static String getMobileBrand() {
        return Build.BRAND;
    }

    public static String getModel() {
        return Build.MODEL;
    }

    public static String getOs() {
        return getMobileBrand() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + getModel() + "-A:" + Build.VERSION.RELEASE;
    }

    public static String getPID() {
        String strSubstring = "";
        try {
            String str = Thread.currentThread().getId() + "" + Process.myPid();
            if (str.length() <= 6) {
                return "ctacco";
            }
            strSubstring = str.substring(0, 6);
            return strSubstring;
        } catch (Exception e11) {
            e11.printStackTrace();
            return strSubstring;
        }
    }

    public static int getSdkType() {
        return sdkType;
    }

    public static String getSdkVersion() {
        int i11 = sdkType;
        return i11 == 1 ? "SDK-HY-v4.5.9" : i11 == 2 ? "SDK-BIOM-v4.5.9" : "SDK-API-v4.5.9";
    }

    public static void setSdkType(int i11) {
        sdkType = i11;
    }

    public static String enrdata(String str, String str2) {
        try {
            return C3227b.m5683a(str, (RSAPublicKey) C3227b.m5684a(str2));
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static String getAppName(Context context) {
        try {
            int i11 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes;
            Log.d("getAppName", "------------------->");
            return context.getResources().getString(i11);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static String getCurrentNetworkType(Context context) {
        return C3252g.m5841f(context);
    }

    public static boolean getHealthy(Context context) {
        try {
            return C3249d.m5800d(context);
        } catch (Throwable th2) {
            C3225a.m5673a(TAG, "getHealthy error ：" + th2.getMessage(), th2);
            return false;
        }
    }

    public static boolean getMacData() {
        try {
            return C3249d.m5796c();
        } catch (Throwable th2) {
            C3225a.m5673a(TAG, "getMacData error ：" + th2.getMessage(), th2);
            return false;
        }
    }

    public static boolean getNetSafe(Context context) {
        try {
            return C3249d.m5797c(context);
        } catch (Throwable th2) {
            C3225a.m5673a(TAG, "getNetSafe error ：" + th2.getMessage(), th2);
            return false;
        }
    }

    public static String getOnlineType(Context context) {
        return C3252g.m5842g(context);
    }

    public static String getOperatorType(Context context) {
        return C3252g.m5843h(context);
    }

    public static long getTp() {
        return System.currentTimeMillis();
    }

    public static boolean objChange(Object obj, String str) {
        try {
            return C3249d.m5790a(obj, str);
        } catch (Throwable th2) {
            C3225a.m5673a(TAG, "objChange error ：" + th2.getMessage(), th2);
            return false;
        }
    }

    public static String strBuf() {
        try {
            return C3249d.m5794b().toString();
        } catch (Throwable th2) {
            C3225a.m5673a(TAG, "strBuf error ：" + th2.getMessage(), th2);
            return "";
        }
    }
}
