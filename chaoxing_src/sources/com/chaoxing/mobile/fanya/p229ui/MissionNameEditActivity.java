package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import ma.C37703b;
import okhttp3.FormBody;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p678j9.C35095f;
import p678j9.C35109t;
import p678j9.InterfaceC35110u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MissionNameEditActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public TextView f44283a;

    /* renamed from: b */
    public Button f44284b;

    /* renamed from: c */
    public EditText f44285c;

    /* renamed from: d */
    public InputMethodManager f44286d;

    /* renamed from: e */
    public View f44287e;

    /* renamed from: f */
    public ClassPPT f44288f;

    /* renamed from: g */
    public TextWatcher f44289g = new C12910a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionNameEditActivity$a */
    public class C12910a implements TextWatcher {
        public C12910a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            MissionNameEditActivity.this.m49893b5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionNameEditActivity$b */
    public class C12911b implements Observer<C35109t<ResponseData<Void>>> {

        /* renamed from: a */
        public final /* synthetic */ String f44291a;

        public C12911b(final String val$name) {
            this.f44291a = val$name;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<ResponseData<Void>> response) {
            MissionNameEditActivity.this.f44287e.setVisibility(8);
            if (!response.isSuccessful()) {
                MissionNameEditActivity missionNameEditActivity = MissionNameEditActivity.this;
                C6518a.m23606k(missionNameEditActivity, C37703b.m154883g(missionNameEditActivity, response.m139289q())).m23623s();
            } else {
                if (response.m139286g().status != 1) {
                    C6518a.m23606k(MissionNameEditActivity.this, response.m139286g().message).m23623s();
                    return;
                }
                MissionNameEditActivity.this.f44288f.setTitle(this.f44291a);
                Intent intent = new Intent();
                intent.putExtra(C6929b.f21816b, MissionNameEditActivity.this.f44288f);
                MissionNameEditActivity.this.setResult(-1, intent);
                MissionNameEditActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionNameEditActivity$c */
    public class C12912c implements InterfaceC35110u<ResponseData<Void>> {

        /* renamed from: a */
        public final /* synthetic */ Context f44293a;

        @Override // p678j9.InterfaceC35110u
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResponseData<Void> mo48250a(@NonNull ResponseBody rawBody) throws IOException {
            try {
                JSONObject jSONObject = new JSONObject(rawBody.string());
                int iOptInt = jSONObject.optInt("result");
                return new ResponseData<>(iOptInt, null, jSONObject.optString(iOptInt == 1 ? "msg" : "errorMsg"));
            } catch (Exception e11) {
                e11.printStackTrace();
                return new ResponseData<>(0, null, C37703b.m154883g(this.f44293a, e11));
            }
        }

        public C12912c(final Context val$appContext) {
            this.f44293a = val$appContext;
        }
    }

    /* renamed from: X4 */
    private void m49892X4() {
        this.f44286d.hideSoftInputFromWindow(this.f44285c.getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b5 */
    public void m49893b5() {
        this.f44284b.setText(C8207R.string.save);
        if (this.f44285c.getText().length() > 0) {
            this.f44284b.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f44284b.setVisibility(0);
        } else {
            this.f44284b.setTextColor(Color.parseColor("#999999"));
            this.f44284b.setVisibility(0);
        }
    }

    /* renamed from: c5 */
    private void m49894c5() {
        this.f44285c.setHint(getResources().getString(C8207R.string.rename_ppt_task));
        this.f44285c.setText(this.f44288f.getTitle());
        EditText editText = this.f44285c;
        editText.setSelection(editText.getText().length());
    }

    /* renamed from: e5 */
    private void m49895e5() {
        String strTrim = this.f44285c.getText().toString().trim();
        if (C6782k.m24737l(strTrim)) {
            C6518a.m23606k(this, getResources().getString(C8207R.string.rename_ppt_task)).m23623s();
        } else {
            m49896a5(strTrim);
        }
    }

    private void initView() {
        this.f44283a = (TextView) findViewById(C8207R.id.tvTitle);
        EditText editText = (EditText) findViewById(C8207R.id.editFileName);
        this.f44285c = editText;
        editText.addTextChangedListener(this.f44289g);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f44287e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f44284b = button;
        button.setVisibility(0);
        this.f44284b.setOnClickListener(this);
        ((Button) findViewById(C8207R.id.btnLeft)).setOnClickListener(this);
        ((ImageView) findViewById(C8207R.id.iv_delete)).setOnClickListener(this);
        this.f44283a.setText(getResources().getString(C8207R.string.topic_rename_folder));
        m49894c5();
        m49893b5();
    }

    /* renamed from: a5 */
    public final void m49896a5(final String name) {
        Context applicationContext = getApplicationContext();
        m49892X4();
        this.f44287e.setVisibility(0);
        C35095f.m139230l(C21883s.m86642D1()).m139280q(new FormBody.Builder().add("activeId", this.f44288f.getAid() + "").add("newName", name).build()).m139277n().m139171a().m139159d(new C12912c(applicationContext)).observe(this, new C12911b(name));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnRight) {
            m49895e5();
        } else if (v11.getId() == C8207R.id.iv_delete) {
            this.f44285c.setText("");
        } else if (v11.getId() == C8207R.id.btnLeft) {
            m49892X4();
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_common_edit_name);
        Intent intent = getIntent();
        if (intent != null) {
            this.f44288f = (ClassPPT) intent.getParcelableExtra(C6929b.f21816b);
        }
        initView();
        this.f44286d = (InputMethodManager) getApplicationContext().getSystemService("input_method");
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
