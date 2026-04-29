package com.chaoxing.mobile.course.p225ui;

import am.C0164d;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchActivity;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherUnitSearchActivity extends BaseSearchActivity {

    /* renamed from: q */
    public TeacherUnitFragment f40647q;

    /* renamed from: r */
    public Course f40648r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherUnitSearchActivity$a */
    public class ViewOnClickListenerC11852a implements View.OnClickListener {
        public ViewOnClickListenerC11852a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TeacherUnitSearchActivity.this.m31672h5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        if (this.f40647q == null) {
            this.f40647q = new TeacherUnitFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("course", this.f40648r);
            bundle.putInt("from", 1);
            this.f40647q.setArguments(bundle);
        }
        return this.f40647q;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(String keyword) {
        TeacherUnitFragment teacherUnitFragment = this.f40647q;
        if (teacherUnitFragment == null || !teacherUnitFragment.isAdded()) {
            return;
        }
        this.f40647q.m45684N8(keyword);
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
        m31673i5(false);
        Intent intent = getIntent();
        this.f26990a = intent.getIntExtra(C0164d.f693a, 31);
        this.f40648r = (Course) intent.getParcelableExtra("course");
        super.onCreate(savedInstanceState);
        this.f26994e.setHint(getString(C8207R.string.search_clazz));
        this.f26994e.setTextColor(Color.parseColor("#999999"));
        this.f26996g.setOnClickListener(new ViewOnClickListenerC11852a());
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
