package com.chaoxing.mobile.login.personalInfo;

import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PersonSexEditActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public CToolbar f59817a;

    /* renamed from: b */
    public View f59818b;

    /* renamed from: c */
    public TextView f59819c;

    /* renamed from: d */
    public TextView f59820d;

    /* renamed from: e */
    public View f59821e;

    /* renamed from: f */
    public View f59822f;

    /* renamed from: g */
    public Account f59823g;

    /* renamed from: h */
    public int f59824h;

    /* renamed from: i */
    public PersonViewModel f59825i;

    /* renamed from: j */
    public CToolbar.InterfaceC8173c f59826j = new C16817a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonSexEditActivity$a */
    public class C16817a implements CToolbar.InterfaceC8173c {
        public C16817a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == PersonSexEditActivity.this.f59817a.getLeftAction()) {
                PersonSexEditActivity.this.finish();
            } else if (view == PersonSexEditActivity.this.f59817a.getRightAction()) {
                PersonSexEditActivity.this.m65141a5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonSexEditActivity$b */
    public class C16818b implements Observer<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ int f59828a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonSexEditActivity$b$a */
        public class a implements InterfaceC24070g0 {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                account.setSex(C16818b.this.f59828a);
                return true;
            }
        }

        public C16818b(final int val$sex) {
            this.f59828a = val$sex;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult result) {
            PersonSexEditActivity.this.f59822f.setVisibility(8);
            if (result.getResult() == 1) {
                AccountManager.m97946E().m98006X0(new a());
                String msg = result.getMsg();
                if (C33960f.m137127c(msg)) {
                    msg = "修改成功";
                }
                C6518a.m23606k(PersonSexEditActivity.this, msg).m23623s();
                PersonSexEditActivity.this.finish();
            } else {
                String errorMsg = result.getErrorMsg();
                if (C33960f.m137127c(errorMsg)) {
                    errorMsg = "修改失败";
                }
                C6518a.m23606k(PersonSexEditActivity.this, errorMsg).m23623s();
            }
            PersonSexEditActivity.this.f59817a.getRightAction().setClickable(true);
        }
    }

    /* renamed from: X4 */
    public final void m65140X4(int sex) {
        if (sex == 1) {
            this.f59819c.setVisibility(0);
            this.f59820d.setVisibility(8);
        } else if (sex == 0) {
            this.f59819c.setVisibility(8);
            this.f59820d.setVisibility(0);
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f59817a = cToolbar;
        cToolbar.getRightAction().setTextColor(Color.parseColor("#0099ff"));
        this.f59817a.getRightAction().setText(getString(C8207R.string.comment_done));
        this.f59817a.getRightAction().setVisibility(0);
        this.f59818b = findViewById(C8207R.id.rlMale);
        this.f59819c = (TextView) findViewById(C8207R.id.tvMaleCheck);
        this.f59821e = findViewById(C8207R.id.rlFemale);
        this.f59820d = (TextView) findViewById(C8207R.id.tvFemaleCheck);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f59822f = viewFindViewById;
        viewFindViewById.setClickable(true);
        this.f59817a.setTitle("");
        int sex = this.f59823g.getSex();
        int i11 = (sex == 1 || sex == 0) ? sex : 1;
        this.f59824h = i11;
        m65140X4(i11);
        this.f59817a.setOnActionClickListener(this.f59826j);
        this.f59818b.setOnClickListener(this);
        this.f59821e.setOnClickListener(this);
    }

    /* renamed from: a5 */
    public final void m65141a5() {
        int i11 = this.f59824h;
        if (i11 == this.f59823g.getSex()) {
            finish();
            return;
        }
        this.f59817a.getRightAction().setClickable(false);
        this.f59822f.setVisibility(0);
        this.f59825i.m65286l(i11, this).observe(this, new C16818b(i11));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f59818b) {
            this.f59824h = 1;
            m65140X4(1);
        } else if (v11 == this.f59821e) {
            this.f59824h = 0;
            m65140X4(0);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Account account;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_person_sex_edit);
        this.f59825i = (PersonViewModel) new ViewModelProvider(this).get(PersonViewModel.class);
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra != null) {
            account = (Account) bundleExtra.getParcelable(Constants.KEY_USER_ID);
        } else {
            account = null;
        }
        if (account == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            this.f59823g = account;
            initView();
            NBSAppInstrumentation.activityCreateEndIns();
        }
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
