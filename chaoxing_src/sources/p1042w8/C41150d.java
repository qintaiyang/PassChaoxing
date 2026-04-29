package p1042w8;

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
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.resource.p246ui.MyAndFriendsSubDataFragment;
import java.net.URL;
import org.json.JSONObject;
import p1077x8.C41327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w8.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41150d extends WebChromeClient {

    /* renamed from: a */
    public Activity f149431a;

    /* renamed from: b */
    public ViewGroup f149432b;

    /* renamed from: c */
    public int f149433c;

    /* renamed from: d */
    public int f149434d;

    /* renamed from: e */
    public WebChromeClient.CustomViewCallback f149435e;

    /* renamed from: f */
    public AbstractC41154h f149436f;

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
    public void m166500d() {
        WebChromeClient.CustomViewCallback customViewCallback = this.f149435e;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
    }

    /* renamed from: e */
    public void m166501e(AbstractC41154h abstractC41154h) {
        this.f149436f = abstractC41154h;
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
        if (this.f149432b == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f149431a.getWindow().getDecorView();
        this.f149432b.removeAllViews();
        frameLayout.setBackgroundColor(0);
        frameLayout.removeView(this.f149432b);
        this.f149432b = null;
        this.f149431a.getWindow().getDecorView().setSystemUiVisibility(this.f149433c);
        this.f149431a.setRequestedOrientation(this.f149434d);
        this.f149435e = null;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
        Activity parent = this.f149431a.getParent();
        if (parent == null) {
            parent = this.f149431a;
        }
        new AlertDialog.Builder(parent).setMessage(str2).setCancelable(false).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: w8.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C41150d.m166498b(jsResult, dialogInterface, i11);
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
                str4 = TextUtils.isEmpty(strOptString2) ? C7649b.f24733I : strOptString2;
            } catch (Exception unused) {
                str3 = strOptString;
                strOptString = strOptString2;
            }
        } catch (Exception unused2) {
            str3 = "";
        }
        try {
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = EditorForHtmlFragment.f41743O1;
            }
        } catch (Exception unused3) {
            String str5 = str4;
            str3 = strOptString;
            strOptString = str5;
            String str6 = str3;
            str4 = strOptString;
            strOptString = str6;
            new AlertDialog.Builder(this.f149431a).setMessage(str2).setCancelable(false).setPositiveButton(str4, new DialogInterface.OnClickListener() { // from class: w8.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    C41150d.m166499c(jsResult, dialogInterface, i11);
                }
            }).setNegativeButton(strOptString, new DialogInterface.OnClickListener() { // from class: w8.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    C41150d.m166497a(jsResult, dialogInterface, i11);
                }
            }).show();
            return true;
        }
        new AlertDialog.Builder(this.f149431a).setMessage(str2).setCancelable(false).setPositiveButton(str4, new DialogInterface.OnClickListener() { // from class: w8.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C41150d.m166499c(jsResult, dialogInterface, i11);
            }
        }).setNegativeButton(strOptString, new DialogInterface.OnClickListener() { // from class: w8.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C41150d.m166497a(jsResult, dialogInterface, i11);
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
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        super.onReceivedTitle(webView, str);
        AbstractC41154h abstractC41154h = this.f149436f;
        if (abstractC41154h != null) {
            abstractC41154h.mo22172g(webView, str);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (this.f149432b != null) {
            WebChromeClient.CustomViewCallback customViewCallback2 = this.f149435e;
            if (customViewCallback2 != null) {
                customViewCallback2.onCustomViewHidden();
                return;
            } else {
                onHideCustomView();
                return;
            }
        }
        this.f149432b = new a(view.getContext());
        this.f149433c = this.f149431a.getWindow().getDecorView().getSystemUiVisibility();
        this.f149434d = this.f149431a.getRequestedOrientation();
        this.f149435e = customViewCallback;
        FrameLayout frameLayout = (FrameLayout) this.f149431a.getWindow().getDecorView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        if (C41327a.m167259g(this.f149431a)) {
            layoutParams2.leftMargin = C41327a.m167254b(this.f149431a);
        }
        this.f149432b.addView(view, layoutParams2);
        this.f149432b.setBackgroundColor(-16777216);
        frameLayout.addView(this.f149432b, layoutParams);
        this.f149431a.getWindow().getDecorView().setSystemUiVisibility(MyAndFriendsSubDataFragment.f78747H1);
        this.f149431a.setRequestedOrientation(0);
    }

    public C41150d(Activity activity) {
        this.f149431a = activity;
    }

    /* renamed from: a */
    public static /* synthetic */ void m166497a(JsResult jsResult, DialogInterface dialogInterface, int i11) {
        jsResult.cancel();
        dialogInterface.dismiss();
    }

    /* renamed from: b */
    public static /* synthetic */ void m166498b(JsResult jsResult, DialogInterface dialogInterface, int i11) {
        jsResult.confirm();
        dialogInterface.dismiss();
    }

    /* renamed from: c */
    public static /* synthetic */ void m166499c(JsResult jsResult, DialogInterface dialogInterface, int i11) {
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
    public void onProgressChanged(WebView webView, int i11) {
        super.onProgressChanged(webView, i11);
    }
}
