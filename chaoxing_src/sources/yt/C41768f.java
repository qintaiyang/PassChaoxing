package yt;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yt.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41768f {

    /* renamed from: a */
    public static final int f151496a = 1;

    /* renamed from: b */
    public static final int f151497b = 4;

    /* renamed from: c */
    public static final int f151498c = 3;

    /* renamed from: d */
    public static final int f151499d = 2;

    /* renamed from: e */
    public static final int f151500e = 5;

    /* renamed from: f */
    public static final int f151501f = -1;

    /* renamed from: g */
    public static final int f151502g = 16;

    /* renamed from: h */
    public static final int f151503h = 17;

    /* renamed from: i */
    public static final int f151504i = 18;

    /* renamed from: a */
    public static NetworkInfo m168934a(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    /* renamed from: d */
    public static String m168937d(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            return telephonyManager.getNetworkOperatorName();
        }
        return null;
    }

    /* renamed from: e */
    public static int m168938e(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            return telephonyManager.getPhoneType();
        }
        return -1;
    }

    /* renamed from: i */
    public static boolean m168942i(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager != null && connectivityManager.getActiveNetworkInfo().getType() == 1;
    }

    /* renamed from: j */
    public static void m168943j(Context context) {
        context.startActivity(new Intent("android.settings.SETTINGS"));
    }

    /* renamed from: b */
    public static int m168935b(Context context) {
        NetworkInfo networkInfoM168934a = m168934a(context);
        if (networkInfoM168934a != null && networkInfoM168934a.isAvailable()) {
            if (networkInfoM168934a.getType() == 1) {
                return 1;
            }
            if (networkInfoM168934a.getType() != 0) {
                return 5;
            }
            switch (networkInfoM168934a.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return 2;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    return 3;
                case 13:
                case 18:
                    return 4;
                default:
                    String subtypeName = networkInfoM168934a.getSubtypeName();
                    if (!subtypeName.equalsIgnoreCase("TD-SCDMA") && !subtypeName.equalsIgnoreCase("WCDMA") && !subtypeName.equalsIgnoreCase("CDMA2000")) {
                        return 5;
                    }
                    return 3;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public static String m168936c(Context context) {
        int iM168935b = m168935b(context);
        if (iM168935b != -1) {
            if (iM168935b != 1) {
                if (iM168935b != 2) {
                    if (iM168935b != 3) {
                        if (iM168935b != 4) {
                            return "NETWORK_UNKNOWN";
                        }
                        return "NETWORK_4G";
                    }
                    return "NETWORK_3G";
                }
                return "NETWORK_2G";
            }
            return "NETWORK_WIFI";
        }
        return "NETWORK_NO";
    }

    /* renamed from: f */
    public static boolean m168939f(Context context) {
        NetworkInfo networkInfoM168934a = m168934a(context);
        if (networkInfoM168934a != null && networkInfoM168934a.isAvailable() && networkInfoM168934a.getSubtype() == 13) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m168940g(Context context) {
        NetworkInfo networkInfoM168934a = m168934a(context);
        if (networkInfoM168934a != null && networkInfoM168934a.isAvailable()) {
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public static boolean m168941h(Context context) {
        NetworkInfo networkInfoM168934a = m168934a(context);
        if (networkInfoM168934a != null && networkInfoM168934a.isConnected()) {
            return true;
        }
        return false;
    }
}
