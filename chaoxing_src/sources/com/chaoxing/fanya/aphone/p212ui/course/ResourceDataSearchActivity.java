package com.chaoxing.fanya.aphone.p212ui.course;

import am.C0164d;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseDataFragment;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchActivity;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ResourceDataSearchActivity extends BaseSearchActivity {

    /* renamed from: q */
    public StudentCourseDataFragment f22564q;

    /* renamed from: r */
    public TeacherCourseDataFragment f22565r;

    /* renamed from: s */
    public CourseArgs f22566s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.ResourceDataSearchActivity$a */
    public class ViewOnClickListenerC7118a implements View.OnClickListener {
        public ViewOnClickListenerC7118a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResourceDataSearchActivity.this.f22565r != null) {
                ResourceDataSearchActivity.this.f22565r.m27046pb();
            } else {
                ResourceDataSearchActivity.this.setResult(0);
                ResourceDataSearchActivity.this.finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.ResourceDataSearchActivity$b */
    public class C7119b implements TeacherCourseDataFragment.InterfaceC7280h0 {
        public C7119b() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseDataFragment.InterfaceC7280h0
        /* renamed from: a */
        public void mo26331a(List<Resource> selectedList) {
            int size = selectedList.size();
            if (size < 1) {
                ResourceDataSearchActivity.this.f26995f.setEnabled(false);
                ResourceDataSearchActivity.this.f26995f.setText(ResourceDataSearchActivity.this.getString(C8207R.string.comment_done));
                ResourceDataSearchActivity.this.f26995f.setTextColor(Color.parseColor("#999999"));
                return;
            }
            ResourceDataSearchActivity.this.f26995f.setEnabled(true);
            ResourceDataSearchActivity.this.f26995f.setText(ResourceDataSearchActivity.this.getString(C8207R.string.comment_done) + "(" + size + ")");
            ResourceDataSearchActivity.this.f26995f.setTextColor(Color.parseColor(WheelView.f45509w));
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        if (this.f22566s.isTeacher()) {
            if (this.f22565r == null) {
                this.f22566s.setSearchKey("");
                this.f22566s.setmNextPage(1);
                this.f22566s.setSearch(true);
                this.f22566s.setShowToolBar(false);
                this.f22566s.setShowSearchBar(false);
                this.f22566s.setShowQuoteButton(false);
                TeacherCourseDataFragment teacherCourseDataFragmentM26952La = TeacherCourseDataFragment.m26952La(this.f22566s);
                this.f22565r = teacherCourseDataFragmentM26952La;
                teacherCourseDataFragmentM26952La.m27039ib(true);
            }
            this.f22565r.m27038hb(new C7119b());
        } else if (this.f22564q == null) {
            this.f22564q = StudentCourseDataFragment.m26537R9(this.f22566s.getCourseId(), this.f22566s.getClazzId(), this.f22566s.getRootId(), "", 1, this.f22566s.getPersonId(), this.f22566s.getClazzState(), this.f22566s.getMicroTopicId());
        }
        return this.f22566s.isTeacher() ? this.f22565r : this.f22564q;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(String keyword) {
        if (!this.f22566s.isTeacher()) {
            StudentCourseDataFragment studentCourseDataFragment = this.f22564q;
            if (studentCourseDataFragment == null || !studentCourseDataFragment.isAdded()) {
                return;
            }
            this.f22564q.m26570ba(this.f22566s.getRootId(), this.f22566s.getCourseId(), keyword, this.f22566s.getClazzId(), this.f22566s.getPersonId());
            return;
        }
        TeacherCourseDataFragment teacherCourseDataFragment = this.f22565r;
        if (teacherCourseDataFragment == null || !teacherCourseDataFragment.isAdded()) {
            return;
        }
        this.f22565r.m27033d4(this.f22566s.getTitle());
        this.f22565r.m27032cb(this.f22566s.getCourseId(), keyword, this.f22566s.getRootId());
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
        Intent intent = getIntent();
        this.f22566s = (CourseArgs) intent.getParcelableExtra("courseArgs");
        this.f26990a = intent.getIntExtra(C0164d.f693a, 30);
        m31673i5(false);
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(false);
        this.f26995f.setText(getString(C8207R.string.sure));
        this.f26995f.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f26995f.setOnClickListener(new ViewOnClickListenerC7118a());
        if (this.f22566s.getSelectMode() == 36865) {
            this.f26995f.setVisibility(0);
        } else {
            this.f26995f.setVisibility(8);
        }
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
