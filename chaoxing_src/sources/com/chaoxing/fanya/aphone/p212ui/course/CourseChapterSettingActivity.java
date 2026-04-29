package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.persistence.C11590m0;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.Result;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.HashMap;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseChapterSettingActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f22177a;

    /* renamed from: b */
    public SwitchButton f22178b;

    /* renamed from: c */
    public View f22179c;

    /* renamed from: d */
    public Course f22180d;

    /* renamed from: e */
    public boolean f22181e = false;

    /* renamed from: f */
    public CToolbar.InterfaceC8173c f22182f = new C7019d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseChapterSettingActivity$a */
    public class C7016a implements Observer<C32518b<Result>> {
        public C7016a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseChapterSettingActivity.this.f22179c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseChapterSettingActivity.this.f22179c.setVisibility(8);
                CourseChapterSettingActivity.this.m26024a5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CourseChapterSettingActivity.this.f22179c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseChapterSettingActivity$b */
    public class C7017b implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ boolean f22184a;

        public C7017b(final boolean val$isHiddenVal) {
            this.f22184a = val$isHiddenVal;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseChapterSettingActivity.this.m26025b5(this.f22184a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseChapterSettingActivity$c */
    public class C7018c implements CompoundButton.OnCheckedChangeListener {
        public C7018c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseChapterSettingActivity.this.m26025b5(!isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseChapterSettingActivity$d */
    public class C7019d implements CToolbar.InterfaceC8173c {
        public C7019d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CourseChapterSettingActivity.this.f22177a.getLeftAction()) {
                CourseChapterSettingActivity.this.onBackPressed();
            }
        }
    }

    private void initView() {
        this.f22179c = findViewById(C8207R.id.view_loading);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f22177a = cToolbar;
        cToolbar.setOnActionClickListener(this.f22182f);
        this.f22177a.getTitleView().setText(C8207R.string.teacher_course_chapter_setting);
        SwitchButton switchButton = (SwitchButton) findViewById(C8207R.id.number_switch_button);
        this.f22178b = switchButton;
        switchButton.setChecked(this.f22181e);
        this.f22178b.setOnCheckedChangeListener(new C7018c());
    }

    /* renamed from: b5 */
    public final void m26025b5(boolean isHiddenVal) {
        HashMap<String, Object> map = new HashMap<>();
        String strM164693O1 = C40492a.m164693O1();
        map.put("courseId", this.f22180d.f23564id);
        map.put("isHiddenVal", isHiddenVal + "");
        C11590m0.m44589i().m44597j(strM164693O1, map, this, new C7017b(isHiddenVal)).observe(this, new C7016a());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("show", this.f22181e);
        setResult(0, intent);
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeToCloseBefore() {
        Intent intent = new Intent();
        intent.putExtra("show", this.f22181e);
        setResult(0, intent);
        super.onSwipeToCloseBefore();
    }

    /* renamed from: a5 */
    public final void m26024a5(Result data) {
        if (data.getStatus() == 1) {
            this.f22181e = !this.f22181e;
        } else {
            this.f22178b.setChecked(this.f22181e);
        }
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
        setContentView(C8207R.layout.activity_course_chapter_setting);
        Course course = (Course) getIntent().getParcelableExtra("course");
        this.f22180d = course;
        if (course == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        if (!TextUtils.isEmpty(course.bulletformat) && !TextUtils.equals("Number", this.f22180d.bulletformat)) {
            if (TextUtils.equals("Dot", this.f22180d.bulletformat)) {
                this.f22181e = false;
            }
        } else {
            this.f22181e = true;
        }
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
