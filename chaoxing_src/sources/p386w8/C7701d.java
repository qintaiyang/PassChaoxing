package p386w8;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import java.net.URL;
import org.json.JSONObject;
import p396x8.C7765a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w8.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7701d extends WebChromeClient {

    /* renamed from: a */
    public Activity f23647a;

    /* renamed from: b */
    public ViewGroup f23648b;

    /* renamed from: c */
    public int f23649c;

    /* renamed from: d */
    public int f23650d;

    /* renamed from: e */
    public WebChromeClient.CustomViewCallback f23651e;

    /* renamed from: f */
    public AbstractC7705h f23652f;

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        callback.invoke(str, true, false);
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w8.d$a */
    public static class a extends FrameLayout {
        public a(Context context) {
            super(context);
            setBackgroundColor(context.getResources().getColor(R.color.black));
        }
    }

    /* renamed from: d */
    public void m25202d() {
        WebChromeClient.CustomViewCallback customViewCallback = this.f23651e;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
    }

    /* renamed from: e */
    public void m25203e(AbstractC7705h abstractC7705h) {
        this.f23652f = abstractC7705h;
    }

    @Override // android.webkit.WebChromeClient
    @Nullable
    public Bitmap getDefaultVideoPoster() {
        try {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        } catch (Exception unused) {
            return super.getDefaultVideoPoster();
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        if (this.f23648b == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f23647a.getWindow().getDecorView();
        this.f23648b.removeAllViews();
        frameLayout.setBackgroundColor(0);
        frameLayout.removeView(this.f23648b);
        this.f23648b = null;
        this.f23647a.getWindow().getDecorView().setSystemUiVisibility(this.f23649c);
        this.f23647a.setRequestedOrientation(this.f23650d);
        this.f23651e = null;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
        Activity parent = this.f23647a.getParent();
        if (parent == null) {
            parent = this.f23647a;
        }
        new AlertDialog.Builder(parent).setMessage(str2).setCancelable(false).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: w8.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                C7701d.m25200b(jsResult, dialogInterface, i9);
            }
        }).show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, final JsResult jsResult) {
        String str3;
        String str4;
        String strOptString = "";
        try {
            JSONObject jSONObject = new JSONObject(str2);
            str2 = jSONObject.optString("message");
            String strOptString2 = jSONObject.optString("btnOk");
            try {
                strOptString = jSONObject.optString("btnCancel");
                str4 = TextUtils.isEmpty(strOptString2) ? "确定" : strOptString2;
            } catch (Exception unused) {
                str3 = strOptString;
                strOptString = strOptString2;
            }
        } catch (Exception unused2) {
            str3 = "";
        }
        try {
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = "取消";
            }
        } catch (Exception unused3) {
            String str5 = str4;
            str3 = strOptString;
            strOptString = str5;
            String str6 = str3;
            str4 = strOptString;
            strOptString = str6;
            new AlertDialog.Builder(this.f23647a).setMessage(str2).setCancelable(false).setPositiveButton(str4, new DialogInterface.OnClickListener() { // from class: w8.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i9) {
                    C7701d.m25201c(jsResult, dialogInterface, i9);
                }
            }).setNegativeButton(strOptString, new DialogInterface.OnClickListener() { // from class: w8.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i9) {
                    C7701d.m25199a(jsResult, dialogInterface, i9);
                }
            }).show();
            return true;
        }
        new AlertDialog.Builder(this.f23647a).setMessage(str2).setCancelable(false).setPositiveButton(str4, new DialogInterface.OnClickListener() { // from class: w8.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                C7701d.m25201c(jsResult, dialogInterface, i9);
            }
        }).setNegativeButton(strOptString, new DialogInterface.OnClickListener() { // from class: w8.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                C7701d.m25199a(jsResult, dialogInterface, i9);
            }
        }).show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        if (str != null) {
            try {
                String url = webView.getUrl();
                if (str.equals(url)) {
                    str = "";
                } else if (str.equals(url.substring(new URL(url).getProtocol().length() + 3))) {
                    str = "";
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        super.onReceivedTitle(webView, str);
        AbstractC7705h abstractC7705h = this.f23652f;
        if (abstractC7705h != null) {
            abstractC7705h.mo18933g(webView, str);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (this.f23648b != null) {
            WebChromeClient.CustomViewCallback customViewCallback2 = this.f23651e;
            if (customViewCallback2 != null) {
                customViewCallback2.onCustomViewHidden();
                return;
            } else {
                onHideCustomView();
                return;
            }
        }
        this.f23648b = new a(view.getContext());
        this.f23649c = this.f23647a.getWindow().getDecorView().getSystemUiVisibility();
        this.f23650d = this.f23647a.getRequestedOrientation();
        this.f23651e = customViewCallback;
        FrameLayout frameLayout = (FrameLayout) this.f23647a.getWindow().getDecorView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        if (C7765a.m25497g(this.f23647a)) {
            layoutParams2.leftMargin = C7765a.m25492b(this.f23647a);
        }
        this.f23648b.addView(view, layoutParams2);
        this.f23648b.setBackgroundColor(-16777216);
        frameLayout.addView(this.f23648b, layoutParams);
        this.f23647a.getWindow().getDecorView().setSystemUiVisibility(3846);
        this.f23647a.setRequestedOrientation(0);
    }

    public C7701d(Activity activity) {
        this.f23647a = activity;
    }

    /* renamed from: a */
    public static /* synthetic */ void m25199a(JsResult jsResult, DialogInterface dialogInterface, int i9) {
        jsResult.cancel();
        dialogInterface.dismiss();
    }

    /* renamed from: b */
    public static /* synthetic */ void m25200b(JsResult jsResult, DialogInterface dialogInterface, int i9) {
        jsResult.confirm();
        dialogInterface.dismiss();
    }

    /* renamed from: c */
    public static /* synthetic */ void m25201c(JsResult jsResult, DialogInterface dialogInterface, int i9) {
        jsResult.confirm();
        dialogInterface.dismiss();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        super.onPermissionRequest(permissionRequest);
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        super.onPermissionRequestCanceled(permissionRequest);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i9) {
        super.onProgressChanged(webView, i9);
    }
}
