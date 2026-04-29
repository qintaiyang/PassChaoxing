package com.chaoxing.fanya.aphone.p212ui.course;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import org.json.JSONObject;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AddCourseUnitActivity extends BaseActivity {

    /* renamed from: m */
    public static final int f22157m = 61689;

    /* renamed from: a */
    public String f22158a;

    /* renamed from: b */
    public String f22159b;

    /* renamed from: c */
    public Button f22160c;

    /* renamed from: d */
    public TextView f22161d;

    /* renamed from: e */
    public Button f22162e;

    /* renamed from: f */
    public EditText f22163f;

    /* renamed from: g */
    public ImageView f22164g;

    /* renamed from: h */
    public View f22165h;

    /* renamed from: i */
    public String f22166i;

    /* renamed from: j */
    public String f22167j;

    /* renamed from: k */
    public View.OnClickListener f22168k = new ViewOnClickListenerC7011a();

    /* renamed from: l */
    public TextWatcher f22169l = new C7012b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.AddCourseUnitActivity$a */
    public class ViewOnClickListenerC7011a implements View.OnClickListener {
        public ViewOnClickListenerC7011a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C8207R.id.btnLeft) {
                AddCourseUnitActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                AddCourseUnitActivity.this.m26011c5();
            } else if (id2 == C8207R.id.iv_clear) {
                AddCourseUnitActivity.this.f22163f.setText("");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.AddCourseUnitActivity$b */
    public class C7012b implements TextWatcher {
        public C7012b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            AddCourseUnitActivity.this.m26010b5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.AddCourseUnitActivity$c */
    public class C7013c implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f22172a;

        public C7013c(HashMap<String, String> fields) {
            this.f22172a = fields;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            boolean zOptBoolean;
            String strOptString;
            AddCourseUnitActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            AddCourseUnitActivity.this.f22165h.setVisibility(8);
            String rawData = data.getRawData();
            if (C26117w.m106865q(rawData)) {
                C6518a.m23606k(AddCourseUnitActivity.this, data.getMessage() != null ? data.getMessage() : "操作失败").m23623s();
                AddCourseUnitActivity.this.f22162e.setEnabled(true);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                zOptBoolean = jSONObject.optBoolean("status");
                strOptString = jSONObject.optString("msg");
            } catch (Exception e11) {
                e11.printStackTrace();
                zOptBoolean = false;
                strOptString = "数据解析出错";
            }
            if (zOptBoolean) {
                AddCourseUnitActivity.this.setResult(-1);
                AddCourseUnitActivity.this.finish();
            } else {
                C6518a.m23606k(AddCourseUnitActivity.this, strOptString).m23623s();
                AddCourseUnitActivity.this.f22162e.setEnabled(true);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            args.putSerializable("fieldsMap", this.f22172a);
            return new DataLoader(AddCourseUnitActivity.this, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b5 */
    public void m26010b5() {
        if (this.f22163f.getText().toString().trim().length() == 0) {
            this.f22162e.setTextColor(-6710887);
            this.f22162e.setEnabled(false);
        } else {
            this.f22162e.setTextColor(-16737793);
            this.f22162e.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c5 */
    public void m26011c5() {
        this.f22162e.setEnabled(false);
        try {
            getSupportLoaderManager().destroyLoader(f22157m);
            String strTrim = this.f22163f.getText().toString().trim();
            String strM86840Q9 = C21883s.m86840Q9();
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", strM86840Q9);
            HashMap map = new HashMap();
            map.put("layer", "1");
            map.put("knowledgeId", this.f22159b);
            map.put(C41381a.f150574h, strTrim);
            map.put("courseId", this.f22158a);
            map.put("ctype", "Course");
            map.put("isJson", "1");
            if (!C26117w.m106867s(this.f22166i)) {
                map.put("unitid", this.f22166i);
            }
            if (!C26117w.m106867s(this.f22167j)) {
                map.put("cpi", this.f22167j);
            }
            getSupportLoaderManager().initLoader(f22157m, bundle, new C7013c(map));
            this.f22165h.setVisibility(0);
            C26119y.m106911a0(this, this.f22163f);
        } catch (Exception e11) {
            e11.printStackTrace();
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
        setContentView(C8207R.layout.activity_add_course_unit);
        Bundle extras = getIntent().getExtras();
        this.f22158a = extras.getString("courseId");
        this.f22159b = extras.getString("chapterId");
        this.f22166i = extras.getString("unitId");
        this.f22167j = extras.getString("personId");
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f22160c = button;
        button.setOnClickListener(this.f22168k);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f22161d = textView;
        textView.setText(getString(C8207R.string.course_chapter_add_unit_title));
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f22162e = button2;
        button2.setText(getString(C8207R.string.course_teacher_new_class_ok));
        this.f22162e.setOnClickListener(this.f22168k);
        this.f22162e.setVisibility(0);
        EditText editText = (EditText) findViewById(C8207R.id.et_name);
        this.f22163f = editText;
        editText.requestFocus();
        this.f22163f.setHint(getString(C8207R.string.course_chapter_add_unit_title_hint));
        this.f22163f.addTextChangedListener(this.f22169l);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_clear);
        this.f22164g = imageView;
        imageView.setOnClickListener(this.f22168k);
        this.f22165h = findViewById(C8207R.id.loading);
        m26010b5();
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
