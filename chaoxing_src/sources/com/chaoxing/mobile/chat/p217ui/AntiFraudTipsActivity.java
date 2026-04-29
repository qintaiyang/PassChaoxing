package com.chaoxing.mobile.chat.p217ui;

import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.activity.C0264s;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.login.C16764l;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.fanzhou.p295ui.ScrollWebView;
import com.fanzhou.p295ui.WebClient;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import kw.C37267a;
import kw.C37268b;
import p664iw.C34976l;
import p664iw.C34977m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AntiFraudTipsActivity extends BaseActivity2 implements View.OnClickListener {

    /* renamed from: c */
    public CToolbar f29679c;

    /* renamed from: d */
    public ScrollWebView f29680d;

    /* renamed from: e */
    public Button f29681e;

    /* renamed from: f */
    public WebClient f29682f;

    /* renamed from: g */
    public WebViewerParams f29683g;

    /* renamed from: h */
    public C16764l f29684h;

    /* renamed from: i */
    public int f29685i = 15;

    /* renamed from: j */
    public C16764l.b f29686j = new C8827b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.AntiFraudTipsActivity$a */
    public class RunnableC8826a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8826a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AntiFraudTipsActivity.this.f29684h.m64980h(AntiFraudTipsActivity.this.f29685i, 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.AntiFraudTipsActivity$b */
    public class C8827b implements C16764l.b {
        public C8827b() {
        }

        @Override // com.chaoxing.mobile.login.C16764l.b
        /* renamed from: a */
        public void mo34458a(int time) {
            AntiFraudTipsActivity.this.f29681e.setText(String.format(AntiFraudTipsActivity.this.getString(C8207R.string.message_antifraud_button_time), Integer.valueOf(time)));
        }

        @Override // com.chaoxing.mobile.login.C16764l.b
        /* renamed from: b */
        public void mo34459b() {
            AntiFraudTipsActivity.this.m34456f5(false);
        }

        @Override // com.chaoxing.mobile.login.C16764l.b
        /* renamed from: c */
        public void mo34460c() {
            AntiFraudTipsActivity.this.m34456f5(true);
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f29679c = cToolbar;
        cToolbar.setTitle(C8207R.string.message_dialog_fraud_title);
        this.f29679c.getLeftAction().setVisibility(8);
        this.f29680d = (ScrollWebView) findViewById(C8207R.id.webView);
        Button button = (Button) findViewById(C8207R.id.btn_read);
        this.f29681e = button;
        button.setOnClickListener(this);
    }

    /* renamed from: f5 */
    public final void m34456f5(boolean isClickable) {
        if (!isClickable) {
            this.f29681e.setEnabled(false);
            this.f29681e.setClickable(false);
            this.f29681e.setBackgroundResource(C8207R.drawable.cloud_file_ziping);
        } else {
            this.f29681e.setText(C8207R.string.message_antifraud_button);
            this.f29681e.setEnabled(true);
            this.f29681e.setClickable(true);
            this.f29681e.setBackgroundResource(C8207R.drawable.cloud_file_btn_down);
        }
    }

    /* renamed from: g5 */
    public void m34457g5() {
        this.f29682f = WebClient.m106517N(this.f29680d).setWebAppSettings(new C37267a()).setWebViewClient(new C34977m()).setWebChromeClient(new C34976l(this)).setWebDownloadListener(new C37268b(this)).create();
    }

    private void initData() {
        m34457g5();
        ScrollWebView scrollWebView = this.f29680d;
        if (scrollWebView != null) {
            if (!C0264s.m968a(scrollWebView)) {
                scrollWebView.loadUrl("https://www.baidu.com");
            } else {
                NBSWebLoadInstrument.loadUrl((View) scrollWebView, "https://www.baidu.com");
            }
        }
        this.f29681e.setText(String.format(getString(C8207R.string.message_antifraud_button_time), 15));
        m34456f5(false);
        new Handler().postDelayed(new RunnableC8826a(), 1000L);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f29681e) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_antifraud_tips);
        initView();
        C16764l c16764l = new C16764l();
        this.f29684h = c16764l;
        c16764l.m64979g(this.f29686j);
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
