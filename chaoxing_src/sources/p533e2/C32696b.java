package p533e2;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.ConditionVariable;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.TextView;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import p038b2.C2853a;
import p056c2.C3086a;
import p056c2.C3087b;
import p502d2.C32376a;
import p502d2.C32377b;
import p731l2.C37307a;
import p731l2.C37308b;
import p757m2.C37609c;
import p774n2.C37846b;
import p774n2.C37848d;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32696b {

    /* renamed from: d */
    public static final String f126285d = "virtualImeiAndImsi";

    /* renamed from: e */
    public static final String f126286e = "virtual_imei";

    /* renamed from: f */
    public static final String f126287f = "virtual_imsi";

    /* renamed from: g */
    public static volatile C32696b f126288g;

    /* renamed from: a */
    public String f126289a;

    /* renamed from: b */
    public String f126290b = "sdk-and-lite";

    /* renamed from: c */
    public String f126291c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e2.b$a */
    public static class a implements APSecuritySdk.InitResultListener {

        /* renamed from: a */
        public final /* synthetic */ String[] f126292a;

        /* renamed from: b */
        public final /* synthetic */ ConditionVariable f126293b;

        public a(String[] strArr, ConditionVariable conditionVariable) {
            this.f126292a = strArr;
            this.f126293b = conditionVariable;
        }

        @Override // com.alipay.apmobilesecuritysdk.face.APSecuritySdk.InitResultListener
        public void onResult(APSecuritySdk.TokenResult tokenResult) {
            if (tokenResult != null) {
                this.f126292a[0] = tokenResult.apdidToken;
            }
            this.f126293b.open();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: e2.b$b */
    public static class b implements Callable<String> {

        /* renamed from: a */
        public final /* synthetic */ C37307a f126294a;

        /* renamed from: b */
        public final /* synthetic */ Context f126295b;

        /* renamed from: c */
        public final /* synthetic */ HashMap f126296c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ String call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strCall2;
        }

        public b(C37307a c37307a, Context context, HashMap map) {
            this.f126294a = c37307a;
            this.f126295b = context;
            this.f126296c = map;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public String call2() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM132995k = C32696b.m132995k(this.f126294a, this.f126295b, this.f126296c);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM132995k;
        }
    }

    /* renamed from: h */
    public static String m132992h(C37307a c37307a, Context context, HashMap<String, String> map) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new b(c37307a, context, map)).get(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            C3086a.m4971e(c37307a, C3087b.f3588o, C3087b.f3600u, th2);
            return "";
        }
    }

    /* renamed from: b */
    public static String m132987b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    /* renamed from: e */
    public static synchronized void m132989e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PreferenceManager.getDefaultSharedPreferences(C37308b.m153502e().m153506c()).edit().putString(C32377b.f125355i, str).apply();
        C32376a.f125325e = str;
    }

    /* renamed from: f */
    public static synchronized C32696b m132990f() {
        try {
            if (f126288g == null) {
                f126288g = new C32696b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f126288g;
    }

    /* renamed from: g */
    public static String m132991g(Context context) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return "";
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            sb2.append("(");
            sb2.append(packageName);
            sb2.append(";");
            sb2.append(packageInfo.versionCode);
            sb2.append(")");
            return sb2.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: k */
    public static String m132995k(C37307a c37307a, Context context, HashMap<String, String> map) {
        String[] strArr = {""};
        try {
            APSecuritySdk aPSecuritySdk = APSecuritySdk.getInstance(context);
            ConditionVariable conditionVariable = new ConditionVariable();
            aPSecuritySdk.initToken(0, map, new a(strArr, conditionVariable));
            conditionVariable.block(3000L);
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
            C3086a.m4971e(c37307a, C3087b.f3588o, C3087b.f3596s, th2);
        }
        if (TextUtils.isEmpty(strArr[0])) {
            C3086a.m4975i(c37307a, C3087b.f3588o, C3087b.f3598t, "missing token");
        }
        C37848d.m155692g(C32376a.f125344x, "ap:" + strArr[0]);
        return strArr[0];
    }

    /* renamed from: l */
    public static String m132996l() {
        return "-1;-1";
    }

    /* renamed from: n */
    public static String m132998n() {
        return "1";
    }

    /* renamed from: a */
    public String m133001a() {
        return this.f126291c;
    }

    /* renamed from: d */
    public String m133002d(C37307a c37307a, C37609c c37609c) throws IOException {
        Context contextM153506c = C37308b.m153502e().m153506c();
        C37846b c37846bM155678d = C37846b.m155678d(contextM153506c);
        if (TextUtils.isEmpty(this.f126289a)) {
            this.f126289a = "Msp/15.8.02 (" + C37855k.m155743N() + ";" + C37855k.m155740K() + ";" + C37855k.m155737H(contextM153506c) + ";" + C37855k.m155744O(contextM153506c) + ";" + C37855k.m155748S(contextM153506c) + ";" + m132987b(contextM153506c);
        }
        String strM12030b = C37846b.m155680g(contextM153506c).m12030b();
        String strM155731B = C37855k.m155731B(contextM153506c);
        String strM132998n = m132998n();
        String strM155683e = c37846bM155678d.m155683e();
        String strM155682c = c37846bM155678d.m155682c();
        String strM133000p = m133000p();
        String strM132999o = m132999o();
        if (c37609c != null) {
            this.f126291c = c37609c.m154588h();
        }
        String strReplace = Build.MANUFACTURER.replace(";", " ");
        String strReplace2 = Build.MODEL.replace(";", " ");
        boolean zM153503f = C37308b.m153503f();
        String strM155684h = c37846bM155678d.m155684h();
        String strM132997m = m132997m(contextM153506c);
        String strM132994j = m132994j(contextM153506c);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f126289a);
        sb2.append(";");
        sb2.append(strM12030b);
        sb2.append(";");
        sb2.append(strM155731B);
        sb2.append(";");
        sb2.append(strM132998n);
        sb2.append(";");
        sb2.append(strM155683e);
        sb2.append(";");
        sb2.append(strM155682c);
        sb2.append(";");
        sb2.append(this.f126291c);
        sb2.append(";");
        sb2.append(strReplace);
        sb2.append(";");
        sb2.append(strReplace2);
        sb2.append(";");
        sb2.append(zM153503f);
        sb2.append(";");
        sb2.append(strM155684h);
        sb2.append(";");
        sb2.append(m132996l());
        sb2.append(";");
        sb2.append(this.f126290b);
        sb2.append(";");
        sb2.append(strM133000p);
        sb2.append(";");
        sb2.append(strM132999o);
        sb2.append(";");
        sb2.append(strM132997m);
        sb2.append(";");
        sb2.append(strM132994j);
        if (c37609c != null) {
            HashMap map = new HashMap();
            map.put("tid", C37609c.m154580a(contextM153506c).m154589i());
            map.put("utdid", C37308b.m153502e().m153507d());
            String strM132992h = m132992h(c37307a, contextM153506c, map);
            if (!TextUtils.isEmpty(strM132992h)) {
                sb2.append(";;;");
                sb2.append(strM132992h);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    public C32696b() {
        String strM3124a = C2853a.m3124a();
        if (!C2853a.m3126c()) {
            this.f126290b += '_' + strM3124a;
        }
    }

    /* renamed from: i */
    public static String m132993i() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(9000) + 1000);
    }

    /* renamed from: j */
    public static String m132994j(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        if (connectionInfo != null) {
            return connectionInfo.getBSSID();
        }
        return "00";
    }

    /* renamed from: m */
    public static String m132997m(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        if (connectionInfo != null) {
            return connectionInfo.getSSID();
        }
        return "-1";
    }

    /* renamed from: o */
    public static String m132999o() {
        String strM155682c;
        Context contextM153506c = C37308b.m153502e().m153506c();
        SharedPreferences sharedPreferences = contextM153506c.getSharedPreferences(f126285d, 0);
        String string = sharedPreferences.getString(f126286e, null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(C37609c.m154580a(contextM153506c).m154589i())) {
                strM155682c = m132993i();
            } else {
                strM155682c = C37846b.m155678d(contextM153506c).m155682c();
            }
            sharedPreferences.edit().putString(f126286e, strM155682c).apply();
            return strM155682c;
        }
        return string;
    }

    /* renamed from: p */
    public static String m133000p() {
        String strM155683e;
        Context contextM153506c = C37308b.m153502e().m153506c();
        SharedPreferences sharedPreferences = contextM153506c.getSharedPreferences(f126285d, 0);
        String string = sharedPreferences.getString(f126287f, null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(C37609c.m154580a(contextM153506c).m154589i())) {
                String strM153507d = C37308b.m153502e().m153507d();
                if (!TextUtils.isEmpty(strM153507d) && strM153507d.length() >= 18) {
                    strM155683e = strM153507d.substring(3, 18);
                } else {
                    strM155683e = m132993i();
                }
            } else {
                strM155683e = C37846b.m155678d(contextM153506c).m155683e();
            }
            sharedPreferences.edit().putString(f126287f, strM155683e).apply();
            return strM155683e;
        }
        return string;
    }
}
