package cn.com.chinatelecom.account.api.p038d;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.p035a.C2716d;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.lang.reflect.Method;

/* renamed from: cn.com.chinatelecom.account.api.d.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2739g {

    /* renamed from: e */
    private static final String[] f2482e = {"46000", "46002", "46004", "46007", "46008"};

    /* renamed from: f */
    private static final String[] f2483f = {"46003", "46005", "46011"};

    /* renamed from: g */
    private static final String[] f2484g = {"46001", "46006", "46009"};

    /* renamed from: a */
    public static String f2478a = null;

    /* renamed from: b */
    public static String f2479b = null;

    /* renamed from: c */
    public static String f2480c = null;

    /* renamed from: d */
    public static String f2481d = "0";

    /* renamed from: a */
    private static int m2538a(int i9) {
        int i10 = -101;
        if (i9 != -101) {
            i10 = -1;
            if (i9 != -1) {
                switch (i9) {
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
                        return i9;
                }
            }
        }
        return i10;
    }

    /* renamed from: b */
    public static String m2544b() {
        return f2479b != null ? "https://open.e.189.cn/openapi/special/getTimeStamp.do".replace(C2716d.m2397a(C2734b.f2444h), f2479b) : "https://open.e.189.cn/openapi/special/getTimeStamp.do";
    }

    /* renamed from: c */
    public static String m2546c() {
        String str = f2480c;
        return str != null ? "https://api-e189.21cn.com/gw/client/accountMsg.do".replace("e189.21cn.com", str) : "https://api-e189.21cn.com/gw/client/accountMsg.do";
    }

    /* renamed from: d */
    public static boolean m2548d(Context context) {
        if (context == null) {
            return true;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", null);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(connectivityManager, null)).booleanValue();
        } catch (Throwable th) {
            C2712a.m2382a("NetUtil", "isMobileEnable error ", th);
            return true;
        }
    }

    /* renamed from: i */
    public static String m2553i(Context context) {
        return m2541a(context, true);
    }

    /* renamed from: m */
    private static int m2557m(Context context) {
        int subtype = 0;
        try {
            NetworkInfo networkInfoM2539a = m2539a(context);
            if (networkInfoM2539a != null && networkInfoM2539a.isAvailable() && networkInfoM2539a.isConnected()) {
                int type = networkInfoM2539a.getType();
                if (type == 1) {
                    subtype = -101;
                } else if (type == 0) {
                    try {
                        subtype = ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    if (subtype == 0) {
                        subtype = networkInfoM2539a.getSubtype();
                    }
                }
            } else {
                subtype = -1;
            }
        } catch (NullPointerException | Exception e11) {
            e11.printStackTrace();
        }
        return m2538a(subtype);
    }

    /* renamed from: a */
    public static NetworkInfo m2539a(Context context) {
        if (context == null) {
            return null;
        }
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    /* renamed from: b */
    public static boolean m2545b(Context context) {
        NetworkInfo networkInfoM2539a = m2539a(context);
        return networkInfoM2539a != null && networkInfoM2539a.isAvailable();
    }

    /* renamed from: c */
    public static boolean m2547c(Context context) {
        NetworkInfo networkInfoM2539a = m2539a(context);
        return networkInfoM2539a != null && networkInfoM2539a.getType() == 0;
    }

    /* renamed from: h */
    public static String m2552h(Context context) {
        try {
            String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            return !TextUtils.isEmpty(simOperator) ? simOperator : "00000";
        } catch (Throwable th) {
            th.printStackTrace();
            return "00000";
        }
    }

    /* renamed from: k */
    public static long m2555k(Context context) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(C2735c.m2493b(context, "key_s_p_dm_time", 0L));
        } catch (Exception e10) {
            e10.printStackTrace();
            lValueOf = null;
        }
        return lValueOf.longValue();
    }

    /* renamed from: a */
    public static String m2540a() {
        return f2478a;
    }

    /* renamed from: e */
    public static String m2549e(Context context) {
        int iM2557m = m2557m(context);
        if (iM2557m != -101) {
            if (iM2557m == -1 || iM2557m == 0) {
                return "null";
            }
            if (iM2557m != 1) {
                if (iM2557m != 2) {
                    if (iM2557m != 3) {
                        if (iM2557m != 4) {
                            return Integer.toString(iM2557m);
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
    public static String m2550f(Context context) {
        String strM2549e = m2549e(context);
        if (strM2549e != null && strM2549e.equals("WIFI") && m2548d(context)) {
            return "BOTH";
        }
        return strM2549e;
    }

    /* renamed from: g */
    public static String m2551g(Context context) {
        String strM2550f = m2550f(context);
        if (!TextUtils.isEmpty(strM2550f) && !strM2550f.equals("null")) {
            if (strM2550f.equals("2G")) {
                return "10";
            }
            if (strM2550f.equals("3G")) {
                return "11";
            }
            if (strM2550f.equals("4G")) {
                return AiChannelData.channel_text_to_image;
            }
            if (strM2550f.equals("5G")) {
                return "16";
            }
            if (strM2550f.equals("WIFI")) {
                return AiChannelData.channel_ppt;
            }
            if (strM2550f.equals("BOTH")) {
                return "14";
            }
        }
        return "15";
    }

    /* renamed from: j */
    public static String m2554j(Context context) {
        if (System.currentTimeMillis() - m2555k(context) > 172800000) {
            return null;
        }
        try {
            return C2735c.m2495b(context, "key_s_p_dm", (String) null);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: l */
    public static String m2556l(Context context) {
        String strM2554j = m2554j(context);
        String strM2558a = C2740h.m2558a();
        String strReplace = C2740h.m2558a().replace(C2716d.m2397a(C2734b.f2442f), C2716d.m2397a(C2734b.f2443g));
        if (!TextUtils.isEmpty(strM2554j) && !strM2554j.equals("1") && strM2554j.equals("2")) {
            return strReplace;
        }
        return strM2558a;
    }

    /* renamed from: a */
    public static String m2541a(Context context, boolean z9) {
        String strM2552h = m2552h(context);
        if (strM2552h != null) {
            for (String str : f2483f) {
                if (strM2552h.equals(str)) {
                    return z9 ? "1" : "CT";
                }
            }
            for (String str2 : f2482e) {
                if (strM2552h.equals(str2)) {
                    return z9 ? "2" : "CM";
                }
            }
            for (String str3 : f2484g) {
                if (strM2552h.equals(str3)) {
                    return z9 ? "3" : "CU";
                }
            }
        }
        return z9 ? "0" : "UN";
    }

    /* renamed from: a */
    public static void m2542a(Context context, long j9) {
        try {
            C2735c.m2491a(context, "key_s_p_dm_time", j9);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m2543a(Context context, String str) {
        try {
            C2735c.m2490a(context, "key_s_p_dm", str);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
