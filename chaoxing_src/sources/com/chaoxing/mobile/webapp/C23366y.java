package com.chaoxing.mobile.webapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23366y {
    /* renamed from: b */
    public static void m93668b(Context context, String url) {
        m93669c(context, null, url);
    }

    /* renamed from: a */
    public static void m93667a(Activity activity, String title, String url, int requestCode) {
        if (!C26117w.m106865q(url) && !C26117w.m106871w(url)) {
            url = "http://" + url;
        }
        Intent intent = new Intent(activity, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: c */
    public static void m93669c(Context context, String title, String url) {
        if (!C26117w.m106865q(url) && !C26117w.m106871w(url)) {
            url = "http://" + url;
        }
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }
}
