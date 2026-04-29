package com.chaoxing.mobile.resource;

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
import android.widget.ImageButton;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import de.C32535s;
import java.util.HashMap;
import org.json.JSONObject;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseFolderCreatorActivity extends BaseActivity {

    /* renamed from: a */
    public Button f76356a;

    /* renamed from: b */
    public TextView f76357b;

    /* renamed from: c */
    public Button f76358c;

    /* renamed from: d */
    public EditText f76359d;

    /* renamed from: e */
    public ImageButton f76360e;

    /* renamed from: f */
    public View f76361f;

    /* renamed from: g */
    public int f76362g;

    /* renamed from: h */
    public String f76363h;

    /* renamed from: i */
    public long f76364i;

    /* renamed from: j */
    public String f76365j;

    /* renamed from: k */
    public View.OnClickListener f76366k = new ViewOnClickListenerC20794b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseFolderCreatorActivity$a */
    public class C20793a implements TextWatcher {
        public C20793a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().trim().length() > 16) {
                CourseFolderCreatorActivity.this.f76359d.setText(editable.toString().substring(0, 16));
                CourseFolderCreatorActivity.this.f76359d.setSelection(16);
                C6518a.m23606k(CourseFolderCreatorActivity.this, "最多输入16个字哦").m23623s();
            }
            CourseFolderCreatorActivity.this.m82220j5();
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
    /* renamed from: com.chaoxing.mobile.resource.CourseFolderCreatorActivity$b */
    public class ViewOnClickListenerC20794b implements View.OnClickListener {
        public ViewOnClickListenerC20794b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                CourseFolderCreatorActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                CourseFolderCreatorActivity.this.m82221l5();
            } else if (id2 == C8207R.id.ibtn_clear) {
                CourseFolderCreatorActivity.this.f76359d.setText("");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseFolderCreatorActivity$c */
    public class C20795c implements InterfaceC39534f<String> {
        public C20795c() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            CourseFolderCreatorActivity.this.f76361f.setVisibility(8);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            CourseFolderCreatorActivity.this.f76361f.setVisibility(8);
            if (response.m160417g()) {
                String strM160413a = response.m160413a();
                Result result = new Result();
                result.setRawData(strM160413a);
                CourseFolderCreatorActivity.this.m82225g5(result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseFolderCreatorActivity$d */
    public class C20796d implements InterfaceC39534f<String> {
        public C20796d() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            CourseFolderCreatorActivity.this.f76361f.setVisibility(8);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            CourseFolderCreatorActivity.this.f76361f.setVisibility(8);
            if (response.m160417g()) {
                String strM160413a = response.m160413a();
                Result result = new Result();
                result.setRawData(strM160413a);
                CourseFolderCreatorActivity.this.m82224f5(result);
            }
        }
    }

    /* renamed from: i5 */
    private boolean m82219i5() {
        return this.f76362g == 1;
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f76356a = button;
        button.setOnClickListener(this.f76366k);
        this.f76357b = (TextView) findViewById(C8207R.id.tvTitle);
        if (m82226h5()) {
            this.f76357b.setText(C8207R.string.create_folder);
        } else if (m82219i5()) {
            this.f76357b.setText(C8207R.string.common_rename);
        }
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f76358c = button2;
        button2.setOnClickListener(this.f76366k);
        EditText editText = (EditText) findViewById(C8207R.id.et_name);
        this.f76359d = editText;
        editText.requestFocus();
        this.f76359d.addTextChangedListener(new C20793a());
        if (m82219i5()) {
            this.f76359d.setText(this.f76365j);
            EditText editText2 = this.f76359d;
            editText2.setSelection(editText2.length());
        }
        ImageButton imageButton = (ImageButton) findViewById(C8207R.id.ibtn_clear);
        this.f76360e = imageButton;
        imageButton.setOnClickListener(this.f76366k);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f76361f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        m82220j5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m82221l5() {
        String strTrim = this.f76359d.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            return;
        }
        try {
            if (m82226h5()) {
                m82222c5(strTrim);
            } else if (m82219i5()) {
                m82223e5(strTrim);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c5 */
    public final void m82222c5(String name) {
        this.f76361f.setVisibility(0);
        HashMap map = new HashMap();
        map.put("name", name);
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154118W0(map).mo160392i(new C20796d());
    }

    /* renamed from: e5 */
    public final void m82223e5(String name) {
        this.f76361f.setVisibility(0);
        HashMap map = new HashMap();
        map.put("name", name);
        map.put("cfid", this.f76364i + "");
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154149i(map).mo160392i(new C20795c());
    }

    /* renamed from: h5 */
    public final boolean m82226h5() {
        return this.f76362g == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m82220j5() {
        boolean z11;
        if (!m82219i5() || !C26117w.m106852d(this.f76359d.getText().toString().trim(), this.f76365j)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f76359d.getText().toString().trim().length() > 0 && z11) {
            this.f76358c.setText(C8207R.string.comment_finish);
            this.f76358c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f76358c.setEnabled(true);
            this.f76358c.setVisibility(0);
            return;
        }
        this.f76358c.setText(C8207R.string.comment_finish);
        this.f76358c.setTextColor(Color.parseColor("#999999"));
        this.f76358c.setEnabled(false);
        this.f76358c.setVisibility(0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final void m82224f5(Result result) {
        JSONObject jSONObjectOptJSONObject;
        Resource resource;
        try {
            String rawData = result.getRawData();
            if (!C26117w.m106865q(rawData)) {
                JSONObject jSONObject = new JSONObject(rawData);
                if (jSONObject.optInt("result") == 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("infor")) != null && (resource = (Resource) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), Resource.class)) != null) {
                    result.setMessage(jSONObject.optString("msg"));
                    result.setData(resource);
                    result.setStatus(1);
                }
                if (result.getStatus() == 1) {
                    Intent intent = new Intent();
                    intent.putExtra("newFolder", (Resource) result.getData());
                    setResult(-1, intent);
                    finish();
                    return;
                }
                C6518a.m23606k(this, result.getMessage()).m23623s();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g5 */
    public final void m82225g5(Result result) {
        DataParser.parseResultStatus(this, result);
        if (result.getStatus() == 1) {
            Intent intent = new Intent();
            intent.putExtra("folderKey", this.f76363h);
            intent.putExtra("folderName", this.f76359d.getText().toString().trim());
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        MobclickAgent.onEvent(this, "createFolder");
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_folder_creator);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f76362g = extras.getInt("operation");
            this.f76363h = extras.getString("folderKey");
            this.f76364i = extras.getLong("folderId");
            this.f76365j = extras.getString("folderName");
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
