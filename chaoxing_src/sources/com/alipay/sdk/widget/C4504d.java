package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.activity.C0264s;
import com.alipay.sdk.app.EnumC4499c;
import com.alipay.sdk.widget.C4505e;
import com.chaoxing.lib_calculator.C7649b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p038b2.C2854b;
import p038b2.C2855c;
import p056c2.C3086a;
import p056c2.C3087b;
import p502d2.C32376a;
import p731l2.C37307a;
import p774n2.C37855k;
import p848p2.C38872b;
import p848p2.C38873c;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alipay.sdk.widget.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4504d extends AbstractC4503c implements C4505e.f, C4505e.g, C4505e.h {

    /* renamed from: A */
    public static final String f9752A = "action";

    /* renamed from: B */
    public static final String f9753B = "pushWindow";

    /* renamed from: C */
    public static final String f9754C = "h5JsFuncCallback";

    /* renamed from: D */
    public static final String f9755D = "sdkInfo";

    /* renamed from: E */
    public static final String f9756E = "canUseTaoLogin";

    /* renamed from: F */
    public static final String f9757F = "taoLogin";

    /* renamed from: l */
    public static final String f9758l = "sdk_result_code:";

    /* renamed from: m */
    public static final String f9759m = "alipayjsbridge://";

    /* renamed from: n */
    public static final String f9760n = "onBack";

    /* renamed from: o */
    public static final String f9761o = "setTitle";

    /* renamed from: p */
    public static final String f9762p = "onRefresh";

    /* renamed from: q */
    public static final String f9763q = "showBackButton";

    /* renamed from: r */
    public static final String f9764r = "onExit";

    /* renamed from: s */
    public static final String f9765s = "onLoadJs";

    /* renamed from: t */
    public static final String f9766t = "callNativeFunc";

    /* renamed from: u */
    public static final String f9767u = "back";

    /* renamed from: v */
    public static final String f9768v = "title";

    /* renamed from: w */
    public static final String f9769w = "refresh";

    /* renamed from: x */
    public static final String f9770x = "backButton";

    /* renamed from: y */
    public static final String f9771y = "refreshButton";

    /* renamed from: z */
    public static final String f9772z = "exit";

    /* renamed from: e */
    public boolean f9773e;

    /* renamed from: f */
    public String f9774f;

    /* renamed from: g */
    public boolean f9775g;

    /* renamed from: h */
    public final C37307a f9776h;

    /* renamed from: i */
    public boolean f9777i;

    /* renamed from: j */
    public C4505e f9778j;

    /* renamed from: k */
    public C38873c f9779k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alipay.sdk.widget.d$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4504d.this.f9750a.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.d$b */
    public class b extends e {

        /* renamed from: a */
        public final /* synthetic */ C4505e f9781a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C4505e c4505e) {
            super(null);
            this.f9781a = c4505e;
        }

        @Override // com.alipay.sdk.widget.C4504d.e, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f9781a.m12071c();
            C4504d.this.f9775g = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.d$c */
    public class c extends e {

        /* renamed from: a */
        public final /* synthetic */ C4505e f9783a;

        /* renamed from: b */
        public final /* synthetic */ String f9784b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C4505e c4505e, String str) {
            super(null);
            this.f9783a = c4505e;
            this.f9784b = str;
        }

        @Override // com.alipay.sdk.widget.C4504d.e, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C4504d.this.removeView(this.f9783a);
            C4504d.this.f9778j.m12074f(this.f9784b);
            C4504d.this.f9775g = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alipay.sdk.widget.d$d */
    public class d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Activity f9786a;

        /* renamed from: b */
        public final /* synthetic */ SslErrorHandler f9787b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.alipay.sdk.widget.d$d$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                d.this.f9787b.cancel();
                C3086a.m4975i(C4504d.this.f9776h, C3087b.f3580k, C3087b.f3541E, "2");
                C2854b.m3129c(C2854b.m3127a());
                d.this.f9786a.finish();
            }
        }

        public d(Activity activity, SslErrorHandler sslErrorHandler) {
            this.f9786a = activity;
            this.f9787b = sslErrorHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C38872b.m158715b(this.f9786a, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。", C7649b.f24733I, new a(), null, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.d$e */
    public static abstract class e implements Animation.AnimationListener {
        public e() {
        }

        public /* synthetic */ e(a aVar) {
            this();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.d$f */
    public static class f {

        /* renamed from: a */
        public final WeakReference<C4505e> f9790a;

        /* renamed from: b */
        public final String f9791b;

        /* renamed from: c */
        public final String f9792c;

        /* renamed from: d */
        public final JSONObject f9793d;

        /* renamed from: e */
        public boolean f9794e = false;

        /* renamed from: b */
        public void m12061b(JSONObject jSONObject) {
            C4505e c4505e;
            if (this.f9794e || (c4505e = (C4505e) C37855k.m155756b(this.f9790a)) == null) {
                return;
            }
            this.f9794e = true;
            c4505e.m12074f(String.format("javascript:window.AlipayJSBridge.callBackFromNativeFunc('%s','%s');", m12060a(this.f9792c), m12060a(jSONObject.toString())));
        }

        public f(C4505e c4505e, String str, String str2, JSONObject jSONObject) {
            this.f9790a = new WeakReference<>(c4505e);
            this.f9791b = str;
            this.f9792c = str2;
            this.f9793d = jSONObject;
        }

        /* renamed from: a */
        public static String m12060a(String str) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return str.replace("'", "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.d$g */
    public static class g implements C2855c.a {

        /* renamed from: a */
        public final f f9795a;

        /* renamed from: b */
        public final String f9796b;

        @Override // p038b2.C2855c.a
        /* renamed from: a */
        public void mo3138a(boolean z11, JSONObject jSONObject, String str) {
            try {
                this.f9795a.m12061b(new JSONObject().put("success", z11).put("random", this.f9796b).put("code", jSONObject).put("status", str));
            } catch (JSONException unused) {
            }
        }

        public g(f fVar, String str) {
            this.f9795a = fVar;
            this.f9796b = str;
        }
    }

    /* renamed from: A */
    public final synchronized boolean m12040A() {
        try {
            C4505e c4505e = new C4505e(this.f9750a, this.f9776h, new C4505e.e(!m12034m(), !m12034m()));
            this.f9778j = c4505e;
            c4505e.setChromeProxy(this);
            this.f9778j.setWebClientProxy(this);
            this.f9778j.setWebEventProxy(this);
            addView(this.f9778j);
        } catch (Exception unused) {
            return false;
        }
        return true;
    }

    /* renamed from: C */
    public final synchronized void m12042C() {
        try {
            WebView webView = this.f9778j.getWebView();
            if (webView.canGoBack()) {
                webView.goBack();
            } else {
                C38873c c38873c = this.f9779k;
                if (c38873c == null || c38873c.m158718c()) {
                    m12054s(false);
                } else {
                    m12058y();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.alipay.sdk.widget.C4505e.g
    /* renamed from: a */
    public synchronized boolean mo12043a(C4505e c4505e, int i11, String str, String str2) {
        this.f9777i = true;
        C3086a.m4975i(this.f9776h, C3087b.f3580k, C3087b.f3537C, "onReceivedError:" + str2);
        c4505e.getRefreshButton().setVisibility(0);
        return false;
    }

    @Override // com.alipay.sdk.widget.C4505e.f
    /* renamed from: b */
    public synchronized boolean mo12044b(C4505e c4505e, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        try {
            if (str2.startsWith("<head>") && str2.contains(f9758l)) {
                this.f9750a.runOnUiThread(new a());
            }
            jsPromptResult.cancel();
        } catch (Throwable th2) {
            throw th2;
        }
        return true;
    }

    @Override // com.alipay.sdk.widget.C4505e.f
    /* renamed from: c */
    public synchronized void mo12045c(C4505e c4505e, String str) {
        if (!str.startsWith("http") && !c4505e.getUrl().endsWith(str)) {
            this.f9778j.getTitle().setText(str);
        }
    }

    @Override // com.alipay.sdk.widget.C4505e.g
    /* renamed from: d */
    public synchronized boolean mo12046d(C4505e c4505e, SslErrorHandler sslErrorHandler, SslError sslError) {
        Activity activity = this.f9750a;
        if (activity == null) {
            return true;
        }
        C3086a.m4975i(this.f9776h, C3087b.f3580k, C3087b.f3537C, "2-" + sslError);
        activity.runOnUiThread(new d(activity, sslErrorHandler));
        return true;
    }

    @Override // com.alipay.sdk.widget.C4505e.g
    /* renamed from: e */
    public synchronized boolean mo12047e(C4505e c4505e, String str) {
        C3086a.m4970d(this.f9776h, C3087b.f3582l, "h5ld", SystemClock.elapsedRealtime() + "|" + C37855k.m155751V(str));
        if (!TextUtils.isEmpty(str) && !str.endsWith(".apk")) {
            m12041B();
        }
        return false;
    }

    @Override // com.alipay.sdk.widget.C4505e.g
    /* renamed from: f */
    public synchronized boolean mo12048f(C4505e c4505e, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Activity activity = this.f9750a;
            if (activity == null) {
                return true;
            }
            if (C37855k.m155778x(this.f9776h, str, activity)) {
                return true;
            }
            if (str.startsWith(f9759m)) {
                m12055v(str.substring(17));
            } else if (TextUtils.equals(str, C32376a.f125335o)) {
                m12054s(false);
            } else if (str.startsWith("http://") || str.startsWith("https://")) {
                this.f9778j.m12074f(str);
            } else {
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    activity.startActivity(intent);
                } catch (Throwable th2) {
                    C3086a.m4973g(this.f9776h, C3087b.f3582l, th2);
                }
            }
            return true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // com.alipay.sdk.widget.C4505e.g
    /* renamed from: g */
    public synchronized boolean mo12049g(C4505e c4505e, String str) {
        C3086a.m4970d(this.f9776h, C3087b.f3582l, "h5ldd", SystemClock.elapsedRealtime() + "|" + C37855k.m155751V(str));
        m12041B();
        c4505e.getRefreshButton().setVisibility(0);
        return true;
    }

    @Override // com.alipay.sdk.widget.C4505e.h
    /* renamed from: h */
    public synchronized void mo12050h(C4505e c4505e) {
        c4505e.getWebView().reload();
        c4505e.getRefreshButton().setVisibility(4);
    }

    @Override // com.alipay.sdk.widget.C4505e.h
    /* renamed from: i */
    public synchronized void mo12051i(C4505e c4505e) {
        m12059z();
    }

    @Override // com.alipay.sdk.widget.AbstractC4503c
    /* renamed from: k */
    public synchronized void mo12032k(String str) {
        try {
            if ("POST".equals(this.f9774f)) {
                this.f9778j.m12075g(str, null);
            } else {
                this.f9778j.m12074f(str);
            }
            AbstractC4503c.m12031j(this.f9778j.getWebView());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC4503c
    /* renamed from: n */
    public synchronized boolean mo12035n() {
        try {
            Activity activity = this.f9750a;
            if (activity == null) {
                return true;
            }
            if (!m12034m()) {
                if (!this.f9775g) {
                    m12059z();
                }
                return true;
            }
            C4505e c4505e = this.f9778j;
            if (c4505e != null && c4505e.getWebView() != null) {
                if (!c4505e.getWebView().canGoBack()) {
                    C2854b.m3129c(C2854b.m3127a());
                    activity.finish();
                } else if (m12057x()) {
                    EnumC4499c enumC4499cM12022b = EnumC4499c.m12022b(EnumC4499c.NETWORK_ERROR.m12026b());
                    C2854b.m3129c(C2854b.m3128b(enumC4499cM12022b.m12026b(), enumC4499cM12022b.m12023a(), ""));
                    activity.finish();
                }
                return true;
            }
            activity.finish();
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC4503c
    /* renamed from: o */
    public synchronized void mo12036o() {
        this.f9778j.m12071c();
        this.f9779k.m158716a();
    }

    @Override // android.view.ViewGroup
    public synchronized boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f9775g ? true : super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: q */
    public final synchronized void m12052q(String str, String str2, String str3) {
        C4505e c4505e;
        try {
            c4505e = this.f9778j;
        } catch (Throwable th2) {
            C3086a.m4972f(this.f9776h, C3087b.f3582l, "jInfoErr", th2, str);
        } finally {
        }
        if (c4505e == null) {
            return;
        }
        JSONObject jSONObjectM155749T = C37855k.m155749T(str3);
        f fVar = new f(c4505e, str, str2, jSONObjectM155749T);
        Context context = c4505e.getContext();
        String str4 = fVar.f9791b;
        switch (str4.hashCode()) {
            case -1785164386:
                if (str4.equals(f9756E)) {
                    String url = c4505e.getUrl();
                    if (!C37855k.m155777w(this.f9776h, url)) {
                        C3086a.m4975i(this.f9776h, C3087b.f3582l, "jsUrlErr", url);
                        break;
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        boolean zM3137c = C2855c.m3137c(this.f9776h, context);
                        jSONObject.put("enabled", zM3137c);
                        C3086a.m4970d(this.f9776h, C3087b.f3582l, C3087b.f3611z0, String.valueOf(zM3137c));
                        fVar.m12061b(jSONObject);
                        break;
                    }
                }
                break;
            case -552487705:
                if (str4.equals(f9757F)) {
                    String url2 = c4505e.getUrl();
                    if (!C37855k.m155777w(this.f9776h, url2)) {
                        C3086a.m4975i(this.f9776h, C3087b.f3582l, "jsUrlErr", url2);
                        break;
                    } else {
                        String strOptString = jSONObjectM155749T.optString("random");
                        JSONObject jSONObjectOptJSONObject = jSONObjectM155749T.optJSONObject("options");
                        if (!TextUtils.isEmpty("random") && jSONObjectOptJSONObject != null) {
                            String strOptString2 = jSONObjectOptJSONObject.optString("url");
                            String strOptString3 = jSONObjectOptJSONObject.optString("action");
                            if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3) && (context instanceof Activity)) {
                                C2855c.m3136b(this.f9776h, (Activity) context, 1010, strOptString2, strOptString3, new g(fVar, strOptString));
                                break;
                            }
                        }
                    }
                }
                break;
            case 3015911:
                if (str4.equals(f9767u)) {
                    m12042C();
                    break;
                }
                break;
            case 3127582:
                if (str4.equals(f9772z)) {
                    C2854b.m3129c(jSONObjectM155749T.optString("result", null));
                    m12054s(jSONObjectM155749T.optBoolean("success", false));
                    break;
                }
                break;
            case 110371416:
                if (str4.equals("title") && jSONObjectM155749T.has("title")) {
                    c4505e.getTitle().setText(jSONObjectM155749T.optString("title", ""));
                    break;
                }
                break;
            case 1085444827:
                if (str4.equals(f9769w)) {
                    c4505e.getWebView().reload();
                    break;
                }
                break;
            case 1703426986:
                if (str4.equals(f9753B)) {
                    m12056w(jSONObjectM155749T.optString("url"), jSONObjectM155749T.optString("title", ""));
                    break;
                }
                break;
            case 1906413305:
                if (str4.equals(f9770x)) {
                    c4505e.getBackButton().setVisibility(jSONObjectM155749T.optBoolean("show", true) ? 0 : 4);
                    break;
                }
                break;
            case 1947723784:
                if (str4.equals(f9755D)) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("sdk_version", "15.8.02");
                    jSONObject2.put("app_name", this.f9776h.m153491g());
                    jSONObject2.put("app_version", this.f9776h.m153494j());
                    fVar.m12061b(jSONObject2);
                    break;
                }
                break;
            case 2033767917:
                if (str4.equals(f9771y)) {
                    c4505e.getRefreshButton().setVisibility(jSONObjectM155749T.optBoolean("show", true) ? 0 : 4);
                    break;
                }
                break;
        }
    }

    /* renamed from: r */
    public synchronized void m12053r(String str, String str2, boolean z11) {
        this.f9774f = str2;
        this.f9778j.getTitle().setText(str);
        this.f9773e = z11;
    }

    /* renamed from: s */
    public final synchronized void m12054s(boolean z11) {
        C2854b.m3130d(z11);
        this.f9750a.finish();
    }

    /* renamed from: v */
    public final synchronized void m12055v(String str) {
        try {
            Map<String, String> mapM155733D = C37855k.m155733D(this.f9776h, str);
            if (str.startsWith(f9766t)) {
                m12052q(mapM155733D.get("func"), mapM155733D.get("cbId"), mapM155733D.get("data"));
            } else if (str.startsWith(f9760n)) {
                m12042C();
            } else if (str.startsWith(f9761o) && mapM155733D.containsKey("title")) {
                this.f9778j.getTitle().setText(mapM155733D.get("title"));
            } else if (str.startsWith(f9762p)) {
                this.f9778j.getWebView().reload();
            } else if (str.startsWith(f9763q) && mapM155733D.containsKey("bshow")) {
                this.f9778j.getBackButton().setVisibility(TextUtils.equals(C40111a.f146200j, mapM155733D.get("bshow")) ? 0 : 4);
            } else if (str.startsWith(f9764r)) {
                C2854b.m3129c(mapM155733D.get("result"));
                m12054s(TextUtils.equals(C40111a.f146200j, mapM155733D.get("bsucc")));
            } else if (str.startsWith(f9765s)) {
                this.f9778j.m12074f("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: w */
    public final synchronized boolean m12056w(String str, String str2) {
        C4505e c4505e = this.f9778j;
        try {
            C4505e c4505e2 = new C4505e(this.f9750a, this.f9776h, new C4505e.e(!m12034m(), !m12034m()));
            this.f9778j = c4505e2;
            c4505e2.setChromeProxy(this);
            this.f9778j.setWebClientProxy(this);
            this.f9778j.setWebEventProxy(this);
            if (!TextUtils.isEmpty(str2)) {
                this.f9778j.getTitle().setText(str2);
            }
            this.f9775g = true;
            this.f9779k.m158717b(c4505e);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new c(c4505e, str));
            this.f9778j.setAnimation(translateAnimation);
            addView(this.f9778j);
        } catch (Throwable unused) {
            return false;
        }
        return true;
    }

    /* renamed from: y */
    public final synchronized boolean m12058y() {
        try {
            if (this.f9779k.m158718c()) {
                this.f9750a.finish();
            } else {
                this.f9775g = true;
                C4505e c4505e = this.f9778j;
                this.f9778j = this.f9779k.m158719d();
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
                translateAnimation.setDuration(400L);
                translateAnimation.setFillAfter(false);
                translateAnimation.setAnimationListener(new b(c4505e));
                c4505e.setAnimation(translateAnimation);
                removeView(c4505e);
                addView(this.f9778j);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return true;
    }

    /* renamed from: z */
    public final synchronized void m12059z() {
        try {
            Activity activity = this.f9750a;
            C4505e c4505e = this.f9778j;
            if (activity != null && c4505e != null) {
                if (this.f9773e) {
                    activity.finish();
                } else {
                    c4505e.m12074f("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
                }
            }
        } finally {
        }
    }

    /* renamed from: B */
    public final void m12041B() {
        C4505e c4505e = this.f9778j;
        if (c4505e != null) {
            WebView webView = c4505e.getWebView();
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadUrl((View) webView, "javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
            } else {
                webView.loadUrl("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
            }
        }
    }

    /* renamed from: x */
    public boolean m12057x() {
        return this.f9777i;
    }

    public C4504d(Activity activity, C37307a c37307a, String str) {
        super(activity, str);
        this.f9773e = true;
        this.f9774f = "GET";
        this.f9775g = false;
        this.f9778j = null;
        this.f9779k = new C38873c();
        this.f9776h = c37307a;
        m12040A();
    }
}
