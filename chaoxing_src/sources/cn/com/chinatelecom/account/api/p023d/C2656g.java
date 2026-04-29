package cn.com.chinatelecom.account.api.p023d;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.api.p020a.C2633d;
import java.lang.reflect.Method;

/* renamed from: cn.com.chinatelecom.account.api.d.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2656g {

    /* renamed from: e */
    private static final String[] f2240e = {"46000", "46002", "46004", "46007", "46008"};

    /* renamed from: f */
    private static final String[] f2241f = {"46003", "46005", "46011"};

    /* renamed from: g */
    private static final String[] f2242g = {"46001", "46006", "46009"};

    /* renamed from: a */
    public static String f2236a = null;

    /* renamed from: b */
    public static String f2237b = null;

    /* renamed from: c */
    public static String f2238c = null;

    /* renamed from: d */
    public static String f2239d = "0";

    /* renamed from: a */
    private static int m2233a(int i2) {
        int i3 = -101;
        if (i2 != -101) {
            i3 = -1;
            if (i2 != -1) {
                switch (i2) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 1;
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
                        return 2;
                    case 13:
                    case 18:
                    case 19:
                        return 3;
                    case 20:
                        return 4;
                    default:
                        return i2;
                }
            }
        }
        return i3;
    }

    /* renamed from: b */
    public static String m2239b() {
        return f2237b != null ? "https://open.e.189.cn/openapi/special/getTimeStamp.do".replace(C2633d.m2092a(C2651b.f2202h), f2237b) : "https://open.e.189.cn/openapi/special/getTimeStamp.do";
    }

    /* renamed from: c */
    public static String m2241c() {
        String str = f2238c;
        return str != null ? "https://api-e189.21cn.com/gw/client/accountMsg.do".replace("e189.21cn.com", str) : "https://api-e189.21cn.com/gw/client/accountMsg.do";
    }

    /* renamed from: d */
    public static boolean m2243d(Context context) {
        if (context == null) {
            return true;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", null);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(connectivityManager, null)).booleanValue();
        } catch (Throwable th) {
            C2629a.m2077a("NetUtil", "isMobileEnable error ", th);
            return true;
        }
    }

    /* renamed from: i */
    public static String m2248i(Context context) {
        return m2236a(context, true);
    }

    /* renamed from: m */
    private static int m2252m(Context context) {
        int subtype = 0;
        try {
            NetworkInfo networkInfoM2234a = m2234a(context);
            if (networkInfoM2234a != null && networkInfoM2234a.isAvailable() && networkInfoM2234a.isConnected()) {
                int type = networkInfoM2234a.getType();
                if (type == 1) {
                    subtype = -101;
                } else if (type == 0) {
                    try {
                        subtype = ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (subtype == 0) {
                        subtype = networkInfoM2234a.getSubtype();
                    }
                }
            } else {
                subtype = -1;
            }
        } catch (NullPointerException | Exception e3) {
            e3.printStackTrace();
        }
        return m2233a(subtype);
    }

    /* renamed from: a */
    public static NetworkInfo m2234a(Context context) {
        if (context == null) {
            return null;
        }
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    /* renamed from: b */
    public static boolean m2240b(Context context) {
        NetworkInfo networkInfoM2234a = m2234a(context);
        return networkInfoM2234a != null && networkInfoM2234a.isAvailable();
    }

    /* renamed from: c */
    public static boolean m2242c(Context context) {
        NetworkInfo networkInfoM2234a = m2234a(context);
        return networkInfoM2234a != null && networkInfoM2234a.getType() == 0;
    }

    /* renamed from: h */
    public static String m2247h(Context context) {
        try {
            String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            return !TextUtils.isEmpty(simOperator) ? simOperator : "00000";
        } catch (Throwable th) {
            th.printStackTrace();
            return "00000";
        }
    }

    /* renamed from: k */
    public static long m2250k(Context context) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(C2652c.m2188b(context, "key_s_p_dm_time", 0L));
        } catch (Exception e2) {
            e2.printStackTrace();
            lValueOf = null;
        }
        return lValueOf.longValue();
    }

    /* renamed from: a */
    public static String m2235a() {
        return f2236a;
    }

    /* renamed from: e */
    public static String m2244e(Context context) {
        int iM2252m = m2252m(context);
        if (iM2252m != -101) {
            if (iM2252m == -1 || iM2252m == 0) {
                return "null";
            }
            if (iM2252m != 1) {
                if (iM2252m != 2) {
                    if (iM2252m != 3) {
                        if (iM2252m != 4) {
                            return Integer.toString(iM2252m);
                        }
                        return "5G";
                    }
                    return "4G";
                }
                return "3G";
            }
            return "2G";
        }
        return "WIFI";
    }

    /* renamed from: f */
    public static String m2245f(Context context) {
        String strM2244e = m2244e(context);
        if (strM2244e != null && strM2244e.equals("WIFI") && m2243d(context)) {
            return "BOTH";
        }
        return strM2244e;
    }

    /* renamed from: g */
    public static String m2246g(Context context) {
        String strM2245f = m2245f(context);
        if (!TextUtils.isEmpty(strM2245f) && !strM2245f.equals("null")) {
            if (strM2245f.equals("2G")) {
                return "10";
            }
            if (strM2245f.equals("3G")) {
                return "11";
            }
            if (strM2245f.equals("4G")) {
                return "12";
            }
            if (strM2245f.equals("5G")) {
                return "16";
            }
            if (strM2245f.equals("WIFI")) {
                return "13";
            }
            if (strM2245f.equals("BOTH")) {
                return "14";
            }
        }
        return "15";
    }

    /* renamed from: j */
    public static String m2249j(Context context) {
        if (System.currentTimeMillis() - m2250k(context) > 172800000) {
            return null;
        }
        try {
            return C2652c.m2190b(context, "key_s_p_dm", (String) null);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: l */
    public static String m2251l(Context context) {
        String strM2249j = m2249j(context);
        String strM2253a = C2657h.m2253a();
        String strReplace = C2657h.m2253a().replace(C2633d.m2092a(C2651b.f2200f), C2633d.m2092a(C2651b.f2201g));
        if (!TextUtils.isEmpty(strM2249j) && !strM2249j.equals("1") && strM2249j.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
            return strReplace;
        }
        return strM2253a;
    }

    /* renamed from: a */
    public static String m2236a(Context context, boolean z) {
        String strM2247h = m2247h(context);
        if (strM2247h != null) {
            for (String str : f2241f) {
                if (strM2247h.equals(str)) {
                    return z ? "1" : "CT";
                }
            }
            for (String str2 : f2240e) {
                if (strM2247h.equals(str2)) {
                    return z ? ExifInterface.GPS_MEASUREMENT_2D : "CM";
                }
            }
            for (String str3 : f2242g) {
                if (strM2247h.equals(str3)) {
                    return z ? ExifInterface.GPS_MEASUREMENT_3D : "CU";
                }
            }
        }
        return z ? "0" : "UN";
    }

    /* renamed from: a */
    public static void m2237a(Context context, long j2) {
        try {
            C2652c.m2186a(context, "key_s_p_dm_time", j2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m2238a(Context context, String str) {
        try {
            C2652c.m2185a(context, "key_s_p_dm", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
