package com.chaoxing.mobile.conferencesw;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencesw.bean.CloudDiskScreenFile;
import com.chaoxing.mobile.course.screenRecorder.C11621e;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.p295ui.WebClient;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p514df.C32570q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetingFeedBackWebViewActivity extends WebAppViewerActivity {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.MeetingFeedBackWebViewActivity$a */
    public class C11180a implements WebAppViewerFragment.OnLoadUrlListener {
        public C11180a() {
        }

        @Override // com.chaoxing.mobile.webapp.ui.WebAppViewerFragment.OnLoadUrlListener
        public void onLoadFinish() {
            WebClient webClientM93460u5 = MeetingFeedBackWebViewActivity.this.m93460u5();
            CloudDiskScreenFile cloudDiskScreenFileM41848D4 = LessonOnlineManager.m41732W3(MeetingFeedBackWebViewActivity.this.getApplicationContext()).m41848D4();
            CloudDiskFile1 cloudDiskFile1M41821A3 = LessonOnlineManager.m41732W3(MeetingFeedBackWebViewActivity.this.getApplicationContext()).m41821A3();
            if ((cloudDiskScreenFileM41848D4 != null || cloudDiskFile1M41821A3 != null) && webClientM93460u5 != null) {
                JSONObject jSONObject = new JSONObject();
                if (cloudDiskScreenFileM41848D4 != null) {
                    try {
                        jSONObject.put("screenrecord", new JSONObject(C41243d.m166798a().m107913D(cloudDiskScreenFileM41848D4)));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                if (cloudDiskFile1M41821A3 != null) {
                    jSONObject.put("audiodump", new JSONObject(C41243d.m166798a().m107913D(cloudDiskFile1M41821A3)));
                }
                webClientM93460u5.m106555y("CLIENT_CLOUD_KETANG_RESULT", jSONObject.toString());
            }
            LessonOnlineManager.m41732W3(MeetingFeedBackWebViewActivity.this.getApplicationContext()).m41924M8(null);
            LessonOnlineManager.m41732W3(MeetingFeedBackWebViewActivity.this.getApplicationContext()).m41844C8(null);
        }
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(MeetingFeedBackWebViewActivity.class, this, savedInstanceState, 24);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("needEventOnFinish", false)) {
            EventBus.getDefault().post(new C32570q());
        }
        super.onBackPressed();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        WebClient webClientM93460u5;
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        if (C11621e.m44782z().m44812y() == C10883e.f36872o0 && (webClientM93460u5 = m93460u5()) != null && C11621e.m44782z().m44812y() == C10883e.f36872o0) {
            C11621e.m44782z().m44797O(webClientM93460u5);
        }
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
