package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.pro.C30836f;
import com.umeng.ccg.C30869a;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import me.C37737b;
import org.json.JSONException;
import org.json.JSONObject;
import p038b2.C2853a;
import p056c2.C3086a;
import p056c2.C3087b;
import p533e2.C32695a;
import p731l2.C37307a;
import p731l2.C37308b;
import p774n2.C37848d;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class OpenAuthTask {

    /* renamed from: e */
    public static final Map<String, InterfaceC4491a> f9661e = new ConcurrentHashMap();

    /* renamed from: f */
    public static long f9662f = -1;

    /* renamed from: g */
    public static final int f9663g = 9000;

    /* renamed from: h */
    public static final int f9664h = 5000;

    /* renamed from: i */
    public static final int f9665i = 4001;

    /* renamed from: j */
    public static final int f9666j = 4000;

    /* renamed from: k */
    public static final int f9667k = 122;

    /* renamed from: b */
    public final Activity f9669b;

    /* renamed from: c */
    public InterfaceC4491a f9670c;

    /* renamed from: a */
    public volatile boolean f9668a = false;

    /* renamed from: d */
    public final Handler f9671d = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum BizType {
        Invoice("20000920"),
        AccountAuth("20000067"),
        Deduct("60000157");

        public String appId;

        BizType(String str) {
            this.appId = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.app.OpenAuthTask$a */
    public interface InterfaceC4491a {
        /* renamed from: a */
        void m11994a(int i11, String str, Bundle bundle);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alipay.sdk.app.OpenAuthTask$c */
    public final class RunnableC4493c implements Runnable {

        /* renamed from: a */
        public final int f9673a;

        /* renamed from: b */
        public final String f9674b;

        /* renamed from: c */
        public final Bundle f9675c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public /* synthetic */ RunnableC4493c(OpenAuthTask openAuthTask, int i11, String str, Bundle bundle, C4492b c4492b) {
            this(i11, str, bundle);
        }

        public RunnableC4493c(int i11, String str, Bundle bundle) {
            this.f9673a = i11;
            this.f9674b = str;
            this.f9675c = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (OpenAuthTask.this.f9670c != null) {
                OpenAuthTask.this.f9670c.m11994a(this.f9673a, this.f9674b, this.f9675c);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.app.OpenAuthTask$b */
    public static /* synthetic */ class C4492b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9672a;

        static {
            int[] iArr = new int[BizType.values().length];
            f9672a = iArr;
            try {
                iArr[BizType.Deduct.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9672a[BizType.AccountAuth.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9672a[BizType.Invoice.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: d */
    public static void m11989d(String str, int i11, String str2, Bundle bundle) {
        InterfaceC4491a interfaceC4491aRemove = f9661e.remove(str);
        if (interfaceC4491aRemove != null) {
            try {
                interfaceC4491aRemove.m11994a(i11, str2, bundle);
            } catch (Throwable th2) {
                C37848d.m155690e(th2);
            }
        }
    }

    /* renamed from: b */
    public final String m11990b(long j11, String str, BizType bizType, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AnalyticsConfig.RTD_START_TIME, String.valueOf(j11));
        jSONObject.put(C30836f.f118337aC, str);
        jSONObject.put("package", this.f9669b.getPackageName());
        if (bizType != null) {
            jSONObject.put(C37737b.f139172f, bizType.appId);
        }
        jSONObject.put("sdkVersion", "h.a.3.8.02");
        jSONObject.put("mqpURL", str2);
        return Base64.encodeToString(jSONObject.toString().getBytes(Charset.forName("UTF-8")), 2);
    }

    /* renamed from: c */
    public final String m11991c(BizType bizType, Map<String, String> map) {
        if (bizType == null) {
            throw new RuntimeException("missing bizType");
        }
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter(C37737b.f139172f, bizType.appId);
        if (C4492b.f9672a[bizType.ordinal()] == 1) {
            builderAppendQueryParameter.appendQueryParameter("appClearTop", "false").appendQueryParameter("startMultApp", "YES");
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return builderAppendQueryParameter.build().toString();
    }

    /* renamed from: e */
    public final boolean m11992e(C37307a c37307a, String str, BizType bizType, Map<String, String> map, boolean z11) {
        PackageInfo packageInfo;
        String strM11990b;
        if (this.f9668a) {
            this.f9671d.post(new RunnableC4493c(this, 4000, "该 OpenAuthTask 已在执行", null, null));
            return true;
        }
        this.f9668a = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f9662f <= 3000) {
            this.f9671d.post(new RunnableC4493c(this, 5000, "3s 内重复支付", null, null));
            return true;
        }
        f9662f = jElapsedRealtime;
        C2853a.m3125b("");
        String strM155758d = C37855k.m155758d(32);
        HashMap map2 = new HashMap(map);
        map2.put("mqpPkgName", this.f9669b.getPackageName());
        map2.put("mqpScene", C30869a.f118770u);
        List<C32695a.b> listM132979w = C32695a.m132948H().m132979w();
        if (!C32695a.m132948H().f126264g || listM132979w == null) {
            listM132979w = C2853a.f2835d;
        }
        C37855k.c cVarM155771q = C37855k.m155771q(c37307a, this.f9669b, listM132979w);
        if (cVarM155771q != null && !cVarM155771q.m155782b(c37307a) && !cVarM155771q.m155781a() && (packageInfo = cVarM155771q.f139790a) != null) {
            try {
                if (packageInfo.versionCode >= 122) {
                    try {
                        HashMap<String, String> mapM153483f = C37307a.m153483f(c37307a);
                        mapM153483f.put("ts_scheme", String.valueOf(SystemClock.elapsedRealtime()));
                        map2.put("mqpLoc", new JSONObject((Map) mapM153483f).toString());
                    } catch (Throwable th2) {
                        C3086a.m4971e(c37307a, C3087b.f3582l, "OpenAuthLocEx", th2);
                    }
                    String strM11991c = m11991c(bizType, map2);
                    f9661e.put(strM155758d, this.f9670c);
                    try {
                        strM11990b = m11990b(jElapsedRealtime, strM155758d, bizType, strM11991c);
                    } catch (JSONException e11) {
                        C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3605w0, e11);
                        strM11990b = null;
                    }
                    if (TextUtils.isEmpty(strM11990b)) {
                        this.f9671d.post(new RunnableC4493c(this, 4000, "参数错误", null, null));
                        return true;
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter(C37737b.f139172f, "20001129").appendQueryParameter(ConfigurationName.PING_PAYLOAD, strM11990b).build());
                    intent.addFlags(268435456);
                    intent.setPackage(cVarM155771q.f139790a.packageName);
                    try {
                        C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3572c0, "" + jElapsedRealtime);
                        C37307a.a.m153501d(c37307a, strM155758d);
                        this.f9669b.startActivity(intent);
                    } catch (Throwable th3) {
                        C3086a.m4971e(c37307a, C3087b.f3582l, "StartWalletEx", th3);
                    }
                    return false;
                }
            } catch (Throwable unused) {
                this.f9671d.post(new RunnableC4493c(this, 4000, "业务参数错误", null, null));
                return true;
            }
        }
        if (!z11) {
            this.f9671d.post(new RunnableC4493c(this, 4001, "支付宝未安装或签名错误", null, null));
            return true;
        }
        map2.put("mqpScheme", String.valueOf(str));
        map2.put("mqpNotifyName", strM155758d);
        map2.put("mqpScene", "landing");
        String strM11991c2 = m11991c(bizType, map2);
        Intent intent2 = new Intent(this.f9669b, (Class<?>) H5OpenAuthActivity.class);
        intent2.putExtra("url", String.format("https://render.alipay.com/p/s/i?scheme=%s", Uri.encode(strM11991c2)));
        C37307a.a.m153500c(c37307a, intent2);
        this.f9669b.startActivity(intent2);
        return false;
    }

    /* renamed from: f */
    public void m11993f(String str, BizType bizType, Map<String, String> map, InterfaceC4491a interfaceC4491a, boolean z11) {
        C37307a c37307a = new C37307a(this.f9669b, String.valueOf(map), "oa-" + bizType);
        this.f9670c = interfaceC4491a;
        if (m11992e(c37307a, str, bizType, map, z11)) {
            C3086a.m4974h(this.f9669b, c37307a, "", c37307a.f137784d);
        }
    }

    public OpenAuthTask(Activity activity) {
        this.f9669b = activity;
        C37308b.m153502e().m153505b(activity);
    }
}
