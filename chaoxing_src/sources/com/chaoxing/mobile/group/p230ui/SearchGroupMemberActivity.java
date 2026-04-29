package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.search.p249ui.BaseSearchActivity;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SearchGroupMemberActivity extends BaseSearchActivity {

    /* renamed from: o */
    public Group f53611o;

    /* renamed from: p */
    public GroupMemberFragment f53612p;

    /* renamed from: q */
    public int f53613q;

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(SearchGroupMemberActivity.class, this, savedInstanceState, 42);
    }

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        if (this.f53612p != null && this.f53613q == 44030) {
            Intent intent = new Intent();
            intent.putExtra("request_result_code", this.f53613q);
            Bundle bundle = new Bundle();
            bundle.putSerializable("delMembers", this.f53612p.f51913A);
            bundle.putSerializable("setAdminMembers", this.f53612p.f51914B);
            intent.putExtra("args", bundle);
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity
    /* renamed from: n5 */
    public void mo37420n5(String kw2) {
        Bundle bundle = new Bundle();
        bundle.putInt("intent_from", this.f53613q);
        bundle.putString("searchContent", kw2);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f53611o);
        this.f53612p = GroupMemberFragment.m57702Z9(bundle);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fragment_search, this.f53612p).addToBackStack(getClass().getName()).commitAllowingStateLoss();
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
