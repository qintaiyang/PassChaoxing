package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;
import com.chaoxing.mobile.fanya.C12275i;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassManageGroupEditActivity extends BaseActivity {

    /* renamed from: m */
    public static final String f42719m = "mode";

    /* renamed from: n */
    public static final int f42720n = 1;

    /* renamed from: o */
    public static final int f42721o = 2;

    /* renamed from: a */
    public Clazz f42722a;

    /* renamed from: b */
    public Course f42723b;

    /* renamed from: c */
    public View f42724c;

    /* renamed from: d */
    public Button f42725d;

    /* renamed from: e */
    public TextView f42726e;

    /* renamed from: f */
    public EditText f42727f;

    /* renamed from: g */
    public View f42728g;

    /* renamed from: h */
    public int f42729h;

    /* renamed from: i */
    public ClassManageGroup f42730i;

    /* renamed from: j */
    public ClazzGroupPlan f42731j;

    /* renamed from: k */
    public View f42732k;

    /* renamed from: l */
    public TextWatcher f42733l = new C12424a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageGroupEditActivity$a */
    public class C12424a implements TextWatcher {
        public C12424a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            ClassManageGroupEditActivity.this.m48096f5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageGroupEditActivity$b */
    public class C12425b implements Observer<C32518b<CourseBaseResponse>> {
        public C12425b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassManageGroupEditActivity.this.f42732k.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageGroupEditActivity.this.f42732k.setVisibility(8);
                ClassManageGroupEditActivity.this.m48099j5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageGroupEditActivity.this.f42732k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageGroupEditActivity$c */
    public class C12426c extends AbstractC22114a<CourseBaseResponse> {
        public C12426c(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageGroupEditActivity$d */
    public class C12427d implements Observer<C32518b<Result>> {
        public C12427d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassManageGroupEditActivity.this.f42732k.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageGroupEditActivity.this.f42732k.setVisibility(8);
                ClassManageGroupEditActivity.this.m48098i5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageGroupEditActivity.this.f42732k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageGroupEditActivity$e */
    public class C12428e extends AbstractC22114a<Result> {
        public C12428e(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C12275i.m47384a().m47386c(result, ClassManageGroupEditActivity.this.f42727f.getText().toString());
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageGroupEditActivity$f */
    public class ViewOnClickListenerC12429f implements View.OnClickListener {
        public ViewOnClickListenerC12429f() {
        }

        public /* synthetic */ ViewOnClickListenerC12429f(ClassManageGroupEditActivity classManageGroupEditActivity, C12424a c12424a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                ClassManageGroupEditActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                ClassManageGroupEditActivity.this.m48095u5();
            } else if (id2 == C8207R.id.iv_delete) {
                ClassManageGroupEditActivity.this.f42727f.setText("");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public void m48091g5() {
        String string = this.f42727f.getText().toString();
        if (C26117w.m106867s(string)) {
            C6518a.m23606k(this, "分组名称为空").m23623s();
        } else if (this.f42731j == null) {
            C6518a.m23606k(this, "分组方案不存在").m23623s();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C12428e(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.r
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f45279a.m48091g5();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154151i1(this.f42723b.f23564id, this.f42722a.f23564id, string, 1, this.f42731j.getGroupPlanId()).observe(this, new C12427d());
        }
    }

    private void initView() {
        this.f42724c = findViewById(C8207R.id.btnLeft);
        this.f42725d = (Button) findViewById(C8207R.id.btnRight);
        this.f42726e = (TextView) findViewById(C8207R.id.tvTitle);
        EditText editText = (EditText) findViewById(C8207R.id.tvClassName);
        this.f42727f = editText;
        editText.requestFocus();
        this.f42728g = findViewById(C8207R.id.iv_delete);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f42732k = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f42725d.setVisibility(0);
        C26119y.m106951u0(this, this.f42727f);
    }

    /* renamed from: l5 */
    private void m48092l5() {
        C12424a c12424a = null;
        this.f42724c.setOnClickListener(new ViewOnClickListenerC12429f(this, c12424a));
        this.f42725d.setOnClickListener(new ViewOnClickListenerC12429f(this, c12424a));
        this.f42728g.setOnClickListener(new ViewOnClickListenerC12429f(this, c12424a));
        this.f42727f.addTextChangedListener(this.f42733l);
    }

    /* renamed from: t5 */
    public static void m48094t5(Activity activity, Bundle data, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) ClassManageGroupEditActivity.class);
        intent.putExtras(data);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: f5 */
    public final void m48096f5() {
        String string = this.f42727f.getText().toString();
        if (string.length() > 50) {
            this.f42727f.setText(string.subSequence(0, 50));
            this.f42727f.setSelection(50);
            C6518a.m23606k(this, String.format(getString(C8207R.string.group_interduce_message), 50)).m23623s();
            return;
        }
        if (m48101s5()) {
            if (C26117w.m106852d(this.f42727f.getText().toString().trim(), this.f42730i.getGroupName()) || C26117w.m106867s(this.f42727f.getText().toString())) {
                this.f42725d.setTextColor(Color.parseColor("#999999"));
                this.f42725d.setClickable(false);
            } else {
                this.f42725d.setTextColor(Color.parseColor(WheelView.f45509w));
                this.f42725d.setClickable(true);
            }
            this.f42725d.setText(C8207R.string.commen_Save);
            return;
        }
        if (m48100q5()) {
            this.f42725d.setText(C8207R.string.oprate_ok);
            if (C26117w.m106867s(this.f42727f.getText().toString())) {
                this.f42725d.setTextColor(Color.parseColor("#999999"));
                this.f42725d.setClickable(false);
            } else {
                this.f42725d.setTextColor(Color.parseColor(WheelView.f45509w));
                this.f42725d.setClickable(true);
            }
        }
    }

    /* renamed from: h5 */
    public final void m48097h5() {
        String string = this.f42727f.getText().toString();
        if (C26117w.m106867s(string)) {
            C6518a.m23606k(this, "分组名称为空").m23623s();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C12426c(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.q
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f45275a.m48097h5();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154193w1(this.f42723b.f23564id, this.f42722a.f23564id, string, this.f42730i.getGroupId(), 1).observe(this, new C12425b());
        }
    }

    /* renamed from: q5 */
    public final boolean m48100q5() {
        return this.f42729h == 2;
    }

    /* renamed from: s5 */
    public final boolean m48101s5() {
        return this.f42729h == 1;
    }

    private void initData() {
        if (m48101s5()) {
            this.f42726e.setText(getString(C8207R.string.common_rename));
            this.f42727f.setText(this.f42730i.getGroupName());
            if (!C26117w.m106867s(this.f42730i.getGroupName())) {
                this.f42727f.setSelection(this.f42730i.getGroupName().length());
            }
        } else if (m48100q5()) {
            this.f42726e.setText(C8207R.string.class_manager_new_group);
        }
        m48096f5();
    }

    /* renamed from: n5 */
    private boolean m48093n5() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return false;
        }
        this.f42722a = (Clazz) extras.getParcelable("class");
        this.f42723b = (Course) extras.getParcelable("course");
        this.f42730i = (ClassManageGroup) extras.getParcelable("group");
        this.f42731j = (ClazzGroupPlan) extras.getParcelable("classGroupPlan");
        this.f42729h = extras.getInt("mode");
        if (this.f42722a == null || this.f42723b == null) {
            return false;
        }
        if (m48101s5() && this.f42730i == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m48095u5() {
        if (m48100q5()) {
            m48091g5();
        } else if (m48101s5()) {
            m48097h5();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final void m48098i5(Result data) {
        if (data.getStatus() == 1) {
            ClassManageGroup classManageGroup = (ClassManageGroup) data.getData();
            if (classManageGroup == null) {
                classManageGroup = new ClassManageGroup();
            }
            Intent intent = new Intent();
            intent.putExtra("group", classManageGroup);
            setResult(-1, intent);
            finish();
            return;
        }
        C26119y.m106911a0(this, this.f42727f);
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: j5 */
    public final void m48099j5(CourseBaseResponse data) {
        if (data.isStatus()) {
            if (this.f42730i == null) {
                this.f42730i = new ClassManageGroup();
            }
            this.f42730i.setGroupName(this.f42727f.getText().toString());
            Intent intent = new Intent();
            intent.putExtra("group", this.f42730i);
            setResult(-1, intent);
            finish();
            return;
        }
        C26119y.m106911a0(this, this.f42727f);
        C6518a.m23606k(this, data.getMsg()).m23623s();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_class_manage_group_edit);
        if (!m48093n5()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            initView();
            initData();
            m48092l5();
            NBSAppInstrumentation.activityCreateEndIns();
        }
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
