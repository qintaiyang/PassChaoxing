package com.tencent.open;

import android.R;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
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
import com.tencent.open.p452c.C30399b;
import com.tencent.open.p452c.C30400c;
import com.tencent.open.utils.C30423k;
import com.tencent.open.utils.C30426n;
import com.tencent.open.web.C30429a;
import com.tencent.tauth.DefaultUiListener;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TDialog extends AbstractDialogC30397c {

    /* renamed from: c */
    static final FrameLayout.LayoutParams f115620c = new FrameLayout.LayoutParams(-1, -1);

    /* renamed from: d */
    static Toast f115621d = null;

    /* renamed from: f */
    private static WeakReference<ProgressDialog> f115622f;

    /* renamed from: e */
    private WeakReference<Context> f115623e;

    /* renamed from: g */
    private String f115624g;

    /* renamed from: h */
    private OnTimeListener f115625h;

    /* renamed from: i */
    private IUiListener f115626i;

    /* renamed from: j */
    private FrameLayout f115627j;

    /* renamed from: k */
    private C30399b f115628k;

    /* renamed from: l */
    private Handler f115629l;

    /* renamed from: m */
    private boolean f115630m;

    /* renamed from: n */
    private QQToken f115631n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class FbWebViewClient extends NBSWebViewClient {
        private FbWebViewClient() {
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            SLog.m123122v("openSDK_LOG.TDialog", "Webview loading URL: " + str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            SLog.m123122v("openSDK_LOG.TDialog", "Redirect URL: " + str);
            if (str.startsWith(C30423k.m123235a().m123236a((Context) TDialog.this.f115623e.get(), "auth://tauth.qq.com/"))) {
                TDialog.this.f115625h.onComplete(C30426n.m123301c(str));
                if (TDialog.this.isShowing()) {
                    TDialog.this.dismiss();
                }
                return true;
            }
            if (str.startsWith(Constants.CANCEL_URI)) {
                TDialog.this.f115625h.onCancel();
                if (TDialog.this.isShowing()) {
                    TDialog.this.dismiss();
                }
                return true;
            }
            if (str.startsWith(Constants.CLOSE_URI)) {
                if (TDialog.this.isShowing()) {
                    TDialog.this.dismiss();
                }
                return true;
            }
            if (!str.startsWith(Constants.DOWNLOAD_URI) && !str.endsWith(".apk")) {
                return str.startsWith("auth://progress");
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", str.startsWith(Constants.DOWNLOAD_URI) ? Uri.parse(Uri.decode(str.substring(11))) : Uri.parse(Uri.decode(str)));
                intent.addFlags(268435456);
                if (TDialog.this.f115623e != null && TDialog.this.f115623e.get() != null) {
                    ((Context) TDialog.this.f115623e.get()).startActivity(intent);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (TDialog.this.f115628k != null) {
                TDialog.this.f115628k.setVisibility(0);
            }
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            super.onReceivedError(webView, i11, str, str2);
            TDialog.this.f115625h.onError(new UiError(i11, str, str2));
            if (TDialog.this.f115623e != null && TDialog.this.f115623e.get() != null) {
                Toast.makeText((Context) TDialog.this.f115623e.get(), "网络连接异常或系统错误", 0).show();
            }
            TDialog.this.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class JsListener extends C30388b.b {
        private JsListener() {
        }

        public void onAddShare(String str) {
            SLog.m123114d("openSDK_LOG.TDialog", "JsListener onAddShare");
            onComplete(str);
        }

        public void onCancel(String str) {
            SLog.m123116e("openSDK_LOG.TDialog", "JsListener onCancel --msg = " + str);
            TDialog.this.f115629l.obtainMessage(2, str).sendToTarget();
            TDialog.this.dismiss();
        }

        public void onCancelAddShare(String str) {
            SLog.m123116e("openSDK_LOG.TDialog", "JsListener onCancelAddShare" + str);
            onCancel("cancel");
        }

        public void onCancelInvite() {
            SLog.m123116e("openSDK_LOG.TDialog", "JsListener onCancelInvite");
            onCancel("");
        }

        public void onCancelLogin() {
            onCancel("");
        }

        public void onComplete(String str) {
            TDialog.this.f115629l.obtainMessage(1, str).sendToTarget();
            SLog.m123116e("openSDK_LOG.TDialog", "JsListener onComplete" + str);
            TDialog.this.dismiss();
        }

        public void onLoad(String str) {
            TDialog.this.f115629l.obtainMessage(4, str).sendToTarget();
        }

        public void showMsg(String str) {
            TDialog.this.f115629l.obtainMessage(3, str).sendToTarget();
        }

        public void onInvite(String str) {
            onComplete(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OnTimeListener extends DefaultUiListener {

        /* renamed from: a */
        String f115635a;

        /* renamed from: b */
        String f115636b;

        /* renamed from: c */
        private WeakReference<Context> f115637c;

        /* renamed from: d */
        private String f115638d;

        /* renamed from: e */
        private IUiListener f115639e;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m123017a(String str) {
            try {
                onComplete(C30426n.m123304d(str));
            } catch (JSONException e11) {
                e11.printStackTrace();
                onError(new UiError(-4, Constants.MSG_JSON_ERROR, str));
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onCancel() {
            IUiListener iUiListener = this.f115639e;
            if (iUiListener != null) {
                iUiListener.onCancel();
                this.f115639e = null;
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            C30396h.m123085a().m123089a(this.f115638d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, jSONObject.optInt(SpeechUtility.TAG_RESOURCE_RET, -6), this.f115635a, false);
            IUiListener iUiListener = this.f115639e;
            if (iUiListener != null) {
                iUiListener.onComplete(jSONObject);
                this.f115639e = null;
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            String str;
            if (uiError.errorMessage != null) {
                str = uiError.errorMessage + this.f115635a;
            } else {
                str = this.f115635a;
            }
            String str2 = str;
            C30396h.m123085a().m123089a(this.f115638d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, uiError.errorCode, str2, false);
            IUiListener iUiListener = this.f115639e;
            if (iUiListener != null) {
                iUiListener.onError(uiError);
                this.f115639e = null;
            }
        }

        public OnTimeListener(Context context, String str, String str2, String str3, IUiListener iUiListener) {
            this.f115637c = new WeakReference<>(context);
            this.f115638d = str;
            this.f115635a = str2;
            this.f115636b = str3;
            this.f115639e = iUiListener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class THandler extends Handler {

        /* renamed from: b */
        private OnTimeListener f115641b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public THandler(OnTimeListener onTimeListener, Looper looper) {
            super(looper);
            this.f115641b = onTimeListener;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            SLog.m123114d("openSDK_LOG.TDialog", "--handleMessage--msg.WHAT = " + message.what);
            int i11 = message.what;
            if (i11 == 1) {
                this.f115641b.m123017a((String) message.obj);
            } else if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 5 && TDialog.this.f115623e != null && TDialog.this.f115623e.get() != null) {
                        TDialog.m123014d((Context) TDialog.this.f115623e.get(), (String) message.obj);
                    }
                } else if (TDialog.this.f115623e != null && TDialog.this.f115623e.get() != null) {
                    TDialog.m123012c((Context) TDialog.this.f115623e.get(), (String) message.obj);
                }
            } else {
                this.f115641b.onCancel();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.tencent.open.AbstractDialogC30397c, android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        C30379a.m123019a(getWindow());
        m123006a();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.open.TDialog.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Window window = TDialog.this.getWindow();
                if (window == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                View decorView = window.getDecorView();
                if (decorView == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                View childAt = ((ViewGroup) decorView).getChildAt(0);
                if (childAt == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    childAt.setPadding(0, 0, 0, 0);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        });
        m123009b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m123012c(Context context, String str) {
        try {
            JSONObject jSONObjectM123304d = C30426n.m123304d(str);
            int i11 = jSONObjectM123304d.getInt("type");
            String string = jSONObjectM123304d.getString("msg");
            if (i11 == 0) {
                Toast toast = f115621d;
                if (toast == null) {
                    f115621d = Toast.makeText(context, string, 0);
                } else {
                    toast.setView(toast.getView());
                    f115621d.setText(string);
                    f115621d.setDuration(0);
                }
                f115621d.show();
                return;
            }
            if (i11 == 1) {
                Toast toast2 = f115621d;
                if (toast2 == null) {
                    f115621d = Toast.makeText(context, string, 1);
                } else {
                    toast2.setView(toast2.getView());
                    f115621d.setText(string);
                    f115621d.setDuration(1);
                }
                f115621d.show();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m123014d(Context context, String str) {
        WeakReference<ProgressDialog> weakReference;
        if (context == null || str == null) {
            return;
        }
        try {
            JSONObject jSONObjectM123304d = C30426n.m123304d(str);
            int i11 = jSONObjectM123304d.getInt("action");
            String string = jSONObjectM123304d.getString("msg");
            if (i11 != 1) {
                if (i11 != 0 || (weakReference = f115622f) == null || weakReference.get() == null || !f115622f.get().isShowing()) {
                    return;
                }
                f115622f.get().dismiss();
                f115622f = null;
                return;
            }
            WeakReference<ProgressDialog> weakReference2 = f115622f;
            if (weakReference2 != null && weakReference2.get() != null) {
                f115622f.get().setMessage(string);
                if (f115622f.get().isShowing()) {
                    return;
                }
                f115622f.get().show();
                return;
            }
            ProgressDialog progressDialog = new ProgressDialog(context);
            progressDialog.setMessage(string);
            f115622f = new WeakReference<>(progressDialog);
            progressDialog.show();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        OnTimeListener onTimeListener = this.f115625h;
        if (onTimeListener != null) {
            onTimeListener.onCancel();
        }
        super.onBackPressed();
    }

    public TDialog(Context context, String str, String str2, IUiListener iUiListener, QQToken qQToken) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.f115630m = false;
        this.f115631n = null;
        this.f115623e = new WeakReference<>(context);
        this.f115624g = str2;
        this.f115625h = new OnTimeListener(context, str, str2, qQToken.getAppId(), iUiListener);
        this.f115629l = new THandler(this.f115625h, context.getMainLooper());
        this.f115626i = iUiListener;
        this.f115631n = qQToken;
    }

    /* renamed from: a */
    private void m123006a() {
        try {
            new TextView(this.f115623e.get()).setText("test");
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            C30399b c30399b = new C30399b(this.f115623e.get());
            this.f115628k = c30399b;
            c30399b.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            C30400c c30400c = new C30400c(this.f115623e.get());
            this.f115627j = c30400c;
            c30400c.setLayoutParams(layoutParams);
            this.f115627j.setBackgroundColor(-1);
            this.f115627j.addView(this.f115628k);
            setContentView(this.f115627j);
        } catch (Throwable th2) {
            SLog.m123117e("openSDK_LOG.TDialog", "onCreateView exception", th2);
            C30379a.m123018a(this, this.f115629l);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: b */
    private void m123009b() {
        C30399b c30399b = this.f115628k;
        if (c30399b != null) {
            c30399b.setVerticalScrollBarEnabled(false);
            this.f115628k.setHorizontalScrollBarEnabled(false);
            this.f115628k.setWebViewClient(new FbWebViewClient());
            this.f115628k.setWebChromeClient(this.f115706b);
            this.f115628k.clearFormData();
            WebSettings settings = this.f115628k.getSettings();
            if (settings == null) {
                return;
            }
            C30429a.m123328a(this.f115628k);
            settings.setSaveFormData(false);
            settings.setCacheMode(-1);
            settings.setNeedInitialFocus(false);
            settings.setBuiltInZoomControls(true);
            settings.setSupportZoom(true);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            WeakReference<Context> weakReference = this.f115623e;
            if (weakReference != null && weakReference.get() != null) {
                settings.setDatabaseEnabled(true);
                settings.setDatabasePath(this.f115623e.get().getApplicationContext().getDir("databases", 0).getPath());
            }
            settings.setDomStorageEnabled(true);
            this.f115705a.m123049a(new JsListener(), "sdk_js_if");
            C30399b c30399b2 = this.f115628k;
            String str = this.f115624g;
            if (C0264s.m968a(c30399b2)) {
                NBSWebLoadInstrument.loadUrl((View) c30399b2, str);
            } else {
                c30399b2.loadUrl(str);
            }
            this.f115628k.setLayoutParams(f115620c);
            this.f115628k.setVisibility(4);
        }
    }

    @Override // com.tencent.open.AbstractDialogC30397c
    /* renamed from: a */
    public void mo123015a(String str) {
        SLog.m123114d("openSDK_LOG.TDialog", "--onConsoleMessage--");
        try {
            this.f115705a.mo123051a(this.f115628k, str);
        } catch (Exception unused) {
        }
    }
}
