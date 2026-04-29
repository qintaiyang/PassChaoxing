package com.chaoxing.mobile.login.personalInfo;

import android.app.Activity;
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
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.viewmodel.PersonViewModel;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.taobao.accs.common.Constants;
import ie.C33960f;
import java.util.Objects;
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PersonDescriptionEditActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: j */
    public static final int f59734j = 50;

    /* renamed from: a */
    public CToolbar f59735a;

    /* renamed from: b */
    public EditText f59736b;

    /* renamed from: c */
    public ImageView f59737c;

    /* renamed from: d */
    public View f59738d;

    /* renamed from: e */
    public Activity f59739e;

    /* renamed from: f */
    public Account f59740f;

    /* renamed from: g */
    public PersonViewModel f59741g;

    /* renamed from: h */
    public final TextWatcher f59742h = new C16794b();

    /* renamed from: i */
    public CToolbar.InterfaceC8173c f59743i = new C16795c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonDescriptionEditActivity$a */
    public class C16793a extends InputFilter.LengthFilter {
        public C16793a(int max) {
            super(max);
        }

        @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            CharSequence charSequenceFilter = super.filter(source, start, end, dest, dstart, dend);
            if (charSequenceFilter == null) {
                return null;
            }
            if (!TextUtils.equals(charSequenceFilter, source)) {
                C6518a.m23606k(PersonDescriptionEditActivity.this.f59739e, String.format(PersonDescriptionEditActivity.this.getString(C8207R.string.commen_tip_text_more), 50)).m23623s();
            }
            return charSequenceFilter;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonDescriptionEditActivity$b */
    public class C16794b implements TextWatcher {
        public C16794b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            PersonDescriptionEditActivity.this.m65076c5(!Objects.equals(s11.toString().trim(), PersonDescriptionEditActivity.this.f59740f.getDept()));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonDescriptionEditActivity$c */
    public class C16795c implements CToolbar.InterfaceC8173c {
        public C16795c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == PersonDescriptionEditActivity.this.f59735a.getLeftAction()) {
                PersonDescriptionEditActivity.this.finish();
            } else if (view == PersonDescriptionEditActivity.this.f59735a.getRightAction()) {
                C37443h.m153810a(PersonDescriptionEditActivity.this.getWindow().getDecorView());
                PersonDescriptionEditActivity.this.m65077e5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonDescriptionEditActivity$d */
    public class C16796d implements Observer<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ String f59747a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonDescriptionEditActivity$d$a */
        public class a implements InterfaceC24070g0 {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                account.setDept(C16796d.this.f59747a);
                return true;
            }
        }

        public C16796d(final String val$description) {
            this.f59747a = val$description;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult result) {
            PersonDescriptionEditActivity.this.f59738d.setVisibility(8);
            if (result.getResult() == 1) {
                AccountManager.m97946E().m98006X0(new a());
                PersonDescriptionEditActivity.this.f59739e.finish();
            } else {
                String errorMsg = result.getErrorMsg();
                if (C33960f.m137127c(errorMsg)) {
                    errorMsg = PersonDescriptionEditActivity.this.getString(C8207R.string.description_deit_fail);
                }
                C6518a.m23606k(PersonDescriptionEditActivity.this.f59739e, errorMsg).m23623s();
            }
            PersonDescriptionEditActivity.this.f59735a.getRightAction().setClickable(true);
        }
    }

    private void initView() {
        String dept;
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f59735a = cToolbar;
        cToolbar.getRightAction().setText(C8207R.string.done);
        this.f59735a.getRightAction().setVisibility(0);
        m65076c5(false);
        EditText editText = (EditText) findViewById(C8207R.id.editName);
        this.f59736b = editText;
        editText.setHint(C8207R.string.description_edit_hint);
        this.f59736b.setFilters(new InputFilter[]{new C16793a(50)});
        this.f59736b.requestFocus();
        this.f59737c = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f59738d = findViewById(C8207R.id.pbWait);
        this.f59735a.setTitle(C8207R.string.description_edit_title);
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra != null) {
            this.f59740f = (Account) bundleExtra.getParcelable(Constants.KEY_USER_ID);
        }
        Account account = this.f59740f;
        if (account == null || C33960f.m137127c(account.getDept())) {
            dept = "";
        } else {
            dept = this.f59740f.getDept();
            if (!C33960f.m137127c(dept) && dept.length() > 50) {
                dept = dept.substring(0, 50);
            }
        }
        this.f59736b.setText(dept);
        this.f59736b.setSelection(dept.length());
        this.f59735a.setOnActionClickListener(this.f59743i);
        this.f59737c.setOnClickListener(this);
        this.f59736b.addTextChangedListener(this.f59742h);
    }

    /* renamed from: c5 */
    public final void m65076c5(boolean enable) {
        this.f59735a.getRightAction().setTextColor(enable ? -16737793 : -6710887);
        this.f59735a.getRightAction().setEnabled(enable);
    }

    /* renamed from: e5 */
    public final void m65077e5() {
        String strTrim = this.f59736b.getText().toString().trim();
        if (TextUtils.equals(strTrim, this.f59740f.getDept())) {
            C6518a.m23605j(this, C8207R.string.description_edit_tip).m23623s();
            return;
        }
        this.f59735a.getRightAction().setClickable(false);
        ((TextView) this.f59738d.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.description_edit_wait);
        this.f59738d.setVisibility(0);
        this.f59741g.m65283i(strTrim, this).observe(this, new C16796d(strTrim));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        C37443h.m153810a(getWindow().getDecorView());
        super.finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f59737c) {
            this.f59736b.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_person_name_edit);
        this.f59739e = this;
        this.f59741g = (PersonViewModel) new ViewModelProvider(this).get(PersonViewModel.class);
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
