package com.alipay.sdk.widget;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.sdk.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4503c extends FrameLayout {

    /* renamed from: c */
    public static final String f9748c = "v1";

    /* renamed from: d */
    public static final String f9749d = "v2";

    /* renamed from: a */
    public Activity f9750a;

    /* renamed from: b */
    public final String f9751b;

    /* renamed from: k */
    public abstract void mo12032k(String str);

    /* renamed from: n */
    public abstract boolean mo12035n();

    /* renamed from: o */
    public abstract void mo12036o();

    /* renamed from: j */
    public static void m12031j(WebView webView) {
        if (webView != null) {
            try {
                webView.resumeTimers();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: m */
    public boolean m12034m() {
        return f9748c.equals(this.f9751b);
    }

    public AbstractC4503c(Activity activity, String str) {
        super(activity);
        this.f9750a = activity;
        this.f9751b = str;
    }

    /* renamed from: l */
    public void m12033l(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            CookieSyncManager.createInstance(this.f9750a.getApplicationContext()).sync();
            CookieManager.getInstance().setCookie(str, str2);
            CookieSyncManager.getInstance().sync();
        }
    }
}
