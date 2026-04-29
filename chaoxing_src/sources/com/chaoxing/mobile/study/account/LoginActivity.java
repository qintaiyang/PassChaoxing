package com.chaoxing.mobile.study.account;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.app.swipeback.InterfaceC8122d;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.account.LoginParams;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.study.account.QuickLoginSelector;
import com.chaoxing.mobile.study.account.cache.ArrowView;
import com.chaoxing.mobile.study.account.cache.C22096d;
import com.chaoxing.mobile.study.account.cache.LoginCache;
import com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow;
import com.chaoxing.mobile.study.account.privacy.UserPrivacyView;
import com.chaoxing.mobile.study.bean.LoginConfig;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24103s;
import com.chaoxing.webkit.WebLink;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cu.C32300a;
import hm.C33670a;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33966l;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import km.C35320a;
import p571fa.HandlerC33023b;
import p899qv.C39327a;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LoginActivity extends BaseActivity {

    /* renamed from: I */
    public static final String f81341I = "new_intent_from";

    /* renamed from: J */
    public static final int f81342J = 1;

    /* renamed from: K */
    public static final int f81343K = 2;

    /* renamed from: L */
    public static final int f81344L = 3;

    /* renamed from: D */
    public boolean f81348D;

    /* renamed from: a */
    public RelativeLayout f81353a;

    /* renamed from: b */
    public TextView f81354b;

    /* renamed from: c */
    public TextView f81355c;

    /* renamed from: d */
    public EditText f81356d;

    /* renamed from: e */
    public ImageView f81357e;

    /* renamed from: f */
    public ArrowView f81358f;

    /* renamed from: g */
    public EditText f81359g;

    /* renamed from: h */
    public TextView f81360h;

    /* renamed from: i */
    public Button f81361i;

    /* renamed from: j */
    public TextView f81362j;

    /* renamed from: k */
    public TextView f81363k;

    /* renamed from: l */
    public TextView f81364l;

    /* renamed from: m */
    public View f81365m;

    /* renamed from: n */
    public View f81366n;

    /* renamed from: o */
    public UserPrivacyView f81367o;

    /* renamed from: p */
    public LoginCachePopupWindow f81368p;

    /* renamed from: q */
    public C35320a f81369q;

    /* renamed from: s */
    public int f81371s;

    /* renamed from: t */
    public LoginParams f81372t;

    /* renamed from: r */
    public final Handler f81370r = new HandlerC33023b(this);

    /* renamed from: u */
    public LoginConfig f81373u = C22101g.m88043b().m88044c().getValue();

    /* renamed from: v */
    public UserPrivacyView.InterfaceC22107c f81374v = new C22037g();

    /* renamed from: w */
    public View.OnLayoutChangeListener f81375w = new ViewOnLayoutChangeListenerC22038h();

    /* renamed from: x */
    public View.OnClickListener f81376x = new ViewOnClickListenerC22041k();

    /* renamed from: y */
    public LoginCachePopupWindow.InterfaceC22092h f81377y = new C22042l();

    /* renamed from: z */
    public TextWatcher f81378z = new C22043m();

    /* renamed from: A */
    public View.OnTouchListener f81345A = new ViewOnTouchListenerC22044n();

    /* renamed from: B */
    public View.OnFocusChangeListener f81346B = new ViewOnFocusChangeListenerC22031a();

    /* renamed from: C */
    public TextView.OnEditorActionListener f81347C = new TextView.OnEditorActionListener() { // from class: com.chaoxing.mobile.study.account.e
        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            return LoginActivity.m87871T4(this.f81547a, textView, i11, keyEvent);
        }
    };

    /* renamed from: E */
    public final Runnable f81349E = new RunnableC22032b();

    /* renamed from: F */
    public InterfaceC24103s f81350F = new C22033c();

    /* renamed from: G */
    public QuickLoginSelector.InterfaceC22079a f81351G = new C22034d();

    /* renamed from: H */
    public InterfaceC8122d f81352H = new C22035e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public class ViewOnFocusChangeListenerC22031a implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC22031a() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v11, boolean hasFocus) {
            if (v11 == LoginActivity.this.f81356d) {
                LoginActivity.this.f81357e.setVisibility((C33960f.m137137m(LoginActivity.this.f81356d.getText().toString()) && hasFocus) ? 0 : 8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$b */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public class RunnableC22032b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC22032b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (LoginActivity.this.f81369q != null) {
                LoginActivity.this.f81369q.m140661a().dismiss();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$c */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public class C22033c implements InterfaceC24103s {
        public C22033c() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: a */
        public void mo31514a() {
            LoginActivity.this.f81365m.setVisibility(8);
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: b */
        public void mo66599b(String account) {
            if (C33670a.m136191b(LoginActivity.this).m136192a().m136194b() || !C33960f.m137137m(account)) {
                return;
            }
            AccountRecord accountRecord = new AccountRecord();
            accountRecord.setAccount(account);
            C22103i.m88052a(LoginActivity.this, accountRecord);
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: c */
        public void mo31515c(String message) {
            LoginActivity.this.f81365m.setVisibility(8);
            C6518a.m23606k(LoginActivity.this, message).m23623s();
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: d */
        public void mo66600d() {
            LoginActivity.this.f81365m.setVisibility(0);
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: e */
        public void mo66601e(final String bindUrl, final String ignoreUrl) {
            C22081a.m88005b(LoginActivity.this, bindUrl, ignoreUrl);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$d */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public class C22034d implements QuickLoginSelector.InterfaceC22079a {
        public C22034d() {
        }

        @Override // com.chaoxing.mobile.study.account.QuickLoginSelector.InterfaceC22079a
        /* renamed from: a */
        public void mo87916a(boolean isRequestLogin) {
            if (LoginActivity.this.f81365m != null) {
                LoginActivity.this.f81365m.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.study.account.QuickLoginSelector.InterfaceC22079a
        /* renamed from: b */
        public void mo87917b(boolean isRequestLogin) {
            if (LoginActivity.this.f81365m != null) {
                LoginActivity.this.f81365m.setVisibility(8);
            }
            if (isRequestLogin) {
                QuickLoginSelector.m87994a().m87999f(LoginActivity.this);
            } else {
                QuickLoginSelector.m87994a().m88000g(LoginActivity.this);
            }
        }

        @Override // com.chaoxing.mobile.study.account.QuickLoginSelector.InterfaceC22079a
        /* renamed from: c */
        public void mo87918c(boolean isRequestLogin) {
            if (LoginActivity.this.f81365m != null) {
                LoginActivity.this.f81365m.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$e */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public class C22035e implements InterfaceC8122d {
        public C22035e() {
        }

        @Override // com.chaoxing.library.app.swipeback.InterfaceC8122d
        /* renamed from: S1 */
        public boolean mo31115S1() {
            return LoginActivity.this.f81354b.getVisibility() != 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$f */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public class C22036f extends C24062c0 {
        public C22036f() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            C8717g0.m33312u0(LoginActivity.this).m33336L1(false);
            LoginActivity.this.m87910X5();
            if (!LoginActivity.this.m87901J5()) {
                if (LoginActivity.this.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    LoginActivity.this.finish();
                    return;
                }
                return;
            }
            Intent intent = new Intent(LoginActivity.this, (Class<?>) MainTabActivity.class);
            intent.addFlags(268468224);
            LoginActivity.this.startActivity(intent);
            LoginActivity loginActivity = LoginActivity.this;
            int i11 = C6447R.anim.cx_empty;
            loginActivity.overridePendingTransition(i11, i11);
            LoginActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$g */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public class C22037g implements UserPrivacyView.InterfaceC22107c {
        public C22037g() {
        }

        @Override // com.chaoxing.mobile.study.account.privacy.UserPrivacyView.InterfaceC22107c
        /* renamed from: a */
        public void mo87919a() {
            C32300a.m131644a().m131646b().mo4595a(LoginActivity.this, new WebLink().setUrl(PrivacyPolicyHelper.f26885b));
        }

        @Override // com.chaoxing.mobile.study.account.privacy.UserPrivacyView.InterfaceC22107c
        /* renamed from: b */
        public void mo87920b() {
            C32300a.m131644a().m131646b().mo4595a(LoginActivity.this, new WebLink().setUrl(PrivacyPolicyHelper.f26884a));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$h */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public class ViewOnLayoutChangeListenerC22038h implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC22038h() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v11, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            if (oldBottom != 0 && bottom != 0 && oldBottom - bottom > LoginActivity.this.f81371s) {
                LoginActivity.this.m87907T5();
            } else {
                if (oldBottom == 0 || bottom == 0 || bottom - oldBottom <= LoginActivity.this.f81371s) {
                    return;
                }
                LoginActivity.this.m87906R5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$i */
    public class C22039i implements Observer<LoginConfig> {
        public C22039i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LoginConfig loginConfig) {
            LoginActivity.this.f81373u = loginConfig;
            LoginActivity.this.m87912Z5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$j */
    public class C22040j implements Observer<List<LoginCache>> {
        public C22040j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<LoginCache> loginCaches) {
            LoginActivity.this.f81358f.setVisibility((loginCaches == null || loginCaches.isEmpty()) ? 8 : 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$k */
    public class ViewOnClickListenerC22041k implements View.OnClickListener {
        public ViewOnClickListenerC22041k() {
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
                LoginActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.tv_right) {
                LoginActivity.this.m87898G5();
            } else if (id2 == C8207R.id.iv_clear_account) {
                LoginActivity.this.f81356d.setText("");
                LoginActivity.this.m87911Y5(true);
                LoginActivity.this.f81356d.requestFocus();
            } else if (id2 == C8207R.id.tv_forget_password) {
                LoginActivity.this.m87899H5();
            } else if (id2 == C8207R.id.btn_login) {
                LoginActivity.this.m87896E5();
            } else if (id2 == C8207R.id.tv_sign_up) {
                LoginActivity.this.m87909V5();
            } else if (id2 == C8207R.id.tv_login_by_phone) {
                LoginActivity.this.m87908U5();
            } else if (id2 == C8207R.id.tv_login_by) {
                LoginActivity.this.m87904O5();
            } else if (id2 == C8207R.id.iv_login_cache_arrow) {
                LoginActivity.this.m87913a6();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$l */
    public class C22042l implements LoginCachePopupWindow.InterfaceC22092h {
        public C22042l() {
        }

        @Override // com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow.InterfaceC22092h
        /* renamed from: N */
        public void mo87923N() {
            LoginActivity.this.f81358f.m88010b();
        }

        @Override // com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow.InterfaceC22092h
        /* renamed from: a */
        public void mo87924a(String mobile, String pwd) {
            LoginActivity.this.f81356d.setText(mobile);
            LoginActivity.this.f81359g.setText(pwd);
            LoginActivity.this.f81348D = true;
        }

        @Override // com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow.InterfaceC22092h
        /* renamed from: b */
        public void mo87925b() {
            LoginActivity.this.f81358f.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow.InterfaceC22092h
        /* renamed from: c */
        public void mo87926c(String mobile) {
            String strTrim = LoginActivity.this.f81356d.getText().toString().trim();
            if (C33960f.m137137m(mobile) && mobile.equals(strTrim)) {
                LoginActivity.this.f81356d.setText("");
                LoginActivity.this.f81359g.setText("");
            }
        }

        @Override // com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow.InterfaceC22092h
        public void onDismiss() {
            LoginActivity.this.f81358f.m88009a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$m */
    public class C22043m implements TextWatcher {
        public C22043m() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (!LoginActivity.this.f81356d.isFocused() || s11.length() <= 0) {
                LoginActivity.this.f81357e.setVisibility(8);
            } else {
                LoginActivity.this.f81357e.setVisibility(0);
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
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$n */
    public class ViewOnTouchListenerC22044n implements View.OnTouchListener {
        public ViewOnTouchListenerC22044n() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int id2 = v11.getId();
            if (event.getAction() == 0) {
                if (id2 == C8207R.id.et_account) {
                    LoginActivity.this.m87911Y5(true);
                    LoginActivity.this.f81356d.setSelection(LoginActivity.this.f81356d.length());
                    LoginActivity.this.f81356d.requestFocus();
                    return false;
                }
                if (id2 == C8207R.id.et_password) {
                    LoginActivity.this.m87911Y5(true);
                    LoginActivity.this.f81359g.setSelection(LoginActivity.this.f81359g.length());
                    LoginActivity.this.f81359g.requestFocus();
                    return false;
                }
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.LoginActivity$o */
    public class C22045o implements TextWatcher {

        /* renamed from: a */
        public int f81392a;

        /* renamed from: b */
        public int f81393b;

        public C22045o() {
        }

        public /* synthetic */ C22045o(LoginActivity loginActivity, C22036f c22036f) {
            this();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (LoginActivity.this.f81348D) {
                LoginActivity.this.f81348D = false;
                if (!LoginActivity.this.f81359g.isFocused() || s11.length() <= 0) {
                    return;
                }
                if (this.f81392a > s11.length()) {
                    LoginActivity.this.f81359g.setText("");
                } else {
                    EditText editText = LoginActivity.this.f81359g;
                    int i11 = this.f81392a;
                    editText.setText(s11.subSequence(i11, this.f81393b + i11));
                }
                LoginActivity.this.f81359g.setSelection(LoginActivity.this.f81359g.length());
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            this.f81392a = start;
            this.f81393b = count;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* renamed from: I5 */
    public final int m87900I5(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return iArr[1];
    }

    /* renamed from: O5 */
    public final void m87904O5() {
        C22674c.m90871b(this, null, C40492a.m164807n2(this));
    }

    /* renamed from: c6 */
    public final void m87915c6() {
        C22674c.m90871b(this, null, C21883s.m86699Gd());
    }

    /* renamed from: W5 */
    public static void m87874W5(Activity activity, int from) {
        Intent intent = new Intent(activity, (Class<?>) LoginActivity.class);
        intent.putExtra(f81341I, from);
        activity.startActivity(intent);
        activity.overridePendingTransition(0, 0);
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tv_left);
        this.f81354b = textView;
        textView.setOnClickListener(this.f81376x);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_right);
        this.f81355c = textView2;
        textView2.setOnClickListener(this.f81376x);
        EditText editText = (EditText) findViewById(C8207R.id.et_account);
        this.f81356d = editText;
        editText.addTextChangedListener(this.f81378z);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_clear_account);
        this.f81357e = imageView;
        imageView.setOnClickListener(this.f81376x);
        ArrowView arrowView = (ArrowView) findViewById(C8207R.id.iv_login_cache_arrow);
        this.f81358f = arrowView;
        arrowView.setOnClickListener(this.f81376x);
        EditText editText2 = (EditText) findViewById(C8207R.id.et_password);
        this.f81359g = editText2;
        editText2.setOnEditorActionListener(this.f81347C);
        this.f81359g.addTextChangedListener(new C22045o(this, null));
        TextView textView3 = (TextView) findViewById(C8207R.id.tv_forget_password);
        this.f81360h = textView3;
        textView3.setOnClickListener(this.f81376x);
        Button button = (Button) findViewById(C8207R.id.btn_login);
        this.f81361i = button;
        button.setOnClickListener(this.f81376x);
        TextView textView4 = (TextView) findViewById(C8207R.id.tv_sign_up);
        this.f81362j = textView4;
        textView4.setOnClickListener(this.f81376x);
        TextView textView5 = (TextView) findViewById(C8207R.id.tv_login_by_phone);
        this.f81363k = textView5;
        textView5.setOnClickListener(this.f81376x);
        TextView textView6 = (TextView) findViewById(C8207R.id.tv_login_by);
        this.f81364l = textView6;
        textView6.setOnClickListener(this.f81376x);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f81365m = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f81366n = findViewById(C8207R.id.ll_top_container);
        m87911Y5(false);
        this.f81356d.setOnTouchListener(this.f81345A);
        this.f81359g.setOnTouchListener(this.f81345A);
        this.f81356d.setOnFocusChangeListener(this.f81346B);
        List<AccountRecord> listM88053b = C22103i.m88053b(this);
        if (C33960f.m137141q(listM88053b)) {
            this.f81356d.setText(listM88053b.get(0).getAccount());
        }
        this.f81371s = C6515e.m23596a(this).getHeight() / 4;
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rl_login_container);
        this.f81353a = relativeLayout;
        relativeLayout.addOnLayoutChangeListener(this.f81375w);
        UserPrivacyView userPrivacyView = (UserPrivacyView) findViewById(C8207R.id.user_agreement_tips);
        this.f81367o = userPrivacyView;
        userPrivacyView.setOnPrivacyClickListener(this.f81374v);
    }

    /* renamed from: E5 */
    public final void m87896E5() {
        EditText editText;
        String strTrim = this.f81356d.getText().toString().trim();
        String string = this.f81359g.getText().toString();
        boolean z11 = true;
        if (C33960f.m137127c(strTrim)) {
            C6518a.m23605j(this, C8207R.string.string_account_enter_phone_number).m23623s();
            editText = this.f81356d;
        } else if (C33960f.m137127c(string)) {
            C6518a.m23605j(this, C8207R.string.string_account_enter_password).m23623s();
            editText = this.f81359g;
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
            if (this.f81367o.m88070e()) {
                AccountManager.m97946E().m98030q0(this, strTrim, null, string, this.f81350F);
            } else {
                m87914b6();
            }
        }
    }

    /* renamed from: F5 */
    public final boolean m87897F5(final Intent intent) {
        return ((Boolean) C33968n.m137220a(Boolean.FALSE, new InterfaceC33966l() { // from class: com.chaoxing.mobile.study.account.f
            @Override // ie.InterfaceC33966l
            public final Object run() {
                return LoginActivity.m87872U4(this.f81548a, intent);
            }
        })).booleanValue();
    }

    /* renamed from: G5 */
    public final void m87898G5() {
        C22674c.m90871b(this, getString(C8207R.string.setting_feedback), C40492a.m164689N1());
    }

    /* renamed from: H5 */
    public final void m87899H5() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setToolbarType(2);
        webViewerParams.setUrl(C40492a.m164664H0() + "&input=" + URLEncoder.encode(this.f81356d.getText().toString().trim()));
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: J5 */
    public final boolean m87901J5() {
        LoginParams loginParams = this.f81372t;
        return loginParams != null && loginParams.from == 1;
    }

    /* renamed from: K5 */
    public final boolean m87902K5() {
        if (!C39327a.f143007M) {
            return false;
        }
        LoginConfig loginConfig = this.f81373u;
        return loginConfig == null || loginConfig.isAllowSecVerify();
    }

    /* renamed from: L5 */
    public final void m87903L5() {
        startActivity(new Intent(this, (Class<?>) LoginByCodeActivity.class));
    }

    /* renamed from: R5 */
    public final void m87906R5() {
        View view = this.f81366n;
        if (view != null) {
            view.scrollTo(0, 0);
        }
        TextView textView = this.f81364l;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    /* renamed from: T5 */
    public final void m87907T5() {
        TextView textView = this.f81364l;
        if (textView != null) {
            textView.setVisibility(8);
        }
        try {
            int iM87900I5 = m87900I5(this.f81361i);
            int measuredHeight = this.f81361i.getMeasuredHeight();
            if (iM87900I5 + measuredHeight >= m87900I5(this.f81353a) + this.f81353a.getMeasuredHeight()) {
                this.f81366n.scrollTo(0, (int) (((r0 - r2) - r3) + C6514d.m23592a(this, 5.0f)));
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: Y5 */
    public final void m87911Y5(boolean visible) {
        this.f81356d.setCursorVisible(visible);
        this.f81359g.setCursorVisible(visible);
    }

    /* renamed from: Z5 */
    public final void m87912Z5() {
        TextView textView = this.f81363k;
        if (textView != null) {
            LoginConfig loginConfig = this.f81373u;
            if (loginConfig != null) {
                textView.setText(loginConfig.isAllowSecVerify() ? C8207R.string.cx_shanyan_mobile_quick_login : C8207R.string.cx_shanyan_mobile_code_login);
            } else {
                textView.setText(C8207R.string.cx_shanyan_mobile_quick_login);
            }
        }
    }

    /* renamed from: b6 */
    public final void m87914b6() {
        if (this.f81369q == null) {
            this.f81369q = new C35320a();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(C8207R.string.string_account_tips_read_and_agree_agreement));
        this.f81369q.m140662b(this, arrayList);
        this.f81369q.m140663c(this.f81367o);
        this.f81370r.removeCallbacks(this.f81349E);
        this.f81370r.postDelayed(this.f81349E, C23470c.f86893b);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f81354b.getVisibility() == 0) {
            super.onBackPressed();
        } else {
            moveTaskToBack(true);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        RelativeLayout relativeLayout = this.f81353a;
        if (relativeLayout != null) {
            relativeLayout.removeOnLayoutChangeListener(this.f81375w);
        }
        super.onDestroy();
    }

    /* renamed from: T4 */
    public static /* synthetic */ boolean m87871T4(LoginActivity loginActivity, TextView textView, int i11, KeyEvent keyEvent) {
        loginActivity.getClass();
        if (textView.getId() == C8207R.id.et_password) {
            if (i11 == 6 || i11 == 0) {
                loginActivity.m87896E5();
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: U4 */
    public static /* synthetic */ Boolean m87872U4(LoginActivity loginActivity, Intent intent) {
        int intExtra;
        loginActivity.getClass();
        if (!AccountManager.m97946E().m98012c0()) {
            if (!loginActivity.m87901J5() && ((intExtra = intent.getIntExtra(f81341I, 0)) == 1 || intExtra == 2 || intExtra == 3)) {
                WebViewerUtil.m93623c().m93626e();
            }
            loginActivity.finish();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    private void initData() {
        m87912Z5();
        if (this.f81373u == null) {
            C22101g.m88043b().m88044c().observe(this, new C22039i());
            C22101g.m88043b().m88045d();
        }
        C22096d.m88031f().m88035h().observe(this, new C22040j());
    }

    /* renamed from: P5 */
    public final void m87905P5() {
        AccountManager.m97946E().m98021l(this, new C22036f());
    }

    /* renamed from: U5 */
    public final void m87908U5() {
        if (m87902K5()) {
            QuickLoginSelector.m87995b(QuickLoginSelector.QuickLoginType.SHANYAN).m87996c(this.f81351G).m87999f(this);
        } else {
            QuickLoginSelector.m87994a().m87999f(this);
        }
    }

    /* renamed from: V5 */
    public final void m87909V5() {
        if (m87902K5()) {
            QuickLoginSelector.m87995b(QuickLoginSelector.QuickLoginType.SHANYAN).m87996c(this.f81351G).m88000g(this);
        } else {
            QuickLoginSelector.m87994a().m88000g(this);
        }
    }

    /* renamed from: X5 */
    public final void m87910X5() {
        EditText editText;
        if (!C33670a.m136191b(this).m136192a().m136194b() && (editText = this.f81356d) != null && this.f81359g != null) {
            C22096d.m88031f().m88037j(editText.getText().toString().trim(), this.f81359g.getText().toString().trim());
        }
    }

    /* renamed from: a6 */
    public final void m87913a6() {
        C8162a.m31301a(getCurrentFocus());
        this.f81356d.clearFocus();
        this.f81359g.clearFocus();
        if (this.f81368p == null) {
            LoginCachePopupWindow loginCachePopupWindow = new LoginCachePopupWindow(this);
            this.f81368p = loginCachePopupWindow;
            loginCachePopupWindow.m88022i(this.f81377y);
        }
        this.f81368p.m88023j(this.f81356d, 0, 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        LoginParams.Params2 params2;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.n_activity_login);
        C8121c.m31110c(this).m31127l(this.f81352H);
        this.f81372t = (LoginParams) getIntent().getParcelableExtra("params");
        if (m87897F5(getIntent())) {
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        m87905P5();
        initView();
        initData();
        LoginParams loginParams = this.f81372t;
        if (loginParams != null && loginParams.from == 2 && (params2 = loginParams.params2) != null && params2.message != null) {
            DialogC8106g dialogC8106g = new DialogC8106g(this);
            dialogC8106g.m31017B(this.f81372t.params2.message);
            dialogC8106g.m31026K(R.string.ok, null);
            dialogC8106g.show();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m87897F5(intent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f81370r.removeCallbacksAndMessages(null);
        C35320a c35320a = this.f81369q;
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
