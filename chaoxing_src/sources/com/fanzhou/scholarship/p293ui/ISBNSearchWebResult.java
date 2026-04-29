package com.fanzhou.scholarship.p293ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebViewer;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ISBNSearchWebResult extends WebViewer {

    /* renamed from: j */
    public TextView f99238j;

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(ISBNSearchWebResult.class, this, savedInstanceState, Integer.valueOf(InterfaceC32369r.f125175V0));
    }

    @Override // com.fanzhou.p295ui.WebViewer
    /* renamed from: U4 */
    public void mo65942U4() {
        if (this.f100178d.m106532b()) {
            this.f100178d.m106543m();
        } else {
            finish();
        }
    }

    @Override // com.fanzhou.p295ui.WebViewer
    /* renamed from: W4 */
    public void mo65943W4() {
        setContentView(C25727R.layout.newspaper_webview);
    }

    @Override // com.fanzhou.p295ui.WebViewer
    public void injectViews() {
        this.f99238j = (TextView) findViewById(C25727R.id.tvTitle);
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f100178d.m106532b()) {
            this.f100178d.m106543m();
        } else {
            super.mo65942U4();
        }
    }

    @Override // com.fanzhou.p295ui.WebViewer
    /* renamed from: T4 */
    public void mo65941T4() {
        String stringExtra = getIntent().getStringExtra("gcUrl");
        this.f100176b = stringExtra;
        loadUrl(stringExtra);
    }

    @Override // com.fanzhou.p295ui.WebViewer, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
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
