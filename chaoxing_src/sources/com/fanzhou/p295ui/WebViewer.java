package com.fanzhou.p295ui;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.DefaultFragmentActivity;
import com.fanzhou.C25727R;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import kw.C37267a;
import kw.C37268b;
import p664iw.C34976l;
import p664iw.C34977m;
import p664iw.ViewOnTouchListenerC34983s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class WebViewer extends DefaultFragmentActivity {

    /* renamed from: f */
    public static final int f100171f = 1026561;

    /* renamed from: g */
    public static final int f100172g = 12;

    /* renamed from: h */
    public static final int f100173h = 1;

    /* renamed from: i */
    public static final int f100174i = 2;

    /* renamed from: b */
    public String f100176b;

    /* renamed from: c */
    public GestureDetector f100177c;

    /* renamed from: d */
    public WebClient f100178d;

    /* renamed from: a */
    public final String f100175a = WebViewer.class.getSimpleName();

    /* renamed from: e */
    public Handler f100179e = new HandlerC26083a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.ui.WebViewer$a */
    public class HandlerC26083a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC26083a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    WebViewer.this.f100178d.m106535e((String) msg.obj);
                }
            } else {
                WebViewer.this.f100178d.loadUrl((String) msg.obj);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.ui.WebViewer$b */
    public class C26084b extends GestureDetectorOnGestureListenerC26105k {
        public C26084b(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            WebViewer.this.finish();
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(WebViewer.class, this, savedInstanceState, 60);
    }

    /* renamed from: Q4 */
    public void m106557Q4(String jsCode) {
        this.f100179e.obtainMessage(2, jsCode).sendToTarget();
    }

    /* renamed from: U4 */
    public void mo65942U4() {
        if (this.f100178d.m106532b()) {
            this.f100178d.m106543m();
        } else {
            finish();
        }
    }

    /* renamed from: W4 */
    public void mo65943W4() {
        setContentView(C25727R.layout.webviewer);
    }

    /* renamed from: X4 */
    public void mo93609X4() {
        this.f100177c = new GestureDetector(this, new C26084b(this));
    }

    /* renamed from: a5 */
    public void mo93610a5() {
        this.f100178d = WebClient.m106517N((WebView) findViewById(C25727R.id.web_view_fragment_web_view)).setWebAppSettings(new C37267a()).setWebViewClient(new C34977m()).setWebChromeClient(new C34976l(this)).setWebDownloadListener(new C37268b(this)).create();
        View viewFindViewById = findViewById(C25727R.id.webviewer);
        WebClient webClient = this.f100178d;
        webClient.m106526I(new ViewOnTouchListenerC34983s(viewFindViewById, webClient));
    }

    public void loadUrl(String url) {
        this.f100179e.obtainMessage(1, url).sendToTarget();
    }

    /* renamed from: T4 */
    public void mo65941T4() {
        String stringExtra = getIntent().getStringExtra("url");
        this.f100176b = stringExtra;
        loadUrl(stringExtra);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        if (this.f100177c.onTouchEvent(ev2)) {
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        mo65942U4();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C6335d.m22919d().mo22909i(this.f100175a, "onDestroy");
        super.onDestroy();
        this.f100178d.m106534d();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        C6335d.m22919d().mo22909i(this.f100175a, "onResume");
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    public void injectViews() {
    }
}
