package p056c2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;
import p056c2.C3086a;
import p502d2.C32376a;
import p731l2.C37307a;
import p731l2.C37308b;
import p757m2.C37609c;
import p774n2.C37846b;
import p774n2.C37848d;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3087b {

    /* renamed from: A */
    public static final String f3533A = "H5PayNetworkError";

    /* renamed from: A0 */
    public static final String f3534A0 = "TbStart";

    /* renamed from: B */
    public static final String f3535B = "H5AuthNetworkError";

    /* renamed from: B0 */
    public static final String f3536B0 = "TbCancel";

    /* renamed from: C */
    public static final String f3537C = "SSLError";

    /* renamed from: C0 */
    public static final String f3538C0 = "TbUnknown";

    /* renamed from: D */
    public static final String f3539D = "SSLProceed";

    /* renamed from: D0 */
    public static final String f3540D0 = "TbOk";

    /* renamed from: E */
    public static final String f3541E = "SSLDenied";

    /* renamed from: E0 */
    public static final String f3542E0 = "TbActFail";

    /* renamed from: F */
    public static final String f3543F = "H5PayDataAnalysisError";

    /* renamed from: F0 */
    public static final String f3544F0 = "tid_context_null";

    /* renamed from: G */
    public static final String f3545G = "H5AuthDataAnalysisError";

    /* renamed from: G0 */
    public static final String f3546G0 = "partner";

    /* renamed from: H */
    public static final String f3547H = "PublicKeyUnmatch";

    /* renamed from: H0 */
    public static final String f3548H0 = "out_trade_no";

    /* renamed from: I */
    public static final String f3549I = "ClientBindFailed";

    /* renamed from: I0 */
    public static final String f3550I0 = "trade_no";

    /* renamed from: J */
    public static final String f3551J = "TriDesEncryptError";

    /* renamed from: J0 */
    public static final String f3552J0 = "biz_content";

    /* renamed from: K */
    public static final String f3553K = "TriDesDecryptError";

    /* renamed from: K0 */
    public static final String f3554K0 = "app_id";

    /* renamed from: L */
    public static final String f3555L = "ClientBindException";

    /* renamed from: M */
    public static final String f3556M = "SaveTradeTokenError";

    /* renamed from: N */
    public static final String f3557N = "ClientBindServiceFailed";

    /* renamed from: O */
    public static final String f3558O = "TryStartServiceEx";

    /* renamed from: P */
    public static final String f3559P = "BindWaitTimeoutEx";

    /* renamed from: Q */
    public static final String f3560Q = "CheckClientExistEx";

    /* renamed from: R */
    public static final String f3561R = "CheckClientSignEx";

    /* renamed from: S */
    public static final String f3562S = "GetInstalledAppEx";

    /* renamed from: T */
    public static final String f3563T = "ParserTidClientKeyEx";

    /* renamed from: U */
    public static final String f3564U = "PgApiInvoke";

    /* renamed from: V */
    public static final String f3565V = "PgBindStarting";

    /* renamed from: W */
    public static final String f3566W = "PgBinded";

    /* renamed from: X */
    public static final String f3567X = "PgBindEnd";

    /* renamed from: Y */
    public static final String f3568Y = "PgBindPay";

    /* renamed from: Z */
    public static final String f3569Z = "PgReturn";

    /* renamed from: a0 */
    public static final String f3570a0 = "PgReturnV";

    /* renamed from: b0 */
    public static final String f3571b0 = "PgWltVer";

    /* renamed from: c0 */
    public static final String f3572c0 = "PgOpenStarting";

    /* renamed from: d0 */
    public static final String f3573d0 = "ErrIntentEx";

    /* renamed from: e0 */
    public static final String f3574e0 = "ErrActNull";

    /* renamed from: f0 */
    public static final String f3575f0 = "ErrActNull";

    /* renamed from: g0 */
    public static final String f3576g0 = "GetInstalledAppEx";

    /* renamed from: h0 */
    public static final String f3577h0 = "StartLaunchAppTransEx";

    /* renamed from: i0 */
    public static final String f3578i0 = "CheckLaunchAppExistEx";

    /* renamed from: j0 */
    public static final String f3579j0 = "LogCurrentAppLaunchSwitch";

    /* renamed from: k */
    public static final String f3580k = "net";

    /* renamed from: k0 */
    public static final String f3581k0 = "LogCurrentQueryTime";

    /* renamed from: l */
    public static final String f3582l = "biz";

    /* renamed from: l0 */
    public static final String f3583l0 = "LogCalledPackage";

    /* renamed from: m */
    public static final String f3584m = "cp";

    /* renamed from: m0 */
    public static final String f3585m0 = "LogBindCalledH5";

    /* renamed from: n */
    public static final String f3586n = "auth";

    /* renamed from: n0 */
    public static final String f3587n0 = "LogCalledH5";

    /* renamed from: o */
    public static final String f3588o = "third";

    /* renamed from: o0 */
    public static final String f3589o0 = "LogHkLoginByIntent";

    /* renamed from: p */
    public static final String f3590p = "tid";

    /* renamed from: p0 */
    public static final String f3591p0 = "SchemePayWrongHashEx";

    /* renamed from: q */
    public static final String f3592q = "wlt";

    /* renamed from: q0 */
    public static final String f3593q0 = "LogAppLaunchSwitchEnabled";

    /* renamed from: r */
    public static final String f3594r = "FormatResultEx";

    /* renamed from: r0 */
    public static final String f3595r0 = "LogAppFetchConfigTimeout";

    /* renamed from: s */
    public static final String f3596s = "GetApdidEx";

    /* renamed from: s0 */
    public static final String f3597s0 = "H5CbUrlEmpty";

    /* renamed from: t */
    public static final String f3598t = "GetApdidNull";

    /* renamed from: t0 */
    public static final String f3599t0 = "H5CbEx";

    /* renamed from: u */
    public static final String f3600u = "GetApdidTimeout";

    /* renamed from: u0 */
    public static final String f3601u0 = "BuildSchemePayUriError";

    /* renamed from: v */
    public static final String f3602v = "GetUtdidEx";

    /* renamed from: v0 */
    public static final String f3603v0 = "StartActivityEx";

    /* renamed from: w */
    public static final String f3604w = "GetPackageInfoEx";

    /* renamed from: w0 */
    public static final String f3605w0 = "JSONEx";

    /* renamed from: x */
    public static final String f3606x = "NotIncludeSignatures";

    /* renamed from: x0 */
    public static final String f3607x0 = "ParseBundleSerializableError";

    /* renamed from: y */
    public static final String f3608y = "GetInstalledPackagesEx";

    /* renamed from: y0 */
    public static final String f3609y0 = "ParseSchemeQueryError";

    /* renamed from: z */
    public static final String f3610z = "GetPublicKeyFromSignEx";

    /* renamed from: z0 */
    public static final String f3611z0 = "TbChk";

    /* renamed from: a */
    public String f3612a;

    /* renamed from: b */
    public String f3613b;

    /* renamed from: c */
    public String f3614c;

    /* renamed from: d */
    public String f3615d;

    /* renamed from: e */
    public String f3616e;

    /* renamed from: f */
    public String f3617f;

    /* renamed from: g */
    public String f3618g;

    /* renamed from: h */
    public String f3619h = "";

    /* renamed from: i */
    public String f3620i = "";

    /* renamed from: j */
    public String f3621j;

    /* renamed from: q */
    public final synchronized void m5006q(String str, String str2, String str3) {
        try {
            C37848d.m155694i(C32376a.f125344x, String.format("event %s %s %s", str, str2, str3));
            String str4 = "";
            if (!TextUtils.isEmpty(this.f3619h)) {
                str4 = "^";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str4);
            sb2.append(String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", TextUtils.isEmpty(str) ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : m4997p(str), m4997p(str2), m4997p(str3), m4997p(m4996o())));
            this.f3619h += sb2.toString();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: s */
    public final synchronized void m5007s(String str, String str2, String str3) {
        try {
            C37848d.m155693h(C32376a.f125344x, String.format("err %s %s %s", str, str2, str3));
            String str4 = "";
            if (!TextUtils.isEmpty(this.f3620i)) {
                str4 = "^";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str4);
            sb2.append(String.format("%s,%s,%s,%s", str, str2, TextUtils.isEmpty(str3) ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : m4997p(str3), m4997p(m4996o())));
            this.f3620i += sb2.toString();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public static String m4989b(long j11) {
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", m4997p("15.8.02"), m4997p("h.a.3.8.02"), Constants.WAVE_SEPARATOR + j11);
    }

    /* renamed from: c */
    public static String m4990c(Context context) {
        String packageName;
        String str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                packageName = applicationContext.getPackageName();
                try {
                    PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(packageName, 64);
                    str = packageInfo.versionName + "|" + m4991d(packageInfo);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
        } else {
            packageName = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        return String.format("%s,%s,-,-,-", m4997p(packageName), m4997p(str));
    }

    /* renamed from: d */
    public static String m4991d(PackageInfo packageInfo) {
        Signature[] signatureArr;
        String strM155766l;
        if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length == 0) {
            return "0";
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                try {
                    strM155766l = C37855k.m155766l(null, signature.toByteArray());
                } catch (Throwable unused) {
                }
                String strSubstring = TextUtils.isEmpty(strM155766l) ? "?" : C37855k.m155745P(strM155766l).substring(0, 8);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(strSubstring);
            }
            return sb2.toString();
        } catch (Throwable unused2) {
            return "?";
        }
    }

    /* renamed from: f */
    public static String m4992f(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append(th2.getClass().getName());
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(th2.getMessage());
            stringBuffer.append(" 》 ");
            StackTraceElement[] stackTrace = th2.getStackTrace();
            if (stackTrace != null) {
                int i11 = 0;
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stringBuffer.append(stackTraceElement.toString());
                    stringBuffer.append(" 》 ");
                    i11++;
                    if (i11 > 5) {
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
    public static String m4993k() {
        return String.format("%s,%s", m4999u(), new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    /* renamed from: m */
    public static String m4995m(String str) {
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
                    if (strArrSplit2[0].equalsIgnoreCase(f3546G0)) {
                        strReplace2 = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase(f3548H0)) {
                        string = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase(f3550I0)) {
                        strReplace = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase(f3552J0)) {
                        try {
                            JSONObject jSONObject = new JSONObject(C37855k.m155746Q(C37307a.m153485o(), strArrSplit2[1]));
                            if (TextUtils.isEmpty(string)) {
                                string = jSONObject.getString(f3548H0);
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (strArrSplit2[0].equalsIgnoreCase("app_id") && TextUtils.isEmpty(strReplace2)) {
                        strReplace2 = strArrSplit2[1];
                    }
                }
            }
        } else {
            string = null;
            strReplace = null;
        }
        return String.format("%s,%s,-,%s,-,-,-", m4997p(strReplace), m4997p(string), m4997p(strReplace2));
    }

    /* renamed from: o */
    public static String m4996o() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    /* renamed from: g */
    public void m5001g(String str, String str2) {
        m5006q("", str, str2);
    }

    /* renamed from: h */
    public void m5002h(String str, String str2, String str3) {
        m5006q("", str, str2 + "|" + str3);
    }

    /* renamed from: t */
    public final boolean m5008t() {
        return TextUtils.isEmpty(this.f3620i);
    }

    public C3087b(Context context, boolean z11) {
        long jM4987a;
        context = context != null ? context.getApplicationContext() : context;
        this.f3612a = m4993k();
        this.f3614c = m4990c(context);
        if (z11) {
            jM4987a = 0;
        } else {
            jM4987a = C3086a.c.m4987a(context);
        }
        this.f3615d = m4989b(jM4987a);
        this.f3616e = m4988a();
        this.f3617f = m4994l(context);
        this.f3618g = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        this.f3621j = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    }

    /* renamed from: a */
    public static String m4988a() {
        return String.format("%s,%s,-,-,-", m4997p(C37609c.m154580a(C37308b.m153502e().m153506c()).m154589i()), m4997p(C37308b.m153502e().m153507d()));
    }

    /* renamed from: l */
    public static String m4994l(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", m4997p(C37846b.m155679f(context)), "android", m4997p(Build.VERSION.RELEASE), m4997p(Build.MODEL), Constants.ACCEPT_TIME_SEPARATOR_SERVER, m4997p(C37846b.m155678d(context).m155683e()), m4997p(C37846b.m155680g(context).m12030b()), "gw", m4997p(C37846b.m155678d(context).m155682c()));
    }

    /* renamed from: p */
    public static String m4997p(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("^", Constants.WAVE_SEPARATOR).replace("#", "＃");
    }

    /* renamed from: r */
    public static String m4998r(String str) {
        if (TextUtils.isEmpty(str)) {
            return Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        return str;
    }

    /* renamed from: u */
    public static String m4999u() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "12345678uuid";
        }
    }

    /* renamed from: e */
    public String m5000e(String str) {
        String strM4995m = m4995m(str);
        this.f3613b = strM4995m;
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.f3612a, strM4995m, this.f3614c, this.f3615d, this.f3616e, this.f3617f, this.f3618g, m4998r(this.f3619h), m4998r(this.f3620i), this.f3621j);
    }

    /* renamed from: i */
    public void m5003i(String str, String str2, Throwable th2) {
        m5007s(str, str2, m4992f(th2));
    }

    /* renamed from: j */
    public void m5004j(String str, String str2, Throwable th2, String str3) {
        m5007s(str, str2, str3 + ": " + m4992f(th2));
    }

    /* renamed from: n */
    public void m5005n(String str, String str2, String str3) {
        m5007s(str, str2, str3);
    }
}
