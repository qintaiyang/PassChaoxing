package com.networkbench.agent.impl.webview;

import android.annotation.TargetApi;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import anet.channel.request.Request;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.RequestMethodType;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29681af;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.NBSAndroidAgentImpl;
import java.io.InputStream;
import java.util.Map;
import p864pu.C39135a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29734j {

    /* renamed from: b */
    public static final boolean f112534b = false;

    /* renamed from: c */
    private static InterfaceC29242e f112535c = C29243f.m117462a();

    /* renamed from: a */
    public static String f112533a = "webview-->";

    /* renamed from: d */
    private static int f112536d = -4;

    /* renamed from: e */
    private static int f112537e = -12;

    /* renamed from: f */
    private static int f112538f = -6;

    /* renamed from: g */
    private static int f112539g = -11;

    /* renamed from: h */
    private static int f112540h = -13;

    /* renamed from: i */
    private static int f112541i = -14;

    /* renamed from: j */
    private static int f112542j = -2;

    /* renamed from: k */
    private static int f112543k = -7;

    /* renamed from: l */
    private static int f112544l = -5;

    /* renamed from: m */
    private static int f112545m = -9;

    /* renamed from: n */
    private static int f112546n = -8;

    /* renamed from: o */
    private static int f112547o = -15;

    /* renamed from: p */
    private static int f112548p = -1;

    /* renamed from: q */
    private static int f112549q = -16;

    /* renamed from: r */
    private static int f112550r = -3;

    /* renamed from: s */
    private static int f112551s = -10;

    /* renamed from: t */
    private static int f112552t = 4;

    /* renamed from: u */
    private static int f112553u = 1;

    /* renamed from: v */
    private static int f112554v = 2;

    /* renamed from: w */
    private static int f112555w = 5;

    /* renamed from: x */
    private static int f112556x = 6;

    /* renamed from: y */
    private static int f112557y = 0;

    /* renamed from: z */
    private static int f112558z = 3;

    /* renamed from: A */
    private static boolean f112532A = true;

    /* renamed from: a */
    public static void m120299a(String str) {
    }

    /* renamed from: a */
    public static void m120301a(String str, Throwable th2) {
    }

    /* renamed from: g */
    public static String m120309g(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(function (window) {\n  if (!window.nbsJsBridge) {\n    window.nbsJsBridge = {}\n}nbsJsBridge.context={");
        sb2.append(String.format("sessionId : '%s'", NBSBitmapBeansControl.getInstance().getSessionId()));
        sb2.append(",");
        sb2.append(String.format("webviewId : '%s'", str));
        sb2.append(",");
        sb2.append(String.format("recordEnable : '%s'", Boolean.valueOf(C29705p.m119822v().m119954m())));
        sb2.append(",");
        sb2.append(String.format("userId : '%s'", C29705p.m119822v().m119974u()));
        sb2.append(",");
        sb2.append(String.format("deviceId : '%s'", C29705p.m119822v().m119843U()));
        sb2.append(",context:{");
        sb2.append(String.format("appVersion : '%s'", NBSAgent.getApplicationInformation() == null ? C29705p.m119822v().f112310j : NBSAgent.getApplicationInformation().getAppVersion()));
        sb2.append(",");
        sb2.append(String.format("platform : '%s'", NBSAgent.getDeviceInformation().getOsName()));
        sb2.append("}};})(window);");
        String string = sb2.toString();
        C29245h.m117476d("sessionJs  -------------->:" + string);
        return string;
    }

    /* renamed from: a */
    public static int m120291a(int i11) {
        if (i11 == f112537e) {
            return 900;
        }
        if (i11 == f112536d || i11 == f112544l) {
            return C39135a.f142296h;
        }
        if (i11 == f112538f) {
            return 902;
        }
        if (i11 == f112539g) {
            return C39135a.f142297i;
        }
        if (i11 == f112542j) {
            return 901;
        }
        return i11 == f112546n ? 903 : -1;
    }

    /* renamed from: f */
    public static RequestMethodType m120308f(String str) {
        if (TextUtils.isEmpty(str)) {
            return RequestMethodType.GET;
        }
        if (str.toUpperCase().equals(Request.Method.OPTION)) {
            return RequestMethodType.OPTIONS;
        }
        if (str.toUpperCase().equals("GET")) {
            return RequestMethodType.GET;
        }
        if (str.toUpperCase().equals("HEAD")) {
            return RequestMethodType.HEAD;
        }
        if (str.toUpperCase().equals("POST")) {
            return RequestMethodType.POST;
        }
        if (str.toUpperCase().equals(Request.Method.PUT)) {
            return RequestMethodType.PUT;
        }
        if (str.toUpperCase().equals(Request.Method.DELETE)) {
            return RequestMethodType.DELETE;
        }
        if (str.toUpperCase().equals("TRACE")) {
            return RequestMethodType.TRACE;
        }
        return RequestMethodType.GET;
    }

    /* renamed from: a */
    public static void m120302a(boolean z11) {
        f112532A = z11;
    }

    /* renamed from: a */
    public static boolean m120303a() {
        return f112532A;
    }

    /* renamed from: a */
    public static void m120292a(int i11, String str, String str2) {
        C29731g c29731g = new C29731g(str2);
        c29731g.m120276a(m120291a(i11));
        c29731g.m120277a(str);
        m120300a(str2, m120291a(i11));
        C29705p.f112214B.mo117461e("TaskQueue.webviewHttpError.put :url =  " + str2 + "====>code = " + m120291a(i11));
        C29680ae.m119551a(c29731g);
    }

    @TargetApi(23)
    /* renamed from: a */
    public static void m120294a(WebResourceRequest webResourceRequest, WebResourceError webResourceError, String str) {
        try {
            InterfaceC29242e interfaceC29242e = C29705p.f112214B;
            interfaceC29242e.mo117454a("processErrorUp23 : " + str);
            int errorCode = webResourceError.getErrorCode();
            String string = webResourceError.getDescription().toString();
            String method = webResourceRequest.getMethod();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            String string2 = webResourceRequest.getUrl().toString();
            webResourceRequest.hasGesture();
            boolean zIsForMainFrame = webResourceRequest.isForMainFrame();
            C29731g c29731g = new C29731g(string2);
            c29731g.f112562c = zIsForMainFrame;
            c29731g.m120276a(m120291a(errorCode));
            c29731g.m120277a(string);
            c29731g.m120278a(requestHeaders);
            c29731g.m120279b(method);
            interfaceC29242e.mo117454a("url:" + string2 + ", method:" + method + ", isForMainFrame:" + zIsForMainFrame);
            m120300a(string2, m120291a(errorCode));
            if (str != null && str.equals(string2)) {
                c29731g.f112562c = true;
            }
            C29680ae.m119551a(c29731g);
        } catch (Exception e11) {
            C29705p.f112214B.mo117461e("processErrorUp23 error:" + e11.getMessage());
        }
    }

    /* renamed from: b */
    public static void m120304b(String str) {
    }

    /* renamed from: c */
    public static void m120305c(String str) {
    }

    /* renamed from: d */
    public static void m120306d(String str) {
    }

    /* renamed from: e */
    public static void m120307e(String str) {
    }

    /* renamed from: a */
    private static void m120300a(String str, int i11) {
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
    public static void m120295a(WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse, String str) {
        try {
            String method = webResourceRequest.getMethod();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            String string = webResourceRequest.getUrl().toString();
            boolean zHasGesture = webResourceRequest.hasGesture();
            boolean zIsForMainFrame = webResourceRequest.isForMainFrame();
            if (str != null && str.equals(string) && !zIsForMainFrame) {
                f112535c.mo117454a("filter main page: isForMainFrame: " + zIsForMainFrame + ",url:" + string);
                return;
            }
            f112535c.mo117454a("processHttpErrorUp23 method:" + method + ",url:" + string);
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
            C29705p.f112214B.mo117461e("TaskQueue.webviewHttpError.put :url =  " + string + "====>code = " + statusCode + ", isForMainFrame:" + zIsForMainFrame);
            m120300a(string, statusCode);
            C29680ae.m119551a(c29732h);
        } catch (Throwable th2) {
            C29705p.f112214B.mo117461e("processHttpErrorUp23 error:" + th2.getMessage());
        }
    }

    @TargetApi(14)
    /* renamed from: a */
    public static void m120293a(SslError sslError, String str) {
        try {
            sslError.getCertificate();
            int primaryError = sslError.getPrimaryError();
            String url = sslError.getUrl();
            InterfaceC29242e interfaceC29242e = C29705p.f112214B;
            interfaceC29242e.mo117454a("processHttpErrorUp23 primaryError:" + primaryError + ",url:" + url);
            C29733i c29733i = new C29733i(url);
            c29733i.m120290a(primaryError);
            if (str == null || !str.equals(url)) {
                c29733i.f112562c = false;
            }
            interfaceC29242e.mo117461e("TaskQueue.webviewHttpError.put :url =  " + url + "====>code = " + C39135a.f142297i);
            C29680ae.m119551a(c29733i);
            m120300a(url, C39135a.f142297i);
        } catch (Throwable th2) {
            C29705p.f112214B.mo117461e("processSslError error:" + th2.getMessage());
        }
    }

    @TargetApi(14)
    /* renamed from: a */
    public static void m120296a(com.tencent.smtt.export.external.interfaces.SslError sslError, String str, String str2) {
        try {
            int primaryError = sslError.getPrimaryError();
            InterfaceC29242e interfaceC29242e = C29705p.f112214B;
            interfaceC29242e.mo117454a("processHttpErrorUp23 primaryError:" + primaryError + ",url:" + str);
            C29733i c29733i = new C29733i(str);
            c29733i.m120290a(primaryError);
            if (str2 == null || !str2.equals(str)) {
                c29733i.f112562c = false;
            }
            interfaceC29242e.mo117461e("TaskQueue.webviewHttpError.put :url =  " + str + "====>code = " + C39135a.f142297i);
            C29680ae.m119551a(c29733i);
            m120300a(str, C39135a.f142297i);
        } catch (Throwable th2) {
            C29705p.f112214B.mo117461e("processSslError error:" + th2.getMessage());
        }
    }

    @TargetApi(23)
    /* renamed from: a */
    public static void m120298a(com.tencent.smtt.export.external.interfaces.WebResourceRequest webResourceRequest, com.tencent.smtt.export.external.interfaces.WebResourceResponse webResourceResponse, String str) {
        try {
            String method = webResourceRequest.getMethod();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            String string = webResourceRequest.getUrl().toString();
            boolean zHasGesture = webResourceRequest.hasGesture();
            boolean zIsForMainFrame = webResourceRequest.isForMainFrame();
            if (str != null && str.equals(string) && !zIsForMainFrame) {
                f112535c.mo117454a("filter main page: isForMainFrame: " + zIsForMainFrame + ",url:" + string);
                return;
            }
            f112535c.mo117454a("processHttpErrorUp23 method:" + method + ",url:" + string);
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
            C29705p.f112214B.mo117461e("TaskQueue.webviewHttpError.put :url =  " + string + "====>code = " + statusCode + ", isForMainFrame:" + zIsForMainFrame);
            m120300a(string, statusCode);
            C29680ae.m119551a(c29732h);
        } catch (Throwable th2) {
            C29705p.f112214B.mo117461e("processHttpErrorUp23 error:" + th2.getMessage());
        }
    }

    @TargetApi(23)
    /* renamed from: a */
    public static void m120297a(com.tencent.smtt.export.external.interfaces.WebResourceRequest webResourceRequest, com.tencent.smtt.export.external.interfaces.WebResourceError webResourceError, String str) {
        try {
            InterfaceC29242e interfaceC29242e = C29705p.f112214B;
            interfaceC29242e.mo117454a("processErrorUp23 : " + str);
            int errorCode = webResourceError.getErrorCode();
            String string = webResourceError.getDescription().toString();
            String method = webResourceRequest.getMethod();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            String string2 = webResourceRequest.getUrl().toString();
            webResourceRequest.hasGesture();
            boolean zIsForMainFrame = webResourceRequest.isForMainFrame();
            C29731g c29731g = new C29731g(string2);
            c29731g.f112562c = zIsForMainFrame;
            c29731g.m120276a(m120291a(errorCode));
            c29731g.m120277a(string);
            c29731g.m120278a(requestHeaders);
            c29731g.m120279b(method);
            interfaceC29242e.mo117454a("url:" + string2 + ", method:" + method + ", isForMainFrame:" + zIsForMainFrame);
            m120300a(string2, m120291a(errorCode));
            if (str != null && str.equals(string2)) {
                c29731g.f112562c = true;
            }
            C29680ae.m119551a(c29731g);
        } catch (Exception e11) {
            C29705p.f112214B.mo117461e("processErrorUp23 error:" + e11.getMessage());
        }
    }
}
