package com.chaoxing.mobile.course.p225ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.viewmodel.AddUnitViewModel;
import com.chaoxing.mobile.study.model.Data;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AddUnitActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f39938a;

    /* renamed from: b */
    public View f39939b;

    /* renamed from: c */
    public ImageView f39940c;

    /* renamed from: d */
    public EditText f39941d;

    /* renamed from: e */
    public AddUnitViewModel f39942e;

    /* renamed from: f */
    public TextWatcher f39943f = new C11635b();

    /* renamed from: g */
    public View.OnClickListener f39944g = new ViewOnClickListenerC11636c();

    /* renamed from: h */
    public CToolbar.InterfaceC8173c f39945h = new C11637d();

    /* renamed from: i */
    public Observer<Data> f39946i = new C11638e();

    /* renamed from: j */
    public Observer<CourseUnit> f39947j = new C11639f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.AddUnitActivity$a */
    public class C11634a extends InputFilter.LengthFilter {
        public C11634a(int max) {
            super(max);
        }

        @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            CharSequence charSequenceFilter = super.filter(source, start, end, dest, dstart, dend);
            if (charSequenceFilter == null) {
                return null;
            }
            if (!TextUtils.equals(charSequenceFilter, source)) {
                C6518a.m23606k(AddUnitActivity.this, "最多输入50个字哦").m23623s();
            }
            return charSequenceFilter;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.AddUnitActivity$b */
    public class C11635b implements TextWatcher {
        public C11635b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            AddUnitActivity.this.m44934c5(s11);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.AddUnitActivity$c */
    public class ViewOnClickListenerC11636c implements View.OnClickListener {
        public ViewOnClickListenerC11636c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.iv_delete) {
                AddUnitActivity.this.f39941d.setText("");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.AddUnitActivity$d */
    public class C11637d implements CToolbar.InterfaceC8173c {
        public C11637d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == AddUnitActivity.this.f39938a.getLeftAction()) {
                AddUnitActivity.this.onBackPressed();
            } else if (view == AddUnitActivity.this.f39938a.getRightAction()) {
                AddUnitActivity.this.m44935e5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.AddUnitActivity$e */
    public class C11638e implements Observer<Data> {
        public C11638e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Data data) {
            if (data != null) {
                if (data.getResult() != 1) {
                    C6518a.m23606k(AddUnitActivity.this, data.getErrorMsg()).m23623s();
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("unit", AddUnitActivity.this.f39942e.m45911f());
                AddUnitActivity.this.setResult(-1, intent);
                AddUnitActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.AddUnitActivity$f */
    public class C11639f implements Observer<CourseUnit> {
        public C11639f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseUnit courseUnit) {
            if (courseUnit != null) {
                Intent intent = new Intent();
                intent.putExtra("unit", courseUnit);
                AddUnitActivity.this.setResult(-1, intent);
                AddUnitActivity.this.finish();
            }
        }
    }

    /* renamed from: b5 */
    private void m44932b5() {
        this.f39938a.setOnActionClickListener(this.f39945h);
        this.f39940c.setOnClickListener(this.f39944g);
        this.f39941d.addTextChangedListener(this.f39943f);
        this.f39941d.setFilters(new InputFilter[]{new C11634a(50)});
    }

    /* renamed from: f5 */
    private void m44933f5() {
        this.f39942e.m45908c().observe(this, this.f39947j);
        this.f39942e.m45910e().observe(this, this.f39946i);
    }

    private void init() {
        this.f39942e = (AddUnitViewModel) new ViewModelProvider(this).get(AddUnitViewModel.class);
        Course course = (Course) getIntent().getParcelableExtra("course");
        CourseUnit courseUnit = (CourseUnit) getIntent().getParcelableExtra("unit");
        this.f39942e.m45912g(course);
        this.f39942e.m45913h(courseUnit);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f39938a = cToolbar;
        cToolbar.setOnActionClickListener(this.f39945h);
        this.f39938a.getRightAction().setText(C8207R.string.positive);
        this.f39938a.getRightAction().setTextColor(ContextCompat.getColor(this, C25727R.color.color_999999));
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f39939b = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f39940c = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f39941d = (EditText) findViewById(C8207R.id.edit_name);
        this.f39938a.getTitleView().setText(getResources().getString(C8207R.string.teacher_course_new_unit));
    }

    /* renamed from: e5 */
    public final void m44935e5() {
        String string = this.f39941d.getText().toString();
        if (C33960f.m137127c(string)) {
            C6518a.m23606k(this, getResources().getString(C8207R.string.no_unit_name)).m23623s();
        } else {
            this.f39942e.m45907b(this, string);
        }
    }

    /* renamed from: c5 */
    public final void m44934c5(Editable s11) {
        if (C26117w.m106865q(s11.toString())) {
            this.f39940c.setVisibility(8);
        } else {
            this.f39940c.setVisibility(0);
        }
        if (this.f39941d.getText().length() > 0) {
            this.f39938a.getRightAction().setTextColor(ContextCompat.getColor(this, C8207R.color.chaoxing_blue));
            this.f39938a.getRightAction().setVisibility(0);
        } else {
            this.f39938a.getRightAction().setTextColor(ContextCompat.getColor(this, C25727R.color.color_999999));
            this.f39938a.getRightAction().setVisibility(0);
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
        setContentView(C8207R.layout.activity_add_unit);
        init();
        initView();
        m44932b5();
        m44933f5();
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
