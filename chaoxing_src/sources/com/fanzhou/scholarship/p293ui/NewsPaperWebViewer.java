package com.fanzhou.scholarship.p293ui;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.p295ui.AbstractC26089e;
import com.fanzhou.p295ui.WebViewer;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32306b;
import cw.C32307c;
import p010a9.C0112b;
import p1161zl.C41948a;
import p556ew.C32910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class NewsPaperWebViewer extends WebViewer implements View.OnClickListener {

    /* renamed from: j */
    public TextView f99406j;

    /* renamed from: k */
    public String f99407k;

    /* renamed from: l */
    public ImageView f99408l;

    /* renamed from: m */
    public ImageView f99409m;

    /* renamed from: n */
    public String f99410n;

    /* renamed from: o */
    public String f99411o;

    /* renamed from: q */
    public C32307c f99413q;

    /* renamed from: r */
    public C25964c f99414r;

    /* renamed from: p */
    public boolean f99412p = false;

    /* renamed from: s */
    public AbstractC26089e f99415s = new C25963b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.NewsPaperWebViewer$a */
    public class ViewOnClickListenerC25962a implements View.OnClickListener {
        public ViewOnClickListenerC25962a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NewsPaperWebViewer.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.NewsPaperWebViewer$b */
    public class C25963b extends AbstractC26089e {
        @Override // com.fanzhou.p295ui.AbstractC26089e
        public boolean onOverridUrlLoading(WebView webView, String url) {
            return false;
        }

        public C25963b() {
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onPageFinished(WebView view, String url) {
            NewsPaperWebViewer.this.f99408l.setEnabled(true);
            NewsPaperWebViewer.this.f99409m.setEnabled(true);
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            if (!C0112b.m563d() && !C0112b.m561b()) {
                handler.cancel();
            } else {
                handler.proceed();
            }
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.NewsPaperWebViewer$c */
    public class C25964c extends MyAsyncTask<String, Void, SearchResultInfo> {
        public C25964c() {
        }

        public /* synthetic */ C25964c(NewsPaperWebViewer newsPaperWebViewer, ViewOnClickListenerC25962a viewOnClickListenerC25962a) {
            this();
        }

        @Override // com.fanzhou.task.MyAsyncTask
        /* renamed from: p */
        public void mo888p() {
            NewsPaperWebViewer.this.f100178d.m106528K();
        }

        @Override // com.fanzhou.task.MyAsyncTask
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public void mo887o(SearchResultInfo result) {
            if (result != null) {
                NewsPaperWebViewer.this.f100176b = result.getReaderUrl();
                NewsPaperWebViewer.this.f99411o = result.getUrl();
                NewsPaperWebViewer.this.f99407k = result.getTitle();
                NewsPaperWebViewer.this.f99406j.setText(NewsPaperWebViewer.this.f99407k);
                NewsPaperWebViewer newsPaperWebViewer = NewsPaperWebViewer.this;
                newsPaperWebViewer.loadUrl(newsPaperWebViewer.f100176b);
            }
        }

        @Override // com.fanzhou.task.MyAsyncTask
        /* renamed from: e */
        public /* bridge */ /* synthetic */ SearchResultInfo mo886e(String[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            SearchResultInfo searchResultInfoM106045u = m106045u(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return searchResultInfoM106045u;
        }

        /* renamed from: u */
        public SearchResultInfo m106045u(String... params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = params[0];
            if (str != null) {
                SearchResultInfo searchResultInfoM133794K = C32910b.m133794K(C26107m.m106675h(str));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return searchResultInfoM133794K;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* renamed from: q5 */
    private RssFavoriteInfo m106043q5() {
        RssFavoriteInfo rssFavoriteInfo = new RssFavoriteInfo();
        rssFavoriteInfo.setNewsId(this.f99410n);
        rssFavoriteInfo.setTitle(this.f99407k);
        rssFavoriteInfo.setDetailUrl(this.f99411o);
        rssFavoriteInfo.setCover(this.f100176b);
        rssFavoriteInfo.setResourceType(13);
        rssFavoriteInfo.setInsertTime((int) System.currentTimeMillis());
        rssFavoriteInfo.setAuthor(getIntent().getStringExtra("from"));
        return rssFavoriteInfo;
    }

    /* renamed from: s5 */
    private void m106044s5(boolean favorite) {
        if (favorite) {
            this.f99412p = true;
            this.f99408l.setImageResource(C25727R.drawable.rss_collected);
            C6518a.m23606k(getApplicationContext(), getApplicationContext().getString(C25727R.string.message_add_to_favorite)).m23623s();
        } else {
            this.f99412p = false;
            this.f99408l.setImageResource(C25727R.drawable.rss_uncollected);
            C6518a.m23606k(getApplicationContext(), getApplicationContext().getString(C25727R.string.message_remove_from_favorite)).m23623s();
        }
    }

    @Override // com.fanzhou.p295ui.WebViewer
    /* renamed from: U4 */
    public void mo65942U4() {
        if (this.f100178d.m106532b()) {
            this.f100178d.m106543m();
        }
    }

    @Override // com.fanzhou.p295ui.WebViewer
    /* renamed from: W4 */
    public void mo65943W4() {
        setContentView(C25727R.layout.newspaper_webview);
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f100178d.m106532b()) {
            this.f100178d.m106543m();
        } else {
            finish();
        }
    }

    @Override // com.fanzhou.p295ui.WebViewer, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.fanzhou.p295ui.WebViewer
    public void injectViews() {
        super.injectViews();
        findViewById(C25727R.id.tv_left).setOnClickListener(new ViewOnClickListenerC25962a());
        this.f99406j = (TextView) findViewById(C25727R.id.tvTitle);
        if (C32306b.f124755a) {
            findViewById(C25727R.id.footer).setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(C25727R.id.rss_read_collect);
        this.f99408l = imageView;
        imageView.setEnabled(false);
        ImageView imageView2 = (ImageView) findViewById(C25727R.id.rss_read_share);
        this.f99409m = imageView2;
        imageView2.setEnabled(false);
        findViewById(C25727R.id.btnDone).setVisibility(8);
        findViewById(C25727R.id.rss_read_text).setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.rss_read_collect) {
            if (this.f99412p) {
                this.f99413q.m131661d(m106043q5());
                m106044s5(false);
            } else if (!C6782k.m24737l(this.f100176b)) {
                this.f99413q.m131658a(m106043q5());
                m106044s5(true);
            } else {
                C6518a.m23606k(getApplicationContext(), "内容为空，暂不支持收藏").m23623s();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f99407k = getIntent().getStringExtra("title");
        this.f99410n = getIntent().getStringExtra(C41948a.c.f152355i);
        this.f99411o = getIntent().getStringExtra("durl");
        this.f99406j.setText(this.f99407k);
        this.f100178d.m106525H(this.f99415s);
        this.f99408l.setOnClickListener(this);
        this.f99409m.setOnClickListener(this);
        C32307c c32307cM131657h = C32307c.m131657h();
        this.f99413q = c32307cM131657h;
        if (c32307cM131657h.m131670n(this.f99410n)) {
            this.f99412p = true;
            this.f99408l.setImageResource(C25727R.drawable.rss_collected);
        } else {
            this.f99412p = false;
            this.f99408l.setImageResource(C25727R.drawable.rss_uncollected);
        }
        String stringExtra = getIntent().getStringExtra("jsonurl");
        if (stringExtra != null) {
            C25964c c25964c = this.f99414r;
            if (c25964c != null && !c25964c.m106461l()) {
                this.f99414r.m106455d(true);
            }
            C25964c c25964c2 = new C25964c(this, null);
            this.f99414r = c25964c2;
            c25964c2.m106456f(stringExtra);
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.fanzhou.p295ui.WebViewer, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.fanzhou.p295ui.WebViewer, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
