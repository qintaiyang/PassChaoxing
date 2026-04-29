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
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.activity.C0069s;
import androidx.core.view.PointerIconCompat;
import anet.channel.request.Request;
import b2.c;
import com.alipay.sdk.app.EnumC3973c;
import com.alipay.sdk.widget.C3979e;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p026c2.C2655a;
import p026c2.C2656b;
import p180d2.C5692a;
import p234i2.AbstractC6021e;
import p264l2.C6120a;
import p284n2.C6276i;
import p284n2.C6278k;
import p309p2.C6584b;
import p309p2.C6585c;
import p347t.C7227a;
import xcrash.TombstoneParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alipay.sdk.widget.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3978d extends AbstractC3977c implements C3979e.f, C3979e.g, C3979e.h {

    /* renamed from: A */
    public static final String f8025A = "action";

    /* renamed from: B */
    public static final String f8026B = "pushWindow";

    /* renamed from: C */
    public static final String f8027C = "h5JsFuncCallback";

    /* renamed from: D */
    public static final String f8028D = "sdkInfo";

    /* renamed from: E */
    public static final String f8029E = "canUseTaoLogin";

    /* renamed from: F */
    public static final String f8030F = "taoLogin";

    /* renamed from: l */
    public static final String f8031l = "sdk_result_code:";

    /* renamed from: m */
    public static final String f8032m = "alipayjsbridge://";

    /* renamed from: n */
    public static final String f8033n = "onBack";

    /* renamed from: o */
    public static final String f8034o = "setTitle";

    /* renamed from: p */
    public static final String f8035p = "onRefresh";

    /* renamed from: q */
    public static final String f8036q = "showBackButton";

    /* renamed from: r */
    public static final String f8037r = "onExit";

    /* renamed from: s */
    public static final String f8038s = "onLoadJs";

    /* renamed from: t */
    public static final String f8039t = "callNativeFunc";

    /* renamed from: u */
    public static final String f8040u = "back";

    /* renamed from: v */
    public static final String f8041v = "title";

    /* renamed from: w */
    public static final String f8042w = "refresh";

    /* renamed from: x */
    public static final String f8043x = "backButton";

    /* renamed from: y */
    public static final String f8044y = "refreshButton";

    /* renamed from: z */
    public static final String f8045z = "exit";

    /* renamed from: e */
    public boolean f8046e;

    /* renamed from: f */
    public String f8047f;

    /* renamed from: g */
    public boolean f8048g;

    /* renamed from: h */
    public final C6120a f8049h;

    /* renamed from: i */
    public boolean f8050i;

    /* renamed from: j */
    public C3979e f8051j;

    /* renamed from: k */
    public C6585c f8052k;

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
            C3978d.this.f8023a.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.d$b */
    public class b extends e {

        /* renamed from: a */
        public final /* synthetic */ C3979e f8054a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3979e c3979e) {
            super(null);
            this.f8054a = c3979e;
        }

        @Override // com.alipay.sdk.widget.C3978d.e, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f8054a.m8790c();
            C3978d.this.f8048g = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.d$c */
    public class c extends e {

        /* renamed from: a */
        public final /* synthetic */ C3979e f8056a;

        /* renamed from: b */
        public final /* synthetic */ String f8057b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3979e c3979e, String str) {
            super(null);
            this.f8056a = c3979e;
            this.f8057b = str;
        }

        @Override // com.alipay.sdk.widget.C3978d.e, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C3978d.this.removeView(this.f8056a);
            C3978d.this.f8051j.m8793f(this.f8057b);
            C3978d.this.f8048g = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alipay.sdk.widget.d$d */
    public class d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Activity f8059a;

        /* renamed from: b */
        public final /* synthetic */ SslErrorHandler f8060b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.alipay.sdk.widget.d$d$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i9) {
                d.this.f8060b.cancel();
                C2655a.m2069i(C3978d.this.f8049h, C2656b.f2123k, C2656b.f2084E, "2");
                b2.b.c(b2.b.a());
                d.this.f8059a.finish();
            }
        }

        public d(Activity activity, SslErrorHandler sslErrorHandler) {
            this.f8059a = activity;
            this.f8060b = sslErrorHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6584b.m21640b(this.f8059a, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。", "确定", new a(), null, null);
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
        public final WeakReference<C3979e> f8063a;

        /* renamed from: b */
        public final String f8064b;

        /* renamed from: c */
        public final String f8065c;

        /* renamed from: d */
        public final JSONObject f8066d;

        /* renamed from: e */
        public boolean f8067e = false;

        /* renamed from: b */
        public void m8779b(JSONObject jSONObject) {
            C3979e c3979e;
            if (this.f8067e || (c3979e = (C3979e) C6278k.m20944b(this.f8063a)) == null) {
                return;
            }
            this.f8067e = true;
            c3979e.m8793f(String.format("javascript:window.AlipayJSBridge.callBackFromNativeFunc('%s','%s');", m8778a(this.f8065c), m8778a(jSONObject.toString())));
        }

        public f(C3979e c3979e, String str, String str2, JSONObject jSONObject) {
            this.f8063a = new WeakReference<>(c3979e);
            this.f8064b = str;
            this.f8065c = str2;
            this.f8066d = jSONObject;
        }

        /* renamed from: a */
        public static String m8778a(String str) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return str.replace("'", "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.d$g */
    public static class g implements c.a {

        /* renamed from: a */
        public final f f8068a;

        /* renamed from: b */
        public final String f8069b;

        /* renamed from: a */
        public void m8780a(boolean z9, JSONObject jSONObject, String str) throws JSONException {
            try {
                this.f8068a.m8779b(new JSONObject().put("success", z9).put("random", this.f8069b).put(TombstoneParser.f24050v, jSONObject).put("status", str));
            } catch (JSONException unused) {
            }
        }

        public g(f fVar, String str) {
            this.f8068a = fVar;
            this.f8069b = str;
        }
    }

    /* renamed from: A */
    public final synchronized boolean m8758A() {
        try {
            C3979e c3979e = new C3979e(this.f8023a, this.f8049h, new C3979e.e(!m8752m(), !m8752m()));
            this.f8051j = c3979e;
            c3979e.setChromeProxy(this);
            this.f8051j.setWebClientProxy(this);
            this.f8051j.setWebEventProxy(this);
            addView(this.f8051j);
        } catch (Exception unused) {
            return false;
        }
        return true;
    }

    /* renamed from: C */
    public final synchronized void m8760C() {
        try {
            WebView webView = this.f8051j.getWebView();
            if (webView.canGoBack()) {
                webView.goBack();
            } else {
                C6585c c6585c = this.f8052k;
                if (c6585c == null || c6585c.m21643c()) {
                    m8772s(false);
                } else {
                    m8776y();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.alipay.sdk.widget.C3979e.g
    /* renamed from: a */
    public synchronized boolean mo8761a(C3979e c3979e, int i9, String str, String str2) {
        this.f8050i = true;
        C2655a.m2069i(this.f8049h, C2656b.f2123k, C2656b.f2080C, "onReceivedError:" + str2);
        c3979e.getRefreshButton().setVisibility(0);
        return false;
    }

    @Override // com.alipay.sdk.widget.C3979e.f
    /* renamed from: b */
    public synchronized boolean mo8762b(C3979e c3979e, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        try {
            if (str2.startsWith("<head>") && str2.contains(f8031l)) {
                this.f8023a.runOnUiThread(new a());
            }
            jsPromptResult.cancel();
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    @Override // com.alipay.sdk.widget.C3979e.f
    /* renamed from: c */
    public synchronized void mo8763c(C3979e c3979e, String str) {
        if (!str.startsWith("http") && !c3979e.getUrl().endsWith(str)) {
            this.f8051j.getTitle().setText(str);
        }
    }

    @Override // com.alipay.sdk.widget.C3979e.g
    /* renamed from: d */
    public synchronized boolean mo8764d(C3979e c3979e, SslErrorHandler sslErrorHandler, SslError sslError) {
        Activity activity = this.f8023a;
        if (activity == null) {
            return true;
        }
        C2655a.m2069i(this.f8049h, C2656b.f2123k, C2656b.f2080C, "2-" + sslError);
        activity.runOnUiThread(new d(activity, sslErrorHandler));
        return true;
    }

    @Override // com.alipay.sdk.widget.C3979e.g
    /* renamed from: e */
    public synchronized boolean mo8765e(C3979e c3979e, String str) {
        C2655a.m2064d(this.f8049h, C2656b.f2125l, "h5ld", SystemClock.elapsedRealtime() + "|" + C6278k.m20939V(str));
        if (!TextUtils.isEmpty(str) && !str.endsWith(".apk")) {
            m8759B();
        }
        return false;
    }

    @Override // com.alipay.sdk.widget.C3979e.g
    /* renamed from: f */
    public synchronized boolean mo8766f(C3979e c3979e, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Activity activity = this.f8023a;
            if (activity == null) {
                return true;
            }
            if (C6278k.m20966x(this.f8049h, str, activity)) {
                return true;
            }
            if (str.startsWith(f8032m)) {
                m8773v(str.substring(17));
            } else if (TextUtils.equals(str, C5692a.f17677o)) {
                m8772s(false);
            } else if (str.startsWith("http://") || str.startsWith("https://")) {
                this.f8051j.m8793f(str);
            } else {
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    activity.startActivity(intent);
                } catch (Throwable th) {
                    C2655a.m2067g(this.f8049h, C2656b.f2125l, th);
                }
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.alipay.sdk.widget.C3979e.g
    /* renamed from: g */
    public synchronized boolean mo8767g(C3979e c3979e, String str) {
        C2655a.m2064d(this.f8049h, C2656b.f2125l, "h5ldd", SystemClock.elapsedRealtime() + "|" + C6278k.m20939V(str));
        m8759B();
        c3979e.getRefreshButton().setVisibility(0);
        return true;
    }

    @Override // com.alipay.sdk.widget.C3979e.h
    /* renamed from: h */
    public synchronized void mo8768h(C3979e c3979e) {
        c3979e.getWebView().reload();
        c3979e.getRefreshButton().setVisibility(4);
    }

    @Override // com.alipay.sdk.widget.C3979e.h
    /* renamed from: i */
    public synchronized void mo8769i(C3979e c3979e) {
        m8777z();
    }

    @Override // com.alipay.sdk.widget.AbstractC3977c
    /* renamed from: k */
    public synchronized void mo8750k(String str) {
        try {
            if (Request.Method.POST.equals(this.f8047f)) {
                this.f8051j.m8794g(str, null);
            } else {
                this.f8051j.m8793f(str);
            }
            AbstractC3977c.m8749j(this.f8051j.getWebView());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC3977c
    /* renamed from: n */
    public synchronized boolean mo8753n() {
        try {
            Activity activity = this.f8023a;
            if (activity == null) {
                return true;
            }
            if (!m8752m()) {
                if (!this.f8048g) {
                    m8777z();
                }
                return true;
            }
            C3979e c3979e = this.f8051j;
            if (c3979e != null && c3979e.getWebView() != null) {
                if (!c3979e.getWebView().canGoBack()) {
                    b2.b.c(b2.b.a());
                    activity.finish();
                } else if (m8775x()) {
                    EnumC3973c enumC3973cM8740b = EnumC3973c.m8740b(EnumC3973c.NETWORK_ERROR.m8744b());
                    b2.b.c(b2.b.b(enumC3973cM8740b.m8744b(), enumC3973cM8740b.m8741a(), ""));
                    activity.finish();
                }
                return true;
            }
            activity.finish();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC3977c
    /* renamed from: o */
    public synchronized void mo8754o() {
        this.f8051j.m8790c();
        this.f8052k.m21641a();
    }

    @Override // android.view.ViewGroup
    public synchronized boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f8048g ? true : super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: q */
    public final synchronized void m8770q(String str, String str2, String str3) {
        C3979e c3979e;
        try {
            c3979e = this.f8051j;
        } catch (Throwable th) {
            C2655a.m2066f(this.f8049h, C2656b.f2125l, "jInfoErr", th, str);
        } finally {
        }
        if (c3979e == null) {
            return;
        }
        JSONObject jSONObjectM20937T = C6278k.m20937T(str3);
        f fVar = new f(c3979e, str, str2, jSONObjectM20937T);
        Context context = c3979e.getContext();
        String str4 = fVar.f8064b;
        switch (str4.hashCode()) {
            case -1785164386:
                if (str4.equals(f8029E)) {
                    String url = c3979e.getUrl();
                    if (!C6278k.m20965w(this.f8049h, url)) {
                        C2655a.m2069i(this.f8049h, C2656b.f2125l, "jsUrlErr", url);
                        break;
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        boolean zC = b2.c.c(this.f8049h, context);
                        jSONObject.put("enabled", zC);
                        C2655a.m2064d(this.f8049h, C2656b.f2125l, C2656b.f2154z0, String.valueOf(zC));
                        fVar.m8779b(jSONObject);
                        break;
                    }
                }
                break;
            case -552487705:
                if (str4.equals(f8030F)) {
                    String url2 = c3979e.getUrl();
                    if (!C6278k.m20965w(this.f8049h, url2)) {
                        C2655a.m2069i(this.f8049h, C2656b.f2125l, "jsUrlErr", url2);
                        break;
                    } else {
                        String strOptString = jSONObjectM20937T.optString("random");
                        JSONObject jSONObjectOptJSONObject = jSONObjectM20937T.optJSONObject("options");
                        if (!TextUtils.isEmpty("random") && jSONObjectOptJSONObject != null) {
                            String strOptString2 = jSONObjectOptJSONObject.optString("url");
                            String strOptString3 = jSONObjectOptJSONObject.optString("action");
                            if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3) && (context instanceof Activity)) {
                                b2.c.b(this.f8049h, (Activity) context, PointerIconCompat.TYPE_ALIAS, strOptString2, strOptString3, new g(fVar, strOptString));
                                break;
                            }
                        }
                    }
                }
                break;
            case 3015911:
                if (str4.equals(f8040u)) {
                    m8760C();
                    break;
                }
                break;
            case 3127582:
                if (str4.equals(f8045z)) {
                    b2.b.c(jSONObjectM20937T.optString(C6276i.f19320c, null));
                    m8772s(jSONObjectM20937T.optBoolean("success", false));
                    break;
                }
                break;
            case 110371416:
                if (str4.equals(f8041v) && jSONObjectM20937T.has(f8041v)) {
                    c3979e.getTitle().setText(jSONObjectM20937T.optString(f8041v, ""));
                    break;
                }
                break;
            case 1085444827:
                if (str4.equals(f8042w)) {
                    c3979e.getWebView().reload();
                    break;
                }
                break;
            case 1703426986:
                if (str4.equals(f8026B)) {
                    m8774w(jSONObjectM20937T.optString("url"), jSONObjectM20937T.optString(f8041v, ""));
                    break;
                }
                break;
            case 1906413305:
                if (str4.equals(f8043x)) {
                    c3979e.getBackButton().setVisibility(jSONObjectM20937T.optBoolean("show", true) ? 0 : 4);
                    break;
                }
                break;
            case 1947723784:
                if (str4.equals(f8028D)) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("sdk_version", C5692a.f17671i);
                    jSONObject2.put("app_name", this.f8049h.m20525g());
                    jSONObject2.put("app_version", this.f8049h.m20528j());
                    fVar.m8779b(jSONObject2);
                    break;
                }
                break;
            case 2033767917:
                if (str4.equals(f8044y)) {
                    c3979e.getRefreshButton().setVisibility(jSONObjectM20937T.optBoolean("show", true) ? 0 : 4);
                    break;
                }
                break;
        }
    }

    /* renamed from: r */
    public synchronized void m8771r(String str, String str2, boolean z9) {
        this.f8047f = str2;
        this.f8051j.getTitle().setText(str);
        this.f8046e = z9;
    }

    /* renamed from: s */
    public final synchronized void m8772s(boolean z9) {
        b2.b.d(z9);
        this.f8023a.finish();
    }

    /* renamed from: v */
    public final synchronized void m8773v(String str) {
        try {
            Map<String, String> mapM20921D = C6278k.m20921D(this.f8049h, str);
            if (str.startsWith(f8039t)) {
                m8770q(mapM20921D.get("func"), mapM20921D.get("cbId"), mapM20921D.get(AbstractC6021e.f18737m));
            } else if (str.startsWith(f8033n)) {
                m8760C();
            } else if (str.startsWith(f8034o) && mapM20921D.containsKey(f8041v)) {
                this.f8051j.getTitle().setText(mapM20921D.get(f8041v));
            } else if (str.startsWith(f8035p)) {
                this.f8051j.getWebView().reload();
            } else if (str.startsWith(f8036q) && mapM20921D.containsKey("bshow")) {
                this.f8051j.getBackButton().setVisibility(TextUtils.equals(C7227a.f22670j, mapM20921D.get("bshow")) ? 0 : 4);
            } else if (str.startsWith(f8037r)) {
                b2.b.c(mapM20921D.get(C6276i.f19320c));
                m8772s(TextUtils.equals(C7227a.f22670j, mapM20921D.get("bsucc")));
            } else if (str.startsWith(f8038s)) {
                this.f8051j.m8793f("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: w */
    public final synchronized boolean m8774w(String str, String str2) {
        C3979e c3979e = this.f8051j;
        try {
            C3979e c3979e2 = new C3979e(this.f8023a, this.f8049h, new C3979e.e(!m8752m(), !m8752m()));
            this.f8051j = c3979e2;
            c3979e2.setChromeProxy(this);
            this.f8051j.setWebClientProxy(this);
            this.f8051j.setWebEventProxy(this);
            if (!TextUtils.isEmpty(str2)) {
                this.f8051j.getTitle().setText(str2);
            }
            this.f8048g = true;
            this.f8052k.m21642b(c3979e);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new c(c3979e, str));
            this.f8051j.setAnimation(translateAnimation);
            addView(this.f8051j);
        } catch (Throwable unused) {
            return false;
        }
        return true;
    }

    /* renamed from: y */
    public final synchronized boolean m8776y() {
        try {
            if (this.f8052k.m21643c()) {
                this.f8023a.finish();
            } else {
                this.f8048g = true;
                C3979e c3979e = this.f8051j;
                this.f8051j = this.f8052k.m21644d();
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
                translateAnimation.setDuration(400L);
                translateAnimation.setFillAfter(false);
                translateAnimation.setAnimationListener(new b(c3979e));
                c3979e.setAnimation(translateAnimation);
                removeView(c3979e);
                addView(this.f8051j);
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    /* renamed from: z */
    public final synchronized void m8777z() {
        try {
            Activity activity = this.f8023a;
            C3979e c3979e = this.f8051j;
            if (activity != null && c3979e != null) {
                if (this.f8046e) {
                    activity.finish();
                } else {
                    c3979e.m8793f("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
                }
            }
        } finally {
        }
    }

    /* renamed from: B */
    public final void m8759B() {
        C3979e c3979e = this.f8051j;
        if (c3979e != null) {
            WebView webView = c3979e.getWebView();
            if (C0069s.m32a(webView)) {
                NBSWebLoadInstrument.loadUrl(webView, "javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
            } else {
                webView.loadUrl("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
            }
        }
    }

    /* renamed from: x */
    public boolean m8775x() {
        return this.f8050i;
    }

    public C3978d(Activity activity, C6120a c6120a, String str) {
        super(activity, str);
        this.f8046e = true;
        this.f8047f = Request.Method.GET;
        this.f8048g = false;
        this.f8051j = null;
        this.f8052k = new C6585c();
        this.f8049h = c6120a;
        m8758A();
    }
}
