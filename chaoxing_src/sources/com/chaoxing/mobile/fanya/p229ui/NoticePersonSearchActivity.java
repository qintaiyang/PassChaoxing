package com.chaoxing.mobile.fanya.p229ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchActivity;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NoticePersonSearchActivity extends BaseSearchActivity {

    /* renamed from: q */
    public HomeworkStudentsFragment f44348q;

    /* renamed from: r */
    public String f44349r;

    /* renamed from: s */
    public String f44350s;

    /* renamed from: t */
    public boolean f44351t;

    /* renamed from: u */
    public int f44352u;

    /* renamed from: x */
    public String f44355x;

    /* renamed from: v */
    public ArrayList<ContactPersonInfo> f44353v = new ArrayList<>();

    /* renamed from: w */
    public ArrayList<Clazz> f44354w = new ArrayList<>();

    /* renamed from: y */
    public View.OnClickListener f44356y = new ViewOnClickListenerC12926a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.NoticePersonSearchActivity$a */
    public class ViewOnClickListenerC12926a implements View.OnClickListener {
        public ViewOnClickListenerC12926a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(NoticePersonSearchActivity.this.f26996g)) {
                NoticePersonSearchActivity.this.f44348q.m49788V9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(NoticePersonSearchActivity.class, this, savedInstanceState, 31);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        if (this.f44348q == null) {
            this.f44348q = new HomeworkStudentsFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putString("clazzid", this.f44350s);
        bundle.putString("courseid", this.f44349r);
        if (this.f44355x.equals("contrast")) {
            bundle.putBoolean("choiceMode", false);
        } else {
            bundle.putBoolean("choiceMode", true);
        }
        bundle.putInt("from", this.f44352u);
        bundle.putParcelableArrayList("selectedItems", this.f44353v);
        bundle.putSerializable("selectedClazzItems", this.f44354w);
        this.f44348q.setArguments(bundle);
        return this.f44348q;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(String keyword) {
        HomeworkStudentsFragment homeworkStudentsFragment = this.f44348q;
        if (homeworkStudentsFragment == null || !homeworkStudentsFragment.isAdded()) {
            return;
        }
        this.f44348q.m49789e1(keyword);
    }

    /* renamed from: s5 */
    public void m49929s5() {
        if (this.f44351t && this.f44352u == 1) {
            this.f26996g.setVisibility(0);
            HomeworkStudentsFragment homeworkStudentsFragment = this.f44348q;
            if (homeworkStudentsFragment == null || homeworkStudentsFragment.m49781L9().isEmpty()) {
                this.f26996g.setText(C7649b.f24733I);
                this.f26996g.setTextColor(getResources().getColor(C8207R.color.normal_gray));
            } else {
                this.f26996g.setText("确定(" + this.f44348q.m49781L9().size() + ")");
                this.f26996g.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            }
            this.f26996g.setOnClickListener(this.f44356y);
        }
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
