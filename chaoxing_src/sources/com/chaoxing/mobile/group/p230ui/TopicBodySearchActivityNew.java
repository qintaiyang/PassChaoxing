package com.chaoxing.mobile.group.p230ui;

import am.InterfaceC0165e;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity;
import com.chaoxing.mobile.fanya.C12265d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicBodySearchActivityNew extends SwipeBackSearchForChoiceModelActivity {

    /* renamed from: r */
    public Bundle f54350r;

    /* renamed from: s */
    public TopicBodyFragmentNew f54351s;

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: b5 */
    public InterfaceC0165e mo31736b5() {
        return new TopicBodyFragmentNew();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C12265d.m47318b().m47320c("topicBody");
        C12265d.m47318b().m47320c("topic");
        TopicBodyFragmentNew topicBodyFragmentNew = this.f54351s;
        if (topicBodyFragmentNew != null) {
            if (!topicBodyFragmentNew.hasPrevious()) {
                return;
            }
            Bundle bundle = new Bundle();
            C12265d.m47318b().m47322e("topic", this.f54351s.m59881ad());
            bundle.putBoolean("isUpdate", this.f54351s.m59846Id());
            bundle.putBoolean("isDeleteTopicOnSearch", this.f54351s.m59919vd());
            Intent intent = new Intent();
            intent.putExtra("args", bundle);
            setResult(-1, intent);
        } else {
            super.onBackPressed();
        }
        finish();
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        this.f27060a = 19;
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        bundleExtra.putInt("from", 14);
        getIntent().putExtras(bundleExtra);
        super.onCreate(savedInstanceState);
        this.f54351s = (TopicBodyFragmentNew) mo31736b5();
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
