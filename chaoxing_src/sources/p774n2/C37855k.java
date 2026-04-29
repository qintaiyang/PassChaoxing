package p774n2;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpConstant;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alipay.sdk.app.EnumC4499c;
import com.alipay.sdk.app.EnvUtils;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import p038b2.C2853a;
import p038b2.C2854b;
import p056c2.C3086a;
import p056c2.C3087b;
import p502d2.C32376a;
import p533e2.C32695a;
import p731l2.C37307a;
import p731l2.C37308b;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37855k {

    /* renamed from: a */
    public static final String f139781a = "com.alipay.android.app";

    /* renamed from: b */
    public static final String f139782b = "com.eg.android.AlipayGphone";

    /* renamed from: c */
    public static final String f139783c = "com.eg.android.AlipayGphoneRC";

    /* renamed from: d */
    public static final int f139784d = 99;

    /* renamed from: e */
    public static final String[] f139785e = {"10.1.5.1013151", "10.1.5.1013148"};

    /* renamed from: f */
    public static final int f139786f = 125;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: n2.k$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Activity f139787a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Activity activity) {
            this.f139787a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f139787a.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: n2.k$b */
    public static class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Runnable f139788a;

        /* renamed from: b */
        public final /* synthetic */ ConditionVariable f139789b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(Runnable runnable, ConditionVariable conditionVariable) {
            this.f139788a = runnable;
            this.f139789b = conditionVariable;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.f139788a.run();
            } finally {
                this.f139789b.open();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n2.k$c */
    public static final class c {

        /* renamed from: a */
        public final PackageInfo f139790a;

        /* renamed from: b */
        public final int f139791b;

        /* renamed from: c */
        public final String f139792c;

        /* renamed from: a */
        public boolean m155781a() {
            return this.f139790a.versionCode < this.f139791b;
        }

        /* renamed from: b */
        public boolean m155782b(C37307a c37307a) {
            Signature[] signatureArr = this.f139790a.signatures;
            if (signatureArr != null && signatureArr.length != 0) {
                for (Signature signature : signatureArr) {
                    String strM155766l = C37855k.m155766l(c37307a, signature.toByteArray());
                    if (strM155766l != null && !TextUtils.equals(strM155766l, this.f139792c)) {
                        C3086a.m4975i(c37307a, C3087b.f3582l, C3087b.f3547H, String.format("Got %s, expected %s", strM155766l, this.f139792c));
                        return true;
                    }
                }
            }
            return false;
        }

        public c(PackageInfo packageInfo, int i11, String str) {
            this.f139790a = packageInfo;
            this.f139791b = i11;
            this.f139792c = str;
        }
    }

    /* renamed from: E */
    public static boolean m155734E(C37307a c37307a, Context context, List<C32695a.b> list) {
        try {
            for (C32695a.b bVar : list) {
                if (bVar != null) {
                    String str = bVar.f126282a;
                    if (EnvUtils.m11984b() && f139782b.equals(str)) {
                        str = f139783c;
                    }
                    try {
                        if (context.getPackageManager().getPackageInfo(str, 128) != null) {
                            return true;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        continue;
                    }
                }
            }
            return false;
        } catch (Throwable th2) {
            C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3578i0, th2);
            return false;
        }
    }

    /* renamed from: I */
    public static String m155738I(C37307a c37307a, String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod(C40592d.f148095f, String.class).invoke(null, str);
        } catch (Exception e11) {
            C3086a.m4975i(c37307a, C3087b.f3582l, "rflex", e11.getClass().getSimpleName());
            return null;
        }
    }

    /* renamed from: M */
    public static boolean m155742M(C37307a c37307a, String str) {
        int iM155735F;
        try {
            iM155735F = m155735F(str);
            C3086a.m4970d(c37307a, C3087b.f3582l, "bindExt", "" + iM155735F);
        } catch (Throwable unused) {
        }
        return C32695a.m132948H().m132982z() && (iM155735F & 2) == 2;
    }

    /* renamed from: P */
    public static String m155745P(String str) {
        return m155762h(str, true);
    }

    /* renamed from: W */
    public static boolean m155752W() {
        try {
            String[] strArrSplit = C32695a.m132948H().m132974r().split("\\|");
            String str = Build.MODEL;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            for (String str2 : strArrSplit) {
                if (TextUtils.equals(str, str2) || TextUtils.equals(str2, "all")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
            return false;
        }
    }

    /* renamed from: X */
    public static boolean m155753X(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m155757c(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode < 99;
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
            return false;
        }
    }

    /* renamed from: Y */
    public static boolean m155754Y(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(f139781a, 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static ActivityInfo m155755a(Context context) {
        try {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                for (ActivityInfo activityInfo : context.getPackageManager().getPackageInfo(context.getPackageName(), 1).activities) {
                    if (TextUtils.equals(activityInfo.name, activity.getClass().getName())) {
                        return activityInfo;
                    }
                }
            }
            return null;
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
            return null;
        }
    }

    /* renamed from: q */
    public static c m155771q(C37307a c37307a, Context context, List<C32695a.b> list) {
        c cVarM155770p;
        if (list == null) {
            return null;
        }
        for (C32695a.b bVar : list) {
            if (bVar != null && (cVarM155770p = m155770p(c37307a, context, bVar.f126282a, bVar.f126283b, bVar.f126284c)) != null && !cVarM155770p.m155782b(c37307a) && !cVarM155770p.m155781a()) {
                return cVarM155770p;
            }
        }
        return null;
    }

    /* renamed from: t */
    public static boolean m155774t(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            String[] strArr = f139785e;
            if (!TextUtils.equals(str, strArr[0])) {
                if (!TextUtils.equals(str, strArr[1])) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: u */
    public static boolean m155775u(Object obj, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return obj == null;
        }
        for (Object obj2 : objArr) {
            if ((obj == null && obj2 == null) || (obj != null && obj.equals(obj2))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B */
    public static String m155731B(Context context) {
        return "-1;-1";
    }

    /* renamed from: D */
    public static Map<String, String> m155733D(C37307a c37307a, String str) {
        HashMap map = new HashMap(4);
        int iIndexOf = str.indexOf(63);
        if (iIndexOf != -1 && iIndexOf < str.length() - 1) {
            for (String str2 : str.substring(iIndexOf + 1).split("&")) {
                int iIndexOf2 = str2.indexOf(61, 1);
                if (iIndexOf2 != -1 && iIndexOf2 < str2.length() - 1) {
                    map.put(str2.substring(0, iIndexOf2), m155746Q(c37307a, str2.substring(iIndexOf2 + 1)));
                }
            }
        }
        return map;
    }

    /* renamed from: G */
    public static String m155736G() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/version"), 256);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                Matcher matcher = Pattern.compile("\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)").matcher(line);
                if (!matcher.matches() || matcher.groupCount() < 4) {
                    return "Unavailable";
                }
                return matcher.group(1) + "\n" + matcher.group(2) + " " + matcher.group(3) + "\n" + matcher.group(4);
            } catch (Throwable th2) {
                bufferedReader.close();
                throw th2;
            }
        } catch (IOException unused) {
            return "Unavailable";
        }
    }

    /* renamed from: J */
    public static DisplayMetrics m155739J(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: L */
    public static boolean m155741L(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    /* renamed from: N */
    public static String m155743N() {
        return "Android " + Build.VERSION.RELEASE;
    }

    /* renamed from: Q */
    public static String m155746Q(C37307a c37307a, String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3543F, e11);
            return "";
        }
    }

    /* renamed from: T */
    public static JSONObject m155749T(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* renamed from: b */
    public static <T> T m155756b(WeakReference<T> weakReference) {
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: d */
    public static String m155758d(int i11) {
        Random random = new Random();
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < i11; i12++) {
            int iNextInt = random.nextInt(3);
            if (iNextInt == 0) {
                sb2.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 65.0d)));
            } else if (iNextInt == 1) {
                sb2.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 97.0d)));
            } else if (iNextInt == 2) {
                sb2.append(String.valueOf(new Random().nextInt(10)));
            }
        }
        return sb2.toString();
    }

    /* renamed from: e */
    public static String m155759e(Context context, String str) {
        String strSubstring = "";
        try {
            String string = "";
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    string = string + "#M";
                } else {
                    if (runningAppProcessInfo.processName.startsWith(str + Constants.COLON_SEPARATOR)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(string);
                        sb2.append("#");
                        sb2.append(runningAppProcessInfo.processName.replace(str + Constants.COLON_SEPARATOR, ""));
                        string = sb2.toString();
                    }
                }
            }
            strSubstring = string;
        } catch (Throwable unused) {
        }
        if (strSubstring.length() > 0) {
            strSubstring = strSubstring.substring(1);
        }
        return strSubstring.length() == 0 ? "N" : strSubstring;
    }

    /* renamed from: g */
    public static String m155761g(String str, String str2, String str3) {
        try {
            int iIndexOf = str3.indexOf(str) + str.length();
            if (iIndexOf <= str.length()) {
                return "";
            }
            int iIndexOf2 = !TextUtils.isEmpty(str2) ? str3.indexOf(str2, iIndexOf) : 0;
            return iIndexOf2 < 1 ? str3.substring(iIndexOf) : str3.substring(iIndexOf, iIndexOf2);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: h */
    public static String m155762h(String str, boolean z11) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            if (!z11 || bArrDigest.length <= 16) {
                return m155767m(bArrDigest);
            }
            byte[] bArr = new byte[16];
            System.arraycopy(bArrDigest, 0, bArr, 0, 16);
            return m155767m(bArr);
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* renamed from: i */
    public static String m155763i(C37307a c37307a) {
        return m155738I(c37307a, "ro.build.fingerprint");
    }

    /* renamed from: l */
    public static String m155766l(C37307a c37307a, byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance(C27341e.f103031b).generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e11) {
            C3086a.m4971e(c37307a, "auth", C3087b.f3610z, e11);
            return null;
        }
    }

    /* renamed from: m */
    public static String m155767m(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b11 : bArr) {
            sb2.append(Character.forDigit((b11 & InterfaceC3877j.a.f7822b0) >> 4, 16));
            sb2.append(Character.forDigit(b11 & 15, 16));
        }
        return sb2.toString();
    }

    /* renamed from: n */
    public static Map<String, String> m155768n(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            int iIndexOf = str2.indexOf("=", 1);
            if (-1 != iIndexOf) {
                map.put(str2.substring(0, iIndexOf), URLDecoder.decode(str2.substring(iIndexOf + 1)));
            }
        }
        return map;
    }

    /* renamed from: o */
    public static c m155769o(PackageInfo packageInfo, int i11, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new c(packageInfo, i11, str);
    }

    /* renamed from: r */
    public static JSONObject m155772r(Intent intent) {
        Bundle extras;
        JSONObject jSONObject = new JSONObject();
        if (intent != null && (extras = intent.getExtras()) != null) {
            for (String str : extras.keySet()) {
                try {
                    jSONObject.put(str, String.valueOf(extras.get(str)));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: s */
    public static boolean m155773s(long j11, Runnable runnable, String str) {
        if (runnable == null) {
            return false;
        }
        ConditionVariable conditionVariable = new ConditionVariable();
        Thread thread = new Thread(new b(runnable, conditionVariable));
        if (!TextUtils.isEmpty(str)) {
            thread.setName(str);
        }
        thread.start();
        try {
            if (j11 > 0) {
                return conditionVariable.block(j11);
            }
            conditionVariable.block();
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: v */
    public static boolean m155776v(C37307a c37307a, PackageInfo packageInfo) {
        String str = "";
        boolean z11 = false;
        if (packageInfo == null) {
            str = "info == null";
        } else {
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr == null) {
                str = "info.signatures == null";
            } else if (signatureArr.length <= 0) {
                str = "info.signatures.length <= 0";
            } else {
                z11 = true;
            }
        }
        if (!z11) {
            C3086a.m4975i(c37307a, "auth", C3087b.f3606x, str);
        }
        return z11;
    }

    /* renamed from: w */
    public static boolean m155777w(C37307a c37307a, String str) {
        try {
            String host = new URL(str).getHost();
            if (host.endsWith(C32376a.f125345y)) {
                return true;
            }
            return host.endsWith(C32376a.f125346z);
        } catch (Throwable th2) {
            C3086a.m4971e(c37307a, C3087b.f3582l, "ckUrlErr", th2);
            return false;
        }
    }

    /* renamed from: x */
    public static boolean m155778x(C37307a c37307a, String str, Activity activity) throws NumberFormatException {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (str.toLowerCase().startsWith(C32376a.f125332l.toLowerCase()) || str.toLowerCase().startsWith(C32376a.f125333m.toLowerCase())) {
            try {
                c cVarM155771q = m155771q(c37307a, activity, C2853a.f2835d);
                if (cVarM155771q != null && !cVarM155771q.m155781a() && !cVarM155771q.m155782b(c37307a)) {
                    if (str.startsWith("intent://platformapi/startapp")) {
                        str = str.replaceFirst("intent://platformapi/startapp\\?", C32376a.f125332l);
                    }
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                }
            } catch (Throwable unused) {
            }
            return true;
        }
        if (TextUtils.equals(str, C32376a.f125335o) || TextUtils.equals(str, C32376a.f125336p)) {
            C2854b.m3129c(C2854b.m3127a());
            activity.finish();
            return true;
        }
        if (!str.startsWith(C32376a.f125334n)) {
            return false;
        }
        try {
            String strSubstring2 = str.substring(str.indexOf(C32376a.f125334n) + 24);
            int i11 = Integer.parseInt(strSubstring2.substring(strSubstring2.lastIndexOf(C32376a.f125337q) + 10));
            if (i11 == EnumC4499c.SUCCEEDED.m12026b() || i11 == EnumC4499c.PAY_WAITTING.m12026b()) {
                if (C32376a.f125341u) {
                    StringBuilder sb2 = new StringBuilder();
                    String strDecode = URLDecoder.decode(str);
                    String strDecode2 = URLDecoder.decode(strDecode);
                    String str2 = strDecode2.substring(strDecode2.indexOf(C32376a.f125334n) + 24, strDecode2.lastIndexOf(C32376a.f125337q)).split(C32376a.f125339s)[0];
                    int iIndexOf = strDecode.indexOf(C32376a.f125339s) + 12;
                    sb2.append(str2);
                    sb2.append(C32376a.f125339s);
                    sb2.append(strDecode.substring(iIndexOf, strDecode.indexOf("&", iIndexOf)));
                    sb2.append(strDecode.substring(strDecode.indexOf("&", iIndexOf)));
                    strSubstring = sb2.toString();
                } else {
                    String strDecode3 = URLDecoder.decode(str);
                    strSubstring = strDecode3.substring(strDecode3.indexOf(C32376a.f125334n) + 24, strDecode3.lastIndexOf(C32376a.f125337q));
                }
                EnumC4499c enumC4499cM12022b = EnumC4499c.m12022b(i11);
                C2854b.m3129c(C2854b.m3128b(enumC4499cM12022b.m12026b(), enumC4499cM12022b.m12023a(), strSubstring));
            } else {
                EnumC4499c enumC4499cM12022b2 = EnumC4499c.m12022b(EnumC4499c.FAILED.m12026b());
                C2854b.m3129c(C2854b.m3128b(enumC4499cM12022b2.m12026b(), enumC4499cM12022b2.m12023a(), ""));
            }
        } catch (Exception unused2) {
            C2854b.m3129c(C2854b.m3134h());
        }
        activity.runOnUiThread(new a(activity));
        return true;
    }

    /* renamed from: y */
    public static int m155779y() {
        try {
            String lowerCase = Build.BRAND.toLowerCase();
            String lowerCase2 = Build.MANUFACTURER.toLowerCase();
            if (m155775u("huawei", lowerCase, lowerCase2)) {
                return 1;
            }
            if (m155775u("oppo", lowerCase, lowerCase2)) {
                return 2;
            }
            if (m155775u("vivo", lowerCase, lowerCase2)) {
                return 4;
            }
            if (m155775u("lenovo", lowerCase, lowerCase2)) {
                return 8;
            }
            if (m155775u("xiaomi", lowerCase, lowerCase2)) {
                return 16;
            }
            return m155775u("oneplus", lowerCase, lowerCase2) ? 32 : 0;
        } catch (Exception unused) {
            return 61440;
        }
    }

    /* renamed from: A */
    public static PackageInfo m155730A(Context context, String str) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, 192);
    }

    /* renamed from: C */
    public static String m155732C(String str) {
        if (EnvUtils.m11984b() && TextUtils.equals(str, f139783c)) {
            return "com.eg.android.AlipayGphoneRC.IAlixPay";
        }
        return "com.eg.android.AlipayGphone.IAlixPay";
    }

    /* renamed from: F */
    public static int m155735F(String str) {
        try {
            String strM132977u = C32695a.m132948H().m132977u();
            int i11 = 0;
            if (TextUtils.isEmpty(strM132977u)) {
                return 0;
            }
            if (m155760f(strM132977u, "").contains(str)) {
                i11 = 2;
            }
            return i11 | 1;
        } catch (Throwable unused) {
            return 61440;
        }
    }

    /* renamed from: H */
    public static String m155737H(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    /* renamed from: K */
    public static String m155740K() throws IOException {
        String strM155736G = m155736G();
        int iIndexOf = strM155736G.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (iIndexOf != -1) {
            strM155736G = strM155736G.substring(0, iIndexOf);
        }
        int iIndexOf2 = strM155736G.indexOf("\n");
        if (iIndexOf2 != -1) {
            strM155736G = strM155736G.substring(0, iIndexOf2);
        }
        return "Linux " + strM155736G;
    }

    /* renamed from: O */
    public static String m155744O(Context context) {
        String strM155729b = C37854j.m155729b(context);
        return strM155729b.substring(0, strM155729b.indexOf(HttpConstant.SCHEME_SPLIT));
    }

    /* renamed from: R */
    public static int m155747R() {
        try {
            return Process.myUid();
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
            return ErrorConstant.ERROR_NO_NETWORK;
        }
    }

    /* renamed from: S */
    public static String m155748S(Context context) {
        DisplayMetrics displayMetricsM155739J = m155739J(context);
        return displayMetricsM155739J.widthPixels + "*" + displayMetricsM155739J.heightPixels;
    }

    /* renamed from: U */
    public static String m155750U(Context context) throws IOException {
        return " (" + m155743N() + ";" + m155740K() + ";" + m155737H(context) + ";;" + m155748S(context) + ")(sdk android)";
    }

    /* renamed from: V */
    public static String m155751V(String str) {
        try {
            Uri uri = Uri.parse(str);
            return String.format("%s%s", uri.getAuthority(), uri.getPath());
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
            return Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
    }

    /* renamed from: c */
    public static String m155757c() {
        if (EnvUtils.m11984b()) {
            return f139783c;
        }
        try {
            return C2853a.f2835d.get(0).f126282a;
        } catch (Throwable unused) {
            return f139782b;
        }
    }

    /* renamed from: f */
    public static String m155760f(String str, String str2) {
        String string = Settings.Secure.getString(((Application) C37308b.m153502e().m153506c()).getContentResolver(), str);
        if (string != null) {
            return string;
        }
        return str2;
    }

    /* renamed from: j */
    public static String m155764j(C37307a c37307a, Context context) {
        return m155765k(c37307a, context, context.getPackageName());
    }

    /* renamed from: k */
    public static String m155765k(C37307a c37307a, Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).versionName;
        } catch (Throwable th2) {
            C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3604w, th2);
            return "";
        }
    }

    /* renamed from: p */
    public static c m155770p(C37307a c37307a, Context context, String str, int i11, String str2) {
        PackageInfo packageInfoM155730A;
        if (EnvUtils.m11984b() && f139782b.equals(str)) {
            str = f139783c;
        }
        try {
            packageInfoM155730A = m155730A(context, str);
        } catch (Throwable th2) {
            C3086a.m4975i(c37307a, "auth", C3087b.f3604w, th2.getMessage());
            packageInfoM155730A = null;
        }
        if (!m155776v(c37307a, packageInfoM155730A)) {
            return null;
        }
        return m155769o(packageInfoM155730A, i11, str2);
    }

    /* renamed from: z */
    public static int m155780z(int i11) {
        return i11 / 100000;
    }
}
