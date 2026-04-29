package com.chaoxing.mobile.webapp.p260ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebAppViewerShowSoftKeyActivity extends DefaultFragmentActivity {

    /* renamed from: a */
    public WebViewerParams f86080a;

    /* renamed from: b */
    public WebAppViewerFragment f86081b;

    /* renamed from: c */
    public int f86082c;

    /* renamed from: d */
    public Timer f86083d = new Timer();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerShowSoftKeyActivity$a */
    public class C23336a extends TimerTask {
        public C23336a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            WebAppViewerShowSoftKeyActivity.this.f86082c = 0;
        }
    }

    /* renamed from: T4 */
    public final void m93585T4() {
        int i11 = this.f86082c + 1;
        this.f86082c = i11;
        if (i11 >= 2) {
            C8104e.m30969l().m30975h();
            this.f86082c = 0;
            return;
        }
        C6518a.m23605j(this, C8207R.string.hint_app_exit).m23623s();
        this.f86083d.cancel();
        Timer timer = new Timer();
        this.f86083d = timer;
        timer.schedule(new C23336a(), C23470c.f86893b);
    }

    /* renamed from: U4 */
    public WebAppViewerFragment m93586U4() {
        return WebAppViewerFragment.m93488qa(this.f86080a);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        WebAppViewerFragment webAppViewerFragment = this.f86081b;
        if (webAppViewerFragment != null && webAppViewerFragment.hasPrevious()) {
            this.f86081b.onBackPressed();
        } else if (this.f86080a.getSystemBtnCanBack() == 1) {
            m93585T4();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 20565 && data != null && data.getBooleanExtra("goBack", false)) {
            setResult(-1, data);
            finish();
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_web_app_viewer);
        WebViewerParams webViewerParams = (WebViewerParams) getIntent().getParcelableExtra("webViewerParams");
        this.f86080a = webViewerParams;
        if (webViewerParams == null) {
            String stringExtra = getIntent().getStringExtra("url");
            if (!TextUtils.isEmpty(stringExtra)) {
                String stringExtra2 = getIntent().getStringExtra("extras");
                String stringExtra3 = getIntent().getStringExtra("title");
                WebViewerParams webViewerParams2 = new WebViewerParams();
                this.f86080a = webViewerParams2;
                webViewerParams2.setUrl(stringExtra);
                this.f86080a.setTitle(stringExtra3);
                this.f86080a.setExtras(stringExtra2);
                this.f86080a.setUseClientTool(getIntent().getIntExtra("useClientTool", 0));
            }
        }
        if (this.f86080a != null) {
            this.f86081b = m93586U4();
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.container, this.f86081b).commit();
        }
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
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
}
