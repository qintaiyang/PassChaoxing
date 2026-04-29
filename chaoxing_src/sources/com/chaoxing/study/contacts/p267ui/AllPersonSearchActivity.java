package com.chaoxing.study.contacts.p267ui;

import am.InterfaceC0165e;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.contacts.C24133R;
import com.fanzhou.C25727R;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AllPersonSearchActivity extends SwipeBackSearchForChoiceModelActivity {
    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(AllPersonSearchActivity.class, this, savedInstanceState, 141);
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: e5 */
    public void mo31738e5(String keyword) {
        InterfaceC0165e interfaceC0165e = this.f27071l;
        if (interfaceC0165e != null) {
            interfaceC0165e.mo925N8(keyword.trim());
        }
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: X4 */
    public String mo31735X4() {
        if (getIntent().getIntExtra(C10883e.f36843a, 0) == C10883e.f36825I) {
            return getString(C25727R.string.chaoxing_finding);
        }
        return getString(C24133R.string.chaoxing_finding_hint);
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: b5 */
    public InterfaceC0165e mo31736b5() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        SearchPersonFragment searchPersonFragment = new SearchPersonFragment();
        searchPersonFragment.setArguments(extras);
        return searchPersonFragment;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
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
