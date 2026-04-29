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
public abstract class AbstractC3977c extends FrameLayout {

    /* renamed from: c */
    public static final String f8021c = "v1";

    /* renamed from: d */
    public static final String f8022d = "v2";

    /* renamed from: a */
    public Activity f8023a;

    /* renamed from: b */
    public final String f8024b;

    /* renamed from: k */
    public abstract void mo8750k(String str);

    /* renamed from: n */
    public abstract boolean mo8753n();

    /* renamed from: o */
    public abstract void mo8754o();

    /* renamed from: j */
    public static void m8749j(WebView webView) {
        if (webView != null) {
            try {
                webView.resumeTimers();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: m */
    public boolean m8752m() {
        return f8021c.equals(this.f8024b);
    }

    public AbstractC3977c(Activity activity, String str) {
        super(activity);
        this.f8023a = activity;
        this.f8024b = str;
    }

    /* renamed from: l */
    public void m8751l(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            CookieSyncManager.createInstance(this.f8023a.getApplicationContext()).sync();
            CookieManager.getInstance().setCookie(str, str2);
            CookieSyncManager.getInstance().sync();
        }
    }
}
