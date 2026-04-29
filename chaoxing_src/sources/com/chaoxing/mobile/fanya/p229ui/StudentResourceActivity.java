package com.chaoxing.mobile.fanya.p229ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseDataFragment;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.app.swipeback.InterfaceC8122d;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class StudentResourceActivity extends BaseActivity {

    /* renamed from: a */
    public StudentCourseDataFragment f44604a;

    /* renamed from: b */
    public int f44605b;

    /* renamed from: c */
    public String f44606c;

    /* renamed from: d */
    public String f44607d;

    /* renamed from: e */
    public String f44608e;

    /* renamed from: f */
    public String f44609f;

    /* renamed from: g */
    public String f44610g;

    /* renamed from: h */
    public String f44611h;

    /* renamed from: i */
    public int f44612i;

    /* renamed from: j */
    public InterfaceC8122d f44613j = new C12986b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.StudentResourceActivity$a */
    public class C12985a implements CToolbar.InterfaceC8173c {
        public C12985a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == toolbar.getLeftAction()) {
                StudentResourceActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.StudentResourceActivity$b */
    public class C12986b implements InterfaceC8122d {
        @Override // com.chaoxing.library.app.swipeback.InterfaceC8122d
        /* renamed from: S1 */
        public boolean mo31115S1() {
            return false;
        }

        public C12986b() {
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        cToolbar.setOnActionClickListener(new C12985a());
        cToolbar.getLeftAction().setContentDescription(getString(C8207R.string.accessibility_back_content_description));
        cToolbar.getTitleView().setText(getResources().getString(C8207R.string.course_teacher_resource));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_common_title_fragment);
        C8121c.m31110c(this).m31127l(this.f44613j);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f44605b = extras.getInt("pageIndex", 1);
            this.f44606c = extras.getString("courseId");
            this.f44607d = extras.getString("searchKey");
            this.f44608e = extras.getString("pageIndex");
            this.f44609f = extras.getString("clazzId");
            this.f44610g = extras.getString("personId");
            this.f44612i = extras.getInt("clazzState");
            this.f44611h = extras.getString("belongschoolid");
        }
        this.f44604a = StudentCourseDataFragment.m26537R9(this.f44606c, this.f44609f, this.f44608e, this.f44607d, this.f44605b, this.f44610g, this.f44612i, this.f44611h);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.flContainer, this.f44604a).commit();
        initView();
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
