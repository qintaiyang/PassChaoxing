package p192e2;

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
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.app.PayTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import p026c2.C2655a;
import p026c2.C2656b;
import p180d2.C5692a;
import p180d2.C5693b;
import p264l2.C6120a;
import p264l2.C6121b;
import p274m2.C6221c;
import p284n2.C6269b;
import p284n2.C6271d;
import p284n2.C6273f;
import p284n2.C6278k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5793b {

    /* renamed from: d */
    public static final String f18185d = "virtualImeiAndImsi";

    /* renamed from: e */
    public static final String f18186e = "virtual_imei";

    /* renamed from: f */
    public static final String f18187f = "virtual_imsi";

    /* renamed from: g */
    public static volatile C5793b f18188g;

    /* renamed from: a */
    public String f18189a;

    /* renamed from: b */
    public String f18190b = "sdk-and-lite";

    /* renamed from: c */
    public String f18191c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e2.b$a */
    public static class a implements APSecuritySdk.InitResultListener {

        /* renamed from: a */
        public final /* synthetic */ String[] f18192a;

        /* renamed from: b */
        public final /* synthetic */ ConditionVariable f18193b;

        public a(String[] strArr, ConditionVariable conditionVariable) {
            this.f18192a = strArr;
            this.f18193b = conditionVariable;
        }

        @Override // com.alipay.apmobilesecuritysdk.face.APSecuritySdk.InitResultListener
        public void onResult(APSecuritySdk.TokenResult tokenResult) {
            if (tokenResult != null) {
                this.f18192a[0] = tokenResult.apdidToken;
            }
            this.f18193b.open();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: e2.b$b */
    public static class b implements Callable<String> {

        /* renamed from: a */
        public final /* synthetic */ C6120a f18194a;

        /* renamed from: b */
        public final /* synthetic */ Context f18195b;

        /* renamed from: c */
        public final /* synthetic */ HashMap f18196c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ String call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strCall2;
        }

        public b(C6120a c6120a, Context context, HashMap map) {
            this.f18194a = c6120a;
            this.f18195b = context;
            this.f18196c = map;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public String call2() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM19449k = C5793b.m19449k(this.f18194a, this.f18195b, this.f18196c);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM19449k;
        }
    }

    /* renamed from: h */
    public static String m19446h(C6120a c6120a, Context context, HashMap<String, String> map) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new b(c6120a, context, map)).get(PayTask.f7964j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C2655a.m2065e(c6120a, C2656b.f2131o, C2656b.f2143u, th);
            return "";
        }
    }

    /* renamed from: b */
    public static String m19441b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    /* renamed from: e */
    public static synchronized void m19443e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PreferenceManager.getDefaultSharedPreferences(C6121b.m20536e().m20540c()).edit().putString(C5693b.f17697i, str).apply();
        C5692a.f17667e = str;
    }

    /* renamed from: f */
    public static synchronized C5793b m19444f() {
        try {
            if (f18188g == null) {
                f18188g = new C5793b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18188g;
    }

    /* renamed from: g */
    public static String m19445g(Context context) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            sb.append("(");
            sb.append(packageName);
            sb.append(C6273f.f19308b);
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: k */
    public static String m19449k(C6120a c6120a, Context context, HashMap<String, String> map) {
        String[] strArr = {""};
        try {
            APSecuritySdk aPSecuritySdk = APSecuritySdk.getInstance(context);
            ConditionVariable conditionVariable = new ConditionVariable();
            aPSecuritySdk.initToken(0, map, new a(strArr, conditionVariable));
            conditionVariable.block(PayTask.f7964j);
        } catch (Throwable th) {
            C6271d.m20878e(th);
            C2655a.m2065e(c6120a, C2656b.f2131o, C2656b.f2139s, th);
        }
        if (TextUtils.isEmpty(strArr[0])) {
            C2655a.m2069i(c6120a, C2656b.f2131o, C2656b.f2141t, "missing token");
        }
        C6271d.m20880g(C5692a.f17686x, "ap:" + strArr[0]);
        return strArr[0];
    }

    /* renamed from: l */
    public static String m19450l() {
        return "-1;-1";
    }

    /* renamed from: n */
    public static String m19452n() {
        return "1";
    }

    /* renamed from: a */
    public String m19455a() {
        return this.f18191c;
    }

    /* renamed from: d */
    public String m19456d(C6120a c6120a, C6221c c6221c) {
        Context contextM20540c = C6121b.m20536e().m20540c();
        C6269b c6269bM20866d = C6269b.m20866d(contextM20540c);
        if (TextUtils.isEmpty(this.f18189a)) {
            this.f18189a = "Msp/15.8.02 (" + C6278k.m20931N() + C6273f.f19308b + C6278k.m20928K() + C6273f.f19308b + C6278k.m20925H(contextM20540c) + C6273f.f19308b + C6278k.m20932O(contextM20540c) + C6273f.f19308b + C6278k.m20936S(contextM20540c) + C6273f.f19308b + m19441b(contextM20540c);
        }
        String strM8748b = C6269b.m20868g(contextM20540c).m8748b();
        String strM20919B = C6278k.m20919B(contextM20540c);
        String strM19452n = m19452n();
        String strM20871e = c6269bM20866d.m20871e();
        String strM20870c = c6269bM20866d.m20870c();
        String strM19454p = m19454p();
        String strM19453o = m19453o();
        if (c6221c != null) {
            this.f18191c = c6221c.m20679h();
        }
        String strReplace = Build.MANUFACTURER.replace(C6273f.f19308b, " ");
        String strReplace2 = Build.MODEL.replace(C6273f.f19308b, " ");
        boolean zM20537f = C6121b.m20537f();
        String strM20872h = c6269bM20866d.m20872h();
        String strM19451m = m19451m(contextM20540c);
        String strM19448j = m19448j(contextM20540c);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f18189a);
        sb.append(C6273f.f19308b);
        sb.append(strM8748b);
        sb.append(C6273f.f19308b);
        sb.append(strM20919B);
        sb.append(C6273f.f19308b);
        sb.append(strM19452n);
        sb.append(C6273f.f19308b);
        sb.append(strM20871e);
        sb.append(C6273f.f19308b);
        sb.append(strM20870c);
        sb.append(C6273f.f19308b);
        sb.append(this.f18191c);
        sb.append(C6273f.f19308b);
        sb.append(strReplace);
        sb.append(C6273f.f19308b);
        sb.append(strReplace2);
        sb.append(C6273f.f19308b);
        sb.append(zM20537f);
        sb.append(C6273f.f19308b);
        sb.append(strM20872h);
        sb.append(C6273f.f19308b);
        sb.append(m19450l());
        sb.append(C6273f.f19308b);
        sb.append(this.f18190b);
        sb.append(C6273f.f19308b);
        sb.append(strM19454p);
        sb.append(C6273f.f19308b);
        sb.append(strM19453o);
        sb.append(C6273f.f19308b);
        sb.append(strM19451m);
        sb.append(C6273f.f19308b);
        sb.append(strM19448j);
        if (c6221c != null) {
            HashMap map = new HashMap();
            map.put("tid", C6221c.m20671a(contextM20540c).m20680i());
            map.put(C5693b.f17695g, C6121b.m20536e().m20541d());
            String strM19446h = m19446h(c6120a, contextM20540c, map);
            if (!TextUtils.isEmpty(strM19446h)) {
                sb.append(";;;");
                sb.append(strM19446h);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public C5793b() {
        String strA = b2.a.a();
        if (!b2.a.c()) {
            this.f18190b += '_' + strA;
        }
    }

    /* renamed from: i */
    public static String m19447i() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(OpenAuthTask.f7936g) + 1000);
    }

    /* renamed from: j */
    public static String m19448j(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        if (connectionInfo != null) {
            return connectionInfo.getBSSID();
        }
        return "00";
    }

    /* renamed from: m */
    public static String m19451m(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        if (connectionInfo != null) {
            return connectionInfo.getSSID();
        }
        return "-1";
    }

    /* renamed from: o */
    public static String m19453o() {
        String strM20870c;
        Context contextM20540c = C6121b.m20536e().m20540c();
        SharedPreferences sharedPreferences = contextM20540c.getSharedPreferences(f18185d, 0);
        String string = sharedPreferences.getString(f18186e, null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(C6221c.m20671a(contextM20540c).m20680i())) {
                strM20870c = m19447i();
            } else {
                strM20870c = C6269b.m20866d(contextM20540c).m20870c();
            }
            sharedPreferences.edit().putString(f18186e, strM20870c).apply();
            return strM20870c;
        }
        return string;
    }

    /* renamed from: p */
    public static String m19454p() {
        String strM20871e;
        Context contextM20540c = C6121b.m20536e().m20540c();
        SharedPreferences sharedPreferences = contextM20540c.getSharedPreferences(f18185d, 0);
        String string = sharedPreferences.getString(f18187f, null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(C6221c.m20671a(contextM20540c).m20680i())) {
                String strM20541d = C6121b.m20536e().m20541d();
                if (!TextUtils.isEmpty(strM20541d) && strM20541d.length() >= 18) {
                    strM20871e = strM20541d.substring(3, 18);
                } else {
                    strM20871e = m19447i();
                }
            } else {
                strM20871e = C6269b.m20866d(contextM20540c).m20871e();
            }
            sharedPreferences.edit().putString(f18187f, strM20871e).apply();
            return strM20871e;
        }
        return string;
    }
}
