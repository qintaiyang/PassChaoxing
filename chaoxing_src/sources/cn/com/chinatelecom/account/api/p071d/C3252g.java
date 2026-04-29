package cn.com.chinatelecom.account.api.p071d;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.p068a.C3229d;
import com.tencent.connect.common.Constants;
import java.lang.reflect.Method;

/* renamed from: cn.com.chinatelecom.account.api.d.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3252g {

    /* renamed from: e */
    private static final String[] f4183e = {"46000", "46002", "46004", "46007", "46008"};

    /* renamed from: f */
    private static final String[] f4184f = {"46003", "46005", "46011"};

    /* renamed from: g */
    private static final String[] f4185g = {"46001", "46006", "46009"};

    /* renamed from: a */
    public static String f4179a = null;

    /* renamed from: b */
    public static String f4180b = null;

    /* renamed from: c */
    public static String f4181c = null;

    /* renamed from: d */
    public static String f4182d = "0";

    /* renamed from: a */
    private static int m5829a(int i11) {
        int i12 = -101;
        if (i11 != -101) {
            i12 = -1;
            if (i11 != -1) {
                switch (i11) {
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
                        return i11;
                }
            }
        }
        return i12;
    }

    /* renamed from: b */
    public static String m5835b() {
        return f4180b != null ? "https://open.e.189.cn/openapi/special/getTimeStamp.do".replace(C3229d.m5688a(C3247b.f4145h), f4180b) : "https://open.e.189.cn/openapi/special/getTimeStamp.do";
    }

    /* renamed from: c */
    public static String m5837c() {
        String str = f4181c;
        return str != null ? "https://api-e189.21cn.com/gw/client/accountMsg.do".replace("e189.21cn.com", str) : "https://api-e189.21cn.com/gw/client/accountMsg.do";
    }

    /* renamed from: d */
    public static boolean m5839d(Context context) {
        if (context == null) {
            return true;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", null);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(connectivityManager, null)).booleanValue();
        } catch (Throwable th2) {
            C3225a.m5673a("NetUtil", "isMobileEnable error ", th2);
            return true;
        }
    }

    /* renamed from: i */
    public static String m5844i(Context context) {
        return m5832a(context, true);
    }

    /* renamed from: m */
    private static int m5848m(Context context) {
        int subtype = 0;
        try {
            NetworkInfo networkInfoM5830a = m5830a(context);
            if (networkInfoM5830a != null && networkInfoM5830a.isAvailable() && networkInfoM5830a.isConnected()) {
                int type = networkInfoM5830a.getType();
                if (type == 1) {
                    subtype = -101;
                } else if (type == 0) {
                    try {
                        subtype = ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    if (subtype == 0) {
                        subtype = networkInfoM5830a.getSubtype();
                    }
                }
            } else {
                subtype = -1;
            }
        } catch (NullPointerException | Exception e12) {
            e12.printStackTrace();
        }
        return m5829a(subtype);
    }

    /* renamed from: a */
    public static NetworkInfo m5830a(Context context) {
        if (context == null) {
            return null;
        }
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    /* renamed from: b */
    public static boolean m5836b(Context context) {
        NetworkInfo networkInfoM5830a = m5830a(context);
        return networkInfoM5830a != null && networkInfoM5830a.isAvailable();
    }

    /* renamed from: c */
    public static boolean m5838c(Context context) {
        NetworkInfo networkInfoM5830a = m5830a(context);
        return networkInfoM5830a != null && networkInfoM5830a.getType() == 0;
    }

    /* renamed from: h */
    public static String m5843h(Context context) {
        try {
            String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            return !TextUtils.isEmpty(simOperator) ? simOperator : "00000";
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "00000";
        }
    }

    /* renamed from: k */
    public static long m5846k(Context context) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(C3248c.m5784b(context, "key_s_p_dm_time", 0L));
        } catch (Exception e11) {
            e11.printStackTrace();
            lValueOf = null;
        }
        return lValueOf.longValue();
    }

    /* renamed from: a */
    public static String m5831a() {
        return f4179a;
    }

    /* renamed from: e */
    public static String m5840e(Context context) {
        int iM5848m = m5848m(context);
        if (iM5848m != -101) {
            if (iM5848m == -1 || iM5848m == 0) {
                return "null";
            }
            if (iM5848m != 1) {
                if (iM5848m != 2) {
                    if (iM5848m != 3) {
                        if (iM5848m != 4) {
                            return Integer.toString(iM5848m);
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
    public static String m5841f(Context context) {
        String strM5840e = m5840e(context);
        if (strM5840e != null && strM5840e.equals("WIFI") && m5839d(context)) {
            return "BOTH";
        }
        return strM5840e;
    }

    /* renamed from: g */
    public static String m5842g(Context context) {
        String strM5841f = m5841f(context);
        if (!TextUtils.isEmpty(strM5841f) && !strM5841f.equals("null")) {
            if (strM5841f.equals("2G")) {
                return "10";
            }
            if (strM5841f.equals("3G")) {
                return "11";
            }
            if (strM5841f.equals("4G")) {
                return "12";
            }
            if (strM5841f.equals("5G")) {
                return Constants.VIA_REPORT_TYPE_START_WAP;
            }
            if (strM5841f.equals("WIFI")) {
                return "13";
            }
            if (strM5841f.equals("BOTH")) {
                return "14";
            }
        }
        return "15";
    }

    /* renamed from: j */
    public static String m5845j(Context context) {
        if (System.currentTimeMillis() - m5846k(context) > 172800000) {
            return null;
        }
        try {
            return C3248c.m5786b(context, "key_s_p_dm", (String) null);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: l */
    public static String m5847l(Context context) {
        String strM5845j = m5845j(context);
        String strM5849a = C3253h.m5849a();
        String strReplace = C3253h.m5849a().replace(C3229d.m5688a(C3247b.f4143f), C3229d.m5688a(C3247b.f4144g));
        if (!TextUtils.isEmpty(strM5845j) && !strM5845j.equals("1") && strM5845j.equals("2")) {
            return strReplace;
        }
        return strM5849a;
    }

    /* renamed from: a */
    public static String m5832a(Context context, boolean z11) {
        String strM5843h = m5843h(context);
        if (strM5843h != null) {
            for (String str : f4184f) {
                if (strM5843h.equals(str)) {
                    return z11 ? "1" : "CT";
                }
            }
            for (String str2 : f4183e) {
                if (strM5843h.equals(str2)) {
                    return z11 ? "2" : "CM";
                }
            }
            for (String str3 : f4185g) {
                if (strM5843h.equals(str3)) {
                    return z11 ? "3" : "CU";
                }
            }
        }
        return z11 ? "0" : "UN";
    }

    /* renamed from: a */
    public static void m5833a(Context context, long j11) {
        try {
            C3248c.m5782a(context, "key_s_p_dm_time", j11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m5834a(Context context, String str) {
        try {
            C3248c.m5781a(context, "key_s_p_dm", str);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
