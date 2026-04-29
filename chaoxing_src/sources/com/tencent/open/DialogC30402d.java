package com.tencent.open;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.activity.C0264s;
import com.iflytek.cloud.SpeechUtility;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.Constants;
import com.tencent.open.C30388b;
import com.tencent.open.log.SLog;
import com.tencent.open.p451b.C30396h;
import com.tencent.open.p452c.C30398a;
import com.tencent.open.p452c.C30399b;
import com.tencent.open.utils.C30423k;
import com.tencent.open.utils.C30426n;
import com.tencent.open.web.C30429a;
import com.tencent.tauth.DefaultUiListener;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.tencent.open.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogC30402d extends AbstractDialogC30397c implements C30398a.a {

    /* renamed from: c */
    static Toast f115715c;

    /* renamed from: d */
    private String f115716d;

    /* renamed from: e */
    private IUiListener f115717e;

    /* renamed from: f */
    private c f115718f;

    /* renamed from: g */
    private Handler f115719g;

    /* renamed from: h */
    private C30398a f115720h;

    /* renamed from: i */
    private C30399b f115721i;

    /* renamed from: j */
    private WeakReference<Context> f115722j;

    /* renamed from: k */
    private int f115723k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.open.d$a */
    public class a extends NBSWebViewClient {
        private a() {
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            SLog.m123122v("openSDK_LOG.PKDialog", "Webview loading URL: " + str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            SLog.m123122v("openSDK_LOG.PKDialog", "Redirect URL: " + str);
            if (str.startsWith(C30423k.m123235a().m123236a((Context) DialogC30402d.this.f115722j.get(), "auth://tauth.qq.com/"))) {
                DialogC30402d.this.f115718f.onComplete(C30426n.m123301c(str));
                DialogC30402d.this.dismiss();
                return true;
            }
            if (str.startsWith(Constants.CANCEL_URI)) {
                DialogC30402d.this.f115718f.onCancel();
                DialogC30402d.this.dismiss();
                return true;
            }
            if (!str.startsWith(Constants.CLOSE_URI)) {
                return false;
            }
            DialogC30402d.this.dismiss();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            DialogC30402d.this.f115721i.setVisibility(0);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            super.onReceivedError(webView, i11, str, str2);
            DialogC30402d.this.f115718f.onError(new UiError(i11, str, str2));
            if (DialogC30402d.this.f115722j != null && DialogC30402d.this.f115722j.get() != null) {
                Toast.makeText((Context) DialogC30402d.this.f115722j.get(), "网络连接异常或系统错误", 0).show();
            }
            DialogC30402d.this.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.open.d$b */
    public class b extends C30388b.b {
        private b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.open.d$c */
    public static class c extends DefaultUiListener {

        /* renamed from: a */
        String f115726a;

        /* renamed from: b */
        String f115727b;

        /* renamed from: c */
        private WeakReference<Context> f115728c;

        /* renamed from: d */
        private String f115729d;

        /* renamed from: e */
        private IUiListener f115730e;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m123111a(String str) {
            try {
                onComplete(C30426n.m123304d(str));
            } catch (JSONException e11) {
                e11.printStackTrace();
                onError(new UiError(-4, Constants.MSG_JSON_ERROR, str));
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onCancel() {
            IUiListener iUiListener = this.f115730e;
            if (iUiListener != null) {
                iUiListener.onCancel();
                this.f115730e = null;
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            C30396h.m123085a().m123089a(this.f115729d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, jSONObject.optInt(SpeechUtility.TAG_RESOURCE_RET, -6), this.f115726a, false);
            IUiListener iUiListener = this.f115730e;
            if (iUiListener != null) {
                iUiListener.onComplete(jSONObject);
                this.f115730e = null;
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            String str;
            if (uiError.errorMessage != null) {
                str = uiError.errorMessage + this.f115726a;
            } else {
                str = this.f115726a;
            }
            String str2 = str;
            C30396h.m123085a().m123089a(this.f115729d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, uiError.errorCode, str2, false);
            IUiListener iUiListener = this.f115730e;
            if (iUiListener != null) {
                iUiListener.onError(uiError);
                this.f115730e = null;
            }
        }

        public c(Context context, String str, String str2, String str3, IUiListener iUiListener) {
            this.f115728c = new WeakReference<>(context);
            this.f115729d = str;
            this.f115726a = str2;
            this.f115727b = str3;
            this.f115730e = iUiListener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.open.d$d */
    public class d extends Handler {

        /* renamed from: b */
        private c f115732b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(c cVar, Looper looper) {
            super(looper);
            this.f115732b = cVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            SLog.m123114d("openSDK_LOG.PKDialog", "msg = " + message.what);
            int i11 = message.what;
            if (i11 == 1) {
                this.f115732b.m123111a((String) message.obj);
            } else if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 5 && DialogC30402d.this.f115722j != null && DialogC30402d.this.f115722j.get() != null) {
                        DialogC30402d.m123109d((Context) DialogC30402d.this.f115722j.get(), (String) message.obj);
                    }
                } else if (DialogC30402d.this.f115722j != null && DialogC30402d.this.f115722j.get() != null) {
                    DialogC30402d.m123108c((Context) DialogC30402d.this.f115722j.get(), (String) message.obj);
                }
            } else {
                this.f115732b.onCancel();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.tencent.open.AbstractDialogC30397c, android.app.Dialog
    public void onCreate(Bundle bundle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        requestWindowFeature(1);
        super.onCreate(bundle);
        getWindow().setSoftInputMode(16);
        getWindow().setSoftInputMode(1);
        m123104b();
        m123107c();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: c */
    private void m123107c() {
        this.f115721i.setVerticalScrollBarEnabled(false);
        this.f115721i.setHorizontalScrollBarEnabled(false);
        this.f115721i.setWebViewClient(new a());
        this.f115721i.setWebChromeClient(this.f115706b);
        this.f115721i.clearFormData();
        WebSettings settings = this.f115721i.getSettings();
        if (settings == null) {
            return;
        }
        C30429a.m123328a(this.f115721i);
        settings.setSaveFormData(false);
        settings.setCacheMode(-1);
        settings.setNeedInitialFocus(false);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        WeakReference<Context> weakReference = this.f115722j;
        if (weakReference != null && weakReference.get() != null) {
            settings.setDatabaseEnabled(true);
            settings.setDatabasePath(this.f115722j.get().getApplicationContext().getDir("databases", 0).getPath());
        }
        settings.setDomStorageEnabled(true);
        this.f115705a.m123049a(new b(), "sdk_js_if");
        this.f115721i.clearView();
        C30399b c30399b = this.f115721i;
        String str = this.f115716d;
        if (C0264s.m968a(c30399b)) {
            NBSWebLoadInstrument.loadUrl((View) c30399b, str);
        } else {
            c30399b.loadUrl(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m123109d(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            JSONObject jSONObjectM123304d = C30426n.m123304d(str);
            jSONObjectM123304d.getInt("action");
            jSONObjectM123304d.getString("msg");
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public DialogC30402d(Context context, String str, String str2, IUiListener iUiListener, QQToken qQToken) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.f115722j = new WeakReference<>(context);
        this.f115716d = str2;
        this.f115718f = new c(context, str, str2, qQToken.getAppId(), iUiListener);
        this.f115719g = new d(this.f115718f, context.getMainLooper());
        this.f115717e = iUiListener;
        this.f115723k = Math.round(context.getResources().getDisplayMetrics().density * 185.0f);
        SLog.m123116e("openSDK_LOG.PKDialog", "density=" + context.getResources().getDisplayMetrics().density + "; webviewHeight=" + this.f115723k);
    }

    /* renamed from: b */
    private void m123104b() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C30398a c30398a = new C30398a(this.f115722j.get());
        this.f115720h = c30398a;
        c30398a.setBackgroundColor(1711276032);
        this.f115720h.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        C30399b c30399b = new C30399b(this.f115722j.get());
        this.f115721i = c30399b;
        c30399b.setBackgroundColor(0);
        this.f115721i.setBackgroundDrawable(null);
        try {
            View.class.getMethod("setLayerType", Integer.TYPE, Paint.class).invoke(this.f115721i, 1, new Paint());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f115723k);
        layoutParams.addRule(13, -1);
        this.f115721i.setLayoutParams(layoutParams);
        this.f115720h.addView(this.f115721i);
        this.f115720h.m123096a(this);
        setContentView(this.f115720h);
    }

    @Override // com.tencent.open.p452c.C30398a.a
    /* renamed from: a */
    public void mo123098a(int i11) {
        WeakReference<Context> weakReference = this.f115722j;
        if (weakReference != null && weakReference.get() != null) {
            if (i11 < this.f115723k && 2 == this.f115722j.get().getResources().getConfiguration().orientation) {
                this.f115721i.getLayoutParams().height = i11;
            } else {
                this.f115721i.getLayoutParams().height = this.f115723k;
            }
        }
        SLog.m123116e("openSDK_LOG.PKDialog", "onKeyboardShown keyboard show");
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.open.p452c.C30398a.a
    /* renamed from: a */
    public void mo123097a() {
        this.f115721i.getLayoutParams().height = this.f115723k;
        SLog.m123116e("openSDK_LOG.PKDialog", "onKeyboardHidden keyboard hide");
    }

    @Override // com.tencent.open.AbstractDialogC30397c
    /* renamed from: a */
    public void mo123015a(String str) {
        SLog.m123114d("openSDK_LOG.PKDialog", "--onConsoleMessage--");
        try {
            this.f115705a.mo123051a(this.f115721i, str);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m123108c(Context context, String str) {
        try {
            JSONObject jSONObjectM123304d = C30426n.m123304d(str);
            int i11 = jSONObjectM123304d.getInt("type");
            String string = jSONObjectM123304d.getString("msg");
            if (i11 == 0) {
                Toast toast = f115715c;
                if (toast == null) {
                    f115715c = Toast.makeText(context, string, 0);
                } else {
                    toast.setView(toast.getView());
                    f115715c.setText(string);
                    f115715c.setDuration(0);
                }
                f115715c.show();
                return;
            }
            if (i11 == 1) {
                Toast toast2 = f115715c;
                if (toast2 == null) {
                    f115715c = Toast.makeText(context, string, 1);
                } else {
                    toast2.setView(toast2.getView());
                    f115715c.setText(string);
                    f115715c.setDuration(1);
                }
                f115715c.show();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
