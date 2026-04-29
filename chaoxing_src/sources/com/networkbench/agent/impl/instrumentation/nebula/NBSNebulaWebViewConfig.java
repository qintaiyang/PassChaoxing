package com.networkbench.agent.impl.instrumentation.nebula;

import com.alipay.mobile.h5container.api.H5Page;
import com.alipay.mobile.nebula.webview.APWebChromeClient;
import com.alipay.mobile.nebula.webview.APWebViewClient;
import com.alipay.mobile.nebulacore.core.H5PageImpl;
import com.alipay.mobile.nebulacore.web.H5WebChromeClient;
import com.alipay.mobile.nebulacore.web.H5WebViewClient;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.instrumentation.NBSJSBridgeDom;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.webview.p431a.C29717a;
import com.networkbench.agent.impl.webview.p431a.C29718b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSNebulaWebViewConfig {
    private static final String TAG = "NBSAgent.NBSNebulaWebViewConfig";

    public static void configWebView(H5Page h5Page, APWebViewClient aPWebViewClient, APWebChromeClient aPWebChromeClient) {
        try {
            if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled()) {
                if (h5Page instanceof H5PageImpl) {
                    H5PageImpl h5PageImpl = (H5PageImpl) h5Page;
                    H5WebChromeClient webChromeClient = h5PageImpl.getWebChromeClient();
                    H5WebViewClient webViewClient = h5PageImpl.getWebViewClient();
                    if (webChromeClient == null || webViewClient == null) {
                        return;
                    }
                    C29717a c29717a = new C29717a(webChromeClient);
                    C29718b c29718b = new C29718b(webViewClient);
                    try {
                        h5PageImpl.getWebView().addJavascriptInterface(new NBSNebulaJsBridge(), ConfigurationName.NBS_JS_BRIDGE_NAME);
                        h5PageImpl.getWebView().addJavascriptInterface(new NBSJSBridgeDom(), "nbsDOMChanged");
                        if (aPWebChromeClient != null) {
                            h5PageImpl.getWebView().setWebChromeClient(new C29717a(aPWebChromeClient));
                        } else {
                            h5PageImpl.getWebView().setWebChromeClient(c29717a);
                        }
                        if (aPWebViewClient != null) {
                            h5PageImpl.getWebView().setWebViewClient(new C29718b(aPWebViewClient));
                            return;
                        } else {
                            h5PageImpl.getWebView().setWebViewClient(c29718b);
                            return;
                        }
                    } catch (Throwable th2) {
                        Logger.error(TAG, "config error", th2);
                        return;
                    }
                }
                return;
            }
            Logger.debug(TAG, "webview switch is close, skip");
        } catch (Throwable th3) {
            Logger.error(TAG, "error config H5Page", th3);
        }
    }
}
