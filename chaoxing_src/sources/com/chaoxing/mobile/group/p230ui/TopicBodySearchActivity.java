package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchActivity;
import com.chaoxing.mobile.fanya.C12265d;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicBodySearchActivity extends BaseSearchActivity {

    /* renamed from: q */
    public Bundle f54348q;

    /* renamed from: r */
    public TopicBodyFragment f54349r;

    @Override // com.chaoxing.mobile.app.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(TopicBodySearchActivity.class, this, savedInstanceState, 43);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        if (this.f54349r == null) {
            this.f54348q.putInt("from", 14);
            this.f54349r = TopicBodyFragment.m59441sd(this.f54348q);
        }
        return this.f54349r;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(String keyword) {
        TopicBodyFragment topicBodyFragment = this.f54349r;
        if (topicBodyFragment == null || !topicBodyFragment.isAdded()) {
            return;
        }
        this.f54349r.m59528fd(keyword);
    }

    /* renamed from: n5 */
    public void m59976n5(String kw2) {
        this.f54348q.putInt("from", 14);
        this.f54348q.putString("searchContent", kw2);
        this.f54349r = TopicBodyFragment.m59441sd(this.f54348q);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fragment_search, this.f54349r).addToBackStack(getClass().getName()).commitAllowingStateLoss();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C12265d.m47318b().m47320c("topicBody");
        C12265d.m47318b().m47320c("topic");
        TopicBodyFragment topicBodyFragment = this.f54349r;
        if (topicBodyFragment != null) {
            if (!topicBodyFragment.hasPrevious()) {
                return;
            }
            Bundle bundle = new Bundle();
            C12265d.m47318b().m47322e("topic", this.f54349r.m59561wc());
            bundle.putBoolean("isUpdate", this.f54349r.m59512Yc());
            bundle.putBoolean("isDeleteTopicOnSearch", this.f54349r.m59488Mc());
            Intent intent = new Intent();
            intent.putExtra("args", bundle);
            setResult(-1, intent);
        } else {
            super.onBackPressed();
        }
        finish();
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
