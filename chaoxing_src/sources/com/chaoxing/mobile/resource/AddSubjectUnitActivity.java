package com.chaoxing.mobile.resource;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.viewmodel.AddSubjectUnitViewModel;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import okhttp3.MultipartBody;
import org.json.JSONObject;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddSubjectUnitActivity extends BaseActivity {

    /* renamed from: a */
    public String f76291a;

    /* renamed from: b */
    public String f76292b;

    /* renamed from: c */
    public CToolbar f76293c;

    /* renamed from: d */
    public EditText f76294d;

    /* renamed from: e */
    public ImageView f76295e;

    /* renamed from: f */
    public View f76296f;

    /* renamed from: g */
    public AddSubjectUnitViewModel f76297g;

    /* renamed from: h */
    public CToolbar.InterfaceC8173c f76298h = new C20771a();

    /* renamed from: i */
    public View.OnClickListener f76299i = new ViewOnClickListenerC20772b();

    /* renamed from: j */
    public TextWatcher f76300j = new C20773c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.AddSubjectUnitActivity$a */
    public class C20771a implements CToolbar.InterfaceC8173c {
        public C20771a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                AddSubjectUnitActivity.this.onBackPressed();
            } else if (view == cToolbar.getRightAction()) {
                AddSubjectUnitActivity.this.m82175g5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.AddSubjectUnitActivity$b */
    public class ViewOnClickListenerC20772b implements View.OnClickListener {
        public ViewOnClickListenerC20772b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view.getId() == C8207R.id.iv_clear) {
                AddSubjectUnitActivity.this.f76294d.setText("");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.AddSubjectUnitActivity$c */
    public class C20773c implements TextWatcher {
        public C20773c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            AddSubjectUnitActivity.this.m82174f5();
            if (C26117w.m106865q(s11.toString())) {
                AddSubjectUnitActivity.this.f76295e.setVisibility(8);
            } else {
                AddSubjectUnitActivity.this.f76295e.setVisibility(0);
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
    /* renamed from: com.chaoxing.mobile.resource.AddSubjectUnitActivity$d */
    public class C20774d implements Observer<C32518b<String>> {
        public C20774d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132375f()) {
                AddSubjectUnitActivity.this.f76296f.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                AddSubjectUnitActivity.this.m82176e5(response.f125855c);
            } else if (response.m132373d()) {
                AddSubjectUnitActivity.this.f76296f.setVisibility(8);
                C6518a.m23606k(AddSubjectUnitActivity.this, "操作失败").m23623s();
                AddSubjectUnitActivity.this.f76293c.getRightAction().setEnabled(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m82174f5() {
        if (this.f76294d.getText().toString().trim().length() == 0) {
            this.f76293c.getRightAction().setTextColor(-6710887);
            this.f76293c.getRightAction().setEnabled(false);
        } else {
            this.f76293c.getRightAction().setTextColor(-16737793);
            this.f76293c.getRightAction().setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public void m82175g5() {
        this.f76293c.getRightAction().setEnabled(false);
        try {
            String strTrim = this.f76294d.getText().toString().trim();
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            type.addFormDataPart("layer", "1");
            type.addFormDataPart("knowledgeId", this.f76292b);
            type.addFormDataPart(C41381a.f150574h, strTrim);
            type.addFormDataPart("courseId", this.f76291a);
            type.addFormDataPart("ctype", "Course");
            type.addFormDataPart("isJson", "1");
            this.f76297g.m85309a(type.build()).observe(this, new C20774d());
            C26119y.m106911a0(this, this.f76294d);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e5 */
    public final void m82176e5(String json) {
        boolean zOptBoolean;
        String strOptString;
        this.f76296f.setVisibility(8);
        if (C33960f.m137127c(json)) {
            C6518a.m23606k(this, "操作失败").m23623s();
            this.f76293c.getRightAction().setEnabled(true);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(json);
            zOptBoolean = jSONObject.optBoolean("status");
            strOptString = jSONObject.optString("msg");
        } catch (Exception e11) {
            e11.printStackTrace();
            zOptBoolean = false;
            strOptString = "数据解析出错";
        }
        if (zOptBoolean) {
            setResult(-1);
            finish();
        } else {
            C6518a.m23606k(this, strOptString).m23623s();
            this.f76293c.getRightAction().setEnabled(true);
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
        setContentView(C8207R.layout.activity_add_subject_unit);
        this.f76297g = (AddSubjectUnitViewModel) new ViewModelProvider(this).get(AddSubjectUnitViewModel.class);
        Bundle extras = getIntent().getExtras();
        this.f76291a = extras.getString("courseId");
        this.f76292b = extras.getString("chapterId");
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f76293c = cToolbar;
        cToolbar.setTitle(getString(C8207R.string.course_chapter_add_unit_title));
        this.f76293c.getRightAction().setActionText(getString(C8207R.string.course_teacher_new_class_ok));
        this.f76293c.setOnActionClickListener(this.f76298h);
        EditText editText = (EditText) findViewById(C8207R.id.et_name);
        this.f76294d = editText;
        editText.requestFocus();
        this.f76294d.setHint(getString(C8207R.string.course_chapter_add_unit_title_hint));
        this.f76294d.addTextChangedListener(this.f76300j);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_clear);
        this.f76295e = imageView;
        imageView.setVisibility(8);
        this.f76295e.setOnClickListener(this.f76299i);
        this.f76296f = findViewById(C8207R.id.loading);
        m82174f5();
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
