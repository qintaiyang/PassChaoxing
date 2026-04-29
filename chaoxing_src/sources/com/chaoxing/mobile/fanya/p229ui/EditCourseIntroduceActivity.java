package com.chaoxing.mobile.fanya.p229ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p740le.C37443h;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditCourseIntroduceActivity extends BaseActivity {

    /* renamed from: a */
    public EditText f43948a;

    /* renamed from: b */
    public View f43949b;

    /* renamed from: c */
    public Course f43950c;

    /* renamed from: d */
    public CourseAuthority f43951d;

    /* renamed from: e */
    public CToolbar f43952e;

    /* renamed from: f */
    public TextWatcher f43953f = new C12830a();

    /* renamed from: g */
    public boolean f43954g = false;

    /* renamed from: h */
    public CToolbar.InterfaceC8173c f43955h = new C12831b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditCourseIntroduceActivity$a */
    public class C12830a implements TextWatcher {
        public C12830a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            EditCourseIntroduceActivity.this.m49629i5(true);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditCourseIntroduceActivity$b */
    public class C12831b implements CToolbar.InterfaceC8173c {
        public C12831b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                EditCourseIntroduceActivity.this.onBackPressed();
            } else if (view == cToolbar.getRightAction()) {
                C37443h.m153810a(EditCourseIntroduceActivity.this.getWindow().getDecorView());
                EditCourseIntroduceActivity.this.m49632g5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditCourseIntroduceActivity$c */
    public class C12832c implements Observer<C32518b<Result>> {
        public C12832c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                EditCourseIntroduceActivity.this.f43952e.getRightAction().setEnabled(false);
                EditCourseIntroduceActivity.this.f43949b.setVisibility(0);
            } else if (apiResponse.m132376g()) {
                EditCourseIntroduceActivity.this.f43949b.setVisibility(8);
                EditCourseIntroduceActivity.this.f43952e.getRightAction().setEnabled(true);
                EditCourseIntroduceActivity.this.m49630e5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                EditCourseIntroduceActivity.this.f43952e.getRightAction().setEnabled(true);
                EditCourseIntroduceActivity.this.f43949b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditCourseIntroduceActivity$d */
    public class C12833d extends AbstractC22114a<Result> {
        public C12833d(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            EditCourseIntroduceActivity.this.m49631f5(result);
            return result;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i5 */
    public void m49629i5(boolean canSubmit) {
        CourseAuthority courseAuthority = this.f43951d;
        if (courseAuthority != null && courseAuthority.getCourseset() == 0) {
            this.f43952e.getRightAction().setVisibility(8);
            return;
        }
        this.f43954g = true;
        this.f43952e.getRightAction().setText(C8207R.string.oprate_ok);
        if (canSubmit) {
            this.f43952e.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f43952e.getRightAction().setVisibility(0);
            this.f43952e.getRightAction().setEnabled(true);
        } else {
            this.f43952e.getRightAction().setTextColor(Color.parseColor("#999999"));
            this.f43952e.getRightAction().setVisibility(0);
            this.f43952e.getRightAction().setEnabled(false);
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f43952e = cToolbar;
        cToolbar.getTitleView().setText(C8207R.string.course_introduction);
        this.f43952e.setOnActionClickListener(this.f43955h);
        EditText editText = (EditText) findViewById(C8207R.id.et_content);
        this.f43948a = editText;
        editText.requestFocus();
        this.f43948a.addTextChangedListener(this.f43953f);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f43949b = viewFindViewById;
        viewFindViewById.setVisibility(8);
        if (!C26117w.m106865q(this.f43950c.infocontent)) {
            this.f43948a.setText(this.f43950c.infocontent);
            EditText editText2 = this.f43948a;
            editText2.setSelection(editText2.getText().length());
        }
        CourseAuthority courseAuthority = this.f43951d;
        if (courseAuthority == null || courseAuthority.getCourseset() != 0) {
            this.f43948a.setEnabled(true);
        } else {
            this.f43948a.setEnabled(false);
        }
    }

    /* renamed from: h5 */
    public final void m49633h5() {
        this.f43950c.infocontent = this.f43948a.getText().toString();
        Intent intent = new Intent();
        intent.putExtra("course", (Parcelable) this.f43950c);
        intent.putExtra("changed", this.f43954g);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final void m49630e5(Result data) {
        if (data.getStatus() == 1) {
            this.f43950c.infocontent = this.f43948a.getText().toString();
            Intent intent = new Intent();
            intent.putExtra("course", (Parcelable) this.f43950c);
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
        this.f43952e.getRightAction().setEnabled(true);
    }

    /* renamed from: f5 */
    public final void m49631f5(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optBoolean("status")) {
                result.setStatus(1);
            } else {
                result.setMessage(jSONObject.optString("msg"));
                result.setStatus(0);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g5 */
    public final void m49632g5() {
        C37443h.m153810a(getWindow().getDecorView());
        String string = this.f43948a.getText().toString();
        String strM87347z1 = C21883s.m87347z1();
        HashMap map = new HashMap();
        map.put("infoContent", string);
        map.put("courseId", this.f43950c.f23564id);
        ((InterfaceC37478d) new C33346i().m135176k(new C12833d(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.w0
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45338a.m49632g5();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154083J0(strM87347z1, map).observe(this, new C12832c());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        setContentView(C8207R.layout.activity_edit_course_introduce);
        this.f43950c = (Course) getIntent().getParcelableExtra("course");
        CourseAuthority courseAuthority = (CourseAuthority) getIntent().getParcelableExtra("courseAuthority");
        this.f43951d = courseAuthority;
        if (courseAuthority != null && courseAuthority.getCourseset() == 0) {
            getWindow().setSoftInputMode(2);
        } else {
            getWindow().setSoftInputMode(4);
        }
        super.onCreate(savedInstanceState);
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
