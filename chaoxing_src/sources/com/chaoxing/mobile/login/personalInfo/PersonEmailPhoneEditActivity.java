package com.chaoxing.mobile.login.personalInfo;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.login.C16764l;
import com.chaoxing.mobile.login.viewmodel.PersonViewModel;
import com.chaoxing.mobile.study.account.C22101g;
import com.chaoxing.mobile.study.account.NationalCode;
import com.chaoxing.mobile.study.account.NationalCodeActivity;
import com.chaoxing.mobile.study.bean.LoginConfig;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.InterfaceC24113y;
import com.chaoxing.study.account.model.Account;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p740le.C37443h;
import p807oa.C38122a;
import p807oa.C38123b;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PersonEmailPhoneEditActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: t */
    public static final int f59750t = 47873;

    /* renamed from: a */
    public CToolbar f59751a;

    /* renamed from: b */
    public EditText f59752b;

    /* renamed from: c */
    public EditText f59753c;

    /* renamed from: d */
    public Button f59754d;

    /* renamed from: e */
    public TextView f59755e;

    /* renamed from: f */
    public View f59756f;

    /* renamed from: g */
    public ImageView f59757g;

    /* renamed from: h */
    public TextView f59758h;

    /* renamed from: i */
    public Button f59759i;

    /* renamed from: j */
    public TextView f59760j;

    /* renamed from: k */
    public Account f59761k;

    /* renamed from: l */
    public Activity f59762l;

    /* renamed from: m */
    public C16764l f59763m;

    /* renamed from: p */
    public PersonViewModel f59766p;

    /* renamed from: n */
    public int f59764n = 60;

    /* renamed from: o */
    public String f59765o = "86";

    /* renamed from: q */
    public LoginConfig f59767q = C22101g.m88043b().m88044c().getValue();

    /* renamed from: r */
    public CToolbar.InterfaceC8173c f59768r = new C16804h();

    /* renamed from: s */
    public C16764l.b f59769s = new C16800d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$a */
    public class C16797a implements C40279a.f {
        public C16797a() {
        }

        @Override // tf.C40279a.f
        /* renamed from: b */
        public void mo65113b(String title, int right) {
            PersonEmailPhoneEditActivity.this.m65100E5();
        }

        @Override // tf.C40279a.f
        /* renamed from: a */
        public void mo65112a(String title, int left) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$b */
    public class C16798b implements Observer<ReponseResult> {

        /* renamed from: a */
        public final /* synthetic */ int f59771a;

        public C16798b(final int val$type) {
            this.f59771a = val$type;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ReponseResult reponseResult) {
            PersonEmailPhoneEditActivity.this.f59756f.setVisibility(8);
            if (reponseResult.getResult() != 1) {
                String errorMsg = reponseResult.getErrorMsg();
                if (C33960f.m137127c(errorMsg)) {
                    errorMsg = "失败了，稍后重试吧";
                }
                C6518a.m23606k(PersonEmailPhoneEditActivity.this.f59762l, errorMsg).m23623s();
                return;
            }
            int i11 = this.f59771a;
            if (i11 == 1) {
                PersonEmailPhoneEditActivity.this.m65098A5();
            } else if (i11 == 3) {
                PersonEmailPhoneEditActivity.this.m65111z5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$c */
    public class RunnableC16799c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16799c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("refreshFromNet", true);
            intent.putExtra("args", bundle);
            PersonEmailPhoneEditActivity.this.f59762l.setResult(-1, intent);
            PersonEmailPhoneEditActivity.this.f59762l.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$d */
    public class C16800d implements C16764l.b {
        public C16800d() {
        }

        @Override // com.chaoxing.mobile.login.C16764l.b
        /* renamed from: a */
        public void mo34458a(int time) {
            PersonEmailPhoneEditActivity.this.f59754d.setText(time + "s后重新获取");
        }

        @Override // com.chaoxing.mobile.login.C16764l.b
        /* renamed from: b */
        public void mo34459b() {
            PersonEmailPhoneEditActivity.this.m65107v5(false);
        }

        @Override // com.chaoxing.mobile.login.C16764l.b
        /* renamed from: c */
        public void mo34460c() {
            PersonEmailPhoneEditActivity.this.m65107v5(true);
            PersonEmailPhoneEditActivity.this.f59754d.setText("重新获取");
            if ("86".equals(PersonEmailPhoneEditActivity.this.f59765o) && PersonEmailPhoneEditActivity.this.f59767q != null && PersonEmailPhoneEditActivity.this.f59767q.isAllowVoice()) {
                PersonEmailPhoneEditActivity.this.f59755e.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$e */
    public class C16801e implements Observer<LoginConfig> {
        public C16801e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LoginConfig loginConfig) {
            PersonEmailPhoneEditActivity.this.f59767q = loginConfig;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$f */
    public class C16802f extends ClickableSpan {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$f$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                PersonEmailPhoneEditActivity.this.m65106u5();
            }
        }

        public C16802f() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            new AlertDialog.Builder(PersonEmailPhoneEditActivity.this).setTitle(C8207R.string.login_request_voice_code).setMessage(C8207R.string.login_request_voice_code_hint).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(C8207R.string.login_answer, new a()).show();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$g */
    public class C16803g implements TextWatcher {

        /* renamed from: a */
        public final /* synthetic */ ImageView f59777a;

        public C16803g(final ImageView val$ivDelete) {
            this.f59777a = val$ivDelete;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C33960f.m137127c(s11.toString())) {
                this.f59777a.setVisibility(8);
            } else {
                this.f59777a.setVisibility(0);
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
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$h */
    public class C16804h implements CToolbar.InterfaceC8173c {
        public C16804h() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == PersonEmailPhoneEditActivity.this.f59751a.getLeftAction()) {
                PersonEmailPhoneEditActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$i */
    public class C16805i implements InterfaceC24113y {
        public C16805i() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        /* renamed from: a */
        public void mo65116a() {
            PersonEmailPhoneEditActivity.this.m65107v5(false);
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        public void onError(String s11) {
            PersonEmailPhoneEditActivity.this.m65107v5(true);
            C6518a.m23606k(PersonEmailPhoneEditActivity.this.f59762l, s11).m23623s();
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        public void onSuccess(String s11) {
            PersonEmailPhoneEditActivity.this.f59763m.m64980h(PersonEmailPhoneEditActivity.this.f59764n, 1);
            C6518a.m23606k(PersonEmailPhoneEditActivity.this.f59762l, s11).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$j */
    public class C16806j implements InterfaceC24113y {
        public C16806j() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        public void onError(String s11) {
            C6518a.m23606k(PersonEmailPhoneEditActivity.this.f59762l, s11).m23623s();
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        public void onSuccess(String s11) {
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        /* renamed from: a */
        public void mo65116a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$k */
    public class C16807k implements Observer<PhoneEditResult> {
        public C16807k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable PhoneEditResult phoneEditResult) {
            PersonEmailPhoneEditActivity.this.m65103H5(phoneEditResult);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$l */
    public class C16808l implements InterfaceC24070g0 {

        /* renamed from: a */
        public final /* synthetic */ String f59783a;

        public C16808l(final String val$account) {
            this.f59783a = val$account;
        }

        @Override // com.chaoxing.study.account.InterfaceC24070g0
        /* renamed from: a */
        public boolean mo65079a(Account cAccount) {
            PersonEmailPhoneEditActivity.this.f59761k.setPhone(this.f59783a);
            cAccount.setPhone(this.f59783a);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity$m */
    public class C16809m implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ PhoneEditResult f59785a;

        public C16809m(final PhoneEditResult val$data) {
            this.f59785a = val$data;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            String mergeUrl;
            int i11 = 1;
            if (PersonEmailPhoneEditActivity.this.getString(C8207R.string.update_this_phone).equals(item)) {
                mergeUrl = this.f59785a.getChangeUrl();
            } else if (PersonEmailPhoneEditActivity.this.getString(C8207R.string.bind_this_phone).equals(item)) {
                mergeUrl = this.f59785a.getMergeUrl();
                i11 = 3;
            } else {
                mergeUrl = "";
            }
            PersonEmailPhoneEditActivity.this.m65108w5(mergeUrl, i11);
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    private void initView() {
        this.f59751a = (CToolbar) findViewById(C8207R.id.topBar);
        EditText editText = (EditText) findViewById(C8207R.id.etEmail_phone);
        this.f59752b = editText;
        editText.requestFocus();
        this.f59753c = (EditText) findViewById(C8207R.id.etValid_code);
        this.f59754d = (Button) findViewById(C8207R.id.getValidCode);
        this.f59755e = (TextView) findViewById(C8207R.id.tv_request_code_by_voice);
        this.f59755e.setText(C38122a.m156914g().m156916b(C38123b.m156923c(getString(C8207R.string.login_request_code_try_)).m156927b(new ForegroundColorSpan(-6710887), 33).m156928c()).m156916b(C38123b.m156923c(getString(C8207R.string.login_request_by_voice)).m156927b(new C16802f(), 33).m156928c()).m156917c());
        this.f59755e.setMovementMethod(LinkMovementMethod.getInstance());
        this.f59755e.setHighlightColor(0);
        this.f59755e.setVisibility(4);
        this.f59756f = findViewById(C8207R.id.pbWait);
        this.f59757g = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f59758h = (TextView) findViewById(C8207R.id.tv_national_code);
        this.f59759i = (Button) findViewById(C8207R.id.btnOk);
        this.f59760j = (TextView) findViewById(C8207R.id.tvTip);
        if (!C33960f.m137127c(this.f59761k.getPhone()) || C33960f.m137127c(this.f59761k.getStudentcode())) {
            this.f59751a.setTitle(C8207R.string.title_vali_phone);
        } else {
            this.f59760j.setVisibility(8);
            this.f59751a.setTitle(C8207R.string.title_add_phone);
        }
        this.f59752b.setHint(C8207R.string.input_new_phone);
        this.f59758h.setVisibility(0);
        this.f59758h.setOnClickListener(this);
        if (C33960f.m137127c(this.f59752b.getText().toString())) {
            this.f59757g.setVisibility(8);
        }
        m65099C5(this.f59752b, this.f59757g);
        this.f59754d.setOnClickListener(this);
        this.f59757g.setOnClickListener(this);
        this.f59751a.setOnActionClickListener(this.f59768r);
        this.f59759i.setOnClickListener(this);
    }

    /* renamed from: A5 */
    public final void m65098A5() {
        AccountManager.m97946E().m98006X0(new C16808l(this.f59752b.getText().toString()));
        this.f59762l.finish();
    }

    /* renamed from: C5 */
    public final void m65099C5(final EditText editText, final ImageView ivDelete) {
        editText.addTextChangedListener(new C16803g(ivDelete));
    }

    /* renamed from: E5 */
    public final void m65100E5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.bind_account_dialog_tip);
        customerDialog.m24867L(C8207R.string.confirm, null);
        customerDialog.show();
    }

    /* renamed from: F5 */
    public final void m65101F5(PhoneEditResult data) {
        C40279a c40279a = new C40279a();
        c40279a.m163557B(this, m65109x5(), getString(C8207R.string.phone_exist_tip), false);
        c40279a.m163574x(new C16809m(data));
        c40279a.m163573w(new C16797a());
        c40279a.m163576z(findViewById(C8207R.id.rlParent));
    }

    /* renamed from: G5 */
    public final void m65102G5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.bind_account_common_tip);
        customerDialog.m24867L(C8207R.string.confirm, null);
        customerDialog.show();
    }

    /* renamed from: H5 */
    public final void m65103H5(PhoneEditResult data) {
        this.f59756f.setVisibility(8);
        if (data.getResult() != 1) {
            String errorMsg = data.getErrorMsg();
            if (C33960f.m137127c(errorMsg)) {
                errorMsg = "修改失败";
            }
            C6518a.m23606k(this.f59762l, errorMsg).m23623s();
        } else if (data.getType() == 1) {
            m65098A5();
        } else {
            m65101F5(data);
        }
        this.f59751a.getRightAction().setClickable(true);
    }

    /* renamed from: J5 */
    public String m65105J5() {
        String string = this.f59752b.getText().toString();
        if (C33960f.m137129e(string)) {
            C6518a.m23605j(this.f59762l, C8207R.string.input_phone).m23623s();
            return null;
        }
        if (!string.equals(this.f59761k.getPhone())) {
            return string;
        }
        m65102G5();
        return null;
    }

    /* renamed from: v5 */
    public final void m65107v5(boolean isClickable) {
        if (isClickable) {
            this.f59754d.setClickable(true);
            this.f59754d.setTextColor(Color.parseColor("#0099ff"));
        } else {
            this.f59754d.setClickable(false);
            this.f59754d.setTextColor(Color.parseColor("#999999"));
        }
    }

    /* renamed from: w5 */
    public final void m65108w5(String url, int type) {
        this.f59756f.setVisibility(0);
        this.f59766p.m65275a(getApplicationContext(), url).observe(this, new C16798b(type));
    }

    /* renamed from: x5 */
    public final List<BottomItem> m65109x5() {
        BottomItem bottomItem = new BottomItem();
        bottomItem.setTitle(getString(C8207R.string.update_this_phone));
        BottomItem bottomItem2 = new BottomItem();
        bottomItem2.setRight(C8207R.drawable.bind_account_tip);
        bottomItem2.setTitle(getString(C8207R.string.bind_this_phone));
        ArrayList arrayList = new ArrayList();
        arrayList.add(bottomItem);
        arrayList.add(bottomItem2);
        return arrayList;
    }

    /* renamed from: I5 */
    public final void m65104I5() {
        String strM65105J5 = m65105J5();
        String string = this.f59753c.getText().toString();
        if (C33960f.m137127c(strM65105J5)) {
            return;
        }
        if (C33960f.m137127c(string)) {
            C6518a.m23605j(this, C8207R.string.input_validcode).m23623s();
            return;
        }
        this.f59751a.getRightAction().setClickable(false);
        ((TextView) this.f59756f.findViewById(C8207R.id.tvLoading)).setText("正在修改信息，请稍候…");
        this.f59756f.setVisibility(0);
        this.f59766p.m65285k(getApplicationContext(), this.f59765o, strM65105J5, string).observe(this, new C16807k());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 47873 && resultCode == -1 && data != null) {
            NationalCode nationalCode = (NationalCode) data.getExtras().getParcelable("nationalCode");
            this.f59758h.setText("+" + nationalCode.getCode());
            String code = nationalCode.getCode();
            this.f59765o = code;
            if (!"86".equals(code) && this.f59755e.getVisibility() == 0) {
                this.f59755e.setVisibility(4);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C37443h.m153810a(getWindow().getDecorView());
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f59754d) {
            m65110y5();
        } else if (v11 == this.f59757g) {
            this.f59752b.setText("");
        } else if (v11 == this.f59758h) {
            NationalCodeActivity.m87954f5(this, f59750t);
        } else if (v11 == this.f59759i) {
            C37443h.m153810a(getWindow().getDecorView());
            m65104I5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_phone_email_validate);
        this.f59762l = this;
        this.f59766p = (PersonViewModel) new ViewModelProvider(this).get(PersonViewModel.class);
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra != null) {
            this.f59761k = (Account) bundleExtra.getParcelable(Constants.KEY_USER_ID);
        }
        if (this.f59761k == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        initView();
        C16764l c16764l = new C16764l();
        this.f59763m = c16764l;
        c16764l.m64979g(this.f59769s);
        if (this.f59767q == null) {
            C22101g.m88043b().m88044c().observe(this, new C16801e());
            C22101g.m88043b().m88045d();
        }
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

    /* renamed from: u5 */
    public final void m65106u5() {
        String strM65105J5 = m65105J5();
        if (C33960f.m137127c(strM65105J5)) {
            return;
        }
        AccountManager.m97946E().m97986N0(this, strM65105J5, this.f59765o, "voice", new C16806j());
    }

    /* renamed from: y5 */
    public final void m65110y5() {
        String strM65105J5 = m65105J5();
        if (C33960f.m137127c(strM65105J5)) {
            return;
        }
        AccountManager.m97946E().m97986N0(this, strM65105J5, this.f59765o, null, new C16805i());
    }

    /* renamed from: z5 */
    public final void m65111z5() {
        AccountManager.m97946E().m97980K0("https://sso.chaoxing.com/apis/login/userLogin4Uname.do", 3);
        new Handler().postDelayed(new RunnableC16799c(), 150L);
    }
}
