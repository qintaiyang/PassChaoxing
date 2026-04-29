package p026c2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;
import p026c2.C2655a;
import p180d2.C5692a;
import p264l2.C6120a;
import p264l2.C6121b;
import p274m2.C6221c;
import p284n2.C6269b;
import p284n2.C6271d;
import p284n2.C6278k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2656b {

    /* renamed from: A */
    public static final String f2076A = "H5PayNetworkError";

    /* renamed from: A0 */
    public static final String f2077A0 = "TbStart";

    /* renamed from: B */
    public static final String f2078B = "H5AuthNetworkError";

    /* renamed from: B0 */
    public static final String f2079B0 = "TbCancel";

    /* renamed from: C */
    public static final String f2080C = "SSLError";

    /* renamed from: C0 */
    public static final String f2081C0 = "TbUnknown";

    /* renamed from: D */
    public static final String f2082D = "SSLProceed";

    /* renamed from: D0 */
    public static final String f2083D0 = "TbOk";

    /* renamed from: E */
    public static final String f2084E = "SSLDenied";

    /* renamed from: E0 */
    public static final String f2085E0 = "TbActFail";

    /* renamed from: F */
    public static final String f2086F = "H5PayDataAnalysisError";

    /* renamed from: F0 */
    public static final String f2087F0 = "tid_context_null";

    /* renamed from: G */
    public static final String f2088G = "H5AuthDataAnalysisError";

    /* renamed from: G0 */
    public static final String f2089G0 = "partner";

    /* renamed from: H */
    public static final String f2090H = "PublicKeyUnmatch";

    /* renamed from: H0 */
    public static final String f2091H0 = "out_trade_no";

    /* renamed from: I */
    public static final String f2092I = "ClientBindFailed";

    /* renamed from: I0 */
    public static final String f2093I0 = "trade_no";

    /* renamed from: J */
    public static final String f2094J = "TriDesEncryptError";

    /* renamed from: J0 */
    public static final String f2095J0 = "biz_content";

    /* renamed from: K */
    public static final String f2096K = "TriDesDecryptError";

    /* renamed from: K0 */
    public static final String f2097K0 = "app_id";

    /* renamed from: L */
    public static final String f2098L = "ClientBindException";

    /* renamed from: M */
    public static final String f2099M = "SaveTradeTokenError";

    /* renamed from: N */
    public static final String f2100N = "ClientBindServiceFailed";

    /* renamed from: O */
    public static final String f2101O = "TryStartServiceEx";

    /* renamed from: P */
    public static final String f2102P = "BindWaitTimeoutEx";

    /* renamed from: Q */
    public static final String f2103Q = "CheckClientExistEx";

    /* renamed from: R */
    public static final String f2104R = "CheckClientSignEx";

    /* renamed from: S */
    public static final String f2105S = "GetInstalledAppEx";

    /* renamed from: T */
    public static final String f2106T = "ParserTidClientKeyEx";

    /* renamed from: U */
    public static final String f2107U = "PgApiInvoke";

    /* renamed from: V */
    public static final String f2108V = "PgBindStarting";

    /* renamed from: W */
    public static final String f2109W = "PgBinded";

    /* renamed from: X */
    public static final String f2110X = "PgBindEnd";

    /* renamed from: Y */
    public static final String f2111Y = "PgBindPay";

    /* renamed from: Z */
    public static final String f2112Z = "PgReturn";

    /* renamed from: a0 */
    public static final String f2113a0 = "PgReturnV";

    /* renamed from: b0 */
    public static final String f2114b0 = "PgWltVer";

    /* renamed from: c0 */
    public static final String f2115c0 = "PgOpenStarting";

    /* renamed from: d0 */
    public static final String f2116d0 = "ErrIntentEx";

    /* renamed from: e0 */
    public static final String f2117e0 = "ErrActNull";

    /* renamed from: f0 */
    public static final String f2118f0 = "ErrActNull";

    /* renamed from: g0 */
    public static final String f2119g0 = "GetInstalledAppEx";

    /* renamed from: h0 */
    public static final String f2120h0 = "StartLaunchAppTransEx";

    /* renamed from: i0 */
    public static final String f2121i0 = "CheckLaunchAppExistEx";

    /* renamed from: j0 */
    public static final String f2122j0 = "LogCurrentAppLaunchSwitch";

    /* renamed from: k */
    public static final String f2123k = "net";

    /* renamed from: k0 */
    public static final String f2124k0 = "LogCurrentQueryTime";

    /* renamed from: l */
    public static final String f2125l = "biz";

    /* renamed from: l0 */
    public static final String f2126l0 = "LogCalledPackage";

    /* renamed from: m */
    public static final String f2127m = "cp";

    /* renamed from: m0 */
    public static final String f2128m0 = "LogBindCalledH5";

    /* renamed from: n */
    public static final String f2129n = "auth";

    /* renamed from: n0 */
    public static final String f2130n0 = "LogCalledH5";

    /* renamed from: o */
    public static final String f2131o = "third";

    /* renamed from: o0 */
    public static final String f2132o0 = "LogHkLoginByIntent";

    /* renamed from: p */
    public static final String f2133p = "tid";

    /* renamed from: p0 */
    public static final String f2134p0 = "SchemePayWrongHashEx";

    /* renamed from: q */
    public static final String f2135q = "wlt";

    /* renamed from: q0 */
    public static final String f2136q0 = "LogAppLaunchSwitchEnabled";

    /* renamed from: r */
    public static final String f2137r = "FormatResultEx";

    /* renamed from: r0 */
    public static final String f2138r0 = "LogAppFetchConfigTimeout";

    /* renamed from: s */
    public static final String f2139s = "GetApdidEx";

    /* renamed from: s0 */
    public static final String f2140s0 = "H5CbUrlEmpty";

    /* renamed from: t */
    public static final String f2141t = "GetApdidNull";

    /* renamed from: t0 */
    public static final String f2142t0 = "H5CbEx";

    /* renamed from: u */
    public static final String f2143u = "GetApdidTimeout";

    /* renamed from: u0 */
    public static final String f2144u0 = "BuildSchemePayUriError";

    /* renamed from: v */
    public static final String f2145v = "GetUtdidEx";

    /* renamed from: v0 */
    public static final String f2146v0 = "StartActivityEx";

    /* renamed from: w */
    public static final String f2147w = "GetPackageInfoEx";

    /* renamed from: w0 */
    public static final String f2148w0 = "JSONEx";

    /* renamed from: x */
    public static final String f2149x = "NotIncludeSignatures";

    /* renamed from: x0 */
    public static final String f2150x0 = "ParseBundleSerializableError";

    /* renamed from: y */
    public static final String f2151y = "GetInstalledPackagesEx";

    /* renamed from: y0 */
    public static final String f2152y0 = "ParseSchemeQueryError";

    /* renamed from: z */
    public static final String f2153z = "GetPublicKeyFromSignEx";

    /* renamed from: z0 */
    public static final String f2154z0 = "TbChk";

    /* renamed from: a */
    public String f2155a;

    /* renamed from: b */
    public String f2156b;

    /* renamed from: c */
    public String f2157c;

    /* renamed from: d */
    public String f2158d;

    /* renamed from: e */
    public String f2159e;

    /* renamed from: f */
    public String f2160f;

    /* renamed from: g */
    public String f2161g;

    /* renamed from: h */
    public String f2162h = "";

    /* renamed from: i */
    public String f2163i = "";

    /* renamed from: j */
    public String f2164j;

    /* renamed from: q */
    public final synchronized void m2100q(String str, String str2, String str3) {
        try {
            C6271d.m20882i(C5692a.f17686x, String.format("event %s %s %s", str, str2, str3));
            String str4 = "";
            if (!TextUtils.isEmpty(this.f2162h)) {
                str4 = "^";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str4);
            sb.append(String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", TextUtils.isEmpty(str) ? "-" : m2091p(str), m2091p(str2), m2091p(str3), m2091p(m2090o())));
            this.f2162h += sb.toString();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: s */
    public final synchronized void m2101s(String str, String str2, String str3) {
        try {
            C6271d.m20881h(C5692a.f17686x, String.format("err %s %s %s", str, str2, str3));
            String str4 = "";
            if (!TextUtils.isEmpty(this.f2163i)) {
                str4 = "^";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str4);
            sb.append(String.format("%s,%s,%s,%s", str, str2, TextUtils.isEmpty(str3) ? "-" : m2091p(str3), m2091p(m2090o())));
            this.f2163i += sb.toString();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public static String m2083b(long j9) {
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", m2091p(C5692a.f17671i), m2091p(C5692a.f17670h), "~" + j9);
    }

    /* renamed from: c */
    public static String m2084c(Context context) {
        String packageName;
        String str = "-";
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                packageName = applicationContext.getPackageName();
                try {
                    PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(packageName, 64);
                    str = packageInfo.versionName + "|" + m2085d(packageInfo);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
        } else {
            packageName = "-";
        }
        return String.format("%s,%s,-,-,-", m2091p(packageName), m2091p(str));
    }

    /* renamed from: d */
    public static String m2085d(PackageInfo packageInfo) {
        Signature[] signatureArr;
        String strM20954l;
        if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length == 0) {
            return "0";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                try {
                    strM20954l = C6278k.m20954l(null, signature.toByteArray());
                } catch (Throwable unused) {
                }
                String strSubstring = TextUtils.isEmpty(strM20954l) ? "?" : C6278k.m20933P(strM20954l).substring(0, 8);
                sb.append("-");
                sb.append(strSubstring);
            }
            return sb.toString();
        } catch (Throwable unused2) {
            return "?";
        }
    }

    /* renamed from: f */
    public static String m2086f(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append(th.getClass().getName());
            stringBuffer.append(":");
            stringBuffer.append(th.getMessage());
            stringBuffer.append(" 》 ");
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null) {
                int i9 = 0;
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stringBuffer.append(stackTraceElement.toString());
                    stringBuffer.append(" 》 ");
                    i9++;
                    if (i9 > 5) {
                        break;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: k */
    public static String m2087k() {
        return String.format("%s,%s", m2093u(), new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    /* renamed from: m */
    public static String m2089m(String str) {
        String string;
        String strReplace;
        if (str == null) {
            str = "";
        }
        String[] strArrSplit = str.split("&");
        String strReplace2 = null;
        if (strArrSplit != null) {
            string = null;
            strReplace = null;
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split("=");
                if (strArrSplit2 != null && strArrSplit2.length == 2) {
                    if (strArrSplit2[0].equalsIgnoreCase(f2089G0)) {
                        strReplace2 = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase(f2091H0)) {
                        string = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase(f2093I0)) {
                        strReplace = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase(f2095J0)) {
                        try {
                            JSONObject jSONObject = new JSONObject(C6278k.m20934Q(C6120a.m20519o(), strArrSplit2[1]));
                            if (TextUtils.isEmpty(string)) {
                                string = jSONObject.getString(f2091H0);
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (strArrSplit2[0].equalsIgnoreCase(f2097K0) && TextUtils.isEmpty(strReplace2)) {
                        strReplace2 = strArrSplit2[1];
                    }
                }
            }
        } else {
            string = null;
            strReplace = null;
        }
        return String.format("%s,%s,-,%s,-,-,-", m2091p(strReplace), m2091p(string), m2091p(strReplace2));
    }

    /* renamed from: o */
    public static String m2090o() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    /* renamed from: g */
    public void m2095g(String str, String str2) {
        m2100q("", str, str2);
    }

    /* renamed from: h */
    public void m2096h(String str, String str2, String str3) {
        m2100q("", str, str2 + "|" + str3);
    }

    /* renamed from: t */
    public final boolean m2102t() {
        return TextUtils.isEmpty(this.f2163i);
    }

    public C2656b(Context context, boolean z9) {
        long jM2081a;
        context = context != null ? context.getApplicationContext() : context;
        this.f2155a = m2087k();
        this.f2157c = m2084c(context);
        if (z9) {
            jM2081a = 0;
        } else {
            jM2081a = C2655a.c.m2081a(context);
        }
        this.f2158d = m2083b(jM2081a);
        this.f2159e = m2082a();
        this.f2160f = m2088l(context);
        this.f2161g = "-";
        this.f2164j = "-";
    }

    /* renamed from: a */
    public static String m2082a() {
        return String.format("%s,%s,-,-,-", m2091p(C6221c.m20671a(C6121b.m20536e().m20540c()).m20680i()), m2091p(C6121b.m20536e().m20541d()));
    }

    /* renamed from: l */
    public static String m2088l(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", m2091p(C6269b.m20867f(context)), "android", m2091p(Build.VERSION.RELEASE), m2091p(Build.MODEL), "-", m2091p(C6269b.m20866d(context).m20871e()), m2091p(C6269b.m20868g(context).m8748b()), "gw", m2091p(C6269b.m20866d(context).m20870c()));
    }

    /* renamed from: p */
    public static String m2091p(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("^", "~").replace("#", "＃");
    }

    /* renamed from: r */
    public static String m2092r(String str) {
        if (TextUtils.isEmpty(str)) {
            return "-";
        }
        return str;
    }

    /* renamed from: u */
    public static String m2093u() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "12345678uuid";
        }
    }

    /* renamed from: e */
    public String m2094e(String str) {
        String strM2089m = m2089m(str);
        this.f2156b = strM2089m;
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.f2155a, strM2089m, this.f2157c, this.f2158d, this.f2159e, this.f2160f, this.f2161g, m2092r(this.f2162h), m2092r(this.f2163i), this.f2164j);
    }

    /* renamed from: i */
    public void m2097i(String str, String str2, Throwable th) {
        m2101s(str, str2, m2086f(th));
    }

    /* renamed from: j */
    public void m2098j(String str, String str2, Throwable th, String str3) {
        m2101s(str, str2, str3 + ": " + m2086f(th));
    }

    /* renamed from: n */
    public void m2099n(String str, String str2, String str3) {
        m2101s(str, str2, str3);
    }
}
