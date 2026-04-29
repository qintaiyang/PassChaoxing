package com.networkbench.agent.impl.instrumentation;

import android.webkit.JavascriptInterface;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.session.screen.NBSScreenRecordTimer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSJSBridgeDom {
    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public static void logDebug(String str) {
        C29245h.m117476d("NBSJSBridgeDom  logDebug  value : " + str);
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public static void postMessage(String str) {
        C29245h.m117476d("NBSJSBridgeDom  postMessage  ! ");
        NBSScreenRecordTimer.storeBitmapDelay(100L);
    }
}
