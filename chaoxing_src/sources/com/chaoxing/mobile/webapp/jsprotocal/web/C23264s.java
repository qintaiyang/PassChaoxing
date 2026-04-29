package com.chaoxing.mobile.webapp.jsprotocal.web;

import ae.C0133a;
import android.R;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8683a;
import com.chaoxing.mobile.chat.manager.C8750m3;
import com.chaoxing.mobile.chat.p217ui.RiskWarningActivity;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.webapp.C23367z;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.subject.C23218i;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppNoSplitActivity;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import es.C32898p;
import ie.C33960f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import okhttp3.FormBody;
import okhttp3.Headers;
import org.apache.http.HttpHeaders;
import org.json.JSONException;
import org.json.JSONObject;
import p045b9.InterfaceC2922e;
import p045b9.InterfaceC2923f;
import p047bk.C2986a;
import p1119yd.C41628a;
import p678j9.C35095f;
import p678j9.C35108s;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_URL")
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23264s extends AbstractC22898a {

    /* renamed from: q */
    public static final int f85798q = 3;

    /* renamed from: r */
    public static final int f85799r = 20565;

    /* renamed from: s */
    public static final int f85800s = 20566;

    /* renamed from: t */
    public static final int f85801t = 1;

    /* renamed from: u */
    public static final String f85802u = "https://special.rhky.com/mobile/mooc/tocard/";

    /* renamed from: v */
    public static final String f85803v = "?courseId=";

    /* renamed from: w */
    public static final String f85804w = "/chapters/";

    /* renamed from: x */
    public static final String f85805x = "/course_detail.html";

    /* renamed from: k */
    public int f85806k;

    /* renamed from: l */
    public WebViewerParams f85807l;

    /* renamed from: m */
    public boolean f85808m;

    /* renamed from: n */
    public boolean f85809n;

    /* renamed from: o */
    public int f85810o;

    /* renamed from: p */
    public String f85811p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.s$a */
    public class a implements C8750m3.o {

        /* renamed from: a */
        public final /* synthetic */ String f85812a;

        /* renamed from: b */
        public final /* synthetic */ String f85813b;

        /* renamed from: c */
        public final /* synthetic */ WebViewerParams f85814c;

        /* renamed from: d */
        public final /* synthetic */ boolean f85815d;

        public a(final String val$finalLink, final String val$finalHost, final WebViewerParams val$params, final boolean val$needCloseFirstPage) {
            this.f85812a = val$finalLink;
            this.f85813b = val$finalHost;
            this.f85814c = val$params;
            this.f85815d = val$needCloseFirstPage;
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.o
        public void onCheckResultType(int i11, boolean z11) {
            if (C26119y.m106919e0(C23264s.this.f84530a) || C26117w.m106867s(this.f85812a)) {
                return;
            }
            if (C26117w.m106852d(this.f85812a, C8683a.f28434g)) {
                i11 = 2;
            }
            if (!C39327a.f143005K) {
                if (i11 != 2) {
                    C23264s c23264s = C23264s.this;
                    c23264s.m93191X(c23264s.f84533d, this.f85812a);
                    return;
                }
                if (C23264s.this.f84531b != null) {
                    if (!C26117w.m106867s(this.f85813b)) {
                        C23264s.this.f84531b.f86051R.put(this.f85813b, Integer.valueOf(!z11 ? 1 : 0));
                    }
                    this.f85814c.setHosts(C23264s.this.f84531b.f86051R);
                }
                C23264s.this.m93198h0(this.f85814c, this.f85815d);
                return;
            }
            if (i11 == 0) {
                C6335d.m22919d().m23008u().mo22909i(C23264s.this.f85811p, "gotoRiskPage");
                Intent intent = new Intent(C23264s.this.f84530a, (Class<?>) RiskWarningActivity.class);
                intent.putExtra("webpageUrl", this.f85812a);
                C23264s.this.m91904D(intent, C23264s.f85800s);
                return;
            }
            if (i11 != 2) {
                if (i11 == 1) {
                    C23264s c23264s2 = C23264s.this;
                    c23264s2.m93196f0(c23264s2.f84533d, this.f85812a);
                    return;
                }
                return;
            }
            if (C23264s.this.f84531b != null) {
                if (!C26117w.m106867s(this.f85813b)) {
                    C23264s.this.f84531b.f86051R.put(this.f85813b, Integer.valueOf(!z11 ? 1 : 0));
                }
                this.f85814c.setHosts(C23264s.this.f84531b.f86051R);
            }
            C23264s.this.m93198h0(this.f85814c, this.f85815d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.s$b */
    public class b implements Runnable {
        final /* synthetic */ WebViewerParams val$params;
        final /* synthetic */ Map val$postFields;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int result = 1;
        String errMsg = "未知网络异常";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.s$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$finalData;

            public a(final String val$finalData) {
                this.val$finalData = val$finalData;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C23264s.this.m91909j() != null && !C23264s.this.m91909j().isFinishing() && C23264s.this.m91910k() != null && C23264s.this.m91910k().isAdded()) {
                    b bVar = b.this;
                    C23264s.this.m93184V(bVar.result, bVar.errMsg, this.val$finalData);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final Map val$postFields, final WebViewerParams val$params) {
            this.val$postFields = val$postFields;
            this.val$params = val$params;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM139179k;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                FormBody.Builder builder = new FormBody.Builder();
                for (String str : this.val$postFields.keySet()) {
                    builder.add(str, (String) this.val$postFields.get(str));
                }
                if (C33960f.m137137m(this.val$params.getReqHeader())) {
                    Map map = (Map) C0133a.m637b(this.val$params.getReqHeader(), HashMap.class);
                    if (map != null && !map.isEmpty()) {
                        Headers headersM157124of = Headers.m157124of((Map<String, String>) map);
                        C35108s.b bVarM139230l = C35095f.m139230l(this.val$params.getUrl());
                        if (this.val$params.getRequestSignFlag() == 1) {
                            bVarM139230l.m139269f(C32898p.m133721c());
                        }
                        strM139179k = bVarM139230l.m139275l(headersM157124of).m139280q(builder.build()).m139277n().m139179k();
                    } else {
                        C35108s.b bVarM139230l2 = C35095f.m139230l(this.val$params.getUrl());
                        if (this.val$params.getRequestSignFlag() == 1) {
                            bVarM139230l2.m139269f(C32898p.m133721c());
                        }
                        strM139179k = bVarM139230l2.m139280q(builder.build()).m139277n().m139179k();
                    }
                } else {
                    C35108s.b bVarM139230l3 = C35095f.m139230l(this.val$params.getUrl());
                    if (this.val$params.getRequestSignFlag() == 1) {
                        bVarM139230l3.m139269f(C32898p.m133721c());
                    }
                    strM139179k = bVarM139230l3.m139280q(builder.build()).m139277n().m139179k();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                this.result = 0;
                this.errMsg = C41628a.m168537a(e11);
                strM139179k = "";
            }
            if (C23264s.this.m91909j() != null && !C23264s.this.m91909j().isFinishing() && C23264s.this.m91910k() != null && C23264s.this.m91910k().isAdded()) {
                C23264s.this.m91909j().runOnUiThread(new a(strM139179k));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.s$c */
    public class c implements Runnable {
        final /* synthetic */ WebViewerParams val$params;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int result = 1;
        String errMsg = "未知网络异常";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.s$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$finalData;

            public a(final String val$finalData) {
                this.val$finalData = val$finalData;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C23264s.this.m91909j() != null && !C23264s.this.m91909j().isFinishing() && C23264s.this.m91910k() != null && C23264s.this.m91910k().isAdded()) {
                    c cVar = c.this;
                    C23264s.this.m93184V(cVar.result, cVar.errMsg, this.val$finalData);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(final WebViewerParams val$params) {
            this.val$params = val$params;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM139179k;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (C33960f.m137137m(this.val$params.getReqHeader())) {
                    Map map = (Map) C0133a.m637b(this.val$params.getReqHeader(), HashMap.class);
                    if (map != null && !map.isEmpty()) {
                        Headers headersM157124of = Headers.m157124of((Map<String, String>) map);
                        C35108s.b bVarM139230l = C35095f.m139230l(this.val$params.getUrl());
                        if (this.val$params.getRequestSignFlag() == 1) {
                            bVarM139230l.m139269f(C32898p.m133721c());
                        }
                        strM139179k = bVarM139230l.m139275l(headersM157124of).m139272i().m139277n().m139179k();
                    } else {
                        C35108s.b bVarM139230l2 = C35095f.m139230l(this.val$params.getUrl());
                        if (this.val$params.getRequestSignFlag() == 1) {
                            bVarM139230l2.m139269f(C32898p.m133721c());
                        }
                        strM139179k = bVarM139230l2.m139272i().m139277n().m139179k();
                    }
                } else {
                    C35108s.b bVarM139230l3 = C35095f.m139230l(this.val$params.getUrl());
                    if (this.val$params.getRequestSignFlag() == 1) {
                        bVarM139230l3.m139269f(C32898p.m133721c());
                    }
                    strM139179k = bVarM139230l3.m139272i().m139277n().m139179k();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                this.result = 0;
                this.errMsg = C26119y.m106894K(C23264s.this.m91909j(), e11);
                strM139179k = "";
            }
            if (C23264s.this.m91909j() != null && !C23264s.this.m91909j().isFinishing() && C23264s.this.m91910k() != null && C23264s.this.m91910k().isAdded()) {
                C23264s.this.m91909j().runOnUiThread(new a(strM139179k));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C23264s(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85809n = false;
        this.f85811p = "OpenUrlJsProtocalExecutor";
    }

    /* renamed from: U */
    public final int m93189U(String value) {
        try {
            return new JSONObject(value).optInt("tabBarShowFlag", 0);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        this.f85809n = true;
        m93194c0(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public void m93184V(int result, String errMsg, String data) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", result);
            if (result == 0) {
                jSONObject.put("errMsg", errMsg);
            }
            if (!C26117w.m106867s(data)) {
                jSONObject.put("data", data);
            }
            m91917r(m91911l(), jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Y */
    private void m93185Y(String filePath, String name, String pointUrl) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(name);
        webViewerParams.setUrl("file://" + filePath);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setIsOffline(2);
        webViewerParams.setExtraUrl(pointUrl);
        Intent intent = new Intent(this.f84530a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.putExtra("isLocal", true);
        this.f84530a.startActivity(intent);
    }

    /* renamed from: j0 */
    private void m93188j0(WebViewerParams params) {
        String str;
        if (C23218i.f85665p) {
            str = "file://" + new File(C12046d.m46427b(m91909j()).getDirectory(), params.getUrl().substring(params.getUrl().indexOf("/chapters/") + 10)).getAbsolutePath();
        } else {
            str = "file://" + new File(C12046d.m46429d(m91909j()).getDirectory(), params.getUrl()).getAbsolutePath();
        }
        this.f84533d.m106552v(str, params.getTitle(), null);
    }

    /* renamed from: a0 */
    public void m93192a0(WebViewerParams webViewerParams) {
        if (webViewerParams != null) {
            if (webViewerParams.getToolbarType() >= 0) {
                this.f85806k = webViewerParams.getToolbarType();
            }
            webViewerParams.setLoadType(0);
            webViewerParams.setUseClientTool(this.f85806k);
            HubFragment hubFragmentMo4108a1 = (this.f85810o == 1 && (m91909j() instanceof InterfaceC2923f) && (m91909j() instanceof InterfaceC2922e)) ? ((InterfaceC2923f) m91909j()).mo4108a1() : null;
            if (hubFragmentMo4108a1 != null) {
                hubFragmentMo4108a1.m22179j9(WebAppViewerFragment.m93488qa(webViewerParams));
                return;
            }
            Intent intent = webViewerParams.getDefaultFullScreen() == 1 ? !C26117w.m106865q(webViewerParams.getAction()) ? new Intent(webViewerParams.getAction()) : new Intent(m91909j(), (Class<?>) WebAppNoSplitActivity.class) : !C26117w.m106865q(webViewerParams.getAction()) ? new Intent(webViewerParams.getAction()) : this.f85806k == 2 ? new Intent(m91909j(), (Class<?>) WebAppCommonViewer.class) : new Intent(m91909j(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("isNewWebPage", true);
            intent.putExtra("webViewerParams", webViewerParams);
            m91909j().startActivityForResult(intent, 20565);
        }
    }

    /* renamed from: b0 */
    public void m93193b0(WebViewerParams params, boolean needCloseFirstPage) {
        URL url;
        Uri uri;
        this.f85807l = params;
        this.f85808m = needCloseFirstPage;
        String url2 = params.getUrl();
        if (C26117w.m106867s(url2)) {
            return;
        }
        String host = null;
        if (!C26117w.m106867s(url2) && !url2.startsWith("http://") && (!url2.startsWith("https://") || url2.startsWith("file://"))) {
            try {
                uri = Uri.parse(url2);
            } catch (Exception e11) {
                e11.printStackTrace();
                uri = null;
            }
            if (uri == null || uri.getScheme() == null) {
                url2 = "http://" + url2;
                params.setUrl(url2);
            }
        }
        String str = url2;
        try {
            url = new URL(str);
        } catch (MalformedURLException e12) {
            e12.printStackTrace();
            url = null;
        }
        if (url != null) {
            host = url.getHost();
            if (this.f84531b != null && !C26117w.m106867s(host) && this.f84531b.f86051R.containsKey(host)) {
                params.setHosts(this.f84531b.f86051R);
                m93198h0(params, needCloseFirstPage);
                return;
            }
        }
        C6335d.m22917b().m22960c("---openUrl----link=" + str);
        C8750m3.m33574y(this.f84530a).m33589q(str, new a(str, host, params, needCloseFirstPage));
    }

    /* renamed from: g0 */
    public void m93197g0(String url) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            m93184V(1, "", "");
            intent.setFlags(268435456);
            intent.setData(Uri.parse(url));
            m91909j().startActivity(intent);
            m91909j().overridePendingTransition(C8207R.anim.slide_in_right, R.anim.fade_out);
        } catch (Exception e11) {
            e11.printStackTrace();
            C6518a.m23606k(this.f84530a, "没有打开的应用").m23623s();
            m93184V(0, "没有打开的应用", "");
        }
    }

    /* renamed from: d0 */
    private void m93186d0(WebViewerParams params, boolean needCloseFirstPage) {
        String url = params.getUrl();
        String title = params.getTitle();
        if (url != null) {
            if (url.contains("/chapters/")) {
                String strSubstring = url.substring(0, url.indexOf("/chapters/"));
                m93185Y(new File(C12046d.m46429d(m91909j()).getDirectory(), url).getAbsolutePath(), title, "https://special.rhky.com/mobile/mooc/tocard/" + url.substring(url.indexOf("/chapters/") + 10, url.indexOf("/course_detail.html")) + "?courseId=" + strSubstring);
                return;
            }
            m93195e0(params, needCloseFirstPage);
        }
    }

    /* renamed from: i0 */
    private void m93187i0(final WebViewerParams params) {
        HashMap<String, String> postFields = params.getPostFields();
        if (postFields == null && !m93190W(params)) {
            new Thread(new c(params)).start();
        } else {
            new Thread(new b(postFields, params)).start();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: A */
    public void mo91903A(WebViewerParams webViewerParams) {
        super.mo91903A(webViewerParams);
        if (webViewerParams != null) {
            this.f85806k = webViewerParams.getUseClientTool();
        }
    }

    /* renamed from: W */
    public final boolean m93190W(WebViewerParams params) {
        if (C33960f.m137137m(params.getRequestMethod()) && Objects.equals(WebViewerParams.METHOD_TYPES.POST.name().toLowerCase(), params.getRequestMethod().toLowerCase())) {
            return true;
        }
        return false;
    }

    /* renamed from: X */
    public void m93191X(WebClient webView, String url) {
        try {
            C6335d.m22919d().m23008u().mo22909i(this.f85811p, "openErrorUrl");
            webView.loadUrl(String.format(C2986a.f3179e + "html/web_stop.html?errorUrl=%s", URLEncoder.encode(url, "UTF-8")));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        URL url;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 20565) {
            if (data != null && data.getBooleanExtra("paySuccess", false)) {
                this.f84533d.m106554x("CLIENT_OPEN_PAY");
                return;
            }
            return;
        }
        if (requestCode == 20566) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("url");
                if (!C26117w.m106867s(stringExtra)) {
                    String host = null;
                    try {
                        url = new URL(stringExtra);
                    } catch (MalformedURLException e11) {
                        e11.printStackTrace();
                        url = null;
                    }
                    if (url != null) {
                        host = url.getHost();
                    }
                    if (this.f84531b != null) {
                        if (!C26117w.m106867s(host)) {
                            this.f84531b.f86051R.put(host, 1);
                        }
                        this.f85807l.setHosts(this.f84531b.f86051R);
                    }
                    m93198h0(this.f85807l, this.f85808m);
                    return;
                }
                return;
            }
            if (!this.f85809n) {
                this.f84530a.finish();
            }
        }
    }

    /* renamed from: c0 */
    public void m93194c0(String jsonString) {
        WebViewerParams webViewerParamsM93678i;
        if (C26117w.m106867s(jsonString) || (webViewerParamsM93678i = C23367z.m93678i(jsonString)) == null) {
            return;
        }
        this.f85810o = m93189U(jsonString);
        m93193b0(webViewerParamsM93678i, true);
    }

    /* renamed from: e0 */
    public void m93195e0(WebViewerParams webViewerParams, boolean needCloseFirstPage) {
        HashMap map;
        String referer = webViewerParams.getReferer();
        Uri uri = null;
        if (webViewerParams.getNoreferrer() == 0 && referer != null) {
            HashMap map2 = new HashMap();
            map2.put(HttpHeaders.REFERER, referer);
            map = map2;
        } else {
            map = null;
        }
        String url = webViewerParams.getUrl();
        if (!C26117w.m106867s(url) && !url.startsWith("http://") && !url.startsWith("https://") && !url.startsWith("file://")) {
            try {
                uri = Uri.parse(url);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (uri == null || uri.getScheme() == null) {
                url = "http://" + url;
            }
        }
        String str = url;
        if (webViewerParams.getPostFields() != null) {
            this.f84533d.m106551u(str, webViewerParams.getTitle(), 1, webViewerParams.getPostFields(), map);
        } else {
            this.f84533d.m106552v(str, webViewerParams.getTitle(), map);
        }
    }

    /* renamed from: f0 */
    public void m93196f0(WebClient webView, String url) {
        try {
            C6335d.m22919d().m23008u().mo22909i(this.f85811p, "openWarningUrl");
            webView.loadUrl(String.format("https://specie.chaoxing.com/res/sensitive/warning.html?url=%s", URLEncoder.encode(url, "UTF-8")));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h0 */
    public final void m93198h0(WebViewerParams params, boolean needCloseFirstPage) {
        try {
            C6335d.m22919d().mo22952m("open url : " + params.getUrl());
            if (C26117w.m106867s(params.getUrl())) {
                return;
            }
            if (params.getReferer() == null && this.f84533d.m106541k() != null) {
                params.setReferer(this.f84533d.m106541k().getUrl());
            }
            if (params.getReferer() != null) {
                String strTrim = params.getReferer().trim();
                if (params.getUrl().toLowerCase().trim().startsWith("http://") && strTrim.length() > 5 && strTrim.substring(0, 5).equalsIgnoreCase("https")) {
                    strTrim = "http" + strTrim.substring(5);
                }
                params.setReferer(strTrim);
            }
            if (params.getIsOffline() == 1) {
                m93186d0(params, needCloseFirstPage);
                return;
            }
            if (params.getLoadType() == 1) {
                m93192a0(params);
                return;
            }
            if (params.getLoadType() == 2) {
                m93197g0(params.getUrl());
                return;
            }
            if (params.getLoadType() == 3) {
                m93187i0(params);
            } else if (params.getLoadType() == 4) {
                m93188j0(params);
            } else {
                m93195e0(params, needCloseFirstPage);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public C23264s(Activity activity, WebAppViewerFragment fragment, WebClient webClient, int useClientTool) {
        super(activity, webClient);
        this.f85809n = false;
        this.f85811p = "OpenUrlJsProtocalExecutor";
        mo91918s(fragment);
        this.f85806k = useClientTool;
        this.f84533d = webClient;
    }
}
