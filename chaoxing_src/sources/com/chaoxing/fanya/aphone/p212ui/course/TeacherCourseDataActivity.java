package com.chaoxing.fanya.aphone.p212ui.course;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TeacherCourseDataActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f23043a = "courseId";

    /* renamed from: b */
    public static final String f23044b = "courseName";

    /* renamed from: c */
    public static final String f23045c = "mappingCourse";

    /* renamed from: d */
    public static final String f23046d = "person_id";

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.teacher_course_data);
        CourseArgs courseArgs = (CourseArgs) getIntent().getParcelableExtra("courseArgs");
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        TeacherCourseDataFragment teacherCourseDataFragment = new TeacherCourseDataFragment();
        Bundle bundle = new Bundle();
        courseArgs.setTitle(null);
        courseArgs.setmNextPage(1);
        courseArgs.setSearchKey("");
        courseArgs.setSearch(false);
        courseArgs.setRootId("");
        courseArgs.setShowToolBar(true);
        courseArgs.setShowSearchBar(true);
        courseArgs.setShowQuoteButton(false);
        bundle.putParcelable("courseArgs", courseArgs);
        teacherCourseDataFragment.setArguments(bundle);
        supportFragmentManager.beginTransaction().replace(C8207R.id.container, teacherCourseDataFragment).commit();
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
