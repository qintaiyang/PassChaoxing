package com.chaoxing.mobile.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22799v0 {
    /* renamed from: a */
    public static void m91519a(Context context, String url) {
        m91524f(context, url, false);
    }

    /* renamed from: b */
    public static void m91520b(Context context, String title, String url) {
        m91522d(context, title, url, false, 1);
    }

    /* renamed from: c */
    public static void m91521c(Context context, String title, String url, int showCloseBtnOnForwardPage) {
        m91522d(context, title, url, false, showCloseBtnOnForwardPage);
    }

    /* renamed from: d */
    public static void m91522d(Context context, String title, String url, boolean canLandscape, int showCloseBtnOnForwardPage) {
        m91523e(context, title, url, canLandscape, showCloseBtnOnForwardPage, null);
    }

    /* renamed from: f */
    public static void m91524f(Context context, String url, boolean canLandscape) {
        m91522d(context, null, url, canLandscape, 1);
    }

    /* renamed from: g */
    public static void m91525g(Context context, String url, boolean canLandscape, HashMap<String, String> postFields) {
        m91523e(context, null, url, canLandscape, 1, postFields);
    }

    /* renamed from: e */
    public static void m91523e(Context context, String title, String url, boolean canLandscape, int showCloseBtnOnForwardPage, HashMap<String, String> postFields) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        if (!TextUtils.isEmpty(title)) {
            webViewerParams.setTitle(title);
        }
        webViewerParams.setUseClientTool(1);
        webViewerParams.setCanLandscape(canLandscape);
        webViewerParams.setShowCloseBtnOnForwardPage(showCloseBtnOnForwardPage);
        Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }
}
