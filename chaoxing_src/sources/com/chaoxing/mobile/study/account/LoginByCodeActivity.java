package com.chaoxing.mobile.study.account;

import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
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
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.app.swipeback.InterfaceC8122d;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.study.account.privacy.UserPrivacyView;
import com.chaoxing.mobile.study.bean.LoginConfig;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24103s;
import com.chaoxing.study.account.InterfaceC24113y;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cu.C32300a;
import hm.C33670a;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import km.C35320a;
import p571fa.HandlerC33023b;
import p807oa.C38122a;
import p807oa.C38123b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LoginByCodeActivity extends BaseActivity {

    /* renamed from: x */
    public static final int f81395x = 39321;

    /* renamed from: y */
    public static long f81396y;

    /* renamed from: a */
    public TextView f81397a;

    /* renamed from: b */
    public TextView f81398b;

    /* renamed from: c */
    public EditText f81399c;

    /* renamed from: d */
    public ImageView f81400d;

    /* renamed from: e */
    public EditText f81401e;

    /* renamed from: f */
    public TextView f81402f;

    /* renamed from: g */
    public TextView f81403g;

    /* renamed from: h */
    public Button f81404h;

    /* renamed from: i */
    public View f81405i;

    /* renamed from: j */
    public TextView f81406j;

    /* renamed from: k */
    public UserPrivacyView f81407k;

    /* renamed from: n */
    public C35320a f81410n;

    /* renamed from: l */
    public Handler f81408l = new Handler();

    /* renamed from: m */
    public String f81409m = "86";

    /* renamed from: o */
    public final Handler f81411o = new HandlerC33023b(this);

    /* renamed from: p */
    public LoginConfig f81412p = C22101g.m88043b().m88044c().getValue();

    /* renamed from: q */
    public UserPrivacyView.InterfaceC22107c f81413q = new C22054i();

    /* renamed from: r */
    public View.OnClickListener f81414r = new ViewOnClickListenerC22055j();

    /* renamed from: s */
    public TextView.OnEditorActionListener f81415s = new C22056k();

    /* renamed from: t */
    public InterfaceC24113y f81416t = new C22058m();

    /* renamed from: u */
    public final Runnable f81417u = new RunnableC22047b();

    /* renamed from: v */
    public InterfaceC24103s f81418v = new C22048c();

    /* renamed from: w */
    public InterfaceC8122d f81419w = new C22049d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$a */
    public class RunnableC22046a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$count;

        public RunnableC22046a(final int val$count) {
            this.val$count = val$count;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LoginByCodeActivity.this.f81408l.removeCallbacks(null);
            LoginByCodeActivity.this.m87942l5(this.val$count - 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$b */
    public class RunnableC22047b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC22047b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (LoginByCodeActivity.this.f81410n != null) {
                LoginByCodeActivity.this.f81410n.m140661a().dismiss();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$c */
    public class C22048c implements InterfaceC24103s {
        public C22048c() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: a */
        public void mo31514a() {
            LoginByCodeActivity.this.f81405i.setVisibility(8);
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: b */
        public void mo66599b(String account) {
            if (C33670a.m136191b(LoginByCodeActivity.this).m136192a().m136194b() || !C33960f.m137137m(account)) {
                return;
            }
            AccountRecord accountRecord = new AccountRecord();
            accountRecord.setAccount(account);
            C22103i.m88052a(LoginByCodeActivity.this, accountRecord);
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: c */
        public void mo31515c(String message) {
            LoginByCodeActivity.this.f81405i.setVisibility(8);
            C6518a.m23606k(LoginByCodeActivity.this, message).m23623s();
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: d */
        public void mo66600d() {
            LoginByCodeActivity.this.f81405i.setVisibility(0);
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: e */
        public void mo66601e(String bindUrl, String ignoreUrl) {
            C22081a.m88005b(LoginByCodeActivity.this, bindUrl, ignoreUrl);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$d */
    public class C22049d implements InterfaceC8122d {
        public C22049d() {
        }

        @Override // com.chaoxing.library.app.swipeback.InterfaceC8122d
        /* renamed from: S1 */
        public boolean mo31115S1() {
            return AccountManager.m97946E().m98017h0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$e */
    public class C22050e implements Observer<LoginConfig> {
        public C22050e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LoginConfig loginConfig) {
            LoginByCodeActivity.this.f81412p = loginConfig;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$f */
    public class C22051f extends C24062c0 {
        public C22051f() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            LoginActivity.m87874W5(LoginByCodeActivity.this, 2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$g */
    public class C22052g implements TextWatcher {
        public C22052g() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11.length() > 0) {
                LoginByCodeActivity.this.f81400d.setVisibility(0);
            } else {
                LoginByCodeActivity.this.f81400d.setVisibility(8);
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$h */
    public class C22053h extends ClickableSpan {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$h$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                LoginByCodeActivity.this.m87938j5();
            }
        }

        public C22053h() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            new AlertDialog.Builder(LoginByCodeActivity.this).setTitle(C8207R.string.login_request_voice_code).setMessage(C8207R.string.login_request_voice_code_hint).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(C8207R.string.login_answer, new a()).show();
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
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$i */
    public class C22054i implements UserPrivacyView.InterfaceC22107c {
        public C22054i() {
        }

        @Override // com.chaoxing.mobile.study.account.privacy.UserPrivacyView.InterfaceC22107c
        /* renamed from: a */
        public void mo87919a() {
            C32300a.m131644a().m131646b().mo4595a(LoginByCodeActivity.this, new WebLink().setUrl(PrivacyPolicyHelper.f26885b));
        }

        @Override // com.chaoxing.mobile.study.account.privacy.UserPrivacyView.InterfaceC22107c
        /* renamed from: b */
        public void mo87920b() {
            C32300a.m131644a().m131646b().mo4595a(LoginByCodeActivity.this, new WebLink().setUrl(PrivacyPolicyHelper.f26884a));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$j */
    public class ViewOnClickListenerC22055j implements View.OnClickListener {
        public ViewOnClickListenerC22055j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int id2 = v11.getId();
            if (id2 == C8207R.id.tv_left) {
                LoginByCodeActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.iv_clear_account) {
                LoginByCodeActivity.this.f81399c.setText("");
            } else if (id2 == C8207R.id.tv_request_code) {
                LoginByCodeActivity.this.m87941i5();
            } else if (id2 == C8207R.id.btn_login) {
                LoginByCodeActivity.this.m87937h5();
            } else if (id2 == C8207R.id.tv_national_code) {
                NationalCodeActivity.m87954f5(LoginByCodeActivity.this, LoginByCodeActivity.f81395x);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$k */
    public class C22056k implements TextView.OnEditorActionListener {
        public C22056k() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (v11.getId() == C8207R.id.et_password) {
                if (actionId == 6 || actionId == 0) {
                    LoginByCodeActivity.this.m87937h5();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$l */
    public class C22057l implements InterfaceC24113y {
        public C22057l() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        public void onError(String message) {
            C6518a.m23606k(LoginByCodeActivity.this, message).m23623s();
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        public void onSuccess(String message) {
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        /* renamed from: a */
        public void mo65116a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginByCodeActivity$m */
    public class C22058m implements InterfaceC24113y {
        public C22058m() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        public void onError(String message) {
            C6518a.m23606k(LoginByCodeActivity.this, message).m23623s();
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        public void onSuccess(String message) {
            C6518a.m23606k(LoginByCodeActivity.this, message).m23623s();
        }

        @Override // com.chaoxing.study.account.InterfaceC24113y
        /* renamed from: a */
        public void mo65116a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h5 */
    public void m87937h5() {
        EditText editText;
        String strTrim = this.f81399c.getText().toString().trim();
        String string = this.f81401e.getText().toString();
        boolean z11 = true;
        if (C33960f.m137127c(strTrim)) {
            C6518a.m23605j(this, C8207R.string.string_account_enter_phone_number).m23623s();
            editText = this.f81399c;
        } else if (C33960f.m137127c(string)) {
            C6518a.m23605j(this, C8207R.string.string_account_enter_verification_code).m23623s();
            editText = this.f81401e;
        } else {
            z11 = false;
            editText = null;
        }
        if (z11) {
            if (editText != null) {
                editText.requestFocus();
            }
        } else {
            C8162a.m31301a(getCurrentFocus());
            if (this.f81407k.m88070e()) {
                AccountManager.m97946E().m98040v0(this, strTrim, this.f81409m, string, this.f81418v);
            } else {
                m87940q5();
            }
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tv_left);
        this.f81397a = textView;
        textView.setOnClickListener(this.f81414r);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_title);
        this.f81398b = textView2;
        textView2.setText(C8207R.string.login_phone_number);
        EditText editText = (EditText) findViewById(C8207R.id.et_account);
        this.f81399c = editText;
        editText.addTextChangedListener(new C22052g());
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_clear_account);
        this.f81400d = imageView;
        imageView.setOnClickListener(this.f81414r);
        EditText editText2 = (EditText) findViewById(C8207R.id.et_password);
        this.f81401e = editText2;
        editText2.setOnEditorActionListener(this.f81415s);
        TextView textView3 = (TextView) findViewById(C8207R.id.tv_request_code);
        this.f81402f = textView3;
        textView3.setOnClickListener(this.f81414r);
        this.f81403g = (TextView) findViewById(C8207R.id.tv_request_code_by_voice);
        this.f81403g.setText(C38122a.m156914g().m156916b(C38123b.m156923c(getString(C8207R.string.login_request_code_try_)).m156927b(new ForegroundColorSpan(-6710887), 33).m156928c()).m156916b(C38123b.m156923c(getString(C8207R.string.login_request_by_voice)).m156927b(new C22053h(), 33).m156928c()).m156917c());
        this.f81403g.setMovementMethod(LinkMovementMethod.getInstance());
        this.f81403g.setHighlightColor(0);
        this.f81403g.setVisibility(4);
        Button button = (Button) findViewById(C8207R.id.btn_login);
        this.f81404h = button;
        button.setText(C8207R.string.login);
        this.f81404h.setOnClickListener(this.f81414r);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f81405i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TextView textView4 = (TextView) findViewById(C8207R.id.tv_national_code);
        this.f81406j = textView4;
        textView4.setOnClickListener(this.f81414r);
        UserPrivacyView userPrivacyView = (UserPrivacyView) findViewById(C8207R.id.user_agreement_tips);
        this.f81407k = userPrivacyView;
        userPrivacyView.setOnPrivacyClickListener(this.f81413q);
        List<AccountRecord> listM88054c = C22103i.m88054c(this);
        if (C33960f.m137141q(listM88054c)) {
            this.f81399c.setText(listM88054c.get(0).getAccount());
            EditText editText3 = this.f81399c;
            editText3.setSelection(editText3.length());
            this.f81401e.requestFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m87938j5() {
        boolean z11;
        EditText editText;
        String strTrim = this.f81399c.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            C6518a.m23605j(this, C8207R.string.string_account_enter_phone_number).m23623s();
            editText = this.f81399c;
            z11 = true;
        } else {
            z11 = false;
            editText = null;
        }
        if (!z11) {
            AccountManager.m97946E().m97986N0(this, strTrim, this.f81409m, "voice", new C22057l());
        } else if (editText != null) {
            editText.requestFocus();
        }
    }

    /* renamed from: q5 */
    private void m87940q5() {
        if (this.f81410n == null) {
            this.f81410n = new C35320a();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(C8207R.string.string_account_tips_read_and_agree_agreement));
        this.f81410n.m140662b(this, arrayList);
        this.f81410n.m140663c(this.f81407k);
        this.f81411o.removeCallbacks(this.f81417u);
        this.f81411o.postDelayed(this.f81417u, C23470c.f86893b);
    }

    /* renamed from: i5 */
    public final void m87941i5() {
        EditText editText;
        boolean z11;
        String strTrim = this.f81399c.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            C6518a.m23605j(this, C8207R.string.string_account_enter_phone_number).m23623s();
            editText = this.f81399c;
            z11 = true;
        } else {
            editText = null;
            z11 = false;
        }
        if (z11) {
            if (editText != null) {
                editText.requestFocus();
            }
        } else if (!this.f81407k.m88070e()) {
            m87940q5();
        } else {
            if (System.currentTimeMillis() - f81396y < 60000) {
                C6518a.m23606k(this, getString(C8207R.string.time_left_to_send, 60L)).m23623s();
                return;
            }
            f81396y = System.currentTimeMillis();
            m87942l5(60);
            AccountManager.m97946E().m97986N0(this, strTrim, this.f81409m, null, this.f81416t);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f81408l.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    /* renamed from: n5 */
    private void m87939n5() {
        AccountManager.m97946E().m98021l(this, new C22051f());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final void m87942l5(final int count) {
        LoginConfig loginConfig;
        if (!isFinishing()) {
            if (count > 0) {
                this.f81402f.setEnabled(false);
                this.f81402f.setText(count + "s后重新获取");
                this.f81402f.setTextColor(-6710887);
                this.f81408l.postDelayed(new RunnableC22046a(count), 1000L);
                return;
            }
            this.f81402f.setEnabled(true);
            this.f81402f.setText("重新获取");
            this.f81402f.setTextColor(-16737793);
            this.f81408l.removeCallbacks(null);
            if ("86".equals(this.f81409m) && (loginConfig = this.f81412p) != null && loginConfig.isAllowVoice()) {
                this.f81403g.setVisibility(0);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 39321 && resultCode == -1 && data != null && (extras = data.getExtras()) != null) {
            NationalCode nationalCode = (NationalCode) extras.getParcelable("nationalCode");
            if (!C26117w.m106865q(nationalCode.getCode())) {
                this.f81406j.setText("+" + nationalCode.getCode());
                String code = nationalCode.getCode();
                this.f81409m = code;
                if (!"86".equals(code) && this.f81403g.getVisibility() == 0) {
                    this.f81403g.setVisibility(4);
                }
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!AccountManager.m97946E().m98017h0()) {
            super.onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_login_by_code);
        C8121c.m31110c(this).m31127l(this.f81419w);
        m87939n5();
        initView();
        if (this.f81412p == null) {
            C22101g.m88043b().m88044c().observe(this, new C22050e());
            C22101g.m88043b().m88045d();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f81411o.removeCallbacksAndMessages(null);
        C35320a c35320a = this.f81410n;
        if (c35320a != null) {
            c35320a.m140661a().dismiss();
        }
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
