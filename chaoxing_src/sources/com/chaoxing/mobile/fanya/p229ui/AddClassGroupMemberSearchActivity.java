package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchActivity;
import com.chaoxing.mobile.fanya.model.ClassManageStudent;
import com.fanzhou.C25727R;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AddClassGroupMemberSearchActivity extends BaseSearchActivity {

    /* renamed from: q */
    public ClassManageChooseAndEditStudentFragment f42363q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.AddClassGroupMemberSearchActivity$a */
    public class ViewOnClickListenerC12316a implements View.OnClickListener {
        public ViewOnClickListenerC12316a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (AddClassGroupMemberSearchActivity.this.f42363q != null && AddClassGroupMemberSearchActivity.this.f42363q.isAdded()) {
                AddClassGroupMemberSearchActivity.this.f42363q.m48033Fa();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(AddClassGroupMemberSearchActivity.class, this, savedInstanceState, 27);
    }

    /* renamed from: q5 */
    public static void m47624q5(Activity activity, Bundle bundle, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) AddClassGroupMemberSearchActivity.class);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(String keyword) {
        this.f42363q.m48034W9(keyword);
        m47625s5(new ArrayList());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f42363q.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        Bundle extras = getIntent().getExtras();
        if (this.f42363q == null) {
            this.f42363q = ClassManageChooseAndEditStudentFragment.m48029ya(extras);
        }
        return this.f42363q;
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

    /* renamed from: s5 */
    public void m47625s5(List<ClassManageStudent> list) {
        if (list.size() > 0) {
            this.f26995f.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
            this.f26995f.setText(getResources().getString(C8207R.string.f26861ok) + "(" + list.size() + ")");
            this.f26995f.setOnClickListener(new ViewOnClickListenerC12316a());
            return;
        }
        this.f26995f.setText(getResources().getString(C8207R.string.f26861ok));
        this.f26995f.setTextColor(getResources().getColor(C25727R.color.color_999999));
        this.f26995f.setOnClickListener(null);
    }
}
