package com.chaoxing.libhtmleditor.p215ui;

import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.activity.C0264s;
import com.chaoxing.mobile.util.C22775j0;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.util.ArrayList;
import java.util.List;
import md.AbstractC37734d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.libhtmleditor.ui.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7994m0 {

    /* renamed from: d */
    public static final String f26008d = "sp_html_editor_content";

    /* renamed from: e */
    public static final String f26009e = "javaJs";

    /* renamed from: a */
    public WebView f26010a;

    /* renamed from: b */
    public List<AbstractC37734d> f26011b = new ArrayList();

    /* renamed from: c */
    public Handler f26012c = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.m0$a */
    public class a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.m0$a$a, reason: collision with other inner class name */
        public class RunnableC42066a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ AbstractC37734d val$jsCallBack;
            final /* synthetic */ String val$result;

            public RunnableC42066a(AbstractC37734d abstractC37734d, String str) {
                this.val$jsCallBack = abstractC37734d;
                this.val$result = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$jsCallBack.mo29676c(this.val$result);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @JavascriptInterface
        public void onResult(String str, String str2) {
            for (int i11 = 0; i11 < C7994m0.this.f26011b.size(); i11++) {
                AbstractC37734d abstractC37734d = (AbstractC37734d) C7994m0.this.f26011b.get(i11);
                if (TextUtils.equals(str, abstractC37734d.m155210a())) {
                    C7994m0.this.f26012c.postDelayed(new RunnableC42066a(abstractC37734d, str2), 10L);
                    C7994m0.this.f26011b.remove(i11);
                    return;
                }
            }
        }

        public a() {
        }
    }

    /* renamed from: B */
    public void m30360B(String str, String str2) {
        m30364b(String.format("HH.insertObject('%s','%s','%s','%s')", str, "", "", str2));
    }

    /* renamed from: c */
    public void m30365c(String str, String str2) {
        m30364b(String.format(str, str2));
    }

    /* renamed from: p */
    public void m30378p(String str, String str2, String str3) {
        m30364b(String.format("HH.insertObject('%s',%s,'%s','%s')", str, str2, "", str3));
    }

    /* renamed from: s */
    public void m30381s(String str) {
        m30365c("HH.insertImage(%s)", String.format("[{\nsrc: '%s',\nfloatStyle : 'left'\n}]", str));
    }

    /* renamed from: A */
    public void m30359A(String str) {
        m30365c("HH.insertObject('video',%s)", str);
    }

    /* renamed from: C */
    public void m30361C() {
        m30364b("getContent()");
    }

    /* renamed from: D */
    public void m30362D(String str) {
        m30365c("HH.setContent('%s')", str);
    }

    /* renamed from: b */
    public void m30364b(String str) {
        WebView webView = this.f26010a;
        String str2 = "javascript:" + str;
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.loadUrl((View) webView, str2);
        } else {
            webView.loadUrl(str2);
        }
    }

    /* renamed from: d */
    public void m30366d(String str, AbstractC37734d abstractC37734d) {
        if (abstractC37734d == null) {
            m30364b(str);
            return;
        }
        this.f26011b.add(abstractC37734d);
        if (this.f26011b.size() > 10) {
            this.f26011b.remove(0);
        }
        WebView webView = this.f26010a;
        String str2 = "javascript:javaJs.onResult('" + abstractC37734d.m155210a() + "'," + str + ")";
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.loadUrl((View) webView, str2);
        } else {
            webView.loadUrl(str2);
        }
    }

    /* renamed from: e */
    public void m30367e() {
        m30364b("HH.getAttachments()");
    }

    /* renamed from: f */
    public void m30368f(AbstractC37734d abstractC37734d) {
        m30366d("HH.getAttachments()", abstractC37734d);
    }

    /* renamed from: g */
    public void m30369g(AbstractC37734d abstractC37734d) {
        m30366d("HH.isDirty()", abstractC37734d);
    }

    /* renamed from: h */
    public void m30370h() {
        m30364b("HH.getContent()");
    }

    /* renamed from: i */
    public void m30371i(AbstractC37734d abstractC37734d) {
        m30366d("HH.getContent()", abstractC37734d);
    }

    /* renamed from: j */
    public void m30372j(AbstractC37734d abstractC37734d) {
        m30366d("HH.hasContents()", abstractC37734d);
    }

    /* renamed from: l */
    public void m30374l() {
        m30365c("HH.setContent('%s')", C22775j0.m91367f(this.f26010a.getContext(), f26008d, ""));
    }

    /* renamed from: m */
    public void m30375m(String str) {
        m30365c("HH.insertObject('audio',%s)", str);
    }

    /* renamed from: n */
    public void m30376n(String str) {
        m30365c("HH.insertObject('chapter',%s)", str);
    }

    /* renamed from: o */
    public void m30377o(String str) {
        m30365c("HH.insertObject('cloud',%s)", str);
    }

    /* renamed from: q */
    public void m30379q(String str) {
        m30365c("HH.setPlaceholder('%s')", str);
    }

    /* renamed from: r */
    public void m30380r(String str) {
        m30365c("HH.insertHtml('%s')", str);
    }

    /* renamed from: t */
    public void m30382t(String str) {
        m30365c("HH.insertObject('bbs',%s)", str);
    }

    /* renamed from: u */
    public void m30383u(String str) {
        m30365c("HH.insertObject('microCourse',%s)", str);
    }

    /* renamed from: v */
    public void m30384v(String str) {
        m30365c("HH.insertObject('mySpace',%s)", str);
    }

    /* renamed from: w */
    public void m30385w(String str) {
        m30365c("HH.insertObject('note',%s)", str);
    }

    /* renamed from: x */
    public void m30386x(String str) {
        m30365c("HH.insertObject('%s')", str);
    }

    /* renamed from: y */
    public void m30387y(String str) {
        m30365c("HH.insertObject('qa',%s)", str);
    }

    /* renamed from: z */
    public void m30388z(String str) {
        m30365c("HH.insertObject('resourceLibrary',%s)", str);
    }

    public C7994m0(WebView webView) {
        this.f26010a = webView;
        webView.addJavascriptInterface(new a(), "javaJs");
    }

    /* renamed from: E */
    public void m30363E(String str) {
        m30364b(str);
    }

    /* renamed from: k */
    public void m30373k(String str) {
        m30364b(str);
    }
}
