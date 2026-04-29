package com.chaoxing.mobile.course.p225ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;
import com.chaoxing.mobile.fanya.C12275i;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import ml.C37768e;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ModifyClassGroupPlanActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: m */
    public static final int f40197m = 1;

    /* renamed from: n */
    public static final int f40198n = 2;

    /* renamed from: o */
    public static final int f40199o = 3;

    /* renamed from: a */
    public TextView f40200a;

    /* renamed from: b */
    public Button f40201b;

    /* renamed from: c */
    public Button f40202c;

    /* renamed from: d */
    public ImageView f40203d;

    /* renamed from: e */
    public EditText f40204e;

    /* renamed from: f */
    public View f40205f;

    /* renamed from: g */
    public InputMethodManager f40206g;

    /* renamed from: h */
    public ClazzGroupPlan f40207h = null;

    /* renamed from: i */
    public String f40208i = null;

    /* renamed from: j */
    public int f40209j = 0;

    /* renamed from: k */
    public Course f40210k = null;

    /* renamed from: l */
    public Clazz f40211l = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ModifyClassGroupPlanActivity$a */
    public class C11710a implements TextWatcher {
        public C11710a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            if (C26115u.m106829l(strTrim)) {
                ModifyClassGroupPlanActivity.this.f40203d.setVisibility(8);
            } else if (ModifyClassGroupPlanActivity.this.f40203d.getVisibility() == 8) {
                ModifyClassGroupPlanActivity.this.f40203d.setVisibility(0);
            }
            ModifyClassGroupPlanActivity.this.m45226l5(strTrim);
            if (strTrim.length() > 16) {
                C6518a.m23605j(ModifyClassGroupPlanActivity.this, C8207R.string.persongroup_create).m23623s();
                s11.delete(16, strTrim.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ModifyClassGroupPlanActivity$b */
    public class C11711b implements Observer<C32518b<Result>> {
        public C11711b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ModifyClassGroupPlanActivity.this.f40205f.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ModifyClassGroupPlanActivity.this.f40205f.setVisibility(8);
                ModifyClassGroupPlanActivity.this.m45224i5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ModifyClassGroupPlanActivity.this.f40205f.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ModifyClassGroupPlanActivity$c */
    public class C11712c extends AbstractC22114a<Result> {
        public C11712c(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C12275i.m47384a().m47389f(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ModifyClassGroupPlanActivity$d */
    public class C11713d implements Observer<C32518b<Result>> {
        public C11713d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ModifyClassGroupPlanActivity.this.f40205f.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ModifyClassGroupPlanActivity.this.f40205f.setVisibility(8);
                ModifyClassGroupPlanActivity.this.m45224i5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ModifyClassGroupPlanActivity.this.f40205f.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ModifyClassGroupPlanActivity$e */
    public class C11714e extends AbstractC22114a<Result> {
        public C11714e(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C12275i.m47384a().m47389f(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ModifyClassGroupPlanActivity$f */
    public class C11715f implements Observer<C32518b<Result>> {
        public C11715f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ModifyClassGroupPlanActivity.this.f40205f.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ModifyClassGroupPlanActivity.this.f40205f.setVisibility(8);
                ModifyClassGroupPlanActivity.this.m45223h5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ModifyClassGroupPlanActivity.this.f40205f.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ModifyClassGroupPlanActivity$g */
    public class C11716g extends AbstractC22114a<Result> {
        public C11716g(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C12275i.m47384a().m47389f(result);
            return result;
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f40200a = textView;
        String str = this.f40208i;
        if (str != null) {
            textView.setText(str);
        }
        EditText editText = (EditText) findViewById(C8207R.id.editName);
        this.f40204e = editText;
        editText.setHint("分组方案名称");
        ClazzGroupPlan clazzGroupPlan = this.f40207h;
        if (clazzGroupPlan != null && !TextUtils.isEmpty(clazzGroupPlan.getGroupPlanName())) {
            String groupPlanName = this.f40207h.getGroupPlanName();
            this.f40204e.setText(groupPlanName);
            this.f40204e.setSelection(groupPlanName.length());
        }
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f40203d = imageView;
        imageView.setOnClickListener(this);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f40201b = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f40202c = button2;
        button2.setText(getString(C25727R.string.comment_done));
        this.f40202c.setTextSize(16.0f);
        this.f40202c.setVisibility(0);
        this.f40202c.setOnClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f40205f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f40204e.addTextChangedListener(new C11710a());
        m45226l5(this.f40204e.getText().toString().trim());
    }

    /* renamed from: f5 */
    public final void m45221f5(final String name) {
        if (this.f40207h == null) {
            C6518a.m23606k(this, "分组方案不存在").m23623s();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C11712c(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.g
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f40929a.m45228q5(name);
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154146h(this.f40210k.f23564id, this.f40211l.f23564id, C37768e.m155323q(this).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f40210k.f23564id), name, this.f40207h.getGroupPlanId()).observe(this, new C11711b());
        }
    }

    /* renamed from: g5 */
    public final void m45222g5() {
        String strTrim = this.f40204e.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23606k(this, "分组名不能为空").m23623s();
            return;
        }
        ClazzGroupPlan clazzGroupPlan = this.f40207h;
        if (clazzGroupPlan == null) {
            m45228q5(strTrim);
            return;
        }
        if (strTrim.equals(clazzGroupPlan.getGroupPlanName())) {
            C6518a.m23606k(this, "分组名没有变化").m23623s();
            return;
        }
        int i11 = this.f40209j;
        if (i11 == 3) {
            m45227n5(strTrim);
        } else if (i11 == 2) {
            m45221f5(strTrim);
        }
    }

    /* renamed from: j5 */
    public void m45225j5() {
        this.f40206g.hideSoftInputFromWindow(this.f40204e.getWindowToken(), 0);
    }

    /* renamed from: n5 */
    public final void m45227n5(final String name) {
        if (this.f40207h == null) {
            C6518a.m23606k(this, "分组方案不存在").m23623s();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C11714e(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.i
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f40933a.m45228q5(name);
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154167o(this.f40210k.f23564id, this.f40211l.f23564id, C37768e.m155323q(this).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f40210k.f23564id), name, this.f40207h.getGroupPlanId()).observe(this, new C11713d());
        }
    }

    /* renamed from: q5 */
    public final void m45228q5(final String name) {
        ((InterfaceC37478d) new C33346i().m135176k(new C11716g(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.h
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f40931a.m45228q5(name);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154101P0(this.f40210k.f23564id, this.f40211l.f23564id, C37768e.m155323q(this).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f40210k.f23564id), name).observe(this, new C11715f());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m45223h5(Result data) {
        if (data.getStatus() == 1) {
            setResult(-1);
            finish();
        } else {
            String message = data.getMessage();
            if (C26117w.m106865q(message)) {
                message = "抱歉，创建分组方案失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(this, message).m23623s();
        }
    }

    /* renamed from: i5 */
    public final void m45224i5(Result data) {
        if (data.getStatus() == 1) {
            setResult(-1);
            finish();
        } else {
            String message = data.getMessage();
            if (C26117w.m106865q(message)) {
                message = "抱歉，更改分组方案名称失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(this, message).m23623s();
        }
    }

    /* renamed from: l5 */
    public final void m45226l5(String editName) {
        if (!TextUtils.isEmpty(editName)) {
            this.f40203d.setVisibility(0);
            this.f40202c.setClickable(true);
            this.f40202c.setTextColor(getResources().getColor(C8207R.color.user_change_btn));
        } else {
            this.f40203d.setVisibility(8);
            this.f40202c.setClickable(false);
            this.f40202c.setTextColor(getResources().getColor(C8207R.color.normal_gray));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f40201b)) {
            m45225j5();
            setResult(0);
            finish();
        } else if (v11.equals(this.f40202c)) {
            m45222g5();
        } else if (v11.equals(this.f40203d)) {
            this.f40204e.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8163b.m31312e(this);
        setContentView(C8207R.layout.fragment_clazz_group_plan_modify);
        this.f40207h = (ClazzGroupPlan) getIntent().getParcelableExtra("clazzGroupPlan");
        this.f40211l = (Clazz) getIntent().getParcelableExtra("clazz");
        this.f40210k = (Course) getIntent().getParcelableExtra("course");
        this.f40208i = getIntent().getStringExtra("title");
        this.f40209j = getIntent().getIntExtra("operation", 0);
        initView();
        this.f40206g = (InputMethodManager) getApplicationContext().getSystemService("input_method");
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
