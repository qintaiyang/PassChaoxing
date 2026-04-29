package com.tencent.connect.auth;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.C0264s;
import com.huawei.hms.api.ConnectionResult;
import com.iflytek.cloud.SpeechUtility;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import com.tencent.connect.auth.C30326b;
import com.tencent.connect.avatar.C30335a;
import com.tencent.connect.common.Constants;
import com.tencent.open.C30379a;
import com.tencent.open.log.SLog;
import com.tencent.open.p451b.C30396h;
import com.tencent.open.p452c.C30400c;
import com.tencent.open.p452c.C30401d;
import com.tencent.open.utils.C30426n;
import com.tencent.open.utils.HttpUtils;
import com.tencent.open.web.C30429a;
import com.tencent.open.web.security.C30431b;
import com.tencent.open.web.security.JniInterface;
import com.tencent.open.web.security.SecureJsInterface;
import com.tencent.tauth.DefaultUiListener;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.tencent.connect.auth.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogC30325a extends Dialog {

    /* renamed from: a */
    private String f115416a;

    /* renamed from: b */
    private b f115417b;

    /* renamed from: c */
    private IUiListener f115418c;

    /* renamed from: d */
    private Handler f115419d;

    /* renamed from: e */
    private FrameLayout f115420e;

    /* renamed from: f */
    private LinearLayout f115421f;

    /* renamed from: g */
    private FrameLayout f115422g;

    /* renamed from: h */
    private ProgressBar f115423h;

    /* renamed from: i */
    private String f115424i;

    /* renamed from: j */
    private C30401d f115425j;

    /* renamed from: k */
    private Context f115426k;

    /* renamed from: l */
    private C30431b f115427l;

    /* renamed from: m */
    private boolean f115428m;

    /* renamed from: n */
    private int f115429n;

    /* renamed from: o */
    private String f115430o;

    /* renamed from: p */
    private String f115431p;

    /* renamed from: q */
    private long f115432q;

    /* renamed from: r */
    private long f115433r;

    /* renamed from: s */
    private HashMap<String, Runnable> f115434s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.connect.auth.a$a */
    public class a extends NBSWebViewClient {
        private a() {
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            SLog.m123122v("openSDK_LOG.AuthDialog", "-->onPageStarted, url: " + str);
            super.onPageStarted(webView, str, bitmap);
            DialogC30325a.this.f115422g.setVisibility(0);
            DialogC30325a.this.f115432q = SystemClock.elapsedRealtime();
            if (!TextUtils.isEmpty(DialogC30325a.this.f115430o)) {
                DialogC30325a.this.f115419d.removeCallbacks((Runnable) DialogC30325a.this.f115434s.remove(DialogC30325a.this.f115430o));
            }
            DialogC30325a.this.f115430o = str;
            DialogC30325a dialogC30325a = DialogC30325a.this;
            d dVar = dialogC30325a.new d(dialogC30325a.f115430o);
            DialogC30325a.this.f115434s.put(str, dVar);
            DialogC30325a.this.f115419d.postDelayed(dVar, 120000L);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        @TargetApi(8)
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            try {
                SLog.m123116e("openSDK_LOG.AuthDialog", "-->onReceivedSslError " + sslError.getPrimaryError() + "请求不合法，请检查手机安全设置，如系统时间、代理等");
            } catch (Throwable unused) {
                SLog.m123116e("openSDK_LOG.AuthDialog", "-->onReceivedSslError 请求不合法，请检查手机安全设置，如系统时间、代理等");
            }
            sslErrorHandler.cancel();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            List<String> pathSegments;
            SLog.m123122v("openSDK_LOG.AuthDialog", "-->Redirect URL: " + str);
            if (str.startsWith("auth://browser")) {
                JSONObject jSONObjectM123301c = C30426n.m123301c(str);
                DialogC30325a dialogC30325a = DialogC30325a.this;
                dialogC30325a.f115428m = dialogC30325a.m122826e();
                if (!DialogC30325a.this.f115428m) {
                    if (jSONObjectM123301c.optString("fail_cb", null) != null) {
                        DialogC30325a.this.m122838a(jSONObjectM123301c.optString("fail_cb"), "");
                    } else if (jSONObjectM123301c.optInt("fall_to_wv") == 1) {
                        DialogC30325a dialogC30325a2 = DialogC30325a.this;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(DialogC30325a.this.f115416a);
                        sb2.append(DialogC30325a.this.f115416a.indexOf("?") > -1 ? "&" : "?");
                        dialogC30325a2.f115416a = sb2.toString();
                        DialogC30325a.this.f115416a = DialogC30325a.this.f115416a + "browser_error=1";
                        if (DialogC30325a.this.f115425j != null) {
                            C30401d c30401d = DialogC30325a.this.f115425j;
                            String str2 = DialogC30325a.this.f115416a;
                            if (C0264s.m968a(c30401d)) {
                                NBSWebLoadInstrument.loadUrl((View) c30401d, str2);
                            } else {
                                c30401d.loadUrl(str2);
                            }
                        }
                    } else {
                        String strOptString = jSONObjectM123301c.optString("redir", null);
                        if (strOptString != null && DialogC30325a.this.f115425j != null) {
                            C30401d c30401d2 = DialogC30325a.this.f115425j;
                            if (C0264s.m968a(c30401d2)) {
                                NBSWebLoadInstrument.loadUrl((View) c30401d2, strOptString);
                            } else {
                                c30401d2.loadUrl(strOptString);
                            }
                        }
                    }
                }
                return true;
            }
            if (str.startsWith("auth://tauth.qq.com/")) {
                DialogC30325a.this.f115417b.onComplete(C30426n.m123301c(str));
                DialogC30325a.this.dismiss();
                return true;
            }
            if (str.startsWith(Constants.CANCEL_URI)) {
                DialogC30325a.this.f115417b.onCancel();
                DialogC30325a.this.dismiss();
                return true;
            }
            if (str.startsWith(Constants.CLOSE_URI)) {
                DialogC30325a.this.dismiss();
                return true;
            }
            if (str.startsWith(Constants.DOWNLOAD_URI) || str.endsWith(".apk")) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", str.startsWith(Constants.DOWNLOAD_URI) ? Uri.parse(Uri.decode(str.substring(11))) : Uri.parse(Uri.decode(str)));
                    intent.addFlags(268435456);
                    DialogC30325a.this.f115426k.startActivity(intent);
                } catch (Exception e11) {
                    SLog.m123117e("openSDK_LOG.AuthDialog", "-->start download activity exception, e: ", e11);
                }
                return true;
            }
            if (!str.startsWith("auth://progress")) {
                if (str.startsWith("auth://onLoginSubmit")) {
                    try {
                        List<String> pathSegments2 = Uri.parse(str).getPathSegments();
                        if (!pathSegments2.isEmpty()) {
                            DialogC30325a.this.f115431p = pathSegments2.get(0);
                        }
                    } catch (Exception unused) {
                    }
                    return true;
                }
                if (DialogC30325a.this.f115427l.mo123051a(DialogC30325a.this.f115425j, str)) {
                    return true;
                }
                SLog.m123118i("openSDK_LOG.AuthDialog", "-->Redirect URL: return false");
                return false;
            }
            try {
                pathSegments = Uri.parse(str).getPathSegments();
            } catch (Exception unused2) {
            }
            if (pathSegments.isEmpty()) {
                return true;
            }
            int iIntValue = Integer.valueOf(pathSegments.get(0)).intValue();
            if (iIntValue == 0) {
                DialogC30325a.this.f115422g.setVisibility(8);
                if (DialogC30325a.this.f115425j != null) {
                    DialogC30325a.this.f115425j.setVisibility(0);
                }
            } else if (iIntValue == 1) {
                DialogC30325a.this.f115422g.setVisibility(0);
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            SLog.m123122v("openSDK_LOG.AuthDialog", "-->onPageFinished, url: " + str);
            DialogC30325a.this.f115422g.setVisibility(8);
            if (DialogC30325a.this.f115425j != null) {
                DialogC30325a.this.f115425j.setVisibility(0);
            }
            if (!TextUtils.isEmpty(str)) {
                DialogC30325a.this.f115419d.removeCallbacks((Runnable) DialogC30325a.this.f115434s.remove(str));
            }
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            super.onReceivedError(webView, i11, str, str2);
            SLog.m123118i("openSDK_LOG.AuthDialog", "-->onReceivedError, errorCode: " + i11 + " | description: " + str);
            if (!C30426n.m123297b(DialogC30325a.this.f115426k)) {
                DialogC30325a.this.f115417b.onError(new UiError(9001, "当前网络不可用，请稍后重试！", str2));
                DialogC30325a.this.dismiss();
                return;
            }
            if (!DialogC30325a.this.f115430o.startsWith("https://imgcache.qq.com/ptlogin/static/qzsjump.html?")) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - DialogC30325a.this.f115432q;
                if (DialogC30325a.this.f115429n < 1 && jElapsedRealtime < DialogC30325a.this.f115433r) {
                    DialogC30325a.m122834m(DialogC30325a.this);
                    DialogC30325a.this.f115419d.postDelayed(new Runnable() { // from class: com.tencent.connect.auth.a.a.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            if (DialogC30325a.this.f115425j != null) {
                                C30401d c30401d = DialogC30325a.this.f115425j;
                                String str3 = DialogC30325a.this.f115430o;
                                if (!C0264s.m968a(c30401d)) {
                                    c30401d.loadUrl(str3);
                                } else {
                                    NBSWebLoadInstrument.loadUrl((View) c30401d, str3);
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }, 500L);
                    return;
                } else {
                    if (DialogC30325a.this.f115425j != null) {
                        C30401d c30401d = DialogC30325a.this.f115425j;
                        String strM122809a = DialogC30325a.this.m122809a();
                        if (!C0264s.m968a(c30401d)) {
                            c30401d.loadUrl(strM122809a);
                            return;
                        } else {
                            NBSWebLoadInstrument.loadUrl((View) c30401d, strM122809a);
                            return;
                        }
                    }
                    return;
                }
            }
            DialogC30325a.this.f115417b.onError(new UiError(i11, str, str2));
            DialogC30325a.this.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.connect.auth.a$b */
    public class b extends DefaultUiListener {

        /* renamed from: a */
        String f115441a;

        /* renamed from: b */
        String f115442b;

        /* renamed from: d */
        private String f115444d;

        /* renamed from: e */
        private IUiListener f115445e;

        public b(String str, String str2, String str3, IUiListener iUiListener) {
            this.f115444d = str;
            this.f115441a = str2;
            this.f115442b = str3;
            this.f115445e = iUiListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m122840a(String str) {
            try {
                onComplete(C30426n.m123304d(str));
            } catch (JSONException e11) {
                e11.printStackTrace();
                onError(new UiError(-4, Constants.MSG_JSON_ERROR, str));
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onCancel() {
            IUiListener iUiListener = this.f115445e;
            if (iUiListener != null) {
                iUiListener.onCancel();
                this.f115445e = null;
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            C30396h.m123085a().m123089a(this.f115444d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, jSONObject.optInt(SpeechUtility.TAG_RESOURCE_RET, -6), this.f115441a, false);
            IUiListener iUiListener = this.f115445e;
            if (iUiListener != null) {
                iUiListener.onComplete(jSONObject);
                this.f115445e = null;
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            String str;
            if (uiError.errorMessage != null) {
                str = uiError.errorMessage + this.f115441a;
            } else {
                str = this.f115441a;
            }
            String str2 = str;
            C30396h.m123085a().m123089a(this.f115444d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, uiError.errorCode, str2, false);
            DialogC30325a.this.m122811a(str2);
            IUiListener iUiListener = this.f115445e;
            if (iUiListener != null) {
                iUiListener.onError(uiError);
                this.f115445e = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.connect.auth.a$c */
    public class c extends Handler {

        /* renamed from: b */
        private b f115447b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(b bVar, Looper looper) {
            super(looper);
            this.f115447b = bVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = message.what;
            if (i11 == 1) {
                this.f115447b.m122840a((String) message.obj);
            } else if (i11 != 2) {
                if (i11 == 3) {
                    DialogC30325a.m122817b(DialogC30325a.this.f115426k, (String) message.obj);
                }
            } else {
                this.f115447b.onCancel();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.connect.auth.a$d */
    public class d implements Runnable {

        /* renamed from: a */
        String f115448a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(String str) {
            this.f115448a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SLog.m123122v("openSDK_LOG.AuthDialog", "-->timeoutUrl: " + this.f115448a + " | mRetryUrl: " + DialogC30325a.this.f115430o);
            if (this.f115448a.equals(DialogC30325a.this.f115430o)) {
                DialogC30325a.this.f115417b.onError(new UiError(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, "请求页面超时，请稍后重试！", DialogC30325a.this.f115430o));
                DialogC30325a.this.dismiss();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        C30379a.m123019a(getWindow());
        m122816b();
        m122824d();
        this.f115434s = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m122826e() {
        C30326b c30326bM122841a = C30326b.m122841a();
        String strM122844c = c30326bM122841a.m122844c();
        C30326b.a aVar = new C30326b.a();
        aVar.f115455a = this.f115418c;
        aVar.f115456b = this;
        aVar.f115457c = strM122844c;
        String strM122843a = c30326bM122841a.m122843a(aVar);
        String str = this.f115416a;
        String strSubstring = str.substring(0, str.indexOf("?"));
        Bundle bundleM123293b = C30426n.m123293b(this.f115416a);
        bundleM123293b.putString("token_key", strM122844c);
        bundleM123293b.putString("serial", strM122843a);
        bundleM123293b.putString("browser", "1");
        String str2 = strSubstring + "?" + HttpUtils.encodeUrl(bundleM123293b);
        this.f115416a = str2;
        return C30426n.m123287a(this.f115426k, str2);
    }

    /* renamed from: m */
    public static /* synthetic */ int m122834m(DialogC30325a dialogC30325a) {
        int i11 = dialogC30325a.f115429n;
        dialogC30325a.f115429n = i11 + 1;
        return i11;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.f115434s.clear();
        this.f115419d.removeCallbacksAndMessages(null);
        try {
            Context context = this.f115426k;
            if ((context instanceof Activity) && !((Activity) context).isFinishing() && isShowing()) {
                super.dismiss();
                SLog.m123118i("openSDK_LOG.AuthDialog", "-->dismiss dialog");
            }
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.AuthDialog", "-->dismiss dialog exception:", e11);
        }
        C30401d c30401d = this.f115425j;
        if (c30401d != null) {
            c30401d.destroy();
            this.f115425j = null;
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (!this.f115428m) {
            this.f115417b.onCancel();
        }
        super.onBackPressed();
    }

    public DialogC30325a(Context context, String str, String str2, IUiListener iUiListener, QQToken qQToken) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.f115428m = false;
        this.f115432q = 0L;
        this.f115433r = 30000L;
        this.f115426k = context;
        this.f115416a = str2;
        this.f115417b = new b(str, str2, qQToken.getAppId(), iUiListener);
        this.f115419d = new c(this.f115417b, context.getMainLooper());
        this.f115418c = iUiListener;
        this.f115424i = str;
        this.f115427l = new C30431b();
        getWindow().setSoftInputMode(32);
    }

    /* renamed from: b */
    private void m122816b() {
        try {
            m122820c();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            C30401d c30401d = new C30401d(this.f115426k);
            this.f115425j = c30401d;
            c30401d.setLayerType(1, null);
            this.f115425j.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            C30400c c30400c = new C30400c(this.f115426k);
            c30400c.setLayoutParams(layoutParams);
            c30400c.addView(this.f115425j);
            FrameLayout frameLayout = new FrameLayout(this.f115426k);
            this.f115420e = frameLayout;
            frameLayout.addView(c30400c);
            this.f115420e.setBackgroundColor(-1);
            this.f115420e.addView(this.f115422g);
            String string = C30426n.m123293b(this.f115416a).getString("style");
            if (string != null && "qr".equals(string)) {
                m122813a(this.f115420e);
            }
            setContentView(this.f115420e);
        } catch (Throwable th2) {
            SLog.m123117e("openSDK_LOG.AuthDialog", "onCreateView exception", th2);
            C30379a.m123018a(this, this.f115419d);
        }
    }

    /* renamed from: c */
    private void m122820c() {
        TextView textView;
        this.f115423h = new ProgressBar(this.f115426k);
        this.f115423h.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f115421f = new LinearLayout(this.f115426k);
        if (this.f115424i.equals("action_login")) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 16;
            layoutParams.leftMargin = 5;
            textView = new TextView(this.f115426k);
            if (Locale.getDefault().getLanguage().equals("zh")) {
                textView.setText("登录中...");
            } else {
                textView.setText("Logging in...");
            }
            textView.setTextColor(Color.rgb(255, 255, 255));
            textView.setTextSize(18.0f);
            textView.setLayoutParams(layoutParams);
        } else {
            textView = null;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        this.f115421f.setLayoutParams(layoutParams2);
        this.f115421f.addView(this.f115423h);
        if (textView != null) {
            this.f115421f.addView(textView);
        }
        this.f115422g = new FrameLayout(this.f115426k);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        this.f115422g.setLayoutParams(layoutParams3);
        this.f115422g.setBackgroundColor(Color.parseColor("#B3000000"));
        this.f115422g.addView(this.f115421f);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: d */
    private void m122824d() {
        C30401d c30401d = this.f115425j;
        if (c30401d != null) {
            c30401d.setVerticalScrollBarEnabled(false);
            this.f115425j.setHorizontalScrollBarEnabled(false);
            this.f115425j.setWebViewClient(new a());
            this.f115425j.setWebChromeClient(new WebChromeClient());
            this.f115425j.clearFormData();
            this.f115425j.clearSslPreferences();
            this.f115425j.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tencent.connect.auth.a.2
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    NBSActionInstrumentation.onLongClickEventEnter(view);
                    NBSActionInstrumentation.onLongClickEventExit();
                    return true;
                }
            });
            this.f115425j.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.connect.auth.a.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if ((action == 0 || action == 1) && !view.hasFocus()) {
                        view.requestFocus();
                        return false;
                    }
                    return false;
                }
            });
            WebSettings settings = this.f115425j.getSettings();
            C30429a.m123328a(this.f115425j);
            settings.setSaveFormData(false);
            settings.setCacheMode(-1);
            settings.setNeedInitialFocus(false);
            settings.setBuiltInZoomControls(true);
            settings.setSupportZoom(true);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            settings.setDatabaseEnabled(true);
            settings.setDatabasePath(this.f115426k.getDir("databases", 0).getPath());
            settings.setDomStorageEnabled(true);
            SLog.m123122v("openSDK_LOG.AuthDialog", "-->mUrl : " + this.f115416a);
            String str = this.f115416a;
            this.f115430o = str;
            C30401d c30401d2 = this.f115425j;
            if (C0264s.m968a(c30401d2)) {
                NBSWebLoadInstrument.loadUrl((View) c30401d2, str);
            } else {
                c30401d2.loadUrl(str);
            }
            this.f115425j.setVisibility(4);
            this.f115427l.m123049a(new SecureJsInterface(), "SecureJsInterface");
            SecureJsInterface.isPWDEdit = false;
            super.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tencent.connect.auth.a.4
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    try {
                        if (JniInterface.isJniOk) {
                            JniInterface.clearAllPWD();
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m122811a(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (!TextUtils.isEmpty(this.f115431p) && this.f115431p.length() >= 4) {
            String str2 = this.f115431p;
            String strSubstring = str2.substring(str2.length() - 4);
            sb2.append("_u_");
            sb2.append(strSubstring);
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m122809a() {
        String str = this.f115416a;
        String str2 = "https://imgcache.qq.com/ptlogin/static/qzsjump.html?" + str.substring(str.indexOf("?") + 1);
        SLog.m123118i("openSDK_LOG.AuthDialog", "-->generateDownloadUrl, url: https://imgcache.qq.com/ptlogin/static/qzsjump.html?");
        return str2;
    }

    /* renamed from: a */
    private void m122813a(ViewGroup viewGroup) {
        ImageView imageView = new ImageView(this.f115426k);
        int iM122907a = C30335a.m122907a(this.f115426k, 15.6f);
        int iM122907a2 = C30335a.m122907a(this.f115426k, 25.2f);
        int iM122907a3 = C30335a.m122907a(this.f115426k, 10.0f);
        int i11 = iM122907a3 * 2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM122907a + i11, iM122907a2 + i11);
        layoutParams.leftMargin = iM122907a3;
        imageView.setLayoutParams(layoutParams);
        imageView.setPadding(iM122907a3, iM122907a3, iM122907a3, iM122907a3);
        imageView.setImageDrawable(C30426n.m123270a("h5_qr_back.png", this.f115426k));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.connect.auth.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                DialogC30325a.this.dismiss();
                if (!DialogC30325a.this.f115428m && DialogC30325a.this.f115417b != null) {
                    DialogC30325a.this.f115417b.onCancel();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        viewGroup.addView(imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m122817b(Context context, String str) {
        try {
            JSONObject jSONObjectM123304d = C30426n.m123304d(str);
            int i11 = jSONObjectM123304d.getInt("type");
            Toast.makeText(context.getApplicationContext(), jSONObjectM123304d.getString("msg"), i11).show();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m122838a(String str, String str2) {
        if (this.f115425j != null) {
            String str3 = "javascript:" + str + "(" + str2 + ");void(" + System.currentTimeMillis() + ");";
            C30401d c30401d = this.f115425j;
            if (C0264s.m968a(c30401d)) {
                NBSWebLoadInstrument.loadUrl((View) c30401d, str3);
            } else {
                c30401d.loadUrl(str3);
            }
        }
    }
}
