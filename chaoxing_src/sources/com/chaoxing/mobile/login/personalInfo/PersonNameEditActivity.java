package com.chaoxing.mobile.login.personalInfo;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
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
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PersonNameEditActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: i */
    public static final int f59804i = 48;

    /* renamed from: a */
    public CToolbar f59805a;

    /* renamed from: b */
    public EditText f59806b;

    /* renamed from: c */
    public ImageView f59807c;

    /* renamed from: d */
    public View f59808d;

    /* renamed from: e */
    public Activity f59809e;

    /* renamed from: f */
    public Account f59810f;

    /* renamed from: g */
    public PersonViewModel f59811g;

    /* renamed from: h */
    public CToolbar.InterfaceC8173c f59812h = new C16815a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonNameEditActivity$a */
    public class C16815a implements CToolbar.InterfaceC8173c {
        public C16815a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == PersonNameEditActivity.this.f59805a.getLeftAction()) {
                PersonNameEditActivity.this.finish();
            } else if (view == PersonNameEditActivity.this.f59805a.getRightAction()) {
                C37443h.m153810a(PersonNameEditActivity.this.getWindow().getDecorView());
                PersonNameEditActivity.this.m65135a5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonNameEditActivity$b */
    public class C16816b implements Observer<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ String f59814a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonNameEditActivity$b$a */
        public class a implements InterfaceC24070g0 {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                account.setName(C16816b.this.f59814a);
                return true;
            }
        }

        public C16816b(final String val$newName) {
            this.f59814a = val$newName;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult result) {
            PersonNameEditActivity.this.f59808d.setVisibility(8);
            if (result.getResult() == 1) {
                AccountManager.m97946E().m98006X0(new a());
                PersonNameEditActivity.this.f59809e.finish();
            } else {
                String errorMsg = result.getErrorMsg();
                if (C33960f.m137127c(errorMsg)) {
                    errorMsg = "修改失败";
                }
                C6518a.m23606k(PersonNameEditActivity.this.f59809e, errorMsg).m23623s();
            }
            PersonNameEditActivity.this.f59805a.getRightAction().setClickable(true);
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f59805a = cToolbar;
        cToolbar.getRightAction().setTextColor(Color.parseColor("#0099ff"));
        this.f59805a.getRightAction().setText(C8207R.string.commen_Save);
        this.f59805a.getRightAction().setVisibility(0);
        EditText editText = (EditText) findViewById(C8207R.id.editName);
        this.f59806b = editText;
        editText.requestFocus();
        this.f59806b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(48)});
        this.f59807c = (ImageView) findViewById(C8207R.id.iv_delete);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f59808d = viewFindViewById;
        viewFindViewById.setClickable(true);
        this.f59805a.setTitle("姓名修改");
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra != null) {
            this.f59810f = (Account) bundleExtra.getParcelable(Constants.KEY_USER_ID);
        }
        Account account = this.f59810f;
        String name = account != null ? account.getName() : "";
        String strSubstring = name != null ? name : "";
        if (strSubstring.length() > 48) {
            strSubstring = strSubstring.substring(0, 48);
        }
        this.f59806b.setText(strSubstring);
        EditText editText2 = this.f59806b;
        editText2.setSelection(editText2.length());
        this.f59805a.setOnActionClickListener(this.f59812h);
        this.f59807c.setOnClickListener(this);
    }

    /* renamed from: a5 */
    public final void m65135a5() {
        String strTrim = this.f59806b.getText().toString().trim();
        if (TextUtils.equals(strTrim, this.f59810f.getName())) {
            finish();
            return;
        }
        this.f59805a.getRightAction().setClickable(false);
        ((TextView) this.f59808d.findViewById(C8207R.id.tvLoading)).setText("正在修改信息，请稍候…");
        this.f59808d.setVisibility(0);
        this.f59811g.m65284j(strTrim, this).observe(this, new C16816b(strTrim));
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
        if (v11 == this.f59807c) {
            this.f59806b.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_person_name_edit);
        this.f59809e = this;
        this.f59811g = (PersonViewModel) new ViewModelProvider(this).get(PersonViewModel.class);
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
