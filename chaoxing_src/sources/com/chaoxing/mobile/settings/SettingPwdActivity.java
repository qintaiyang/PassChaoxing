package com.chaoxing.mobile.settings;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.branch.viewmodel.SettingViewModel;
import com.chaoxing.mobile.settings.loader.SetPwdResult;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerShowSoftKeyActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SettingPwdActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: m */
    public static final String f81064m = "https://passport2-api.chaoxing.com/pwd/getpwdforapp?t=1";

    /* renamed from: a */
    public CToolbar f81065a;

    /* renamed from: b */
    public EditText f81066b;

    /* renamed from: c */
    public EditText f81067c;

    /* renamed from: d */
    public View f81068d;

    /* renamed from: e */
    public Button f81069e;

    /* renamed from: f */
    public View f81070f;

    /* renamed from: g */
    public TextView f81071g;

    /* renamed from: h */
    public ImageView f81072h;

    /* renamed from: i */
    public ImageView f81073i;

    /* renamed from: j */
    public SettingViewModel f81074j;

    /* renamed from: k */
    public int f81075k = 0;

    /* renamed from: l */
    public CToolbar.InterfaceC8173c f81076l = new C21940a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SettingPwdActivity$a */
    public class C21940a implements CToolbar.InterfaceC8173c {
        public C21940a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == SettingPwdActivity.this.f81065a.getLeftAction()) {
                SettingPwdActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SettingPwdActivity$b */
    public class C21941b implements Observer<SetPwdResult> {
        public C21941b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable SetPwdResult data) {
            SettingPwdActivity.this.f81070f.setVisibility(8);
            if (data.getResult()) {
                SettingPwdActivity settingPwdActivity = SettingPwdActivity.this;
                C6518a.m23606k(settingPwdActivity, settingPwdActivity.getString(C8207R.string.my_modify_message_success)).m23623s();
                SettingPwdActivity.this.setResult(-1);
                SettingPwdActivity.this.finish();
                return;
            }
            String mes = data.getMes();
            if (C26117w.m106865q(mes)) {
                mes = data.getErrorMsg();
                if (C26117w.m106865q(mes)) {
                    mes = "修改失败";
                }
            }
            C6518a.m23606k(SettingPwdActivity.this, mes).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SettingPwdActivity$c */
    public class ViewOnFocusChangeListenerC21942c implements View.OnFocusChangeListener {

        /* renamed from: a */
        public ImageView f81079a;

        /* renamed from: b */
        public EditText f81080b;

        public ViewOnFocusChangeListenerC21942c(ImageView ivClear, EditText etText) {
            this.f81079a = ivClear;
            this.f81080b = etText;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v11, boolean hasFocus) {
            int length = this.f81080b.getText().toString().length();
            if (!hasFocus || length <= 0) {
                this.f81079a.setVisibility(8);
            } else {
                this.f81079a.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SettingPwdActivity$d */
    public class C21943d implements TextWatcher {

        /* renamed from: a */
        public ImageView f81082a;

        public C21943d(ImageView ivClear) {
            this.f81082a = ivClear;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11.toString().length() > 0) {
                this.f81082a.setVisibility(0);
            } else {
                this.f81082a.setVisibility(8);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* renamed from: W4 */
    private void m87599W4() {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (getCurrentFocus() != null) {
            inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
    }

    private void initView() {
        this.f81065a = (CToolbar) findViewById(C8207R.id.topBar);
        this.f81066b = (EditText) findViewById(C8207R.id.etAccount_oldPwd);
        this.f81067c = (EditText) findViewById(C8207R.id.etNewPwd);
        this.f81068d = findViewById(C8207R.id.llOldPwd);
        this.f81069e = (Button) findViewById(C8207R.id.btnSetPwd);
        this.f81070f = findViewById(C8207R.id.vWaiting);
        this.f81071g = (TextView) findViewById(C8207R.id.tvForgetPwd);
        this.f81072h = (ImageView) findViewById(C8207R.id.ivClearOld);
        this.f81073i = (ImageView) findViewById(C8207R.id.ivClearNew);
        String string = this.f81071g.getText().toString();
        SpannableString spannableString = new SpannableString(string);
        if (Locale.getDefault().getLanguage().equals("zh")) {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), string.length() - 5, string.length(), 33);
        } else {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, string.length(), 33);
        }
        this.f81071g.setText(spannableString);
        this.f81065a.setOnActionClickListener(this.f81076l);
        this.f81069e.setOnClickListener(this);
        this.f81071g.setOnClickListener(this);
        EditText editText = this.f81066b;
        editText.setOnFocusChangeListener(new ViewOnFocusChangeListenerC21942c(this.f81072h, editText));
        this.f81066b.addTextChangedListener(new C21943d(this.f81072h));
        EditText editText2 = this.f81067c;
        editText2.setOnFocusChangeListener(new ViewOnFocusChangeListenerC21942c(this.f81073i, editText2));
        this.f81067c.addTextChangedListener(new C21943d(this.f81073i));
        this.f81072h.setOnClickListener(this);
        this.f81073i.setOnClickListener(this);
    }

    /* renamed from: X4 */
    public final void m87601X4() {
        String string = this.f81066b.getText().toString();
        String string2 = this.f81067c.getText().toString();
        if (this.f81075k == 0) {
            string = null;
        }
        if (m87604e5(string, string2)) {
            m87602a5(string, string2);
        }
    }

    /* renamed from: c5 */
    public final void m87603c5() {
        Intent intent = new Intent(this, (Class<?>) WebAppViewerShowSoftKeyActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(f81064m);
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: b5 */
    private void m87600b5() {
        this.f81075k = getIntent().getIntExtra("modify", 0);
        this.f81065a.setTitle(getResources().getString(C8207R.string.my_modify_message));
        this.f81068d.setVisibility(0);
    }

    /* renamed from: a5 */
    public final void m87602a5(String oldPwd, String newPwd) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        ((TextView) this.f81070f.findViewById(C8207R.id.tvLoading)).setText("正在设置密码…");
        this.f81070f.setVisibility(0);
        this.f81074j.m65677b(oldPwd, newPwd).observe(this, new C21941b());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final boolean m87604e5(String oldPwd, String firstNewPwd) {
        if (C26117w.m106865q(oldPwd)) {
            C6518a.m23606k(this, "请输入原密码").m23623s();
            return false;
        }
        if (C26117w.m106865q(firstNewPwd)) {
            C6518a.m23606k(this, getString(C8207R.string.persioninfo_inputpws)).m23623s();
            return false;
        }
        if (!firstNewPwd.matches("^(?![0-9]+$)(?![a-z]+$)(?![A-Z]+$)(?!([^(0-9a-zA-Z)])+$)^.{8,16}$")) {
            C6518a.m23606k(this, getString(C8207R.string.persioninfo_pwd_wrong)).m23623s();
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f81069e) {
            m87599W4();
            m87601X4();
        } else if (v11 == this.f81071g) {
            if (C26117w.m106865q(AccountManager.m97946E().m97969F().getPhone()) && C26117w.m106865q(AccountManager.m97946E().m97969F().getEmail())) {
                C6518a.m23605j(this, C8207R.string.setpwd_account_null_tip).m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m87603c5();
        } else if (v11 == this.f81072h) {
            this.f81066b.setText("");
        } else if (v11 == this.f81073i) {
            this.f81067c.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.fragment_setting_pwd);
        this.f81074j = (SettingViewModel) new ViewModelProvider(this).get(SettingViewModel.class);
        initView();
        m87600b5();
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
