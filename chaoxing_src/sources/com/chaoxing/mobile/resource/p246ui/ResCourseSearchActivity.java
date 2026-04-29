package com.chaoxing.mobile.resource.p246ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchActivity;
import com.chaoxing.mobile.resource.SearchMyCourseFragment;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResCourseSearchActivity extends BaseSearchActivity {

    /* renamed from: q */
    public SearchMyCourseFragment f79002q;

    /* renamed from: r */
    public int f79003r;

    /* renamed from: s */
    public int f79004s;

    /* renamed from: t */
    public int f79005t;

    /* renamed from: u */
    public boolean f79006u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.ResCourseSearchActivity$a */
    public class ViewOnClickListenerC21496a implements View.OnClickListener {
        public ViewOnClickListenerC21496a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResCourseSearchActivity.this.m31672h5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        if (this.f79002q == null) {
            this.f79002q = SearchMyCourseFragment.m82926N9();
        }
        Bundle bundle = new Bundle();
        bundle.putInt("from", this.f79003r);
        bundle.putInt("toolBar", this.f79004s);
        bundle.putInt("mode", this.f79005t);
        bundle.putBoolean("filterCourse", this.f79006u);
        this.f79002q.setArguments(bundle);
        return this.f79002q;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(String keyword) {
        SearchMyCourseFragment searchMyCourseFragment = this.f79002q;
        if (searchMyCourseFragment == null || !searchMyCourseFragment.isAdded()) {
            return;
        }
        this.f79002q.m82953W9(keyword);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C26119y.m106911a0(this, this.f26996g);
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        this.f26990a = 28;
        m31673i5(true);
        Intent intent = getIntent();
        if (intent != null) {
            this.f79003r = intent.getIntExtra("from", 0);
            this.f79004s = intent.getIntExtra("toolBar", 1);
            this.f79005t = intent.getIntExtra("mode", 0);
            this.f79006u = intent.getBooleanExtra("filterCourse", false);
        }
        super.onCreate(savedInstanceState);
        this.f26996g.setText(getString(C8207R.string.comment_serarch));
        this.f26996g.setTextColor(Color.parseColor("#999999"));
        this.f26996g.setOnClickListener(new ViewOnClickListenerC21496a());
        this.f26996g.setVisibility(8);
        this.f27002m.m31722u9(true);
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
