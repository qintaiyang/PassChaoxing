package com.chaoxing.mobile.voice.jsprotocal;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.C0264s;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.webapp.C23367z;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.subject.C23218i;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import ie.C33960f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.HttpHeaders;
import org.json.JSONException;
import org.json.JSONObject;
import p1119yd.C41628a;
import p624he.C33627c;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.voice.jsprotocal.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22823c extends AbstractC22821a {

    /* renamed from: i */
    public static final int f84301i = 3;

    /* renamed from: j */
    public static final int f84302j = 20565;

    /* renamed from: k */
    public static final int f84303k = 1;

    /* renamed from: l */
    public static final String f84304l = "https://special.rhky.com/mobile/mooc/tocard/";

    /* renamed from: m */
    public static final String f84305m = "?courseId=";

    /* renamed from: n */
    public static final String f84306n = "/chapters/";

    /* renamed from: o */
    public static final String f84307o = "/course_detail.html";

    /* renamed from: g */
    public int f84308g;

    /* renamed from: h */
    public Fragment f84309h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.voice.jsprotocal.c$a */
    public class a implements Runnable {
        final /* synthetic */ WebViewerParams val$params;
        final /* synthetic */ Map val$postFields;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int result = 1;
        String errMsg = "未知网络异常";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.voice.jsprotocal.c$a$a, reason: collision with other inner class name */
        public class RunnableC42152a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$finalData;

            public RunnableC42152a(final String val$finalData) {
                this.val$finalData = val$finalData;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Activity activity = C22823c.this.f84295a;
                if (activity != null && !activity.isFinishing() && C22823c.this.f84309h != null && !C22823c.this.f84309h.isAdded()) {
                    a aVar = a.this;
                    C22823c.this.m91676q(aVar.result, aVar.errMsg, this.val$finalData);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final WebViewerParams val$params, final Map val$postFields) {
            this.val$params = val$params;
            this.val$postFields = val$postFields;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM135960h;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                strM135960h = C33627c.m135960h(this.val$params.getUrl(), this.val$postFields);
            } catch (Exception e11) {
                e11.printStackTrace();
                this.result = 0;
                this.errMsg = C41628a.m168537a(e11);
                strM135960h = "";
            }
            Activity activity = C22823c.this.f84295a;
            if (activity != null && !activity.isFinishing() && C22823c.this.f84309h != null && !C22823c.this.f84309h.isAdded()) {
                C22823c.this.f84295a.runOnUiThread(new RunnableC42152a(strM135960h));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.voice.jsprotocal.c$b */
    public class b implements Runnable {
        final /* synthetic */ WebViewerParams val$params;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int result = 1;
        String errMsg = "未知网络异常";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.voice.jsprotocal.c$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$finalData;

            public a(final String val$finalData) {
                this.val$finalData = val$finalData;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Activity activity = C22823c.this.f84295a;
                if (activity != null && !activity.isFinishing() && C22823c.this.f84309h != null && !C22823c.this.f84309h.isAdded()) {
                    b bVar = b.this;
                    C22823c.this.m91676q(bVar.result, bVar.errMsg, this.val$finalData);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final WebViewerParams val$params) {
            this.val$params = val$params;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM106675h;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                strM106675h = C26107m.m106675h(this.val$params.getUrl());
            } catch (Exception e11) {
                e11.printStackTrace();
                this.result = 0;
                this.errMsg = C26119y.m106894K(C22823c.this.f84295a, e11);
                strM106675h = "";
            }
            Activity activity = C22823c.this.f84295a;
            if (activity != null && !activity.isFinishing() && C22823c.this.f84309h != null && !C22823c.this.f84309h.isAdded()) {
                C22823c.this.f84295a.runOnUiThread(new a(strM106675h));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: t */
    public void m91679t(String url, String title, Map<String, String> additionalHttpHeaders) {
        m91678s(url, title, 0, null, additionalHttpHeaders);
    }

    /* renamed from: A */
    public void m91670A(String url) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url)).setPackage(this.f84295a.getPackageName());
            m91676q(1, "", "");
            intent.setFlags(268435456);
            intent.setData(Uri.parse(url));
            this.f84295a.startActivity(intent);
            this.f84295a.overridePendingTransition(C8207R.anim.slide_in_right, R.anim.fade_out);
        } catch (Exception e11) {
            e11.printStackTrace();
            C6518a.m23606k(this.f84295a, "没有打开的应用").m23623s();
            m91676q(0, "没有打开的应用", "");
        }
    }

    /* renamed from: B */
    public final String m91671B(String url) {
        Matcher matcher = Pattern.compile("special.zhexuezj.cn").matcher(url);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, "special.rhky.com");
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* renamed from: E */
    public final void m91674E(WebViewerParams params) {
        String str;
        if (C23218i.f85665p) {
            str = "file://" + new File(C12046d.m46427b(this.f84309h.getContext()).getDirectory(), params.getUrl().substring(params.getUrl().indexOf("/chapters/") + 10)).getAbsolutePath();
        } else {
            str = "file://" + new File(C12046d.m46429d(this.f84309h.getContext()).getDirectory(), params.getUrl()).getAbsolutePath();
        }
        m91679t(str, params.getTitle(), null);
    }

    /* renamed from: p */
    public final String m91675p(Map<String, String> postFields) throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        if (postFields != null) {
            for (Map.Entry<String, String> entry : postFields.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                try {
                    value = URLEncoder.encode(value, "UTF-8");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (!C33960f.m137127c(key)) {
                    if (sb2.length() > 0) {
                        sb2.append("&");
                    }
                    sb2.append(key.trim());
                    sb2.append("=");
                    sb2.append(value);
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: q */
    public final void m91676q(int result, String errMsg, String data) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", result);
            if (result == 0) {
                jSONObject.put("errMsg", errMsg);
            }
            if (!C26117w.m106867s(data)) {
                jSONObject.put("data", data);
            }
            m91665k(m91660f(), jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: u */
    public final void m91680u(String filePath, String name, String pointUrl) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(name);
        webViewerParams.setUrl("file://" + filePath);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setIsOffline(2);
        webViewerParams.setExtraUrl(pointUrl);
        Intent intent = new Intent(this.f84295a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.putExtra("isLocal", true);
        this.f84295a.startActivity(intent);
    }

    /* renamed from: v */
    public void m91681v(WebViewerParams webViewerParams) {
        Intent intent;
        if (webViewerParams != null) {
            if (C26117w.m106865q(webViewerParams.getAction())) {
                if (webViewerParams.getToolbarType() >= 0) {
                    this.f84308g = webViewerParams.getToolbarType();
                }
                intent = this.f84308g == 2 ? new Intent(this.f84295a, (Class<?>) WebAppCommonViewer.class) : new Intent(this.f84295a, (Class<?>) WebAppViewerActivity.class);
            } else {
                intent = new Intent(webViewerParams.getAction());
            }
            webViewerParams.setLoadType(0);
            webViewerParams.setUseClientTool(this.f84308g);
            intent.putExtra("isNewWebPage", true);
            intent.putExtra("webViewerParams", webViewerParams);
            this.f84295a.startActivityForResult(intent, 20565);
        }
    }

    public C22823c(Fragment fragment, WebView vWeb) {
        super(fragment.getActivity(), vWeb);
        this.f84309h = fragment;
        this.f84296b = "CLIENT_OPEN_URL";
    }

    /* renamed from: C */
    public final String m91672C(String url) {
        if (C26117w.m106865q(url)) {
            return "";
        }
        if (C39327a.f143040r == 1) {
            if (url.contains("?")) {
                if (!url.contains("m_o_d_e=nightmode")) {
                    return url + "&m_o_d_e=nightmode";
                }
            } else if (!url.contains("m_o_d_e=nightmode")) {
                return url + "?m_o_d_e=nightmode";
            }
            return url;
        }
        return url;
    }

    /* renamed from: D */
    public final void m91673D(final WebViewerParams params) {
        HashMap<String, String> postFields = params.getPostFields();
        if (postFields != null) {
            new Thread(new a(params, postFields)).start();
        } else {
            new Thread(new b(params)).start();
        }
    }

    @Override // com.chaoxing.mobile.voice.jsprotocal.AbstractC22821a, p1012v8.InterfaceC40697b
    /* renamed from: a */
    public void mo91655a(int requestCode, int resultCode, Intent data) {
        super.mo91655a(requestCode, resultCode, data);
        if (requestCode == 20565 && data != null && data.getBooleanExtra("paySuccess", false)) {
            m91666l("CLIENT_OPEN_PAY");
        }
    }

    @Override // com.chaoxing.mobile.voice.jsprotocal.AbstractC22821a, p1012v8.InterfaceC40697b
    public void execute(String value) {
        m91683x(value);
    }

    /* renamed from: r */
    public final void m91677r(String url, int method, Map<String, String> postFields, Map<String, String> additionalHttpHeaders) {
        try {
            String strM91671B = m91671B(m91672C(url));
            if (method == 1) {
                String strM91675p = "";
                if (postFields != null) {
                    strM91675p = m91675p(postFields);
                }
                WebView webView = this.f84299e;
                if (webView != null) {
                    webView.postUrl(strM91671B, strM91675p.getBytes(StandardCharsets.UTF_8));
                    return;
                }
                return;
            }
            if (additionalHttpHeaders == null) {
                WebView webView2 = this.f84299e;
                if (webView2 != null) {
                    if (!C0264s.m968a(webView2)) {
                        webView2.loadUrl(strM91671B);
                        return;
                    } else {
                        NBSWebLoadInstrument.loadUrl((View) webView2, strM91671B);
                        return;
                    }
                }
                return;
            }
            WebView webView3 = this.f84299e;
            if (webView3 != null) {
                if (!C0264s.m968a(webView3)) {
                    webView3.loadUrl(strM91671B, additionalHttpHeaders);
                } else {
                    NBSWebLoadInstrument.loadUrl((View) webView3, strM91671B, additionalHttpHeaders);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s */
    public void m91678s(String url, String title, int method, Map<String, String> postParas, Map<String, String> additionalHttpHeaders) {
        if (C6782k.m24737l(url)) {
            return;
        }
        m91677r(url, method, postParas, additionalHttpHeaders);
    }

    /* renamed from: w */
    public void m91682w(WebViewerParams params, boolean needCloseFirstPage) {
        WebView webView;
        try {
            C6335d.m22919d().mo22952m("open url : " + params.getUrl());
            if (C26117w.m106867s(params.getUrl())) {
                return;
            }
            if (params.getReferer() == null && (webView = this.f84299e) != null) {
                params.setReferer(webView.getUrl());
            }
            if (params.getReferer() != null) {
                String strTrim = params.getReferer().trim();
                if (params.getUrl().toLowerCase().trim().startsWith("http://") && strTrim.length() > 5 && strTrim.substring(0, 5).equalsIgnoreCase("https")) {
                    strTrim = "http" + strTrim.substring(5);
                }
                params.setReferer(strTrim);
            }
            if (params.getIsOffline() == 1) {
                m91684y(params, needCloseFirstPage);
                return;
            }
            if (params.getLoadType() == 1) {
                m91681v(params);
                return;
            }
            if (params.getLoadType() == 2) {
                m91670A(params.getUrl());
                return;
            }
            if (params.getLoadType() == 3) {
                m91673D(params);
            } else if (params.getLoadType() == 4) {
                m91674E(params);
            } else {
                m91685z(params, needCloseFirstPage);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: x */
    public void m91683x(String jsonString) {
        WebViewerParams webViewerParamsM93678i;
        if (C26117w.m106867s(jsonString) || (webViewerParamsM93678i = C23367z.m93678i(jsonString)) == null) {
            return;
        }
        m91682w(webViewerParamsM93678i, true);
    }

    /* renamed from: y */
    public final void m91684y(WebViewerParams params, boolean needCloseFirstPage) {
        String url = params.getUrl();
        String title = params.getTitle();
        if (url != null) {
            if (url.contains("/chapters/")) {
                String strSubstring = url.substring(0, url.indexOf("/chapters/"));
                m91680u(new File(C12046d.m46429d(this.f84309h.getContext()).getDirectory(), url).getAbsolutePath(), title, "https://special.rhky.com/mobile/mooc/tocard/" + url.substring(url.indexOf("/chapters/") + 10, url.indexOf("/course_detail.html")) + "?courseId=" + strSubstring);
                return;
            }
            m91685z(params, needCloseFirstPage);
        }
    }

    /* renamed from: z */
    public void m91685z(WebViewerParams webViewerParams, boolean needCloseFirstPage) {
        HashMap map;
        String referer = webViewerParams.getReferer();
        if (referer != null) {
            map = new HashMap();
            map.put(HttpHeaders.REFERER, referer);
        } else {
            map = null;
        }
        HashMap map2 = map;
        String url = webViewerParams.getUrl();
        if (webViewerParams.getPostFields() != null) {
            m91678s(url, webViewerParams.getTitle(), 1, webViewerParams.getPostFields(), map2);
        } else {
            m91679t(url, webViewerParams.getTitle(), map2);
        }
    }
}
