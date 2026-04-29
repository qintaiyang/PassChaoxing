package com.chaoxing.mobile.resource.p246ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.ResCourseFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResCourseActivity extends BaseActivity {

    /* renamed from: a */
    public Button f78988a;

    /* renamed from: b */
    public Button f78989b;

    /* renamed from: c */
    public RadioGroup f78990c;

    /* renamed from: d */
    public RadioButton f78991d;

    /* renamed from: e */
    public RadioButton f78992e;

    /* renamed from: f */
    public ViewFlipper f78993f;

    /* renamed from: g */
    public ResCourseFragment f78994g;

    /* renamed from: h */
    public WebAppViewerFragment f78995h;

    /* renamed from: i */
    public FragmentManager f78996i;

    /* renamed from: j */
    public RadioGroup.OnCheckedChangeListener f78997j = new C21494a();

    /* renamed from: k */
    public View.OnClickListener f78998k = new ViewOnClickListenerC21495b();

    /* renamed from: l */
    public int f78999l = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResCourseActivity$a */
    public class C21494a implements RadioGroup.OnCheckedChangeListener {
        public C21494a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            ResCourseActivity.this.m84771c5(checkedId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.ResCourseActivity$b */
    public class ViewOnClickListenerC21495b implements View.OnClickListener {
        public ViewOnClickListenerC21495b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                ResCourseActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                ResCourseActivity.this.m84768W4();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: a5 */
    private void m84767a5() {
        if (this.f78995h != null) {
            this.f78993f.setDisplayedChild(1);
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87161ma());
        webViewerParams.setToolbarType(0);
        webViewerParams.setUseClientTool(0);
        this.f78995h = WebAppViewerFragment.m93488qa(webViewerParams);
        this.f78996i.beginTransaction().replace(C8207R.id.fl_self_choose_course, this.f78995h).commitAllowingStateLoss();
        this.f78993f.setDisplayedChild(1);
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f78988a = button;
        button.setOnClickListener(this.f78998k);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f78989b = button2;
        button2.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
        this.f78989b.setOnClickListener(this.f78998k);
        RadioGroup radioGroup = (RadioGroup) findViewById(C8207R.id.rgTabs);
        this.f78990c = radioGroup;
        radioGroup.setOnCheckedChangeListener(this.f78997j);
        RadioButton radioButton = (RadioButton) findViewById(C8207R.id.rb_tab01);
        this.f78991d = radioButton;
        radioButton.setText("我的课程");
        RadioButton radioButton2 = (RadioButton) findViewById(C8207R.id.rb_tab02);
        this.f78992e = radioButton2;
        radioButton2.setText("课程广场");
        this.f78993f = (ViewFlipper) findViewById(C8207R.id.vf_course);
        this.f78996i = getSupportFragmentManager();
        m84769X4();
        this.f78993f.setDisplayedChild(0);
        this.f78991d.setChecked(true);
        m84771c5(C8207R.id.rb_tab01);
    }

    /* renamed from: W4 */
    public final void m84768W4() {
        ResCourseFragment resCourseFragment = this.f78994g;
        if (resCourseFragment != null) {
            resCourseFragment.m82467Ja();
        }
    }

    /* renamed from: X4 */
    public final void m84769X4() {
        Bundle bundle = new Bundle();
        bundle.putInt("toolBar", 2);
        bundle.putInt("mode", 26928);
        ResCourseFragment resCourseFragmentM82450oa = ResCourseFragment.m82450oa();
        this.f78994g = resCourseFragmentM82450oa;
        resCourseFragmentM82450oa.setArguments(bundle);
        if (this.f78994g.f76603H == 1) {
            this.f78989b.setVisibility(0);
        } else {
            this.f78989b.setVisibility(8);
        }
        this.f78996i.beginTransaction().replace(C8207R.id.fl_res_course, this.f78994g).commitAllowingStateLoss();
    }

    /* renamed from: b5 */
    public void m84770b5(int showCreateCourse) {
        this.f78999l = showCreateCourse;
        if (showCreateCourse == 1) {
            this.f78989b.setVisibility(0);
        } else {
            this.f78989b.setVisibility(8);
        }
    }

    /* renamed from: c5 */
    public final void m84771c5(int checkedId) {
        if (checkedId == C8207R.id.rb_tab01) {
            this.f78991d.setBackgroundResource(C25727R.drawable.blue_border_solid_left_round);
            this.f78991d.setTextColor(getResources().getColor(C8207R.color.white));
            this.f78992e.setBackgroundResource(C25727R.drawable.blue_selector_round_right);
            this.f78992e.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f78993f.setDisplayedChild(0);
            m84772e5(0);
            return;
        }
        if (checkedId == C8207R.id.rb_tab02) {
            this.f78991d.setBackgroundResource(C25727R.drawable.blue_selector_round_left);
            this.f78991d.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f78992e.setBackgroundResource(C25727R.drawable.blue_border_solid_right_round);
            this.f78992e.setTextColor(getResources().getColor(C8207R.color.white));
            m84767a5();
            m84772e5(1);
        }
    }

    /* renamed from: e5 */
    public final void m84772e5(int index) {
        if (index != 0) {
            this.f78989b.setVisibility(8);
        } else if (this.f78999l == 1) {
            this.f78989b.setVisibility(0);
        } else {
            this.f78989b.setVisibility(8);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_js_res_course);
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
