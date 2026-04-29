package com.ksyun.media.player.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bumptech.glide.manager.C5552f;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28289c {

    /* renamed from: a */
    private static final String f106771a = "ffffffffff";

    /* renamed from: a */
    public static String m113720a(Context var0) throws ClassNotFoundException {
        TelephonyManager telephonyManager;
        String deviceId = null;
        if (var0 != null && m113721a(var0, "android.permission.READ_PHONE_STATE") && (telephonyManager = (TelephonyManager) var0.getSystemService("phone")) != null) {
            try {
                deviceId = telephonyManager.getDeviceId();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        String str = f106771a;
        if (deviceId == null) {
            deviceId = f106771a;
        }
        String strM113728f = m113728f(var0);
        if (TextUtils.isEmpty(strM113728f)) {
            strM113728f = f106771a;
        }
        String strM113729g = m113729g(var0);
        if (!TextUtils.isEmpty(strM113729g)) {
            str = strM113729g;
        }
        return deviceId + Constants.ACCEPT_TIME_SEPARATOR_SERVER + m113724b(str + strM113728f);
    }

    /* renamed from: b */
    public static String m113723b(Context var0) throws NoSuchMethodException, SecurityException {
        if (var0 == null) {
            return null;
        }
        try {
            if (!m113721a(var0, "android.permission.READ_PHONE_STATE")) {
                return null;
            }
            TelephonyManager telephonyManager = (TelephonyManager) var0.getSystemService("phone");
            try {
                Method method = telephonyManager.getClass().getMethod("getDeviceId", m113722a("getDeviceId"));
                if (method != null) {
                    StringBuilder sb2 = new StringBuilder();
                    String str = (String) method.invoke(telephonyManager, 0);
                    String str2 = (String) method.invoke(telephonyManager, 1);
                    if (!TextUtils.isEmpty(str)) {
                        sb2.append(str);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        if (sb2.length() > 0) {
                            sb2.append(";");
                        }
                        sb2.append(str2);
                    }
                    return sb2.toString();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return null;
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    private static String m113729g(Context var0) throws ClassNotFoundException {
        if (var0 == null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, "ro.serialno", "unknown");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m113725c(Context var0) {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        if (var0 == null || !m113721a(var0, "android.permission.ACCESS_WIFI_STATE") || (wifiManager = (WifiManager) var0.getSystemService("wifi")) == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
            return null;
        }
        return connectionInfo.getMacAddress();
    }

    /* renamed from: d */
    public static String m113726d(Context var0) {
        if (var0 == null) {
            return null;
        }
        try {
            if (!m113721a(var0, C5552f.f16373b)) {
                return null;
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) var0.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return NetworkUtil.NETWORK_CLASS_DISCONNECTED;
            }
            if (activeNetworkInfo.getType() == 1) {
                return "wifi";
            }
            TelephonyManager telephonyManager = (TelephonyManager) var0.getSystemService("phone");
            if (!m113721a(var0, "android.permission.READ_PHONE_STATE")) {
                return NetworkUtil.NETWORK_CLASS_DISCONNECTED;
            }
            switch (telephonyManager.getNetworkType()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return "3G";
                case 13:
                    return "4G";
                default:
                    return "Unknown";
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static String m113727e(Context var0) {
        if (var0 != null && m113721a(var0, "android.permission.READ_PHONE_STATE")) {
            try {
                String subscriberId = ((TelephonyManager) var0.getSystemService("phone")).getSubscriberId();
                if (!TextUtils.isEmpty(subscriberId)) {
                    System.out.println(subscriberId);
                    if (subscriberId.startsWith("46000") || subscriberId.startsWith("46002")) {
                        return "中国移动";
                    }
                    if (subscriberId.startsWith("46001")) {
                        return "中国联通";
                    }
                    if (subscriberId.startsWith("46003")) {
                        return "中国电信";
                    }
                }
                return "N/A";
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return "N/A";
    }

    /* renamed from: f */
    private static String m113728f(Context var0) {
        if (var0 == null) {
            return null;
        }
        return Settings.Secure.getString(var0.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
    }

    /* renamed from: a */
    public static Class[] m113722a(String var0) throws SecurityException {
        Class<?>[] parameterTypes = null;
        try {
            Method[] declaredMethods = TelephonyManager.class.getDeclaredMethods();
            for (int i11 = 0; i11 < declaredMethods.length; i11++) {
                if (var0.equals(declaredMethods[i11].getName())) {
                    parameterTypes = declaredMethods[i11].getParameterTypes();
                    if (parameterTypes.length >= 1) {
                        return parameterTypes;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return parameterTypes;
    }

    /* renamed from: a */
    private static boolean m113721a(Context var0, String var1) {
        return var0 != null && var0.checkCallingOrSelfPermission(var1) == 0;
    }

    /* renamed from: b */
    public static String m113724b(String var0) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(var0.getBytes());
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b11 : bArrDigest) {
                int i11 = b11 & 255;
                if (i11 < 16) {
                    sb2.append("0");
                }
                sb2.append(Integer.toHexString(i11));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e11) {
            throw new RuntimeException("Huh, MD5 should be supported?", e11);
        }
    }
}
