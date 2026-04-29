package p939s2;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.chaoxing.mobile.chat.util.C10018h0;
import com.umeng.ccg.C30869a;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import p871q2.C39171a;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C39971e {

    /* renamed from: a */
    public static C39971e f145765a = new C39971e();

    /* renamed from: c */
    public static boolean m162554c(Context context) {
        int length;
        try {
            if (!Build.HARDWARE.contains("goldfish") && !Build.PRODUCT.contains(C30869a.f118770u) && !Build.FINGERPRINT.contains("generic")) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    String deviceId = telephonyManager.getDeviceId();
                    if (deviceId != null && (length = deviceId.length()) != 0) {
                        for (int i11 = 0; i11 < length; i11++) {
                            if (Character.isWhitespace(deviceId.charAt(i11)) || deviceId.charAt(i11) == '0') {
                            }
                        }
                    }
                    return true;
                }
                return C39171a.m159571d(Settings.Secure.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static String m162552a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod(C40592d.f148095f, String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: b */
    public static C39971e m162553b() {
        return f145765a;
    }

    /* renamed from: d */
    public static String m162555d() {
        return "android";
    }

    /* renamed from: e */
    public static boolean m162556e() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        for (int i11 = 0; i11 < 5; i11++) {
            try {
                if (new File(strArr[i11] + C10018h0.f33502a).exists()) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: f */
    public static String m162557f() {
        return Build.BOARD;
    }

    /* renamed from: g */
    public static String m162558g() {
        return Build.BRAND;
    }

    /* renamed from: h */
    public static String m162559h() {
        return Build.DEVICE;
    }

    /* renamed from: i */
    public static String m162560i() {
        return Build.DISPLAY;
    }

    /* renamed from: j */
    public static String m162561j() {
        return Build.VERSION.INCREMENTAL;
    }

    /* renamed from: k */
    public static String m162562k() {
        return Build.MANUFACTURER;
    }

    /* renamed from: l */
    public static String m162563l() {
        return Build.MODEL;
    }

    /* renamed from: m */
    public static String m162564m() {
        return Build.PRODUCT;
    }

    /* renamed from: n */
    public static String m162565n() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: o */
    public static String m162566o() {
        return Build.VERSION.SDK;
    }

    /* renamed from: p */
    public static String m162567p() {
        return Build.TAGS;
    }

    /* renamed from: q */
    public static String m162568q() {
        return m162552a("ro.kernel.qemu", "0");
    }
}
