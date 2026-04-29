package p284n2;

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
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alipay.sdk.app.EnumC3973c;
import com.alipay.sdk.app.EnvUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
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
import p026c2.C2655a;
import p026c2.C2656b;
import p179d1.InterfaceC5687r;
import p180d2.C5692a;
import p192e2.C5792a;
import p264l2.C6120a;
import p264l2.C6121b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6278k {

    /* renamed from: a */
    public static final String f19322a = "com.alipay.android.app";

    /* renamed from: b */
    public static final String f19323b = "com.eg.android.AlipayGphone";

    /* renamed from: c */
    public static final String f19324c = "com.eg.android.AlipayGphoneRC";

    /* renamed from: d */
    public static final int f19325d = 99;

    /* renamed from: e */
    public static final String[] f19326e = {"10.1.5.1013151", "10.1.5.1013148"};

    /* renamed from: f */
    public static final int f19327f = 125;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: n2.k$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Activity f19328a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Activity activity) {
            this.f19328a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f19328a.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: n2.k$b */
    public static class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Runnable f19329a;

        /* renamed from: b */
        public final /* synthetic */ ConditionVariable f19330b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(Runnable runnable, ConditionVariable conditionVariable) {
            this.f19329a = runnable;
            this.f19330b = conditionVariable;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.f19329a.run();
            } finally {
                this.f19330b.open();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n2.k$c */
    public static final class c {

        /* renamed from: a */
        public final PackageInfo f19331a;

        /* renamed from: b */
        public final int f19332b;

        /* renamed from: c */
        public final String f19333c;

        /* renamed from: a */
        public boolean m20969a() {
            return this.f19331a.versionCode < this.f19332b;
        }

        /* renamed from: b */
        public boolean m20970b(C6120a c6120a) {
            Signature[] signatureArr = this.f19331a.signatures;
            if (signatureArr != null && signatureArr.length != 0) {
                for (Signature signature : signatureArr) {
                    String strM20954l = C6278k.m20954l(c6120a, signature.toByteArray());
                    if (strM20954l != null && !TextUtils.equals(strM20954l, this.f19333c)) {
                        C2655a.m2069i(c6120a, C2656b.f2125l, C2656b.f2090H, String.format("Got %s, expected %s", strM20954l, this.f19333c));
                        return true;
                    }
                }
            }
            return false;
        }

        public c(PackageInfo packageInfo, int i9, String str) {
            this.f19331a = packageInfo;
            this.f19332b = i9;
            this.f19333c = str;
        }
    }

    /* renamed from: E */
    public static boolean m20922E(C6120a c6120a, Context context, List<C5792a.b> list) {
        try {
            for (C5792a.b bVar : list) {
                if (bVar != null) {
                    String str = bVar.f18182a;
                    if (EnvUtils.m8702b() && f19323b.equals(str)) {
                        str = f19324c;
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
        } catch (Throwable th) {
            C2655a.m2065e(c6120a, C2656b.f2125l, C2656b.f2121i0, th);
            return false;
        }
    }

    /* renamed from: I */
    public static String m20926I(C6120a c6120a, String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e10) {
            C2655a.m2069i(c6120a, C2656b.f2125l, "rflex", e10.getClass().getSimpleName());
            return null;
        }
    }

    /* renamed from: M */
    public static boolean m20930M(C6120a c6120a, String str) {
        int iM20923F;
        try {
            iM20923F = m20923F(str);
            C2655a.m2064d(c6120a, C2656b.f2125l, "bindExt", "" + iM20923F);
        } catch (Throwable unused) {
        }
        return C5792a.m19402H().m19436z() && (iM20923F & 2) == 2;
    }

    /* renamed from: P */
    public static String m20933P(String str) {
        return m20950h(str, true);
    }

    /* renamed from: W */
    public static boolean m20940W() {
        try {
            String[] strArrSplit = C5792a.m19402H().m19428r().split("\\|");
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
        } catch (Throwable th) {
            C6271d.m20878e(th);
            return false;
        }
    }

    /* renamed from: X */
    public static boolean m20941X(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m20945c(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode < 99;
        } catch (Throwable th) {
            C6271d.m20878e(th);
            return false;
        }
    }

    /* renamed from: Y */
    public static boolean m20942Y(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(f19322a, 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static ActivityInfo m20943a(Context context) {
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
        } catch (Throwable th) {
            C6271d.m20878e(th);
            return null;
        }
    }

    /* renamed from: q */
    public static c m20959q(C6120a c6120a, Context context, List<C5792a.b> list) {
        c cVarM20958p;
        if (list == null) {
            return null;
        }
        for (C5792a.b bVar : list) {
            if (bVar != null && (cVarM20958p = m20958p(c6120a, context, bVar.f18182a, bVar.f18183b, bVar.f18184c)) != null && !cVarM20958p.m20970b(c6120a) && !cVarM20958p.m20969a()) {
                return cVarM20958p;
            }
        }
        return null;
    }

    /* renamed from: t */
    public static boolean m20962t(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            String[] strArr = f19326e;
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
    public static boolean m20963u(Object obj, Object... objArr) {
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
    public static String m20919B(Context context) {
        return "-1;-1";
    }

    /* renamed from: D */
    public static Map<String, String> m20921D(C6120a c6120a, String str) {
        HashMap map = new HashMap(4);
        int iIndexOf = str.indexOf(63);
        if (iIndexOf != -1 && iIndexOf < str.length() - 1) {
            for (String str2 : str.substring(iIndexOf + 1).split("&")) {
                int iIndexOf2 = str2.indexOf(61, 1);
                if (iIndexOf2 != -1 && iIndexOf2 < str2.length() - 1) {
                    map.put(str2.substring(0, iIndexOf2), m20934Q(c6120a, str2.substring(iIndexOf2 + 1)));
                }
            }
        }
        return map;
    }

    /* renamed from: G */
    public static String m20924G() throws IOException {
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
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        } catch (IOException unused) {
            return "Unavailable";
        }
    }

    /* renamed from: J */
    public static DisplayMetrics m20927J(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: L */
    public static boolean m20929L(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    /* renamed from: N */
    public static String m20931N() {
        return "Android " + Build.VERSION.RELEASE;
    }

    /* renamed from: Q */
    public static String m20934Q(C6120a c6120a, String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e10) {
            C2655a.m2065e(c6120a, C2656b.f2125l, C2656b.f2086F, e10);
            return "";
        }
    }

    /* renamed from: T */
    public static JSONObject m20937T(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* renamed from: b */
    public static <T> T m20944b(WeakReference<T> weakReference) {
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: d */
    public static String m20946d(int i9) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < i9; i10++) {
            int iNextInt = random.nextInt(3);
            if (iNextInt == 0) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 65.0d)));
            } else if (iNextInt == 1) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 97.0d)));
            } else if (iNextInt == 2) {
                sb.append(String.valueOf(new Random().nextInt(10)));
            }
        }
        return sb.toString();
    }

    /* renamed from: e */
    public static String m20947e(Context context, String str) {
        String strSubstring = "";
        try {
            String string = "";
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    string = string + "#M";
                } else {
                    if (runningAppProcessInfo.processName.startsWith(str + ":")) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(string);
                        sb.append("#");
                        sb.append(runningAppProcessInfo.processName.replace(str + ":", ""));
                        string = sb.toString();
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
    public static String m20949g(String str, String str2, String str3) {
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
    public static String m20950h(String str, boolean z9) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            if (!z9 || bArrDigest.length <= 16) {
                return m20955m(bArrDigest);
            }
            byte[] bArr = new byte[16];
            System.arraycopy(bArrDigest, 0, bArr, 0, 16);
            return m20955m(bArr);
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* renamed from: i */
    public static String m20951i(C6120a c6120a) {
        return m20926I(c6120a, "ro.build.fingerprint");
    }

    /* renamed from: l */
    public static String m20954l(C6120a c6120a, byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e10) {
            C2655a.m2065e(c6120a, C2656b.f2129n, C2656b.f2153z, e10);
            return null;
        }
    }

    /* renamed from: m */
    public static String m20955m(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(Character.forDigit((b2 & InterfaceC3351j.a.f6095b0) >> 4, 16));
            sb.append(Character.forDigit(b2 & 15, 16));
        }
        return sb.toString();
    }

    /* renamed from: n */
    public static Map<String, String> m20956n(String str) {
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
    public static c m20957o(PackageInfo packageInfo, int i9, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new c(packageInfo, i9, str);
    }

    /* renamed from: r */
    public static JSONObject m20960r(Intent intent) {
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
    public static boolean m20961s(long j9, Runnable runnable, String str) {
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
            if (j9 > 0) {
                return conditionVariable.block(j9);
            }
            conditionVariable.block();
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: v */
    public static boolean m20964v(C6120a c6120a, PackageInfo packageInfo) {
        String str = "";
        boolean z9 = false;
        if (packageInfo == null) {
            str = "info == null";
        } else {
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr == null) {
                str = "info.signatures == null";
            } else if (signatureArr.length <= 0) {
                str = "info.signatures.length <= 0";
            } else {
                z9 = true;
            }
        }
        if (!z9) {
            C2655a.m2069i(c6120a, C2656b.f2129n, C2656b.f2149x, str);
        }
        return z9;
    }

    /* renamed from: w */
    public static boolean m20965w(C6120a c6120a, String str) {
        try {
            String host = new URL(str).getHost();
            if (host.endsWith(C5692a.f17687y)) {
                return true;
            }
            return host.endsWith(C5692a.f17688z);
        } catch (Throwable th) {
            C2655a.m2065e(c6120a, C2656b.f2125l, "ckUrlErr", th);
            return false;
        }
    }

    /* renamed from: x */
    public static boolean m20966x(C6120a c6120a, String str, Activity activity) throws NumberFormatException {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (str.toLowerCase().startsWith(C5692a.f17674l.toLowerCase()) || str.toLowerCase().startsWith(C5692a.f17675m.toLowerCase())) {
            try {
                c cVarM20959q = m20959q(c6120a, activity, b2.a.d);
                if (cVarM20959q != null && !cVarM20959q.m20969a() && !cVarM20959q.m20970b(c6120a)) {
                    if (str.startsWith("intent://platformapi/startapp")) {
                        str = str.replaceFirst("intent://platformapi/startapp\\?", C5692a.f17674l);
                    }
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                }
            } catch (Throwable unused) {
            }
            return true;
        }
        if (TextUtils.equals(str, C5692a.f17677o) || TextUtils.equals(str, C5692a.f17678p)) {
            b2.b.c(b2.b.a());
            activity.finish();
            return true;
        }
        if (!str.startsWith(C5692a.f17676n)) {
            return false;
        }
        try {
            String strSubstring2 = str.substring(str.indexOf(C5692a.f17676n) + 24);
            int i9 = Integer.parseInt(strSubstring2.substring(strSubstring2.lastIndexOf(C5692a.f17679q) + 10));
            if (i9 == EnumC3973c.SUCCEEDED.m8744b() || i9 == EnumC3973c.PAY_WAITTING.m8744b()) {
                if (C5692a.f17683u) {
                    StringBuilder sb = new StringBuilder();
                    String strDecode = URLDecoder.decode(str);
                    String strDecode2 = URLDecoder.decode(strDecode);
                    String str2 = strDecode2.substring(strDecode2.indexOf(C5692a.f17676n) + 24, strDecode2.lastIndexOf(C5692a.f17679q)).split(C5692a.f17681s)[0];
                    int iIndexOf = strDecode.indexOf(C5692a.f17681s) + 12;
                    sb.append(str2);
                    sb.append(C5692a.f17681s);
                    sb.append(strDecode.substring(iIndexOf, strDecode.indexOf("&", iIndexOf)));
                    sb.append(strDecode.substring(strDecode.indexOf("&", iIndexOf)));
                    strSubstring = sb.toString();
                } else {
                    String strDecode3 = URLDecoder.decode(str);
                    strSubstring = strDecode3.substring(strDecode3.indexOf(C5692a.f17676n) + 24, strDecode3.lastIndexOf(C5692a.f17679q));
                }
                EnumC3973c enumC3973cM8740b = EnumC3973c.m8740b(i9);
                b2.b.c(b2.b.b(enumC3973cM8740b.m8744b(), enumC3973cM8740b.m8741a(), strSubstring));
            } else {
                EnumC3973c enumC3973cM8740b2 = EnumC3973c.m8740b(EnumC3973c.FAILED.m8744b());
                b2.b.c(b2.b.b(enumC3973cM8740b2.m8744b(), enumC3973cM8740b2.m8741a(), ""));
            }
        } catch (Exception unused2) {
            b2.b.c(b2.b.h());
        }
        activity.runOnUiThread(new a(activity));
        return true;
    }

    /* renamed from: y */
    public static int m20967y() {
        try {
            String lowerCase = Build.BRAND.toLowerCase();
            String lowerCase2 = Build.MANUFACTURER.toLowerCase();
            if (m20963u("huawei", lowerCase, lowerCase2)) {
                return 1;
            }
            if (m20963u("oppo", lowerCase, lowerCase2)) {
                return 2;
            }
            if (m20963u("vivo", lowerCase, lowerCase2)) {
                return 4;
            }
            if (m20963u("lenovo", lowerCase, lowerCase2)) {
                return 8;
            }
            if (m20963u("xiaomi", lowerCase, lowerCase2)) {
                return 16;
            }
            return m20963u("oneplus", lowerCase, lowerCase2) ? 32 : 0;
        } catch (Exception unused) {
            return 61440;
        }
    }

    /* renamed from: A */
    public static PackageInfo m20918A(Context context, String str) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, InterfaceC5687r.f17574p1);
    }

    /* renamed from: C */
    public static String m20920C(String str) {
        if (EnvUtils.m8702b() && TextUtils.equals(str, f19324c)) {
            return "com.eg.android.AlipayGphoneRC.IAlixPay";
        }
        return "com.eg.android.AlipayGphone.IAlixPay";
    }

    /* renamed from: F */
    public static int m20923F(String str) {
        try {
            String strM19431u = C5792a.m19402H().m19431u();
            int i9 = 0;
            if (TextUtils.isEmpty(strM19431u)) {
                return 0;
            }
            if (m20948f(strM19431u, "").contains(str)) {
                i9 = 2;
            }
            return i9 | 1;
        } catch (Throwable unused) {
            return 61440;
        }
    }

    /* renamed from: H */
    public static String m20925H(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    /* renamed from: K */
    public static String m20928K() {
        String strM20924G = m20924G();
        int iIndexOf = strM20924G.indexOf("-");
        if (iIndexOf != -1) {
            strM20924G = strM20924G.substring(0, iIndexOf);
        }
        int iIndexOf2 = strM20924G.indexOf("\n");
        if (iIndexOf2 != -1) {
            strM20924G = strM20924G.substring(0, iIndexOf2);
        }
        return "Linux " + strM20924G;
    }

    /* renamed from: O */
    public static String m20932O(Context context) {
        String strM20917b = C6277j.m20917b(context);
        return strM20917b.substring(0, strM20917b.indexOf(HttpConstant.SCHEME_SPLIT));
    }

    /* renamed from: R */
    public static int m20935R() {
        try {
            return Process.myUid();
        } catch (Throwable th) {
            C6271d.m20878e(th);
            return ErrorConstant.ERROR_NO_NETWORK;
        }
    }

    /* renamed from: S */
    public static String m20936S(Context context) {
        DisplayMetrics displayMetricsM20927J = m20927J(context);
        return displayMetricsM20927J.widthPixels + "*" + displayMetricsM20927J.heightPixels;
    }

    /* renamed from: U */
    public static String m20938U(Context context) {
        return " (" + m20931N() + C6273f.f19308b + m20928K() + C6273f.f19308b + m20925H(context) + C6273f.f19308b + C6273f.f19308b + m20936S(context) + ")(sdk android)";
    }

    /* renamed from: V */
    public static String m20939V(String str) {
        try {
            Uri uri = Uri.parse(str);
            return String.format("%s%s", uri.getAuthority(), uri.getPath());
        } catch (Throwable th) {
            C6271d.m20878e(th);
            return "-";
        }
    }

    /* renamed from: c */
    public static String m20945c() {
        if (EnvUtils.m8702b()) {
            return f19324c;
        }
        try {
            return ((C5792a.b) b2.a.d.get(0)).f18182a;
        } catch (Throwable unused) {
            return f19323b;
        }
    }

    /* renamed from: f */
    public static String m20948f(String str, String str2) {
        String string = Settings.Secure.getString(((Application) C6121b.m20536e().m20540c()).getContentResolver(), str);
        if (string != null) {
            return string;
        }
        return str2;
    }

    /* renamed from: j */
    public static String m20952j(C6120a c6120a, Context context) {
        return m20953k(c6120a, context, context.getPackageName());
    }

    /* renamed from: k */
    public static String m20953k(C6120a c6120a, Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).versionName;
        } catch (Throwable th) {
            C2655a.m2065e(c6120a, C2656b.f2125l, C2656b.f2147w, th);
            return "";
        }
    }

    /* renamed from: p */
    public static c m20958p(C6120a c6120a, Context context, String str, int i9, String str2) {
        PackageInfo packageInfoM20918A;
        if (EnvUtils.m8702b() && f19323b.equals(str)) {
            str = f19324c;
        }
        try {
            packageInfoM20918A = m20918A(context, str);
        } catch (Throwable th) {
            C2655a.m2069i(c6120a, C2656b.f2129n, C2656b.f2147w, th.getMessage());
            packageInfoM20918A = null;
        }
        if (!m20964v(c6120a, packageInfoM20918A)) {
            return null;
        }
        return m20957o(packageInfoM20918A, i9, str2);
    }

    /* renamed from: z */
    public static int m20968z(int i9) {
        return i9 / 100000;
    }
}
