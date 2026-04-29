package com.chaoxing.study.note.p268ui;

import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.net.MailTo;
import androidx.core.widget.ContentLoadingProgressBar;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.libhtmleditor.p215ui.C7988k0;
import com.chaoxing.libhtmleditor.p215ui.C7997n0;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.widget.NoteDetailWebView;
import com.chaoxing.mobile.util.C22799v0;
import com.fanzhou.util.C26117w;
import com.google.gson.C26861d;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import p010a9.C0112b;
import p051bu.C3021d;
import p051bu.C3023f;
import p051bu.C3025h;
import p054c0.C3046g;
import p664iw.C34979o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteDetailFragment extends BaseFragment {

    /* renamed from: l */
    public static final String f93983l = "content";

    /* renamed from: e */
    public View f93984e;

    /* renamed from: f */
    public CToolbar f93985f;

    /* renamed from: g */
    public C3023f f93986g;

    /* renamed from: h */
    public ContentLoadingProgressBar f93987h;

    /* renamed from: i */
    public C7988k0 f93988i;

    /* renamed from: j */
    public String f93989j;

    /* renamed from: k */
    public CToolbar.InterfaceC8173c f93990k = new C24708b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.note.ui.NoteDetailFragment$a */
    public class C24707a extends C34979o {
        public C24707a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            NoteDetailFragment.this.f93986g.m4664J(true);
            NoteDetailFragment.this.f93987h.hide();
            NoteDetailFragment noteDetailFragment = NoteDetailFragment.this;
            noteDetailFragment.m101075r9(noteDetailFragment.f93989j);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (url.startsWith("www.")) {
                url = "http://" + url;
            }
            String scheme = Uri.parse(url).getScheme();
            if (url.startsWith("tel:")) {
                return true;
            }
            if (url.startsWith(MailTo.MAILTO_SCHEME) || (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme) && !"ftp".equalsIgnoreCase(scheme))) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            C22799v0.m91519a(NoteDetailFragment.this.getContext(), url);
            return true;
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            super.onReceivedHttpError(view, request, errorResponse);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            if (!C0112b.m563d() && !C0112b.m561b()) {
                handler.cancel();
            } else {
                handler.proceed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.note.ui.NoteDetailFragment$b */
    public class C24708b implements CToolbar.InterfaceC8173c {
        public C24708b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == NoteDetailFragment.this.f93985f.getRightAction()) {
                NoteDetailFragment.this.m101076t9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.note.ui.NoteDetailFragment$c */
    public class C24709c implements ValueCallback<String> {
        public C24709c() {
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String value) {
        }
    }

    /* renamed from: q9 */
    private void m101072q9() {
        CToolbar cToolbar = (CToolbar) this.f93984e.findViewById(C8207R.id.toolbar);
        this.f93985f = cToolbar;
        cToolbar.getRightAction().setActionIcon(this.f93985f.getIconMore());
        this.f93985f.setOnActionClickListener(this.f93990k);
        ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) this.f93984e.findViewById(C8207R.id.pb_loading);
        this.f93987h = contentLoadingProgressBar;
        contentLoadingProgressBar.show();
        m101074p9();
        if (this.f93986g.m4674x()) {
            m101075r9(this.f93989j);
        } else {
            this.f93986g.m4675y();
        }
    }

    /* renamed from: s9 */
    public static NoteDetailFragment m101073s9(Bundle args) {
        NoteDetailFragment noteDetailFragment = new NoteDetailFragment();
        noteDetailFragment.setArguments(args);
        return noteDetailFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (this.f93986g.m4667n() == getActivity()) {
            this.f93986g.m4666m(getActivity());
        }
        super.onDestroyView();
    }

    /* renamed from: r9 */
    public final void m101075r9(String content) {
        Note note = new Note();
        note.setContent(content);
        String strM107913D = new C26861d().m107980f().m107979e().m107913D(note);
        if (C26117w.m106867s(strM107913D)) {
            return;
        }
        this.f93988i.m30253R0(strM107913D.replaceAll("\\\\n", " ").replaceAll("\n", " ").replaceAll("\\\\r", " ").replaceAll(C3046g.f3414d, " ").replaceAll("\\&quot;", "\\\\&quot;").replaceAll("'", "&apos;").replaceAll("\\u2028", " "), new C24709c());
    }

    /* renamed from: t9 */
    public final void m101076t9() {
        this.f93988i.m30256S0("{\"cid\":\"18c1a8b5-b578-4c44-80ed-792680626cbc\",\"content\":\"\",\"createName\":\"武惠惠\",\"createTime\":\"09-09 14:43\",\"hasDelete\":1,\"hasEdit\":1,\"hasReader\":0,\"hasRestore\":0,\"openedState\":2,\"puid\":\"21025272\",\"readCount\":\"9\",\"replyCount\":0,\"updateText\":\"\",\"updateTime\":\"09-22 10:48\"}");
        this.f93988i.m30338t2("2020年9月问题汇总【每天更新ing】");
    }

    /* renamed from: u9 */
    public final void m101077u9() {
        WebView webViewM4671t = this.f93986g.m4671t();
        C24707a c24707a = new C24707a();
        if (C0264s.m968a(webViewM4671t)) {
            NBSWebLoadInstrument.setWebViewClient(webViewM4671t, c24707a);
        } else {
            webViewM4671t.setWebViewClient(c24707a);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws IOException {
        super.onActivityCreated(savedInstanceState);
        String string = getArguments().getString("content");
        this.f93989j = string;
        if (string == null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getResources().getAssets().open("note.txt")));
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb2.append(line);
                    }
                }
                this.f93989j = sb2.toString();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        m101072q9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_note_detail, container, false);
        this.f93984e = viewInflate;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: p9 */
    public final void m101074p9() {
        C3023f c3023fM4651h = C3023f.m4651h(getActivity(), NoteDetailWebView.class, C3021d.m4600a("javaJs"), C3025h.m4678b(getContext()));
        this.f93986g = c3023fM4651h;
        WebSettings settings = c3023fM4651h.m4671t().getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowFileAccess(true);
        settings.setBlockNetworkImage(false);
        settings.setDomStorageEnabled(true);
        settings.setMixedContentMode(0);
        m101077u9();
        C7988k0 c7988k0 = new C7988k0(this.f93986g.m4671t(), m22178i9());
        this.f93988i = c7988k0;
        c7988k0.m30341u2();
        ((C7997n0) this.f93986g.m4668o()).m30390c(this.f93988i);
        View viewFindViewById = this.f93984e.findViewById(C8207R.id.placeholder_note_view);
        ViewGroup viewGroup = (ViewGroup) this.f93984e.getParent();
        int iIndexOfChild = viewGroup.indexOfChild(viewGroup);
        viewGroup.removeView(viewFindViewById);
        ViewGroup viewGroup2 = (ViewGroup) this.f93986g.m4671t().getParent();
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.f93986g.m4671t());
        }
        viewGroup.addView(this.f93986g.m4671t(), iIndexOfChild);
    }
}
