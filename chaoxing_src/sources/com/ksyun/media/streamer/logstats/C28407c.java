package com.ksyun.media.streamer.logstats;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import e80.C32752f0;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.logstats.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28407c {

    /* renamed from: a */
    public static String f107931a = "UTF-8";

    /* renamed from: b */
    protected static char[] f107932b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: c */
    private static byte[] f107933c = null;

    /* renamed from: d */
    private static TelephonyManager f107934d = null;

    /* renamed from: e */
    private static String f107935e = null;

    /* renamed from: f */
    private static String f107936f = "";

    /* renamed from: g */
    private static final String f107937g = "ffffffffff";

    /* renamed from: a */
    public static byte m114433a(char c11) {
        return (byte) (c11 >= 'A' ? c11 - '7' : c11 - '0');
    }

    /* renamed from: b */
    public static String m114443b(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isAvailable()) {
            return "Unknown";
        }
        int type = activeNetworkInfo.getType();
        return type != 0 ? type != 1 ? "Unknown" : "WIFI" : "Mobile Network";
    }

    /* renamed from: c */
    public static String m114445c(Context context) {
        if (context == null || !m114440a(context, "android.permission.READ_PHONE_STATE")) {
            return null;
        }
        TelephonyManager telephonyManagerM114450f = m114450f(context);
        f107934d = telephonyManagerM114450f;
        try {
            String subscriberId = telephonyManagerM114450f.getSubscriberId();
            f107935e = subscriberId;
            if (TextUtils.isEmpty(subscriberId)) {
                return "N/A";
            }
            System.out.println(f107935e);
            if (!f107935e.startsWith("46000") && !f107935e.startsWith("46002")) {
                return f107935e.startsWith("46001") ? "中国联通" : f107935e.startsWith("46003") ? "中国电信" : "N/A";
            }
            return "中国移动";
        } catch (Exception e11) {
            if (!(e11 instanceof SecurityException)) {
                return "N/A";
            }
            Log.w("StatsUtil", "the apk do not have the permission of READ_PHONE_STATE");
            return "N/A";
        }
    }

    /* renamed from: d */
    private static String m114447d(Context context) {
        if (context == null) {
            return null;
        }
        return Settings.Secure.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
    }

    /* renamed from: e */
    private static String m114449e(Context context) throws ClassNotFoundException {
        if (context == null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, "ro.serialno", "unknown");
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m114434a() {
        return StatsConstant.SDK_UNIQUE_NAME;
    }

    /* renamed from: d */
    public static String m114448d(String str) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strM114444b = m114444b(str + String.valueOf(System.currentTimeMillis()));
        f107936f = strM114444b;
        return strM114444b;
    }

    /* renamed from: f */
    private static TelephonyManager m114450f(Context context) {
        if (f107934d == null) {
            f107934d = (TelephonyManager) context.getSystemService("phone");
        }
        return f107934d;
    }

    /* renamed from: a */
    public static String m114438a(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(f107931a), C32752f0.f126343g);
            Mac mac = Mac.getInstance(C32752f0.f126343g);
            mac.init(secretKeySpec);
            return URLEncoder.encode(Base64.encodeToString(mac.doFinal(str2.getBytes(f107931a)), 2), f107931a);
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return null;
        } catch (InvalidKeyException e12) {
            e12.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e13) {
            e13.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m114444b(String str) throws NoSuchAlgorithmException {
        byte[] bytes = str.getBytes();
        byte[] bArrM114441a = m114441a(bytes, bytes.length);
        if (bArrM114441a != null) {
            return m114439a(bArrM114441a);
        }
        return null;
    }

    /* renamed from: b */
    public static String m114442b() {
        return f107936f;
    }

    /* renamed from: a */
    private static boolean m114440a(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: a */
    public static String m114436a(Context context) throws ClassNotFoundException {
        TelephonyManager telephonyManager;
        String deviceId = null;
        if (context != null && m114440a(context, "android.permission.READ_PHONE_STATE") && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            try {
                deviceId = telephonyManager.getDeviceId();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        String str = f107937g;
        if (deviceId == null) {
            deviceId = f107937g;
        }
        String strM114447d = m114447d(context);
        if (TextUtils.isEmpty(strM114447d)) {
            strM114447d = f107937g;
        }
        String strM114449e = m114449e(context);
        if (!TextUtils.isEmpty(strM114449e)) {
            str = strM114449e;
        }
        return deviceId + Constants.ACCEPT_TIME_SEPARATOR_SERVER + m114437a(str + strM114447d);
    }

    /* renamed from: c */
    public static byte[] m114446c(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        char[] charArray = str.toCharArray();
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            bArr[i11] = (byte) (m114433a(charArray[i12 + 1]) | (m114433a(charArray[i12]) << 4));
        }
        return bArr;
    }

    /* renamed from: a */
    public static String m114437a(String str) {
        byte[] bArrDigest = new byte[0];
        try {
            bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
        }
        StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
        for (byte b11 : bArrDigest) {
            int i11 = b11 & 255;
            if (i11 < 16) {
                sb2.append("0");
            }
            sb2.append(Integer.toHexString(i11));
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static byte[] m114441a(byte[] bArr, int i11) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr, 0, i11);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m114439a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length * 2];
        for (int i11 = 0; i11 < length; i11++) {
            byte b11 = bArr[i11];
            int i12 = i11 * 2;
            char[] cArr2 = f107932b;
            cArr[i12] = cArr2[(b11 >>> 4) & 15];
            cArr[i12 + 1] = cArr2[b11 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public static String m114435a(int i11) {
        if (i11 == 0) {
            return StatsConstant.ENCODE_HARD264;
        }
        if (i11 == 1 || i11 != 2) {
            return StatsConstant.ENCODE_SOFT264;
        }
        return StatsConstant.ENCODE_SOFT265;
    }
}
