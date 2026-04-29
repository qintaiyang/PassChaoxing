package p340s2;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import java.io.File;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7176e {

    /* renamed from: a */
    public static C7176e f22511a = new C7176e();

    /* renamed from: c */
    public static boolean m24047c(Context context) {
        int length;
        try {
            if (!Build.HARDWARE.contains("goldfish") && !Build.PRODUCT.contains("sdk") && !Build.FINGERPRINT.contains("generic")) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    String deviceId = telephonyManager.getDeviceId();
                    if (deviceId != null && (length = deviceId.length()) != 0) {
                        for (int i9 = 0; i9 < length; i9++) {
                            if (Character.isWhitespace(deviceId.charAt(i9)) || deviceId.charAt(i9) == '0') {
                            }
                        }
                    }
                    return true;
                }
                return C6671a.m22033d(Settings.Secure.getString(context.getContentResolver(), "android_id"));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static String m24045a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: b */
    public static C7176e m24046b() {
        return f22511a;
    }

    /* renamed from: d */
    public static String m24048d() {
        return "android";
    }

    /* renamed from: e */
    public static boolean m24049e() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        for (int i9 = 0; i9 < 5; i9++) {
            try {
                if (new File(strArr[i9] + "su").exists()) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: f */
    public static String m24050f() {
        return Build.BOARD;
    }

    /* renamed from: g */
    public static String m24051g() {
        return Build.BRAND;
    }

    /* renamed from: h */
    public static String m24052h() {
        return Build.DEVICE;
    }

    /* renamed from: i */
    public static String m24053i() {
        return Build.DISPLAY;
    }

    /* renamed from: j */
    public static String m24054j() {
        return Build.VERSION.INCREMENTAL;
    }

    /* renamed from: k */
    public static String m24055k() {
        return Build.MANUFACTURER;
    }

    /* renamed from: l */
    public static String m24056l() {
        return Build.MODEL;
    }

    /* renamed from: m */
    public static String m24057m() {
        return Build.PRODUCT;
    }

    /* renamed from: n */
    public static String m24058n() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: o */
    public static String m24059o() {
        return Build.VERSION.SDK;
    }

    /* renamed from: p */
    public static String m24060p() {
        return Build.TAGS;
    }

    /* renamed from: q */
    public static String m24061q() {
        return m24045a("ro.kernel.qemu", "0");
    }
}
