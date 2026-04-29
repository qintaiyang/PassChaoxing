package com.chaoxing.study.account.sample;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24052R;
import com.chaoxing.study.account.C24066e0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SampleLoginActivity extends AppCompatActivity {

    /* renamed from: a */
    public EditText f90699a;

    /* renamed from: b */
    public EditText f90700b;

    /* renamed from: c */
    public Button f90701c;

    /* renamed from: d */
    public View f90702d;

    /* renamed from: e */
    public View.OnClickListener f90703e = new ViewOnClickListenerC24105b();

    /* renamed from: f */
    public TextView.OnEditorActionListener f90704f = new C24106c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.sample.SampleLoginActivity$a */
    public class C24104a implements InterfaceC24057a {
        public C24104a() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            SampleLoginActivity.this.finish();
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            SampleLoginActivity.this.finish();
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: d */
        public void mo31479d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.account.sample.SampleLoginActivity$b */
    public class ViewOnClickListenerC24105b implements View.OnClickListener {
        public ViewOnClickListenerC24105b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view.getId() == C24052R.id.btn_sign_in) {
                SampleLoginActivity.this.m98160U4();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.sample.SampleLoginActivity$c */
    public class C24106c implements TextView.OnEditorActionListener {
        public C24106c() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (textView.getId() == C24052R.id.et_password) {
                if (i11 == 6 || i11 == 0) {
                    SampleLoginActivity.this.m98160U4();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.sample.SampleLoginActivity$d */
    public class C24107d extends C24066e0 {
        public C24107d() {
        }

        @Override // com.chaoxing.study.account.C24066e0, com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: a */
        public void mo31514a() {
            SampleLoginActivity.this.finish();
        }

        @Override // com.chaoxing.study.account.C24066e0, com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: c */
        public void mo31515c(String str) {
            SampleLoginActivity.this.f90702d.setVisibility(8);
            C6518a.m23606k(SampleLoginActivity.this, str).m23623s();
        }

        @Override // com.chaoxing.study.account.C24066e0, com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: d */
        public void mo66600d() {
            ((InputMethodManager) SampleLoginActivity.this.getSystemService("input_method")).hideSoftInputFromWindow(SampleLoginActivity.this.f90700b.getWindowToken(), 0);
            SampleLoginActivity.this.f90702d.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U4 */
    public void m98160U4() {
        EditText editText;
        String strTrim = this.f90699a.getText().toString().trim();
        String string = this.f90700b.getText().toString();
        boolean z11 = true;
        if (C33960f.m137127c(strTrim)) {
            this.f90699a.setError("账号不能为空");
            editText = this.f90699a;
        } else if (C33960f.m137129e(string)) {
            this.f90700b.setError("密码不能为空");
            editText = this.f90700b;
        } else {
            z11 = false;
            editText = null;
        }
        if (z11) {
            editText.requestFocus();
        } else {
            AccountManager.m97946E().m98030q0(this, strTrim, null, string, new C24107d());
        }
    }

    /* renamed from: W4 */
    private void m98161W4() {
        AccountManager.m97946E().m98021l(this, new C24104a());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!AccountManager.m97946E().m98017h0()) {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C24052R.layout.study_account_activity_simple_login);
        this.f90699a = (EditText) findViewById(C24052R.id.et_account);
        EditText editText = (EditText) findViewById(C24052R.id.et_password);
        this.f90700b = editText;
        editText.setOnEditorActionListener(this.f90704f);
        Button button = (Button) findViewById(C24052R.id.btn_sign_in);
        this.f90701c = button;
        button.setOnClickListener(this.f90703e);
        View viewFindViewById = findViewById(C24052R.id.loading_view);
        this.f90702d = viewFindViewById;
        viewFindViewById.setVisibility(8);
        m98161W4();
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
