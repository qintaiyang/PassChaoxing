package com.chaoxing.mobile.fanya.p229ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.bean.CourseCloneJson;
import com.chaoxing.mobile.course.persistence.C11590m0;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseCloneMiddleActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public TextView f43665a;

    /* renamed from: b */
    public Button f43666b;

    /* renamed from: c */
    public RoundedImageView f43667c;

    /* renamed from: d */
    public TextView f43668d;

    /* renamed from: e */
    public TextView f43669e;

    /* renamed from: f */
    public TextView f43670f;

    /* renamed from: g */
    public Button f43671g;

    /* renamed from: h */
    public View f43672h;

    /* renamed from: i */
    public Course f43673i;

    /* renamed from: j */
    public CourseCloneJson f43674j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseCloneMiddleActivity$a */
    public class C12737a implements Observer<C32518b<Result>> {
        public C12737a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                CourseCloneMiddleActivity.this.f43672h.setVisibility(0);
                CourseCloneMiddleActivity.this.f43672h.setBackgroundColor(-1);
            } else {
                CourseCloneMiddleActivity.this.f43672h.setVisibility(8);
                CourseCloneMiddleActivity.this.m49343a5(response.f125855c);
            }
        }
    }

    /* renamed from: W4 */
    private void m49341W4() {
        Intent intent = new Intent(this, (Class<?>) CreateCourseActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 30723);
        bundle.putParcelable("course", this.f43673i);
        bundle.putParcelable("cloneData", this.f43674j);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f43665a = textView;
        textView.setText(C8207R.string.clone_course_title);
        this.f43666b = (Button) findViewById(C8207R.id.btnLeft);
        this.f43667c = (RoundedImageView) findViewById(C8207R.id.ivLogo);
        this.f43668d = (TextView) findViewById(C8207R.id.tvName);
        this.f43669e = (TextView) findViewById(C8207R.id.tvCreater);
        this.f43670f = (TextView) findViewById(C8207R.id.tvIntroduction);
        this.f43671g = (Button) findViewById(C8207R.id.btnClone);
        this.f43672h = findViewById(C8207R.id.pbWait);
        this.f43671g.setOnClickListener(this);
        this.f43666b.setOnClickListener(this);
        C26119y.m106942q(this, ImageUrlBuilder.m98169l(this.f43673i.imageurl).m98180k(120).m98171b(), this.f43667c, C8207R.drawable.ic_course_cover_select);
        this.f43668d.setText(this.f43673i.name);
        this.f43669e.setText(this.f43673i.teacherfactor);
    }

    /* renamed from: X4 */
    public final void m49342X4() {
        C11590m0.m44589i().m44591c(this.f43674j.getVerificationUrl()).observe(this, new C12737a());
    }

    /* renamed from: a5 */
    public final void m49343a5(Result result) {
        if (result != null && result.getStatus() == 1) {
            m49341W4();
            return;
        }
        String message = result != null ? result.getMessage() : "";
        if (C26117w.m106865q(message)) {
            message = "验证失败了";
        }
        C6518a.m23606k(this, message).m23623s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f43666b) {
            finish();
        } else if (v11 == this.f43671g) {
            m49342X4();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_middle_course_clone);
        Bundle extras = getIntent().getExtras();
        this.f43673i = (Course) extras.getParcelable("course");
        CourseCloneJson courseCloneJson = (CourseCloneJson) extras.getParcelable("cloneData");
        this.f43674j = courseCloneJson;
        if (courseCloneJson == null) {
            C6518a.m23606k(this, "参数错误！").m23623s();
            finish();
        }
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
