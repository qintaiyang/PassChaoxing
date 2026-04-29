package com.umeng.socialize.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.Config;
import com.umeng.socialize.SocializeException;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.net.utils.SocializeNetUtils;
import com.umeng.socialize.utils.DeviceConfig;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.SocializeUtils;
import com.umeng.socialize.utils.URLBuilder;
import com.umeng.socialize.utils.UmengText;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class OauthDialog extends BaseDialog {
    private static final String BASE_URL = "https://log.umsns.com/";
    private static final String TAG = "OauthDialog";
    private static String mRedirectUri = "error";
    private C31474a mListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.socialize.view.OauthDialog$a */
    public static class C31474a {

        /* renamed from: a */
        private UMAuthListener f120902a;

        /* renamed from: b */
        private SHARE_MEDIA f120903b;

        /* renamed from: c */
        private int f120904c;

        /* renamed from: a */
        public void m127195a(Exception exc) {
            UMAuthListener uMAuthListener = this.f120902a;
            if (uMAuthListener != null) {
                uMAuthListener.onError(this.f120903b, this.f120904c, exc);
            }
        }

        /* renamed from: a */
        public void m127194a(Bundle bundle) {
            UMAuthListener uMAuthListener = this.f120902a;
            if (uMAuthListener != null) {
                uMAuthListener.onComplete(this.f120903b, this.f120904c, SocializeUtils.bundleTomap(bundle));
            }
        }

        public C31474a(UMAuthListener uMAuthListener, SHARE_MEDIA share_media) {
            this.f120902a = uMAuthListener;
            this.f120903b = share_media;
        }

        /* renamed from: a */
        public void m127193a() {
            UMAuthListener uMAuthListener = this.f120902a;
            if (uMAuthListener != null) {
                uMAuthListener.onCancel(this.f120903b, this.f120904c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.socialize.view.OauthDialog$b */
    public static class C31475b extends WebChromeClient {

        /* renamed from: a */
        private WeakReference<OauthDialog> f120905a;

        private C31475b(OauthDialog oauthDialog) {
            this.f120905a = new WeakReference<>(oauthDialog);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            OauthDialog oauthDialog;
            super.onProgressChanged(webView, i11);
            WeakReference<OauthDialog> weakReference = this.f120905a;
            if (weakReference == null) {
                oauthDialog = null;
            } else {
                oauthDialog = weakReference.get();
            }
            if (oauthDialog != null) {
                if (i11 < 90) {
                    oauthDialog.mProgressbar.setVisibility(0);
                } else {
                    oauthDialog.mHandler.sendEmptyMessage(1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.umeng.socialize.view.OauthDialog$c */
    public static class C31476c extends NBSWebViewClient {

        /* renamed from: a */
        private WeakReference<OauthDialog> f120906a;

        private C31476c(OauthDialog oauthDialog) {
            this.f120906a = new WeakReference<>(oauthDialog);
        }

        /* renamed from: a */
        private void m127196a(String str) {
            WeakReference<OauthDialog> weakReference = this.f120906a;
            OauthDialog oauthDialog = weakReference == null ? null : weakReference.get();
            if (oauthDialog != null) {
                oauthDialog.mFlag = 1;
                oauthDialog.mValues = SocializeUtils.parseUrl(str);
                if (oauthDialog.isShowing()) {
                    SocializeUtils.safeCloseDialog(oauthDialog);
                }
            }
        }

        /* renamed from: b */
        private void m127197b(String str) {
            WeakReference<OauthDialog> weakReference = this.f120906a;
            OauthDialog oauthDialog = weakReference == null ? null : weakReference.get();
            if (oauthDialog != null) {
                oauthDialog.mFlag = 1;
                oauthDialog.mValues = SocializeNetUtils.parseUrl(str);
                if (oauthDialog.isShowing()) {
                    SocializeUtils.safeCloseDialog(oauthDialog);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            WeakReference<OauthDialog> weakReference = this.f120906a;
            OauthDialog oauthDialog = weakReference == null ? null : weakReference.get();
            if (oauthDialog != null) {
                oauthDialog.mHandler.sendEmptyMessage(1);
                super.onPageFinished(webView, str);
                if (oauthDialog.mFlag == 0 && str.contains(oauthDialog.mWaitUrl)) {
                    m127196a(str);
                }
            }
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            WeakReference<OauthDialog> weakReference = this.f120906a;
            OauthDialog oauthDialog = weakReference == null ? null : weakReference.get();
            if (oauthDialog != null) {
                String strDecrypt = str.contains("?ud_get=") ? oauthDialog.decrypt(str) : "";
                if (strDecrypt.contains("access_key") && strDecrypt.contains("access_secret")) {
                    if (str.contains(oauthDialog.mWaitUrl)) {
                        m127196a(str);
                        return;
                    }
                    return;
                } else if (str.startsWith(OauthDialog.mRedirectUri)) {
                    m127197b(str);
                }
            }
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            WeakReference<OauthDialog> weakReference = this.f120906a;
            OauthDialog oauthDialog = weakReference == null ? null : weakReference.get();
            if (oauthDialog != null) {
                View view = oauthDialog.mProgressbar;
                if (view.getVisibility() == 0) {
                    view.setVisibility(8);
                }
            }
            super.onReceivedError(webView, i11, str, str2);
            if (oauthDialog != null) {
                SocializeUtils.safeCloseDialog(oauthDialog);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            WeakReference<OauthDialog> weakReference = this.f120906a;
            OauthDialog oauthDialog = weakReference == null ? null : weakReference.get();
            if (oauthDialog != null) {
                Context applicationContext = oauthDialog.mContext.getApplicationContext();
                if (!DeviceConfig.isNetworkAvailable(applicationContext)) {
                    Toast.makeText(applicationContext, UmengText.NET.NET_INAVALIBLE, 0).show();
                    return true;
                }
                if (str.contains("?ud_get=")) {
                    str = oauthDialog.decrypt(str);
                }
                if (str.contains(oauthDialog.mWaitUrl)) {
                    m127196a(str);
                }
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
        }
    }

    private WebViewClient getAdapterWebViewClient() {
        return new C31476c();
    }

    private String getUrl(SHARE_MEDIA share_media) {
        URLBuilder uRLBuilder = new URLBuilder(this.mContext);
        uRLBuilder.setHost("https://log.umsns.com/").setPath("share/auth/").setAppkey(SocializeUtils.getAppkey(this.mContext)).setEntityKey(Config.EntityKey).withMedia(share_media).withOpId("10").withSessionId(Config.SessionId).withUID(UMUtils.getUMId(this.mContext));
        return uRLBuilder.toEncript();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Bundle bundle = this.mValues;
        if (bundle != null) {
            String string = bundle.getString("uid");
            String string2 = this.mValues.getString("error_code");
            String string3 = this.mValues.getString("error_description");
            if (this.mPlatform == SHARE_MEDIA.SINA && !TextUtils.isEmpty(string3)) {
                this.mListener.m127195a(new SocializeException(UmengErrorCode.AuthorizeFailed.getMessage() + "errorcode:" + string2 + " message:" + string3));
            } else if (TextUtils.isEmpty(string)) {
                this.mListener.m127195a(new SocializeException(UmengErrorCode.AuthorizeFailed.getMessage() + "unfetch usid..."));
            } else {
                Bundle bundle2 = this.mValues;
                bundle2.putString("accessToken", bundle2.getString("access_key"));
                Bundle bundle3 = this.mValues;
                bundle3.putString("expiration", bundle3.getString("expires_in"));
                this.mListener.m127194a(this.mValues);
            }
        } else {
            this.mListener.m127193a();
        }
        super.dismiss();
        releaseWebView();
    }

    public void setmRedirectUri(String str) {
        mRedirectUri = str;
    }

    public OauthDialog(Activity activity, SHARE_MEDIA share_media, UMAuthListener uMAuthListener) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(activity, share_media);
        this.mListener = new C31474a(uMAuthListener, share_media);
        initViews();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String decrypt(String str) {
        try {
            String[] strArrSplit = str.split("ud_get=");
            return strArrSplit[0] + strArrSplit[1];
        } catch (Exception e11) {
            SLog.error(e11);
            return str;
        }
    }

    @Override // com.umeng.socialize.view.BaseDialog
    public void setClient(WebView webView) {
        WebViewClient adapterWebViewClient = getAdapterWebViewClient();
        if (!C0264s.m968a(webView)) {
            webView.setWebViewClient(adapterWebViewClient);
        } else {
            NBSWebLoadInstrument.setWebViewClient(webView, adapterWebViewClient);
        }
        this.mWebView.setWebChromeClient(new C31475b());
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.mValues = null;
        SHARE_MEDIA share_media = this.mPlatform;
        if (share_media == SHARE_MEDIA.SINA) {
            WebView webView = this.mWebView;
            String str = this.mWaitUrl;
            if (!C0264s.m968a(webView)) {
                webView.loadUrl(str);
                return;
            } else {
                NBSWebLoadInstrument.loadUrl((View) webView, str);
                return;
            }
        }
        String url = getUrl(share_media);
        WebView webView2 = this.mWebView;
        if (!C0264s.m968a(webView2)) {
            webView2.loadUrl(url);
        } else {
            NBSWebLoadInstrument.loadUrl((View) webView2, url);
        }
    }
}
