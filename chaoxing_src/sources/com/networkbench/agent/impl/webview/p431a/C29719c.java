package com.networkbench.agent.impl.webview.p431a;

import android.annotation.TargetApi;
import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29681af;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.NBSAndroidAgentImpl;
import com.networkbench.agent.impl.webview.C29731g;
import com.networkbench.agent.impl.webview.C29732h;
import com.networkbench.agent.impl.webview.C29734j;
import com.uc.webview.export.WebResourceError;
import com.uc.webview.export.WebResourceRequest;
import com.uc.webview.export.WebResourceResponse;
import java.io.InputStream;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29719c {

    /* renamed from: a */
    public static final boolean f112382a = false;

    /* renamed from: b */
    private static InterfaceC29242e f112383b = C29243f.m117462a();

    @TargetApi(23)
    /* renamed from: a */
    public static void m120128a(WebResourceRequest webResourceRequest, WebResourceError webResourceError, String str) {
        try {
            InterfaceC29242e interfaceC29242e = C29705p.f112214B;
            interfaceC29242e.mo117454a("nebula processErrorUp23 : " + str);
            int errorCode = webResourceError.getErrorCode();
            String string = webResourceError.getDescription().toString();
            String method = webResourceRequest.getMethod();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            String string2 = webResourceRequest.getUrl().toString();
            webResourceRequest.hasGesture();
            boolean zIsForMainFrame = webResourceRequest.isForMainFrame();
            C29731g c29731g = new C29731g(string2);
            c29731g.f112562c = zIsForMainFrame;
            c29731g.m120276a(C29734j.m120291a(errorCode));
            c29731g.m120277a(string);
            c29731g.m120278a(requestHeaders);
            c29731g.m120279b(method);
            interfaceC29242e.mo117454a("nebula url:" + string2 + ", method:" + method + ", isForMainFrame:" + zIsForMainFrame);
            m120130a(string2, C29734j.m120291a(errorCode));
            if (str != null && str.equals(string2)) {
                c29731g.f112562c = true;
            }
            C29680ae.m119551a(c29731g);
        } catch (Exception e11) {
            C29705p.f112214B.mo117461e("nebula processErrorUp23 error:" + e11.getMessage());
        }
    }

    /* renamed from: a */
    private static void m120130a(String str, int i11) {
        if (TextUtils.isEmpty(str)) {
            NBSAndroidAgentImpl impl = NBSAgent.getImpl();
            HarvestConfiguration harvestConfigurationM119275m = impl != null ? impl.m119275m() : null;
            if (harvestConfigurationM119275m != null && C29681af.m119575a(str, i11, harvestConfigurationM119275m.getIgnoreErrRules())) {
                i11 = 200;
            }
        }
        C29680ae.f112133d.put(str, Integer.valueOf(i11));
    }

    @TargetApi(23)
    /* renamed from: a */
    public static void m120129a(WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse, String str) {
        try {
            String method = webResourceRequest.getMethod();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            String string = webResourceRequest.getUrl().toString();
            boolean zHasGesture = webResourceRequest.hasGesture();
            boolean zIsForMainFrame = webResourceRequest.isForMainFrame();
            if (str != null && str.equals(string) && !zIsForMainFrame) {
                f112383b.mo117454a("nebula filter main page: isForMainFrame: " + zIsForMainFrame + ",url:" + string);
                return;
            }
            f112383b.mo117454a("nebula processHttpErrorUp23 method:" + method + ",url:" + string);
            InputStream data = webResourceResponse.getData();
            String encoding = webResourceResponse.getEncoding();
            String mimeType = webResourceResponse.getMimeType();
            String reasonPhrase = webResourceResponse.getReasonPhrase();
            Map<String, String> responseHeaders = webResourceResponse.getResponseHeaders();
            int statusCode = webResourceResponse.getStatusCode();
            C29732h c29732h = new C29732h(string);
            c29732h.m120282a(method);
            c29732h.m120283a(requestHeaders);
            c29732h.m120284a(zHasGesture);
            c29732h.f112562c = zIsForMainFrame;
            c29732h.f112563d = true;
            c29732h.m120281a(data);
            c29732h.m120286b(encoding);
            c29732h.m120288c(mimeType);
            c29732h.m120289d(reasonPhrase);
            c29732h.m120287b(responseHeaders);
            c29732h.m120280a(statusCode);
            C29705p.f112214B.mo117461e("nebula TaskQueue.webviewHttpError.put :url =  " + string + "====>code = " + statusCode + ", isForMainFrame:" + zIsForMainFrame);
            m120130a(string, statusCode);
            C29680ae.m119551a(c29732h);
        } catch (Throwable th2) {
            C29705p.f112214B.mo117461e("nebula processHttpErrorUp23 error:" + th2.getMessage());
        }
    }
}
