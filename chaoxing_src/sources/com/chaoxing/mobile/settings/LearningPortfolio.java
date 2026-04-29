package com.chaoxing.mobile.settings;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LearningPortfolio extends WebAppWebViewer {

    /* renamed from: K */
    public ImageView f80955K;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.LearningPortfolio$a */
    public class ViewOnClickListenerC21927a implements View.OnClickListener {
        public ViewOnClickListenerC21927a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            LearningPortfolio.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer, com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        JniLib.m107279cV(LearningPortfolio.class, this, bundle, 104);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer, com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer, com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer
    public void injectViews() {
        super.injectViews();
        this.f86111m.setVisibility(8);
        ImageView imageView = (ImageView) findViewById(C8207R.id.btnDone);
        this.f80955K = imageView;
        imageView.setVisibility(8);
        this.f80955K.setOnClickListener(new ViewOnClickListenerC21927a());
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer, com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer, com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer, com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer, com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer, com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
